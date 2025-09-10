package com.visa.Embed.Repository;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.visa.Embed.Common.MessageConstants;
import com.visa.Embed.Common.SQLConstants;
import com.visa.Embed.Interface.IReportRepository;
import com.visa.Embed.Interface.IExecuteProcedure;
import com.visa.Embed.Interface.IPowerBIClientWrapper;
import com.visa.Embed.Interface.ITokenManager;
import com.visa.Embed.Interface.IUserDetails;
import com.visa.Embed.Model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.time.*;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

/**
 * ReportRepository - Java conversion of C# ReportRepository
 */
@Repository
public class ReportRepository implements IReportRepository {

    private final ITokenManager tokenManager;
    private final IExecuteProcedure executeProcedure;
    private final IPowerBIClientWrapper powerBIClientWrapper;
    private final ObjectMapper objectMapper;

    @Autowired
    public ReportRepository(ITokenManager tokenManager,
                            IExecuteProcedure executeProcedure,
                            IPowerBIClientWrapper powerBIClientWrapper,
                            ObjectMapper objectMapper) {
        this.tokenManager = tokenManager;
        this.executeProcedure = executeProcedure;
        this.powerBIClientWrapper = powerBIClientWrapper;
        this.objectMapper = objectMapper;
    }

    // -------------------------
    // GetReportsFromDb
    // -------------------------
    @Override
    public CompletableFuture<List<ReportsFromDb>> getReportsFromDb(UUID tenantId, UUID userId, String type) {
        try {
            Map<String, Object> parameters = new HashMap<>();
            parameters.put(SQLConstants.TENANT_ID, (tenantId == null || tenantId.equals(new UUID(0L, 0L))) ? null : tenantId.toString());
            parameters.put(SQLConstants.USER_ID, userId.toString());
            parameters.put(SQLConstants.ASSET_TYPE, MessageConstants.ASSET_TYPE_REPORT);

            CompletableFuture<List<Map<String, Object>>> FutureRows = executeProcedure.executeReadProcedure(parameters, SQLConstants.USER_ASSET_DETAILS_SP);
            List<Map<String, Object>>rows= FutureRows.get();
            List<ReportsFromDb> reportList = new ArrayList<>();

            for (Map<String, Object> row : rows) {
                ReportsFromDb report = mapRowToReportsFromDb(row);

                if (MessageConstants.ALL.equalsIgnoreCase(type)) {
                    reportList.add(report);
                } else if (MessageConstants.REPORT.equalsIgnoreCase(type) && MessageConstants.POWER_BI_REPORT.equalsIgnoreCase(report.getReportType())) {
                    reportList.add(report);
                } else if (MessageConstants.PAGINATED.equalsIgnoreCase(type) && MessageConstants.PAGINATED_REPORT.equalsIgnoreCase(report.getReportType())) {
                    reportList.add(report);
                }
            }

            return CompletableFuture.completedFuture(reportList);
        } catch (Exception ex) {
            throw new RuntimeException("Error occurred: " + ex.getMessage(), ex);
        }
    }

    // -------------------------
    // CloneReport
    // -------------------------
    @Override
    public CompletableFuture<Report> cloneReport(IUserDetails user, UUID reportId, UUID tenantId, CloneReportRequest request) {
        UUID clonedReportId = null;
        try {
            CompletableFuture<TenantModel> FutureTenantDetails = user.getTenantAndServicePrincipalProfile(tenantId);
            TenantModel tenantDetails=FutureTenantDetails.get();
            CompletableFuture<PowerBIClient> FuturePbiClient = tokenManager.getPowerBIClient(tenantDetails.getServicePrincipalProfileId());
            PowerBIClient pbiClient=FuturePbiClient.get();
            CompletableFuture<List<AssetInfo>> assetsFuture = user.assetList(tenantId);
            List<AssetInfo> assets = assetsFuture.get();
            List<UUID> assetIds = assets.stream().map(AssetInfo::getAssetId).collect(Collectors.toList());
            if (!assetIds.contains(reportId)) {
                throw new RuntimeException(MessageConstants.INVALID_REPORT_OR_INSUFFICIENT_PERMISSION);
            }

            AssetInfo reportInfo = assets.stream().filter(a -> a.getAssetId().equals(reportId)).findFirst().orElseThrow();
            if (!reportInfo.isCanCreate()) {
                throw new RuntimeException(MessageConstants.INSUFFICIENT_CREATE_PERMISSION);
            }

            // Clone via Power BI wrapper
            CompletableFuture<Report> clonedReport = powerBIClientWrapper.cloneReportInGroupAsync(pbiClient, tenantDetails.getTenantId(), reportId, request);
            clonedReportId = clonedReport.get().getId();

            // Insert role mappings / metadata (equivalent to SQL inserts in C#)
            saveClonedReportMetadata(user, tenantDetails, clonedReport.get(), reportInfo);

            return clonedReport;
        } catch (Exception ex) {
            // If we created a report on powerbi but failed later, attempt to delete it
            try {
                if (clonedReportId != null) {
                    CompletableFuture<TenantModel> FutureTenantDetails = user.getTenantAndServicePrincipalProfile(tenantId);
                    TenantModel tenantDetails=FutureTenantDetails.get();
                   CompletableFuture<PowerBIClient> FuturePbiClient = tokenManager.getPowerBIClient(tenantDetails.getServicePrincipalProfileId());
                   PowerBIClient pbiClient=FuturePbiClient.get();
                    powerBIClientWrapper.deleteReportInGroupAsync(pbiClient, tenantDetails.getTenantId(), clonedReportId);
                }
            } catch (Exception ignore) {
                // swallow deletion errors to throw original exception below
            }
            throw new RuntimeException("Error occurred: " + ex.getMessage(), ex);
        }
    }

