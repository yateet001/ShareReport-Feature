package com.visa.Embed.Interface;

import com.visa.Embed.Model.Asset;
import com.visa.Embed.Model.AssetModel;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Interface for defining the functionality for asset service.
 */
public interface IAssetService {

    /**
     * Method to get assets from database.
     *
     * @param tenantId tenantId of type UUID
     * @param userId   userId of type UUID
     * @return Asset
     */
    CompletableFuture<Asset> getAssetsFromDb(UUID tenantId, UUID userId);

    /**
     * Method to get tenant assets from database.
     *
     * @param tenantId tenantId of type UUID
     * @return List of AssetModel
     */
    CompletableFuture<List<AssetModel>> getTenantAssetsFromDb(UUID tenantId);
}
