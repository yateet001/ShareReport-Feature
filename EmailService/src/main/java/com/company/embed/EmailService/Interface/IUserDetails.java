package com.company.embed.EmailService.Interface;

import com.company.embed.EmailService.Model.AssetInfo;
import com.company.embed.EmailService.Model.ReportsFromDb;
import com.company.embed.EmailService.Model.TenantModel;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

public interface IUserDetails {

    CompletableFuture<List<AssetInfo>> assetList();

    CompletableFuture<ReportsFromDb> asset(UUID assetId);

    CompletableFuture<AssetInfo> assetWithRole(UUID assetId); // use Optional<AssetInfo> if nullable

    CompletableFuture<TenantModel> getTenantAndServicePrincipalProfile(UUID tenantId); // overload for null/default

    UUID getUserId();
}
