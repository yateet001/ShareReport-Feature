package com.company.embed.EmailService.Service;

import com.company.embed.EmailService.Constants.MessageConstants;
import com.company.embed.EmailService.Constants.SQLConstants;
import com.company.embed.EmailService.Interface.IExecuteProcedure;
import com.company.embed.EmailService.Interface.IUserDetails;
import com.company.embed.EmailService.Model.AssetInfo;
import com.company.embed.EmailService.Model.ReportsFromDb;
import com.company.embed.EmailService.Model.TenantModel;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;

import java.net.http.HttpTimeoutException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;
import java.util.concurrent.CompletableFuture;

public class UserDetails implements IUserDetails {

    private final List<AssetInfo> assets = new ArrayList<>();
    private final UUID userId;
    private final IExecuteProcedure executeProcedure;
    private final Logger logger;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public UserDetails(UUID userId, IExecuteProcedure executeProcedure, Logger logger) {
        this.userId = userId;
        this.executeProcedure = executeProcedure;
        this.logger = logger;
    }

    @Override
    public CompletableFuture<List<AssetInfo>> assetList() {
        Map<String, Object> parameters = new HashMap<>();
        parameters.put(SQLConstants.USER_ID, userId.toString());

        return executeProcedure.executeReadProcedure(parameters, SQLConstants.USER_ASSET_DETAILS)
                .thenApply(resultSet -> {
                    try {
                        while (resultSet.next()) {
                            AssetInfo asset = new AssetInfo();
                            asset.setAssetId(UUID.fromString(resultSet.getString("AssetId")));
                            asset.setRlsRole(resultSet.getString("RlsRole").split(","));
                            asset.setCanEdit(resultSet.getBoolean("CanEdit"));
                            asset.setCanCreate(resultSet.getBoolean("CanCreate"));
                            asset.setAssetType(resultSet.getString("AssetType"));
                            asset.setEffectiveIdentityRolesRequired(resultSet.getBoolean("IsEffectiveIdentityRolesRequired"));
                            asset.setReportType(resultSet.getString("ReportType"));

                            String datasetId = resultSet.getString("DatasetId");
                            if (datasetId != null && !datasetId.isEmpty()) {
                                asset.setDatasetId(UUID.fromString(datasetId));
                            }

                            asset.setReportPages(resultSet.getString("ReportPages"));
                            asset.setEffectiveIdentityRequired(resultSet.getBoolean("IsEffectiveIdentityRequired"));

                            String reportParam = resultSet.getString("ReportParameter");
                            if (reportParam != null && !reportParam.isEmpty()) {
                                asset.setReportParameter(Arrays.asList(reportParam.split(",")));
                            }

                            assets.add(asset);
                        }
                        return assets;
                    } catch (SQLException e) {
                        throw new RuntimeException(MessageConstants.USER_ASSIGNED_NO_TENANT, e);
                    }
                });
    }

    @Override
    public CompletableFuture<ReportsFromDb> asset(UUID assetId) {
        Map<String, Object> parameters = new HashMap<>();
        parameters.put(SQLConstants.USER_ID, userId.toString());
        parameters.put(SQLConstants.ASSET_ID, assetId.toString());

        return executeProcedure.executeReadProcedure(parameters, SQLConstants.USER_ASSET_DETAILS)
                .thenApply(resultSet -> {
                    ReportsFromDb asset = new ReportsFromDb();
                    try {
                        while (resultSet.next()) {
                            try {
                                asset.setAssetId(UUID.fromString(resultSet.getString("AssetId")));
                                asset.setTenantId(UUID.fromString(resultSet.getString("TenantId")));
                                asset.setAssetName(resultSet.getString("AssetName"));
                                asset.setAssetType(resultSet.getString("AssetType"));
                                asset.setIsEffectiveIdentityRolesRequired(resultSet.getString("IsEffectiveIdentityRolesRequired"));
                                asset.setReportType(resultSet.getString("ReportType"));

                                String datasetId = resultSet.getString("DatasetId");
                                if (datasetId != null && !datasetId.isEmpty()) {
                                    asset.setDatasetId(datasetId);
                                }

                                String reportPages = resultSet.getString("ReportPages");
                                if (reportPages != null && !reportPages.isEmpty()) {
                                    asset.setReportPages(objectMapper.readValue(reportPages, new TypeReference<List<Map<String, Object>>>() {}));
                                }

                                asset.setIsEffectiveIdentityRequired(resultSet.getString("IsEffectiveIdentityRequired"));

                                String reportParam = resultSet.getString("ReportParameter");
                                if (reportParam != null && !reportParam.isEmpty()) {
                                    asset.setReportParameter(Arrays.asList(reportParam.split(",")));
                                }
                            } catch (Exception rowEx) {
                                logger.warn("Failed to process a row for assetId param: {}", assetId, rowEx);
                            }
                        }
                        return asset.getAssetId() == null ? null : asset;
                    } catch (SQLException e) {
                        throw new RuntimeException(e);
                    }
                });
    }