    // -------------------------
    // SaveReport
    // -------------------------
    @Override
    public CompletableFuture<ReportsFromDb> saveReport(UUID tenantId, IUserDetails user, UUID reportId, ReportSaveRequest request) {
        try {
            CompletableFuture<TenantModel> FutureTenantDetails = user.getTenantAndServicePrincipalProfile(tenantId);
            TenantModel tenantDetails=FutureTenantDetails.get();
            CompletableFuture<PowerBIClient> FuturePbiClient = tokenManager.getPowerBIClient(tenantDetails.getServicePrincipalProfileId());
            PowerBIClient pbiClient=FuturePbiClient.get();

            CompletableFuture<Report> report = powerBIClientWrapper.getReportInGroupAsync(pbiClient, tenantDetails.getTenantId(), reportId);
            CompletableFuture<Pages> pages = powerBIClientWrapper.getPagesInGroupAsync(pbiClient, tenantDetails.getTenantId(), reportId);

            List<Page> reportPages = (pages != null && pages.get().getValue() != null) ? pages.get().getValue() : Collections.emptyList();
            String serializedReportPages = objectMapper.writeValueAsString(reportPages);

            // Read existing asset metadata if needed
            Map<String, Object> assetMetaParams = new HashMap<>();
            assetMetaParams.put(SQLConstants.TENANT_ID, tenantId.toString());
            assetMetaParams.put(SQLConstants.ASSET_ID, reportId.toString());
            assetMetaParams.put(SQLConstants.STATEMENT_TYPE, SQLConstants.SELECT);
            CompletableFuture<List<Map<String, Object>>> assetMetadataRows = executeProcedure.executeReadProcedure(assetMetaParams, SQLConstants.USER_METADATA_SP);

            ReportsFromDb dbReport = new ReportsFromDb();
            dbReport.setTenantId(tenantDetails.getTenantId());
            dbReport.setAssetId(reportId);
            dbReport.setAssetName(report.get().getName());
            dbReport.setAssetType(MessageConstants.ASSET_TYPE_REPORT);
            dbReport.setEmbedUrl(report.get().getEmbedUrl());
            dbReport.setWebUrl(report.get().getWebUrl());
            dbReport.setDatasetId(report.get().getDatasetId());
            dbReport.setReportType(report.get().getReportType());

            // Deserialize pages into generic structure like C# ExpandoObject => Map
            List<Map<String, Object>> deserializedReportPages = objectMapper.readValue(
            	    serializedReportPages, 
            	    new TypeReference<List<Map<String, Object>>>() {}
            	);

            	List<Object> pagesAsObjects = new ArrayList<>();
            	pagesAsObjects.addAll(deserializedReportPages);

            	dbReport.setReportPages(pagesAsObjects);

            // In C# they set these to "false" strings; here we keep booleans
            dbReport.setIsEffectiveIdentityRolesRequired(Boolean.FALSE.toString());
            dbReport.setIsEffectiveIdentityRequired(Boolean.FALSE.toString());

            dbReport.setModifiedOn(request.getTimestamp());
            dbReport.setModifiedBy(user.getUserId().toString());

            if (request.isCreated()) {
                dbReport.setCreatedBy(user.getUserId().toString());
                dbReport.setCreatedOn(request.getTimestamp());
            } else {
                if (assetMetadataRows != null && !assetMetadataRows.get().isEmpty()) {
                    Map<String, Object> metaRow = assetMetadataRows.get().get(0);
                    Object createdByObj = metaRow.get("CreatedBy");
                    dbReport.setCreatedBy(createdByObj != null ? createdByObj.toString() : null);

                    Object createdOnObj = metaRow.get("CreatedOn");
                    if (createdOnObj != null) {
                        // assume DB returned java.sql.Timestamp or textual date
                        OffsetDateTime offsetDateTime = convertToOffsetDateTime(createdOnObj);
                        if (offsetDateTime != null) {
                        	dbReport.setCreatedOn(offsetDateTime.toLocalDateTime());
                        } else {
                        	dbReport.setCreatedOn(null);
                        }
                    } else {
                        dbReport.setCreatedOn(null);
                    }
                } else {
                    dbReport.setCreatedBy(null);
                    dbReport.setCreatedOn(null);
                }
            }

            // Save metadata similar to C# inserts
            saveReportMetadata(user, tenantDetails, report.get(), reportPages, request);

            return CompletableFuture.completedFuture(dbReport);
        } catch (Exception ex) {
            // if any error, attempt to delete report from PowerBI (as C# does)
            try {
            	TenantModel tenantDetails = user.getTenantAndServicePrincipalProfile(tenantId).join();
                PowerBIClient pbiClient = tokenManager.getPowerBIClient(tenantDetails.getServicePrincipalProfileId()).join();
                powerBIClientWrapper.deleteReportInGroupAsync(pbiClient, tenantDetails.getTenantId(), reportId);
            } catch (Exception ignored) {
            }
            throw new RuntimeException("Error occurred: " + ex.getMessage(), ex);
        }
    }

