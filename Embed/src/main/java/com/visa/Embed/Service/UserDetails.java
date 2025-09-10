package com.visa.Embed.Service;

import com.visa.Embed.Common.ExecuteProcedure;
import com.visa.Embed.Common.MessageConstants;
import com.visa.Embed.Common.SQLConnector;
import com.visa.Embed.Common.SQLConstants;
import com.visa.Embed.Interface.IUserDetails;
import com.visa.Embed.Model.*;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

/**
 * Class for user details.
 */
public class UserDetails implements IUserDetails {

    private final UUID userId;
    private final ExecuteProcedure executeProcedure;
    private final List<AssetInfo> assets = new ArrayList<>();

    private final ObjectMapper objectMapper = new ObjectMapper();

    /**
     * Constructor to initialize user details for a specific user identified by GUID.
     */
    public UserDetails(UUID userId) {
        this.userId = userId;
        this.executeProcedure = new ExecuteProcedure(new SQLConnector());
    }

    /**
     * Method to get list of assets.
     */
    @Override
    public CompletableFuture<List<AssetInfo>> assetList(UUID tenantId) {
        return CompletableFuture.supplyAsync(() -> {
            try {
                Map<String, Object> parameters = new HashMap<>();
                parameters.put(SQLConstants.USER_ID, userId.toString().toLowerCase());
                parameters.put(SQLConstants.TENANT_ID, tenantId.equals(new UUID(0L, 0L)) ? null : tenantId.toString().toLowerCase());

                List<Map<String, Object>> rows = executeProcedure
                        .executeReadProcedure(parameters, SQLConstants.USER_ASSET_DETAILS_SP)
                        .get(); // blocking here, or use async with thenApply

                for (Map<String, Object> row : rows) {
                    AssetInfo asset = new AssetInfo();
                    asset.setAssetId(UUID.fromString((String) row.get("AssetId")));
                    String rlsRoleStr = (String) row.get("RlsRole");
                    if (rlsRoleStr != null && !rlsRoleStr.isEmpty()) {
                        asset.setRlsRole(Arrays.asList(rlsRoleStr.split(",")));
                    } else {
                        asset.setRlsRole(Collections.emptyList()); // or null, depending on your design
                    }

                    asset.setCanEdit((Boolean) row.get("CanEdit"));
                    asset.setCanCreate((Boolean) row.get("CanCreate"));
                    asset.setAssetType((String) row.get("AssetType"));
                    asset.setEffectiveIdentityRolesRequired((Boolean) row.get("IsEffectiveIdentityRolesRequired"));
                    asset.setReportType((String) row.get("ReportType"));

                    String datasetIdStr = (String) row.get("DatasetId");
                    asset.setDatasetId(datasetIdStr != null && !datasetIdStr.isEmpty() ? UUID.fromString(datasetIdStr) : null);

                    asset.setBindedDatasetId((String) row.get("BindedDatasetId"));
                    asset.setReportPages((String) row.get("ReportPages"));
                    asset.setEffectiveIdentityRequired((Boolean) row.get("IsEffectiveIdentityRequired"));

                    assets.add(asset);
                }

                return assets;
            } catch ( InterruptedException | ExecutionException e) {
                throw new ResponseStatusException(HttpStatus.FORBIDDEN, MessageConstants.USER_ASSET_NOT_FOUND, e);
            }
        });
    }

    /**
     * Method to get an asset.
     */
    @Override
    public CompletableFuture<ReportsFromDb> asset(UUID assetId) {
        return CompletableFuture.supplyAsync(() -> {
            try {
                Map<String, Object> parameters = new HashMap<>();
                parameters.put(SQLConstants.USER_ID, userId.toString());
                parameters.put(SQLConstants.ASSET_ID, assetId.toString());

                List<Map<String, Object>> rows =
                        executeProcedure.executeReadProcedure(parameters, SQLConstants.USER_ASSET_DETAILS_SP)
                                        .get(); // block until ready (or use async)

                ReportsFromDb asset = new ReportsFromDb();

                for (Map<String, Object> row : rows) {
                    asset.setAssetId(UUID.fromString((String) row.get("AssetId")));
                    asset.setAssetName((String) row.get("AssetName"));
                    asset.setAssetType((String) row.get("AssetType"));
                    asset.setIsEffectiveIdentityRolesRequired((String) row.get("IsEffectiveIdentityRolesRequired"));
                    asset.setReportType((String) row.get("ReportType"));

                    String datasetIdStr = (String) row.get("DatasetId");
                    asset.setDatasetId(datasetIdStr != null && !datasetIdStr.isEmpty() ? datasetIdStr : null);

                    asset.setBindedDatasetId((String) row.get("BindedDatasetId"));

                    String reportPagesJson = (String) row.get("ReportPages");
                    if (reportPagesJson != null && !reportPagesJson.isEmpty()) {
                        try {
                        	asset.setReportPages(objectMapper.readValue(
                        		    reportPagesJson, new TypeReference<List<Object>>() {}));

                        } catch (Exception ex) {
                            asset.setReportPages(Collections.emptyList());
                        }
                    }

                    asset.setIsEffectiveIdentityRequired((String) row.get("IsEffectiveIdentityRequired"));
                    asset.setCanView((Boolean) row.get("CanView"));
                    asset.setCanCreate((Boolean) row.get("CanCreate"));
                    asset.setCanEdit((Boolean) row.get("CanEdit"));
                    asset.setCanExport((Boolean) row.get("CanExport"));

                    String paramJson = (String) row.get("ReportParameter");
                    if (paramJson != null && !paramJson.isEmpty()) {
                        try {
                            asset.setReportParameter(objectMapper.readValue(paramJson, new TypeReference<List<ParameterMapping>>() {}));
                        } catch (Exception ex) {
                            asset.setReportParameter(Collections.emptyList());
                        }
                    }
                }
                return asset;
            } catch (InterruptedException | ExecutionException e) {
                throw new RuntimeException(e);
            }
        });
    }

