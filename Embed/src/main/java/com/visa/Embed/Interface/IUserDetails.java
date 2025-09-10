package com.visa.Embed.Interface;

import com.visa.Embed.Model.AssetInfo;
import com.visa.Embed.Model.ReportsFromDb;
import com.visa.Embed.Model.TenantModel;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Interface for retrieving user details.
 */
public interface IUserDetails {

    /**
     * Method to get the list of all assets.
     *
     * @param tenantId Type UUID
     * @return A CompletableFuture with a list of assets
     */
    CompletableFuture<List<AssetInfo>> assetList(UUID tenantId);

    /**
     * Method to get an asset.
     *
     * @param assetId Type UUID
     * @return A CompletableFuture with ReportsFromDb or null
     */
    CompletableFuture<ReportsFromDb> asset(UUID assetId);

    /**
     * Method to get an asset with role.
     *
     * @param assetId Type UUID
     * @return A CompletableFuture with AssetInfo or null
     */
    CompletableFuture<AssetInfo> assetWithRole(UUID assetId);

    /**
     * Method to get the tenant and service principal profile.
     *
     * @param tenantId Type UUID
     * @return A CompletableFuture with TenantModel
     */
    CompletableFuture<TenantModel> getTenantAndServicePrincipalProfile(UUID tenantId);

    /**
     * Method to get the user ID.
     *
     * @return The user ID
     */
    UUID getUserId();
}