    @Override
    public CompletableFuture<AssetInfo> assetWithRole(UUID assetId) {
        Map<String, Object> parameters = new HashMap<>();
        parameters.put(SQLConstants.USER_ID, userId.toString());
        parameters.put(SQLConstants.ASSET_ID, assetId.toString());

        return executeProcedure.executeReadProcedure(parameters, SQLConstants.USER_ASSET_DETAILS)
                .thenApply(resultSet -> {
                    AssetInfo asset = new AssetInfo();
                    try {
                        while (resultSet.next()) {
                            try {
                                asset.setAssetId(UUID.fromString(resultSet.getString("AssetId")));
                                asset.setTenantId(UUID.fromString(resultSet.getString("TenantId")));
                                asset.setAssetName(resultSet.getString("AssetName"));
                                asset.setRlsRole(resultSet.getString("RlsRole").split(","));
                                asset.setCanEdit(resultSet.getBoolean("CanEdit"));
                                asset.setCanCreate(resultSet.getBoolean("CanCreate"));
                                asset.setCanExport(resultSet.getBoolean("CanExport"));
                                asset.setAssetType(resultSet.getString("AssetType"));
                                asset.setEffectiveIdentityRolesRequired(resultSet.getBoolean("IsEffectiveIdentityRolesRequired"));
                                asset.setReportType(resultSet.getString("ReportType"));

                                String datasetId = resultSet.getString("DatasetId");
                                if (datasetId != null && !datasetId.isEmpty()) {
                                    asset.setDatasetId(UUID.fromString(datasetId));
                                }

                                asset.setReportPages(resultSet.getString("ReportPages"));
                                asset.setEffectiveIdentityRequired(resultSet.getBoolean("IsEffectiveIdentityRequired"));

                                String reportParam = resultSet.getString("ReportParameter");
                                if (reportParam != null && !reportParam.isEmpty()) {
                                    asset.setReportParameter(Arrays.asList(reportParam.split(",")));
                                }
                            } catch (Exception rowEx) {
                                logger.warn("Failed to process a row for user's asset: {}", assetId, rowEx);
                            }
                        }
                        return asset.getAssetId() == null ? null : asset;
                    } catch (SQLException e) {
                        throw new RuntimeException(e);
                    }
                });
    }

    @Override
    public CompletableFuture<TenantModel> getTenantAndServicePrincipalProfile(UUID tenantId) {
        Map<String, Object> parameters = new HashMap<>();
        if (tenantId == null || tenantId.equals(new UUID(0, 0))) {
            parameters.put(SQLConstants.USER_ID, userId.toString());
        } else {
            parameters.put(SQLConstants.TENANT_ID, tenantId.toString());
            parameters.put(SQLConstants.USER_ID, userId.toString());
        }

        return executeProcedure.executeReadProcedure(parameters, SQLConstants.SERVICE_PRINCIPAL_PROFILE_SP)
                .thenApply(resultSet -> {
                    try {
                        if (resultSet.next()) {
                            TenantModel tenant = new TenantModel();
                            tenant.setServicePrincipalProfileId(UUID.fromString(resultSet.getString("ServicePrincipalProfileId")));
                            tenant.setTenantId(UUID.fromString(resultSet.getString("TenantId")));
                            tenant.setTenantName(resultSet.getString("TenantName"));
                            return tenant;
                        } else {
                            throw new RuntimeException(MessageConstants.INVALID_USER_OR_UNASSIGNED_USER);
                        }
                    } catch (SQLException e) {
                        throw new RuntimeException(MessageConstants.INVALID_USER_OR_UNASSIGNED_USER, e);
                    }
                });
    }

    @Override
    public UUID getUserId() {
        return this.userId;
    }
}
