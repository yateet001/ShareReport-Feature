package com.visa.Embed.Repository;

import com.azure.core.exception.HttpRequestException;
import com.visa.Embed.Common.MessageConstants;
import com.visa.Embed.Interface.IEmbedConfigRepository;
import com.visa.Embed.Interface.IPowerBIClientWrapper;
import com.visa.Embed.Interface.ITokenManager;
import com.visa.Embed.Interface.IUserDetails;
import com.visa.Embed.Interface.IUserDetailsRepository;
import com.visa.Embed.Model.AssetInfo;
import com.visa.Embed.Model.AssetWithEmbedTokenV2;
import com.visa.Embed.Model.EffectiveIdentity;
import com.visa.Embed.Model.EmbedConfigReportRequestBody;
import com.visa.Embed.Model.EmbedToken;
import com.visa.Embed.Model.EmbedTokenResponse;
import com.visa.Embed.Model.GenerateTokenRequest;
import com.visa.Embed.Model.GenerateTokenRequestV2;
import com.visa.Embed.Model.GenerateTokenRequestV2Dataset;
import com.visa.Embed.Model.GenerateTokenRequestV2Report;
import com.visa.Embed.Model.GenerateTokenRequestV2TargetWorkspace;
import com.visa.Embed.Model.PowerBIClient;
import com.visa.Embed.Model.TenantModel;
import com.visa.Embed.Model.TokenAccessLevel;
import com.visa.Embed.Model.XmlaPermissions;

import java.io.IOException;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.stream.Collectors;

public class EmbedConfigRepository implements IEmbedConfigRepository {

    private final ITokenManager tokenManager;
    private final IPowerBIClientWrapper powerBIClientWrapper;

    public EmbedConfigRepository(ITokenManager tokenManager,
            IPowerBIClientWrapper powerBIClientWrapper,
            IUserDetailsRepository userDetailsRepository) {
        this.tokenManager = tokenManager;
        this.powerBIClientWrapper = powerBIClientWrapper;
    }
//    
//    public EmbedTokenService(ITokenManager tokenManager, IPowerBIClientWrapper powerBIClientWrapper) {
//        this.tokenManager = tokenManager;
//        this.powerBIClientWrapper = powerBIClientWrapper;
//    }