    // -------------------------
    // DeleteReport
    // -------------------------
    @Override
    @Transactional
    public CompletableFuture<Void> deleteReport(IUserDetails user, UUID reportId, UUID tenantId) {
        return CompletableFuture.runAsync(() -> {
            try {
                // Get tenant details
                TenantModel tenantDetails = user.getTenantAndServicePrincipalProfile(tenantId).join();
                PowerBIClient pbiClient = tokenManager.getPowerBIClient(tenantDetails.getServicePrincipalProfileId()).join();

                // Prepare parameters
                Map<String, Object> parameters = new HashMap<>();
                parameters.put(SQLConstants.ASSET_ID, reportId.toString());
                parameters.put(SQLConstants.USER_ID, user.getUserId().toString());

                // Execute delete procedure
                Integer response = executeProcedure.executeWriteProcedure(parameters, SQLConstants.DELETE_ASSET_SP).join();
                if (response == 0) {
                    throw new RuntimeException(MessageConstants.INVALID_REPORT_ID + " '" + reportId + "'");
                } else if (response == -1) {
                    throw new RuntimeException(MessageConstants.SOMETHING_WENT_WRONG);
                }

                // Delete from PowerBI
                powerBIClientWrapper.deleteReportInGroupAsync(pbiClient, tenantDetails.getTenantId(), reportId).join();

            } catch (Exception ex) {
                throw new RuntimeException("Error occurred: " + ex.getMessage(), ex);
            }
        });
    }


    // -------------------------
    // GetReportFromDb
    // -------------------------
    @Override
    public CompletableFuture<ReportsFromDb> getReportFromDb(UUID userId, UUID reportId) {
        try {
            Map<String, Object> parameters = new HashMap<>();
            parameters.put(SQLConstants.USER_ID, userId.toString());
            parameters.put(SQLConstants.ASSET_ID, reportId.toString());
            parameters.put(SQLConstants.ASSET_TYPE, MessageConstants.ASSET_TYPE_REPORT);

            CompletableFuture<List<Map<String, Object>>> rows = executeProcedure.executeReadProcedure(parameters, SQLConstants.USER_ASSET_DETAILS_SP);
            if (rows == null || rows.get().isEmpty()) {
                throw new RuntimeException(MessageConstants.INVALID_REPORT_OR_INSUFFICIENT_PERMISSION);
            }

            // Return first mapped row
            return CompletableFuture.completedFuture(mapRowToReportsFromDb(rows.get().get(0)));
        } catch (Exception ex) {
            throw new RuntimeException("Error occurred: " + ex.getMessage(), ex);
        }
    }

