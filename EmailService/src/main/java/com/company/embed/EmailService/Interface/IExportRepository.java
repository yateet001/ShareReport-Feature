package com.company.embed.EmailService.Interface;

import com.company.embed.EmailService.Model.*;
import com.azure.storage.blob.*;


import java.io.ByteArrayOutputStream;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

public interface IExportRepository {

    CompletableFuture<ExportStatus> getStatus(IUserDetails userDetails, AssetInfo report, AssetInfo dataset, ExportStatusRequestParams request);

    CompletableFuture<ExportedReportDetails> getExportedReport(IUserDetails userDetails, AssetInfo report, AssetInfo dataset, ExportStatusRequestParams request);

    CompletableFuture<Export> getExportID(IUserDetails userDetails, AssetInfo report, AssetInfo dataset, ExportReportConfiguration request, String username);

    /**
     * Exports a visual related to a subscription and uploads it to blob storage.
     *
     * @param blobClientOptions Options for configuring the BlobClient behavior.
     * @param inputStream InputStream containing the visual data to be exported.
     * @param fileName The name of the exported file.
     * @param domainName The domain associated with the export.
     * @param assetId The unique identifier of the asset.
     * @param groupId The group identifier associated with the export.
     * @return CompletableFuture representing the outcome of the export operation.
     */
    CompletableFuture<VisualExportResult> getExportedVisual(
    		BlobClient blobServiceClient,
    		ByteArrayOutputStream byteArrayInputStream,
            String fileName,
            String domainName,
            String assetId,
            String groupId
    );

    /**
     * Executes a DMV (Dynamic Management View) query and returns the results as a list of strings.
     *
     * @param query The DMV query to be executed.
     * @param connectionString The connection string used to connect to the dataset source.
     * @return List of strings representing the query results.
     */
    List<String> getDMVResult(String query, String connectionString);

    /**
     * Retrieves the Row-Level Security (RLS) roles assigned to a user for a specific dataset.
     *
     * @param userId The unique identifier of the user.
     * @param tenantId The tenant identifier associated with the dataset.
     * @param assetId The dataset (asset) identifier.
     * @return CompletableFuture with a list of RLS roles.
     */
    CompletableFuture<List<String>> getUserDatasetRLSRoles(UUID userId, UUID tenantId, UUID assetId);

    /**
     * Generates a DAX query based on a visual subscription request, optionally applying RLS.
     *
     * @param reportSubscription The subscription model containing details for the visual export.
     * @param isRLSEnabled Specifies whether Row-Level Security should be applied.
     * @return The generated DAX query string.
     */
    String generateDAXQuery(VisualSubscriptionModel reportSubscription, boolean isRLSEnabled);
}