    /**
     * Method to get embed token for existing reports.
     *
     * @param tenantId TenantId of type UUID
     * @param userDetails Object of type IUserDetails
     * @param requestBody Object of type EmbedConfigReportRequestBody
     * @param username User name of type String
     * @return CompletableFuture<EmbedTokenResponse> embed token for reports
     */
    @Override
    public CompletableFuture<EmbedTokenResponse> getReportEmbedToken(
            UUID tenantId,
            IUserDetails userDetails,
            EmbedConfigReportRequestBody requestBody,
            String username) {

        try {
            // Immutable containers
            final List<String> datasetWithRls = new ArrayList<>();
            final List<GenerateTokenRequestV2Report> reports = new ArrayList<>();
            final List<String> paginatedReports = new ArrayList<>();
            final List<EffectiveIdentity> identities = new ArrayList<>();

            // Fetch assets
            List<AssetInfo> assetInfo = userDetails.assetList(tenantId).join();

            boolean canEdit = assetInfo.stream()
                    .anyMatch(asset -> asset.getAssetType().equals(MessageConstants.ASSET_TYPE_REPORT) && asset.isCanEdit());

            List<UUID> assetIds = assetInfo.stream().map(AssetInfo::getAssetId).collect(Collectors.toList());
            final List<UUID> datasetIds = new ArrayList<>();

            // Extract roles
            List<String> roles = assetInfo.stream()
                    .filter(asset -> asset.getRlsRole() != null && !asset.getRlsRole().isEmpty())
                    .flatMap(asset -> asset.getRlsRole().stream())
                    .collect(Collectors.toList());

            List<UUID> datasetWithRlsEnabledNoRolesAssigned = assetInfo.stream()
                    .filter(asset -> (asset.getRlsRole() == null || asset.getRlsRole().isEmpty() || asset.getRlsRole().get(0) == null)
                    && asset.isEffectiveIdentityRolesRequired())
                    .map(AssetInfo::getAssetId)
                    .collect(Collectors.toList());

            // Track if effective identity is required
            boolean[] requiresEffectiveIdentity = {false};

            // Handle datasetIds from request
            if (requestBody.getDatasetIds() != null && !requestBody.getDatasetIds().isEmpty()) {
                for (UUID datasetId : requestBody.getDatasetIds()) {
                    if (assetIds.contains(datasetId)) {
                        datasetIds.add(datasetId);
                        AssetInfo dataset = assetInfo.stream()
                                .filter(a -> a.getAssetId().equals(datasetId))
                                .findFirst()
                                .orElse(null);

                        if (dataset != null && dataset.isEffectiveIdentityRolesRequired()) {
                            datasetWithRls.add(dataset.getAssetId().toString());
                            requiresEffectiveIdentity[0] = true;
                        }
                    }
                }
            }

            // Handle reportIds from request
            if (requestBody.getReportIds() != null && !requestBody.getReportIds().isEmpty()) {
                for (UUID reportId : requestBody.getReportIds()) {
                    if (assetIds.contains(reportId)) {
                        AssetInfo report = assetInfo.stream()
                                .filter(a -> a.getAssetId().equals(reportId))
                                .findFirst()
                                .orElse(null);

                        if (report != null) {
                            if (report.getReportType().equals(MessageConstants.POWER_BI_REPORT)) {
                                boolean canEditReport = report.isCanEdit();
                                reports.add(new GenerateTokenRequestV2Report(reportId, canEditReport));

                                // Handle dataset + binded dataset
                                processDatasetForReport(report, assetInfo, datasetIds, datasetWithRls, requiresEffectiveIdentity);
                            } else if (report.getReportType().equals(MessageConstants.PAGINATED_REPORT)) {
                                reports.add(new GenerateTokenRequestV2Report(reportId, false));
                                paginatedReports.add(reportId.toString());
                            }
                        }
                    }
                }
            }

            // Default datasets
            if (requestBody.getDatasetIds() == null || requestBody.getDatasetIds().isEmpty()) {
                List<AssetInfo> datasets = assetInfo.stream()
                        .filter(a -> a.getAssetType().equals("Dataset"))
                        .collect(Collectors.toList());

                for (AssetInfo dataset : datasets) {
                    if (assetIds.contains(dataset.getAssetId())) {
                        if (dataset.isEffectiveIdentityRolesRequired()) {
                            if (!datasetWithRls.contains(dataset.getAssetId().toString())) {
                                datasetWithRls.add(dataset.getAssetId().toString());
                            }
                            requiresEffectiveIdentity[0] = true;
                        }
                        if (!datasetIds.contains(dataset.getAssetId())) {
                            datasetIds.add(dataset.getAssetId());
                        }
                    }
                }
            }

            // Default reports
            if (requestBody.getReportIds() == null || requestBody.getReportIds().isEmpty()) {
                List<AssetInfo> assets = assetInfo.stream()
                        .filter(a -> a.getAssetType().equals("Report"))
                        .collect(Collectors.toList());

                for (AssetInfo item : assets) {
                    if (!item.getReportType().equals(MessageConstants.PAGINATED_REPORT)) {
                        reports.add(new GenerateTokenRequestV2Report(item.getAssetId(), item.isCanEdit()));
                        processDatasetForReport(item, assetInfo, datasetIds, datasetWithRls, requiresEffectiveIdentity);
                    } else {
                        reports.add(new GenerateTokenRequestV2Report(item.getAssetId(), false));
                    }
                }
            }

            if (reports.isEmpty() && datasetIds.isEmpty()) {
                throw new RuntimeException(MessageConstants.INVALID_REPORT_OR_INSUFFICIENT_PERMISSION);
            }

            // Build effective identity
            EffectiveIdentity identity = null;
            if (requiresEffectiveIdentity[0]) {
                List<String> filteredRlsRoles = roles.stream().filter(Objects::nonNull).collect(Collectors.toList());

                if (!filteredRlsRoles.isEmpty()) {
                    identity = new EffectiveIdentity();
                    identity.setUsername(username);
                    identity.setRoles(filteredRlsRoles);
                    identity.setDatasets(new ArrayList<>(datasetWithRls));
                } else if (datasetIds.isEmpty()) {
                    throw new RuntimeException(MessageConstants.INSUFFICIENT_RLS_ROLES);
                }
            }

            if (identity != null) {
                identities.add(identity);
            }

            if (!paginatedReports.isEmpty()) {
                EffectiveIdentity paginatedIdentity = new EffectiveIdentity();
                paginatedIdentity.setUsername(username);
                paginatedIdentity.setReports(paginatedReports);
                paginatedIdentity.setDatasets(new ArrayList<>());
                identities.add(paginatedIdentity);
            }

            // Async tenant fetch
            CompletableFuture<TenantModel> tenantDetailsFut = userDetails.getTenantAndServicePrincipalProfile(tenantId);

            return tenantDetailsFut.thenCompose(tm -> {
                return tokenManager.getPowerBIClient(tm.getServicePrincipalProfileId())
                        .thenCompose(pbiClient -> {
                            GenerateTokenRequestV2 tokenRequest = buildTokenRequest(
                                    datasetIds, reports, canEdit, tm.getTenantId(), identities);

                            return powerBIClientWrapper.generateTokenAsync(pbiClient, tokenRequest)
                                    .thenApply(token -> {
                                        EmbedTokenResponse result = new EmbedTokenResponse();
                                        result.setToken(token.getToken());
                                        result.setTokenId(token.getTokenId());
                                        result.setExpiration(token.getExpiration());

                                        if (!datasetWithRlsEnabledNoRolesAssigned.isEmpty()) {
                                            result.setDatasetWithRls(datasetWithRlsEnabledNoRolesAssigned);
                                            result.setWarningMessage(MessageConstants.INSUFFICIENT_RLS_ROLES);
                                        }

                                        return result;
                                    });
                        });
            });

        } catch (Exception e) {
            throw new RuntimeException("Unexpected Error in getReportEmbedToken: " + e.getMessage(), e);
        }
    }