    // -------------------------
    // GetSharedReportsFromDb
    // -------------------------
    @Override
    public CompletableFuture<List<ReportsFromDb>> getSharedReportsFromDb(UUID tenantId, UUID userId) {
        try {
            Map<String, Object> parameters = new HashMap<>();
            parameters.put(SQLConstants.TENANT_ID, (tenantId == null || tenantId.equals(new UUID(0L,0L))) ? null : tenantId.toString());
            parameters.put(SQLConstants.SHARED_WITH, userId.toString());
            parameters.put(SQLConstants.STATEMENT_TYPE, SQLConstants.SELECT);

            CompletableFuture<List<Map<String, Object>>> rows = executeProcedure.executeReadProcedure(parameters, SQLConstants.SHARED_REPORT_SP);
            List<ReportsFromDb> reportList = new ArrayList<>();

            for (Map<String, Object> row : rows.get()) {
                ReportsFromDb report = new ReportsFromDb();

                // Conditionally extract columns if present (mirrors C# checking of DataTable columns)
                report.setTenantId(getUuidIfPresent(row, "TenantId"));
                report.setAssetId(getUuidIfPresent(row, "AssetId"));
                report.setAssetType(getStringIfPresent(row, "AssetType"));
                report.setAssetName(getStringIfPresent(row, "AssetName"));
                report.setEmbedUrl(getStringIfPresent(row, "EmbedUrl"));
                report.setWebUrl(getStringIfPresent(row, "WebUrl"));
                report.setDatasetId(getStringIfPresent(row, "DatasetId"));
                report.setBindedDatasetId(getStringIfPresent(row, "BindedDatasetId"));
                report.setReportType(getStringIfPresent(row, "ReportType"));

                if (row.containsKey("ReportPages") && row.get("ReportPages") != null) {
                    List<Map<String, Object>> pages = objectMapper.readValue(
                        row.get("ReportPages").toString(),
                        new TypeReference<List<Map<String, Object>>>() {}
                    );

                    List<Object> pagesAsObjects = new ArrayList<>(pages);
                    report.setReportPages(pagesAsObjects);
                } else {
                    report.setReportPages(null);
                }

                report.setIsEffectiveIdentityRolesRequired(getStringIfPresent(row, "IsEffectiveIdentityRolesRequired"));
                report.setIsEffectiveIdentityRequired(getStringIfPresent(row, "IsEffectiveIdentityRequired"));

                report.setCanView(getBooleanIfPresent(row, "CanView", false));
                report.setCanCreate(getBooleanIfPresent(row, "CanCreate", false));
                report.setCanEdit(getBooleanIfPresent(row, "CanEdit", false));
                report.setCanExport(getBooleanIfPresent(row, "CanExport", false));

                if (row.containsKey("ReportParameter") && row.get("ReportParameter") != null) {
                    report.setReportParameter(objectMapper.readValue(row.get("ReportParameter").toString(), new TypeReference<List<ParameterMapping>>() {}));
                } else {
                    report.setReportParameter(null);
                }

                OffsetDateTime offsetDateTime = getOffsetDateTimeIfPresent(row, "CreatedOn");
                if (offsetDateTime != null) {
                    report.setCreatedOn(offsetDateTime.toLocalDateTime());
                } else {
                    report.setCreatedOn(null);
                }
                report.setCreatedBy(getStringIfPresent(row, "CreatedBy"));
                OffsetDateTime modifiedOffsetDateTime = getOffsetDateTimeIfPresent(row, "ModifiedOn");
                if (modifiedOffsetDateTime != null) {
                    report.setModifiedOn(modifiedOffsetDateTime.toLocalDateTime());
                } else {
                    report.setModifiedOn(null);
                }
                report.setModifiedBy(getStringIfPresent(row, "ModifiedBy"));

                reportList.add(report);
            }

            return CompletableFuture.completedFuture(reportList);
        } catch (Exception ex) {
            throw new RuntimeException("Error occurred: " + ex.getMessage(), ex);
        }
    }

    // -------------------------
    // GetSharedWith
    // -------------------------
    @Override
    public CompletableFuture<List<UserModel>> getSharedWith(UUID userId, UUID reportId, UUID tenantId) {
        try {
            Map<String, Object> parameters = new HashMap<>();
            parameters.put(SQLConstants.REPORT_ID, reportId.toString());
            parameters.put(SQLConstants.TENANT_ID, tenantId.toString());
            parameters.put(SQLConstants.SHARED_BY, userId.toString());
            parameters.put(SQLConstants.STATEMENT_TYPE, SQLConstants.SELECT);

            CompletableFuture<List<Map<String, Object>>> rows = executeProcedure.executeReadProcedure(parameters, SQLConstants.SHARED_REPORT_SP);
            List<UserModel> userList = new ArrayList<>();
            for (Map<String, Object> row : rows.get()) {
                UserModel user = new UserModel();
                user.setUserId(getUuidIfPresent(row, "UserId"));
                // Add other fields if present in your DB row
                userList.add(user);
            }
            return CompletableFuture.completedFuture(userList);
        } catch (Exception ex) {
            throw new RuntimeException("Error occurred: " + ex.getMessage(), ex);
        }
    }

