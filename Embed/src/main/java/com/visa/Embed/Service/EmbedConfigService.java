package com.visa.Embed.Service;

import com.visa.Embed.Interface.IEmbedConfigService;
import com.visa.Embed.Interface.IEmbedConfigRepository;
import com.visa.Embed.Model.AssetWithEmbedTokenV2;
import com.visa.Embed.Model.EmbedConfigReportRequestBody;
import com.visa.Embed.Model.EmbedToken;
import com.visa.Embed.Model.EmbedTokenResponse;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Service class for embed config.
 */
@Service
public class EmbedConfigService implements IEmbedConfigService {

    private final IEmbedConfigRepository embedConfig;

    /**
     * Constructor for embed config service.
     *
     * @param embedConfig Repository providing functionality related to embed config
     */
    public EmbedConfigService(IEmbedConfigRepository embedConfig) {
        this.embedConfig = embedConfig;
    }

    /**
     * Get embed token for existing reports.
     *
     * @param tenantId    TenantId (UUID)
     * @param userId      UserId (UUID)
     * @param requestBody Request body containing report info
     * @param username    Username
     * @return CompletableFuture with EmbedTokenResponse
     */
    @Override
    public CompletableFuture<EmbedTokenResponse> getReportEmbedToken(UUID tenantId, UUID userId,
                                                                     EmbedConfigReportRequestBody requestBody,
                                                                     String username) {
        UserDetails user = new UserDetails(userId);
        return embedConfig.getReportEmbedToken(tenantId, user, requestBody, username);
    }

    /**
     * Get embed token for existing dashboard.
     *
     * @param tenantId    TenantId (UUID)
     * @param userId      UserId (UUID)
     * @param dashboardId DashboardId (UUID)
     * @return CompletableFuture with EmbedToken
     */
    @Override
    public CompletableFuture<EmbedToken> getDashboardEmbedToken(UUID tenantId, UUID userId, UUID dashboardId) {
        UserDetails user = new UserDetails(userId);
        return embedConfig.getDashboardEmbedToken(tenantId, user, dashboardId);
    }

    /**
     * Get embed token for existing dataset.
     *
     * @param tenantId   TenantId (UUID)
     * @param userId     UserId (UUID)
     * @param datasetId  DatasetId (UUID)
     * @param username   Username
     * @return CompletableFuture with EmbedToken
     */
    @Override
    public CompletableFuture<EmbedToken> getDatasetEmbedToken(UUID tenantId, UUID userId, UUID datasetId, String username) {
        UserDetails user = new UserDetails(userId);
        return embedConfig.getDatasetEmbedToken(tenantId, user, datasetId, username);
    }

    /**
     * Get assets with embed token (V2).
     *
     * @param tenantId TenantId (UUID)
     * @param userId   UserId (UUID)
     * @param username Username
     * @return CompletableFuture with List of AssetWithEmbedTokenV2
     */
    @Override
    public CompletableFuture<List<AssetWithEmbedTokenV2>> getAssetsWithEmbedTokenV2(UUID tenantId, UUID userId, String username) {
        UserDetails user = new UserDetails(userId);
        return embedConfig.getAssetWithEmbedTokenV2(tenantId, user, username);
    }
}