    /**
     * Helper to process dataset for a given report
     */
    private void processDatasetForReport(
            AssetInfo report,
            List<AssetInfo> assetInfo,
            List<UUID> datasetIds,
            List<String> datasetWithRls,
            boolean[] requiresEffectiveIdentity) {

        if (report.getDatasetId() != null && !datasetIds.contains(report.getDatasetId())) {
            AssetInfo dataset = assetInfo.stream()
                    .filter(a -> a.getAssetId().equals(report.getDatasetId()))
                    .findFirst()
                    .orElse(null);

            if (dataset != null && dataset.isEffectiveIdentityRolesRequired()) {
                datasetWithRls.add(dataset.getAssetId().toString());
                requiresEffectiveIdentity[0] = true;
            }
            datasetIds.add(report.getDatasetId());
        }

        if (report.getBindedDatasetId() != null
                && !datasetIds.contains(UUID.fromString(report.getBindedDatasetId()))) {
            datasetIds.add(UUID.fromString(report.getBindedDatasetId()));
        }
    }

    /**
     * Helper to build token request
     */
    private GenerateTokenRequestV2 buildTokenRequest(
            List<UUID> datasetIds,
            List<GenerateTokenRequestV2Report> reports,
            boolean canEdit,
            UUID tenantId,
            List<EffectiveIdentity> identities) {

        GenerateTokenRequestV2 tokenRequest = new GenerateTokenRequestV2();

        if (!datasetIds.isEmpty()) {
            List<GenerateTokenRequestV2Dataset> datasetRequests = datasetIds.stream()
                    .map(d -> new GenerateTokenRequestV2Dataset(d.toString(), XmlaPermissions.READ_ONLY))
                    .collect(Collectors.toList());
            tokenRequest.setDatasets(datasetRequests);
        }

        if (!reports.isEmpty()) {
            tokenRequest.setReports(reports);
        }

        if (canEdit) {
            tokenRequest.setTargetWorkspaces(Collections.singletonList(
                    new GenerateTokenRequestV2TargetWorkspace(tenantId)));
        }

        if (!identities.isEmpty()) {
            tokenRequest.setIdentities(identities);
        }

        return tokenRequest;
    }

    /**
     * Method to get embed token for an existing dashboard.
     *
     * @param tenantId    TenantId of type UUID
     * @param userDetails Object of type IUserDetails
     * @param dashboardId DashboardId of type UUID
     * @return CompletableFuture containing the EmbedToken for a dashboard
     */
    @Override
    public CompletableFuture<EmbedToken> getDashboardEmbedToken(
            UUID tenantId,
            IUserDetails userDetails,
            UUID dashboardId) {

        return userDetails.getTenantAndServicePrincipalProfile(tenantId) // CompletableFuture<TenantModel>
            .thenCompose((TenantModel tenantDetails) ->
                tokenManager.getPowerBIClient(tenantDetails.getServicePrincipalProfileId()) // CompletableFuture<PowerBIClient>
                    .thenCompose((PowerBIClient pbiClient) -> {
                        GenerateTokenRequest request = new GenerateTokenRequest(TokenAccessLevel.VIEW);

                        return powerBIClientWrapper.generateDashboardTokenInGroupAsync(
                                pbiClient,
                                tenantDetails.getTenantId(),
                                dashboardId,
                                request
                        ); // must return CompletableFuture<EmbedToken>
                    })
            )
            .exceptionally(ex -> {
                // normalize any exception to IOException to match your earlier catch
                throw new RuntimeException(new IOException("Failed generating embed tokens for dashboard", ex));
            });

    }