    // -------------------------
    // ShareReport
    // -------------------------
    @Override
    public CompletableFuture<Void> shareReport(IUserDetails user, UUID reportId, UUID tenantId, ShareReportRequest request, UUID targetUserId) {
    	return CompletableFuture.runAsync(() -> {
        try {
            if (user.getUserId().equals(targetUserId)) {
                throw new RuntimeException(MessageConstants.CANNOT_SHARE_WITH_YOURSELF);
            }

            CompletableFuture<List<AssetInfo>> assetsFuture = user.assetList(tenantId);
            List<AssetInfo> assets = assetsFuture.get();
            List<UUID> assetIds = assets.stream().map(AssetInfo::getAssetId).collect(Collectors.toList());
            if (!assetIds.contains(reportId)) {
                throw new RuntimeException(MessageConstants.INVALID_REPORT_OR_INSUFFICIENT_PERMISSION);
            }

            AssetInfo reportInfo = assets.stream().filter(a -> a.getAssetId().equals(reportId)).findFirst().orElseThrow();

            if (!reportInfo.isCanEdit() || !(MessageConstants.ASSET_TYPE_REPORT.equals(reportInfo.getAssetType()) || MessageConstants.PAGINATED_REPORT.equals(reportInfo.getAssetType()))) {
                if (!MessageConstants.ASSET_TYPE_REPORT.equals(reportInfo.getAssetType()) && !MessageConstants.PAGINATED_REPORT.equals(reportInfo.getAssetType())) {
                    throw new RuntimeException(MessageConstants.NOT_A_REPORT);
                }
                throw new RuntimeException(MessageConstants.INSUFFICIENT_EDIT_PERMISSION);
            }

            // Get Viewer role id
            Map<String, Object> roleParams = new HashMap<>();
            roleParams.put("@RoleName", MessageConstants.VIEWER);
            roleParams.put("@StatementType", SQLConstants.SELECT);
            CompletableFuture<List<Map<String, Object>>> roles = executeProcedure.executeReadProcedure(roleParams, SQLConstants.ROLES_SP);

            // Check if mapping exists
            Map<String, Object> checkParams = new HashMap<>();
            checkParams.put(SQLConstants.USER_ID, targetUserId.toString());
            checkParams.put(SQLConstants.ASSET_ID, reportId.toString());
            checkParams.put(SQLConstants.TENANT_ID, tenantId.toString());
            checkParams.put(SQLConstants.STATEMENT_TYPE, SQLConstants.SELECT);

            CompletableFuture<List<Map<String, Object>>> existingMappings = executeProcedure.executeReadProcedure(checkParams, SQLConstants.USER_ROLE_MAPPINGS_SP);
            CompletableFuture<Integer> response=CompletableFuture.completedFuture(0);

            if (existingMappings.get().isEmpty()) {
                if (roles.get().isEmpty()) {
                    throw new RuntimeException(MessageConstants.ROLE_DOESNOT_EXIST);
                }
                Map<String, Object> roleRow = roles.get().get(0);
                String roleId = Objects.toString(roleRow.get("RoleId"), null);

                Map<String, Object> insertParams = new HashMap<>();
                insertParams.put("@UserId", targetUserId.toString().toLowerCase());
                insertParams.put("@RoleId", roleId);
                insertParams.put("@TenantId", tenantId.toString().toLowerCase());
                insertParams.put("@AssetId", reportId.toString().toLowerCase());
                insertParams.put("@IsAdminModified", false);
                insertParams.put("@StatementType", SQLConstants.INSERT);

                response = executeProcedure.executeWriteProcedure(insertParams, SQLConstants.USER_ROLE_MAPPINGS_SP);
            }

            if (response.get() == -1) {
                throw new RuntimeException(MessageConstants.REPORT_DOESNOT_EXIST_OR_INVALID_ROLE);
            }

            // Check dataset mapping
            Map<String, Object> dsCheck = new HashMap<>();
            dsCheck.put(SQLConstants.USER_ID, targetUserId.toString());
            dsCheck.put(SQLConstants.ASSET_ID, reportInfo.getDatasetId());
            dsCheck.put(SQLConstants.TENANT_ID, tenantId.toString());
            dsCheck.put(SQLConstants.STATEMENT_TYPE, SQLConstants.SELECT);
            CompletableFuture<List<Map<String, Object>>> dsExisting = executeProcedure.executeReadProcedure(dsCheck, SQLConstants.USER_ROLE_MAPPINGS_SP);

            if (dsExisting.get().isEmpty()) {
                if (roles.get().isEmpty()) {
                    throw new RuntimeException(MessageConstants.ROLE_DOESNOT_EXIST);
                }
                Map<String, Object> roleRow = roles.get().get(0);
                String roleId = Objects.toString(roleRow.get("RoleId"), null);

                Map<String, Object> insertParams = new HashMap<>();
                insertParams.put("@UserId", targetUserId.toString().toLowerCase());
                insertParams.put("@RoleId", roleId);
                insertParams.put("@TenantId", tenantId.toString().toLowerCase());
                insertParams.put("@AssetId", reportInfo.getDatasetId());
                insertParams.put("@IsAdminModified", false);
                insertParams.put("@StatementType", SQLConstants.INSERT);
                response = executeProcedure.executeWriteProcedure(insertParams, SQLConstants.USER_ROLE_MAPPINGS_SP);
            }

            // Create entry in shared report table
            Map<String, Object> sharedParams = new HashMap<>();
            sharedParams.put(SQLConstants.SHARED_BY, user.getUserId().toString());
            sharedParams.put(SQLConstants.SHARED_WITH, targetUserId.toString());
            sharedParams.put(SQLConstants.REPORT_ID, reportId.toString());
            sharedParams.put(SQLConstants.TENANT_ID, tenantId.toString());
            sharedParams.put(SQLConstants.STATEMENT_TYPE, SQLConstants.INSERT);

            CompletableFuture<Integer> sharedReportResponse = executeProcedure.executeWriteProcedure(sharedParams, SQLConstants.SHARED_REPORT_SP);
            // C# did not check response value specifically here except later; we keep same behaviour
        } catch (Exception ex) {
            throw new RuntimeException("Error occurred: " + ex.getMessage(), ex);
        }
    	});
    }