    /**
     * Method to get an asset with role.
     */
    @Override
    public CompletableFuture<AssetInfo> assetWithRole(UUID assetId) {
        return CompletableFuture.supplyAsync(() -> {
            try {
                Map<String, Object> parameters = new HashMap<>();
                parameters.put(SQLConstants.USER_ID, userId.toString());
                parameters.put(SQLConstants.ASSET_ID, assetId.toString());

                List<Map<String, Object>> rows = executeProcedure
                        .executeReadProcedure(parameters, SQLConstants.USER_ASSET_DETAILS_SP)
                        .get(); // block until result is available, or use thenApply for async

                if (rows.isEmpty()) return null;

                AssetInfo asset = new AssetInfo();
                for (Map<String, Object> row : rows) {
                    
                    asset.setAssetId(UUID.fromString((String) row.get("AssetId")));
                    asset.setTenantId(UUID.fromString((String) row.get("TenantId")));
                    asset.setAssetName((String) row.get("AssetName"));

                    String rlsRole = (String) row.get("RlsRole");
                    asset.setRlsRole(rlsRole != null ? Arrays.asList(rlsRole.split(",")) : Collections.emptyList());

                    asset.setCanEdit((Boolean) row.get("CanEdit"));
                    asset.setCanCreate((Boolean) row.get("CanCreate"));
                    asset.setCanExport((Boolean) row.get("CanExport"));
                    asset.setAssetType((String) row.get("AssetType"));
                    asset.setEffectiveIdentityRolesRequired((Boolean) row.get("IsEffectiveIdentityRolesRequired"));
                    asset.setReportType((String) row.get("ReportType"));

                    String datasetIdStr = (String) row.get("DatasetId");
                    asset.setDatasetId(datasetIdStr != null && !datasetIdStr.isEmpty() ? UUID.fromString(datasetIdStr) : null);

                    asset.setBindedDatasetId((String) row.get("BindedDatasetId"));
                    asset.setReportPages((String) row.get("ReportPages"));
                    asset.setEffectiveIdentityRequired((Boolean) row.get("IsEffectiveIdentityRequired"));

                    String paramJson = (String) row.get("ReportParameter");
                    if (paramJson != null && !paramJson.isEmpty()) {
                        try {
                            asset.setReportParameter(objectMapper.readValue(
                                paramJson, new TypeReference<List<ParameterMapping>>() {}));
                        } catch (Exception ex) {
                            asset.setReportParameter(Collections.emptyList());
                        }
                    }

                }


                return asset;
            } catch ( InterruptedException | ExecutionException e) {
                throw new RuntimeException(e);
            }
        });
    }

    /**
     * Sets servicePrincipalProfileId and workspaceId.
     */
    @Override
    public CompletableFuture<TenantModel> getTenantAndServicePrincipalProfile(UUID tenantId) {
        return CompletableFuture.supplyAsync(() -> {
            try {
                Map<String, Object> parameters = new HashMap<>();
                if (tenantId.equals(new UUID(0L, 0L))) {
                    parameters.put(SQLConstants.USER_ID, userId.toString());
                } else {
                    parameters.put(SQLConstants.TENANT_ID, tenantId.toString());
                    parameters.put(SQLConstants.USER_ID, userId.toString());
                }

                List<Map<String, Object>> rows = executeProcedure
                        .executeReadProcedure(parameters, SQLConstants.SERVICE_PRINCIPAL_PROFILE_SP)
                        .get(); // block for result (or use async with thenApply)

                if (rows.isEmpty()) {
                    throw new ResponseStatusException(HttpStatus.NOT_FOUND, MessageConstants.INVALID_USER_OR_UNASSIGNED_USER);
                }
                Map<String, Object> row = rows.get(0);
                TenantModel tenantModel = new TenantModel();
                tenantModel.setServicePrincipalProfileId(UUID.fromString((String)row.get("ServicePrincipalProfileId")));
                tenantModel.setTenantId(UUID.fromString((String)row.get("TenantId")));
                tenantModel.setTenantName((String)row.get("TenantName"));

                return tenantModel;
            } catch (InterruptedException | ExecutionException e) {
                throw new ResponseStatusException(HttpStatus.NOT_FOUND, MessageConstants.INVALID_USER_OR_UNASSIGNED_USER, e);
            }
        });
    }

    /**
     * Get User Id.
     */
    @Override
    public UUID getUserId() {
        return this.userId;
    }
}