    @Override
    public CompletableFuture<EmbedToken> getDatasetEmbedToken(
            UUID tenantId,
            IUserDetails user,
            UUID datasetId,
            String username
    ) {
        return user.assetList(tenantId) // CompletableFuture<List<AssetInfo>>
            .thenCombine(
                user.getTenantAndServicePrincipalProfile(tenantId), // CompletableFuture<TenantModel>
                (assets, tenantDetails) -> {
                    // Find dataset
                    AssetInfo dataset = assets.stream()
                            .filter(asset -> asset.getAssetId().equals(datasetId))
                            .findFirst()
                            .orElseThrow(() -> new CompletionException(
                                    new HttpRequestException(
                                            MessageConstants.INVALID_DATASET_OR_INSUFFICIENT_PERMISSION + " '" + datasetId + "'",
                                            null
                                    )
                            ));

                    // Permission check
                    if (!(dataset.isCanCreate() || dataset.isCanEdit())) {
                        throw new CompletionException(
                                new HttpRequestException(
                                        MessageConstants.INSUFFICIENT_DATASET_CREATE_PERMISSION + " '" + datasetId + "'",
                                        null
                                )
                        );
                    }

                    // Effective Identity (if RLS required)
                    EffectiveIdentity identity = null;
                    if (dataset.isEffectiveIdentityRolesRequired()) {
                        List<String> rlsRoles = dataset.getRlsRole();
                        if (rlsRoles != null && !rlsRoles.isEmpty() && rlsRoles.get(0) != null && !rlsRoles.get(0).isEmpty()) {
                            identity = new EffectiveIdentity();
                            identity.setUsername(username);
                            identity.setRoles(rlsRoles);
                            identity.setDatasets(Collections.singletonList(dataset.getAssetId().toString()));
                        } else {
                            throw new CompletionException(
                                    new HttpRequestException(
                                            MessageConstants.INSUFFICIENT_RLS_ROLES,
                                            null
                                    )
                            );
                        }
                    }

                    // Build GenerateTokenRequestV2
                    GenerateTokenRequestV2 tokenRequest = new GenerateTokenRequestV2();

                 // Add dataset
                 GenerateTokenRequestV2Dataset datasetRequest = new GenerateTokenRequestV2Dataset();
                 datasetRequest.setId(dataset.getAssetId().toString());
                 tokenRequest.setDatasets(Collections.singletonList(datasetRequest));

                 // Add workspace
                 GenerateTokenRequestV2TargetWorkspace workspaceRequest = new GenerateTokenRequestV2TargetWorkspace();
                 workspaceRequest.setId(tenantDetails.getTenantId());
                 tokenRequest.setTargetWorkspaces(Collections.singletonList(workspaceRequest));
                    if (identity != null) {
                        tokenRequest.setIdentities(Collections.singletonList(identity));
                    }

                    // Wrap tenant + tokenRequest so we can use in the next async call
                    return new AbstractMap.SimpleEntry<>(tenantDetails, tokenRequest);
                }
            )
            .thenCompose(entry ->
                tokenManager.getPowerBIClient(entry.getKey().getServicePrincipalProfileId())
                    .thenCompose(pbiClient ->
                        powerBIClientWrapper.generateTokenAsync(pbiClient, entry.getValue())
                    )
            )
            .exceptionally(ex -> {
                Throwable cause = ex instanceof CompletionException ? ex.getCause() : ex;
                if (cause instanceof HttpRequestException) {
                    throw (CompletionException) ex;
                }
                throw new RuntimeException(new IOException("Failed to generate the embed token for datasets", ex));
            });
    }