    // -------------------------
    // UnshareReport
    // -------------------------
    @Override
    public CompletableFuture<Void> unshareReport(IUserDetails user, UUID reportId, UUID tenantId, UUID targetUserId) {
    	return CompletableFuture.runAsync(() -> {
        try {
            CompletableFuture<List<AssetInfo>> assetsFuture = user.assetList(tenantId);
            List<AssetInfo> assets = assetsFuture.get();
            List<UUID> assetIds = assets.stream().map(AssetInfo::getAssetId).collect(Collectors.toList());
            if (!assetIds.contains(reportId)) {
                throw new RuntimeException(MessageConstants.INVALID_REPORT_OR_INSUFFICIENT_PERMISSION);
            }

            AssetInfo reportInfo = assets.stream().filter(a -> a.getAssetId().equals(reportId)).findFirst().orElseThrow();

            if (!reportInfo.isCanEdit() || !(MessageConstants.ASSET_TYPE_REPORT.equals(reportInfo.getAssetType()) || MessageConstants.PAGINATED_REPORT.equals(reportInfo.getAssetType()))) {
                if (!MessageConstants.ASSET_TYPE_REPORT.equals(reportInfo.getAssetType()) && !MessageConstants.PAGINATED_REPORT.equals(reportInfo.getAssetType())) {
                    throw new RuntimeException(MessageConstants.NOT_A_REPORT);
                }
                throw new RuntimeException(MessageConstants.INSUFFICIENT_EDIT_PERMISSION);
            }

            Map<String, Object> parameters = new HashMap<>();
            parameters.put(SQLConstants.SHARED_BY, user.getUserId().toString());
            parameters.put(SQLConstants.SHARED_WITH, targetUserId.toString());
            parameters.put(SQLConstants.REPORT_ID, reportId.toString());
            parameters.put(SQLConstants.TENANT_ID, tenantId.toString());
            parameters.put(SQLConstants.STATEMENT_TYPE, SQLConstants.DELETE);

            CompletableFuture<Integer> sharedReportResponse = executeProcedure.executeWriteProcedure(parameters, SQLConstants.SHARED_REPORT_SP);
            if (sharedReportResponse.get() == 0) {
                throw new RuntimeException(MessageConstants.REPORT_DOESNOT_EXIST_OR_INVALID_ROLE);
            }
        } catch (Exception ex) {
            throw new RuntimeException("Error occurred: " + ex.getMessage(), ex);
        }
    	});
    }

    // -------------------------
    // Helper methods
    // -------------------------
    private ReportsFromDb mapRowToReportsFromDb(Map<String, Object> row) throws Exception {
        ReportsFromDb report = new ReportsFromDb();

        report.setTenantId(getUuidIfPresent(row, "TenantId"));
        report.setAssetId(getUuidIfPresent(row, "AssetId"));
        report.setAssetType(getStringIfPresent(row, "AssetType"));
        report.setAssetName(getStringIfPresent(row, "AssetName"));
        report.setEmbedUrl(getStringIfPresent(row, "EmbedUrl"));
        report.setWebUrl(getStringIfPresent(row, "WebUrl"));
        report.setDatasetId(getStringIfPresent(row, "DatasetId"));
        report.setBindedDatasetId(getStringIfPresent(row, "BindedDatasetId"));
        report.setReportType(getStringIfPresent(row, "ReportType"));

        if (row.containsKey("ReportPages") && row.get("ReportPages") != null) {
        	List<Map<String, Object>> pages = objectMapper.readValue(
        	        row.get("ReportPages").toString(),
        	        new TypeReference<List<Map<String, Object>>>() {}
        	    );
        	    report.setReportPages(new ArrayList<>(pages));
        } else {
            report.setReportPages(null);
        }

        report.setIsEffectiveIdentityRolesRequired(getStringIfPresent(row, "IsEffectiveIdentityRolesRequired"));
        report.setIsEffectiveIdentityRequired(getStringIfPresent(row, "IsEffectiveIdentityRequired"));

        report.setCanView(getBooleanIfPresent(row, "CanView", false));
        report.setCanCreate(getBooleanIfPresent(row, "CanCreate", false));
        report.setCanEdit(getBooleanIfPresent(row, "CanEdit", false));
        report.setCanExport(getBooleanIfPresent(row, "CanExport", false));

        if (row.containsKey("ReportParameter") && row.get("ReportParameter") != null) {
            report.setReportParameter(objectMapper.readValue(row.get("ReportParameter").toString(), new TypeReference<List<ParameterMapping>>() {}));
        } else {
            report.setReportParameter(null);
        }

        OffsetDateTime offsetDateTime = getOffsetDateTimeIfPresent(row, "CreatedOn");
        if (offsetDateTime != null) {
            report.setCreatedOn(offsetDateTime.toLocalDateTime());
        } else {
            report.setCreatedOn(null);
        }
        report.setCreatedBy(getStringIfPresent(row, "CreatedBy"));
        OffsetDateTime modifiedOffsetDateTime = getOffsetDateTimeIfPresent(row, "ModifiedOn");
        if (modifiedOffsetDateTime != null) {
            report.setModifiedOn(modifiedOffsetDateTime.toLocalDateTime());
        } else {
            report.setModifiedOn(null);
        }
        report.setModifiedBy(getStringIfPresent(row, "ModifiedBy"));

        return report;
    }

