package com.visa.Embed.Interface;

import com.visa.Embed.Model.*;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Interface for defining the functionality for dataset/report/dashboard embed services.
 */
public interface IEmbedConfigService {

    /**
     * Method to get embed token for existing reports.
     *
     * @param tenantId   TenantId of type UUID
     * @param userId     UserId of type UUID
     * @param requestBody Request body containing report details
     * @param username   User name
     * @return CompletableFuture containing EmbedTokenResponse
     */
    CompletableFuture<EmbedTokenResponse> getReportEmbedToken(
            UUID tenantId,
            UUID userId,
            EmbedConfigReportRequestBody requestBody,
            String username
    );

    /**
     * Method to get embed token for existing dashboard.
     *
     * @param tenantId   TenantId of type UUID
     * @param userId     UserId of type UUID
     * @param dashboardId DashboardId of type UUID
     * @return CompletableFuture containing EmbedToken
     */
    CompletableFuture<EmbedToken> getDashboardEmbedToken(
            UUID tenantId,
            UUID userId,
            UUID dashboardId
    );

    /**
     * Method to get embed token for existing dataset.
     *
     * @param tenantId   TenantId of type UUID
     * @param userId     UserId of type UUID
     * @param datasetId  DatasetId of type UUID
     * @param username   User name
     * @return CompletableFuture containing EmbedToken
     */
    CompletableFuture<EmbedToken> getDatasetEmbedToken(
            UUID tenantId,
            UUID userId,
            UUID datasetId,
            String username
    );

    /**
     * Method to get assets with embed token (Reports + Datasets combined).
     *
     * @param tenantId   TenantId of type UUID
     * @param userId     UserId of type UUID
     * @param username   User name
     * @return CompletableFuture containing list of AssetWithEmbedTokenV2
     */
    CompletableFuture<List<AssetWithEmbedTokenV2>> getAssetsWithEmbedTokenV2(
            UUID tenantId,
            UUID userId,
            String username
    );
}