    @Override
    public CompletableFuture<List<AssetWithEmbedTokenV2>> getAssetWithEmbedTokenV2(
            UUID tenantId, IUserDetails userDetails, String username) {

        CompletableFuture<List<AssetInfo>> futureAssets = userDetails.assetList(tenantId);
        CompletableFuture<TenantModel> tenantDetailsFut = userDetails.getTenantAndServicePrincipalProfile(tenantId);

        return futureAssets.thenCompose(assets -> {
            // batch reports by 50
            List<List<AssetInfo>> reportBatches = new ArrayList<>();
            List<AssetInfo> batch = new ArrayList<>();
            for (AssetInfo a : assets) {
                if ("Report".equals(a.getAssetType())) {
                    batch.add(a);
                    if (batch.size() == 50) {
                        reportBatches.add(batch);
                        batch = new ArrayList<>();
                    }
                }
            }
            if (!batch.isEmpty()) {
                reportBatches.add(batch);
            }

            List<CompletableFuture<AssetWithEmbedTokenV2>> futures = new ArrayList<>();

            for (List<AssetInfo> reportSublist : reportBatches) {
                if (reportSublist == null || reportSublist.isEmpty()) {
                    continue;
                }

                // per-batch state
                List<String> datasetWithRls = new ArrayList<>();
                List<UUID> localDatasetIds = new ArrayList<>();
                List<String> paginatedReports = new ArrayList<>();
                boolean requiresEffectiveIdentity = false;

                List<String> roles = assets.stream()
                        .map(AssetInfo::getRlsRole) // List<String>
                        .filter(Objects::nonNull)
                        .flatMap(List::stream)
                        .filter(r -> r != null && !r.isEmpty())
                        .collect(Collectors.toList());

                List<UUID> datasetWithRlsEnabledNoRolesAssigned = reportSublist.stream()
                        .filter(asset -> (asset.getRlsRole() == null || asset.getRlsRole().isEmpty()
                        || asset.getRlsRole().get(0) == null || asset.getRlsRole().get(0).isEmpty())
                        && asset.isEffectiveIdentityRolesRequired())
                        .map(AssetInfo::getAssetId)
                        .collect(Collectors.toList());

                List<GenerateTokenRequestV2Report> reportRequest = new ArrayList<>();

                boolean canEdit = assets.stream()
                        .anyMatch(asset -> MessageConstants.ASSET_TYPE_REPORT.equals(asset.getAssetType()) && asset.isCanEdit());

                for (AssetInfo report : reportSublist) {
                    if (!MessageConstants.PAGINATED_REPORT.equals(report.getReportType())) {
                        reportRequest.add(new GenerateTokenRequestV2Report(report.getAssetId(), report.isCanEdit()));
                        if (report.getDatasetId() != null) {
                            if (!localDatasetIds.contains(report.getDatasetId())) {
                                AssetInfo dataset = assets.stream()
                                        .filter(a -> a.getAssetId().equals(report.getDatasetId()))
                                        .findFirst().orElse(null);
                                if (dataset != null && dataset.isEffectiveIdentityRolesRequired()) {
                                    datasetWithRls.add(dataset.getAssetId().toString());
                                    requiresEffectiveIdentity = true;
                                }
                                localDatasetIds.add(report.getDatasetId());
                            }
                            if (report.getBindedDatasetId() != null && !report.getBindedDatasetId().isEmpty()) {
                                UUID bindedId = UUID.fromString(report.getBindedDatasetId());
                                if (!localDatasetIds.contains(bindedId)) {
                                    AssetInfo dataset = assets.stream()
                                            .filter(a -> a.getAssetId().equals(bindedId))
                                            .findFirst().orElse(null);
                                    if (dataset != null && dataset.isEffectiveIdentityRolesRequired()) {
                                        datasetWithRls.add(dataset.getAssetId().toString());
                                        requiresEffectiveIdentity = true;
                                    }
                                    localDatasetIds.add(bindedId);
                                }
                            }
                        }
                    } else {
                        reportRequest.add(new GenerateTokenRequestV2Report(report.getAssetId(), false));
                        paginatedReports.add(report.getAssetId().toString());
                    }
                }

                final EffectiveIdentity[] identityHolder = new EffectiveIdentity[1];
                if (requiresEffectiveIdentity) {
                    if (!datasetWithRlsEnabledNoRolesAssigned.isEmpty()) {
                        Iterator<String> iterator = datasetWithRls.iterator();
                        while (iterator.hasNext()) {
                            String ds = iterator.next();
                            if (datasetWithRlsEnabledNoRolesAssigned.contains(UUID.fromString(ds))) {
                                iterator.remove();
                            }
                        }
                        localDatasetIds = localDatasetIds.stream()
                                .filter(id -> !datasetWithRlsEnabledNoRolesAssigned.contains(id))
                                .collect(Collectors.toList());
                    }
                    if (!roles.isEmpty()) {
                        List<String> filteredRlsRoles = assets.stream()
                                .filter(a -> datasetWithRls.contains(a.getAssetId().toString()))
                                .map(AssetInfo::getRlsRole)
                                .filter(Objects::nonNull)
                                .flatMap(List::stream)
                                .filter(r -> r != null && !r.isEmpty())
                                .collect(Collectors.toList());

                        identityHolder[0] = new EffectiveIdentity();
                        identityHolder[0].setUsername(username);
                        identityHolder[0].setRoles(filteredRlsRoles);
                        identityHolder[0].setDatasets(new ArrayList<>(datasetWithRls));
                    }
                }

                if (!paginatedReports.isEmpty()) {
                    EffectiveIdentity paginatedIdentity = new EffectiveIdentity();
                    paginatedIdentity.setUsername(username);
                    paginatedIdentity.setReports(paginatedReports);
                    if (identityHolder[0] == null) {
                        identityHolder[0] = paginatedIdentity;
                    } else {
                        // merge reports into identity if needed
                        List<String> mergedReports = new ArrayList<>(Optional.ofNullable(identityHolder[0].getReports()).orElseGet(ArrayList::new));
                        mergedReports.addAll(paginatedReports);
                        identityHolder[0].setReports(mergedReports);
                    }
                }

                // snapshot lists for lambdas (avoid "effectively final" errors)
                final List<UUID> snapshotLocalDatasetIds = new ArrayList<>(localDatasetIds);

                // build dataset requests
                List<GenerateTokenRequestV2Dataset> datasetRequests = snapshotLocalDatasetIds.isEmpty()
                        ? null
                        : snapshotLocalDatasetIds.stream()
                                .map(id -> new GenerateTokenRequestV2Dataset(id.toString(), XmlaPermissions.READ_ONLY))
                                .collect(Collectors.toList());

                CompletableFuture<AssetWithEmbedTokenV2> one = tenantDetailsFut.thenCompose(tm -> {
                    List<GenerateTokenRequestV2TargetWorkspace> workspaces
                            = canEdit ? Collections.singletonList(new GenerateTokenRequestV2TargetWorkspace(tm.getTenantId()))
                                    : null;

                    GenerateTokenRequestV2 tokenReq = new GenerateTokenRequestV2();
                    tokenReq.setDatasets(datasetRequests);
                    tokenReq.setReports(reportRequest.isEmpty() ? null : reportRequest);
                    tokenReq.setTargetWorkspaces(workspaces);
                    tokenReq.setIdentities(identityHolder[0] != null ? Collections.singletonList(identityHolder[0]) : null);

                    return tokenManager.getPowerBIClient(tm.getServicePrincipalProfileId())
                            .thenCompose(pbiClient -> powerBIClientWrapper.generateTokenAsync(pbiClient, tokenReq))
                            .thenApply(t -> {
                                AssetWithEmbedTokenV2 item = new AssetWithEmbedTokenV2();
                                item.setToken(t.getToken());
                                item.setExpiration(t.getExpiration());
                                item.setTokenId(t.getTokenId());

                                // use snapshot list here
                                List<UUID> datasetIdsFromAssets = assets.stream()
                                        .filter(a -> snapshotLocalDatasetIds.contains(a.getAssetId()))
                                        .map(AssetInfo::getAssetId)
                                        .collect(Collectors.toList());
                                item.setDatasets(datasetIdsFromAssets);

                                if (datasetWithRlsEnabledNoRolesAssigned != null && !datasetWithRlsEnabledNoRolesAssigned.isEmpty()) {
                                    item.setDatasetWithRls(datasetWithRlsEnabledNoRolesAssigned);
                                    item.setWarningMessage(MessageConstants.INSUFFICIENT_RLS_ROLES);
                                }
                                return item;
                            });
                });

                futures.add(one);
            }

            if (futures.isEmpty()) {
                return CompletableFuture.completedFuture(Collections.emptyList());
            }

            return CompletableFuture.allOf(futures.toArray(new CompletableFuture[0]))
                    .thenApply(v -> futures.stream().map(CompletableFuture::join).collect(Collectors.toList()))
                    .exceptionally(ex -> {
                        // normalize any exception to IOException to match your earlier catch
                        throw new RuntimeException(new IOException("Failed generating embed tokens", ex));
                    });
        });
    }
}