    private UUID getUuidIfPresent(Map<String, Object> row, String key) {
        Object o = row.get(key);
        if (o == null) return null;
        try {
            return UUID.fromString(o.toString());
        } catch (Exception ex) {
            return null;
        }
    }

    private String getStringIfPresent(Map<String, Object> row, String key) {
        Object o = row.get(key);
        return o != null ? o.toString() : null;
    }

    private Boolean getBooleanIfPresent(Map<String, Object> row, String key, Boolean defaultVal) {
        Object o = row.get(key);
        if (o == null) return defaultVal;
        if (o instanceof Boolean) return (Boolean) o;
        if (o instanceof Number) return ((Number) o).intValue() != 0;
        return Boolean.parseBoolean(o.toString());
    }

    private OffsetDateTime getOffsetDateTimeIfPresent(Map<String, Object> row, String key) {
        Object o = row.get(key);
        return o == null ? null : convertToOffsetDateTime(o);
    }

    private OffsetDateTime convertToOffsetDateTime(Object dbValue) {
        if (dbValue == null) return null;
        if (dbValue instanceof OffsetDateTime) return (OffsetDateTime) dbValue;
        if (dbValue instanceof java.time.LocalDateTime) return ((LocalDateTime) dbValue).atOffset(ZoneOffset.UTC);
        if (dbValue instanceof java.sql.Timestamp) {
            java.sql.Timestamp ts = (java.sql.Timestamp) dbValue;
            return ts.toInstant().atOffset(ZoneOffset.UTC);
        }
        // fallback try parse string
        try {
            return OffsetDateTime.parse(dbValue.toString());
        } catch (Exception ignored) {
            try {
                // try parsing as LocalDateTime then at UTC
                LocalDateTime ldt = LocalDateTime.parse(dbValue.toString());
                return ldt.atOffset(ZoneOffset.UTC);
            } catch (Exception ex) {
                return null;
            }
        }
    }

