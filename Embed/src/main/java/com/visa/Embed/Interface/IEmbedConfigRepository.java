package com.visa.Embed.Interface;

import com.visa.Embed.Model.*;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Interface for defining the functionality for embed config repository.
 */
public interface IEmbedConfigRepository {

    /**
     * Method to get embed token for existing reports.
     *
     * @param tenantId   TenantId of type UUID
     * @param userDetails Object of type IUserDetails
     * @param requestBody Object of type EmbedConfigReportRequestBody
     * @param username   User name of type string
     * @return Embed token for reports
     */
    CompletableFuture<EmbedTokenResponse> getReportEmbedToken(UUID tenantId,
                                                              IUserDetails userDetails,
                                                              EmbedConfigReportRequestBody requestBody,
                                                              String username);

    /**
     * Method to get embed token for existing dashboard.
     *
     * @param tenantId   TenantId of type UUID
     * @param userDetails Object of type IUserDetails
     * @param dashboardId DashboardId of type UUID
     * @return Embed token for a dashboard
     */
    CompletableFuture<EmbedToken> getDashboardEmbedToken(UUID tenantId,
                                                         IUserDetails userDetails,
                                                         UUID dashboardId);

    /**
     * Method to get embed token for existing dataset.
     *
     * @param tenantId   TenantId of type UUID
     * @param user       Object of IUserDetails
     * @param datasetId  DatasetId of type UUID
     * @param username   User name of type string
     * @return Embed token for a dataset
     */
    CompletableFuture<EmbedToken> getDatasetEmbedToken(UUID tenantId,
                                                       IUserDetails user,
                                                       UUID datasetId,
                                                       String username);

    /**
     * Method to get embed token for all reports and datasets.
     *
     * @param tenantId   TenantId of type UUID
     * @param userDetails Object of type IUserDetails
     * @param username   User name of type string
     * @return List of assets with embed token
     */
    CompletableFuture<List<AssetWithEmbedTokenV2>> getAssetWithEmbedTokenV2(UUID tenantId,
                                                                            IUserDetails userDetails,
                                                                            String username);
}