    // Methods that emulate the SQL insert/update logic in C#
    private void saveClonedReportMetadata(IUserDetails user, TenantModel tenantDetails, Report clonedReport, AssetInfo reportInfo) throws Exception {
        // Get owner role id
        Map<String, Object> roleParam = new HashMap<>();
        roleParam.put(SQLConstants.ROLE_NAME, "Owner");
        roleParam.put(SQLConstants.STATEMENT_TYPE, SQLConstants.SELECT);
        CompletableFuture<List<Map<String, Object>>> ownerRoleRows = executeProcedure.executeReadProcedure(roleParam, SQLConstants.ROLE_SP);
        if (ownerRoleRows == null || ownerRoleRows.get().isEmpty()) {
            throw new RuntimeException("Owner role not found");
        }
        Object roleId = ownerRoleRows.get().get(0).get("RoleId");

        Map<String, Object> parameters = new HashMap<>();
        parameters.put(SQLConstants.ROLE_ID, roleId);
        parameters.put(SQLConstants.USER_ID, user.getUserId().toString().toLowerCase());
        parameters.put(SQLConstants.ASSET_ID, clonedReport.getId().toString().toLowerCase());
        parameters.put(SQLConstants.ASSET_NAME, clonedReport.getName());
        parameters.put(SQLConstants.ASSET_TYPE, MessageConstants.ASSET_TYPE_REPORT);
        parameters.put(SQLConstants.DATASET_ID, clonedReport.getDatasetId() != null ? clonedReport.getDatasetId().toLowerCase() : null);
        parameters.put(SQLConstants.EMBED_URL, clonedReport.getEmbedUrl());
        parameters.put(SQLConstants.WEB_URL, clonedReport.getWebUrl());
        parameters.put(SQLConstants.REPORT_TYPE, clonedReport.getReportType());
        parameters.put(SQLConstants.TENANT_ID, tenantDetails.getTenantId().toString().toLowerCase());
        parameters.put(SQLConstants.IS_EFFECTIVE_IDENTITY_REQUIRED, reportInfo.isEffectiveIdentityRequired());
        parameters.put(SQLConstants.IS_EFFECTIVE_IDENTITY_ROLES_REQUIRED, reportInfo.isEffectiveIdentityRolesRequired());
        parameters.put(SQLConstants.RLS_ROLE, (reportInfo.getRlsRole() == null || reportInfo.getRlsRole().isEmpty()) ? null : String.join(",", reportInfo.getRlsRole()));
        parameters.put(SQLConstants.REPORT_PAGES, (reportInfo.getReportPages() == null || reportInfo.getReportPages().isEmpty()) ? null : objectMapper.writeValueAsString(reportInfo.getReportPages()));
        parameters.put(SQLConstants.CREATED_BY, user.getUserId());
        parameters.put(SQLConstants.CREATED_ON, OffsetDateTime.now());
        parameters.put(SQLConstants.MODIFIED_BY, user.getUserId());
        parameters.put(SQLConstants.MODIFIED_ON, OffsetDateTime.now());
        parameters.put(SQLConstants.STATEMENT_TYPE, SQLConstants.INSERT);

        CompletableFuture<Integer> response = executeProcedure.executeWriteProcedure(parameters, SQLConstants.USER_ROLE_MAPPINGS_SP);
        if (response.get() <= 0) {
            throw new RuntimeException(MessageConstants.DATA_NOT_INSERTED);
        }
    }

    private void saveReportMetadata(IUserDetails user, TenantModel tenantDetails, Report report, List<Page> reportPages, ReportSaveRequest request) throws Exception {
        // Get owner role id
        Map<String, Object> roleParam = new HashMap<>();
        roleParam.put(SQLConstants.ROLE_NAME, "Owner");
        roleParam.put(SQLConstants.STATEMENT_TYPE, SQLConstants.SELECT);
        CompletableFuture<List<Map<String, Object>>> ownerRoleRows = executeProcedure.executeReadProcedure(roleParam, SQLConstants.ROLE_SP);
        if (ownerRoleRows == null || ownerRoleRows.get().isEmpty()) {
            throw new RuntimeException("Owner role not found");
        }
        Object roleId = ownerRoleRows.get().get(0).get("RoleId");

        String serializedPages = (reportPages == null || reportPages.isEmpty()) ? null : objectMapper.writeValueAsString(reportPages);

        Map<String, Object> parameters = new HashMap<>();
        parameters.put(SQLConstants.ROLE_ID, roleId);
        parameters.put(SQLConstants.USER_ID, user.getUserId());
        parameters.put(SQLConstants.ASSET_ID, report.getId());
        parameters.put(SQLConstants.ASSET_NAME, report.getName());
        parameters.put(SQLConstants.ASSET_TYPE, MessageConstants.ASSET_TYPE_REPORT);
        parameters.put(SQLConstants.DATASET_ID, report.getDatasetId());
        parameters.put(SQLConstants.EMBED_URL, report.getEmbedUrl());
        parameters.put(SQLConstants.WEB_URL, report.getWebUrl());
        parameters.put(SQLConstants.REPORT_TYPE, report.getReportType());
        parameters.put(SQLConstants.TENANT_ID, tenantDetails.getTenantId());
        parameters.put(SQLConstants.IS_EFFECTIVE_IDENTITY_REQUIRED, false);
        parameters.put(SQLConstants.IS_EFFECTIVE_IDENTITY_ROLES_REQUIRED, false);
        parameters.put(SQLConstants.ROLES_SUPPORTED, null);
        parameters.put(SQLConstants.REPORT_PAGES, (serializedPages != null && !serializedPages.isEmpty()) ? serializedPages : null);
        parameters.put(request.isCreated() ? SQLConstants.CREATED_BY : SQLConstants.MODIFIED_BY, user.getUserId().toString());
        parameters.put(request.isCreated() ? SQLConstants.CREATED_ON : SQLConstants.MODIFIED_ON, request.getTimestamp());
        parameters.put(SQLConstants.STATEMENT_TYPE, SQLConstants.INSERT);

        CompletableFuture<Integer> response = executeProcedure.executeWriteProcedure(parameters, SQLConstants.USER_ROLE_MAPPINGS_SP);
        if (response.get() <= 0) {
            throw new RuntimeException(MessageConstants.DATA_NOT_INSERTED);
        }
    }
}
