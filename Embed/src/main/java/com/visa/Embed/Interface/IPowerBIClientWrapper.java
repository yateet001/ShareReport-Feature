package com.visa.Embed.Interface;

import com.visa.Embed.Model.CloneReportRequest;
import com.visa.Embed.Model.Dashboard;
import com.visa.Embed.Model.Dataset;
import com.visa.Embed.Model.EmbedToken;
import com.visa.Embed.Model.Export;
import com.visa.Embed.Model.ExportReportRequest;
import com.visa.Embed.Model.GenerateTokenRequest;
import com.visa.Embed.Model.GenerateTokenRequestV2;
import com.visa.Embed.Model.Pages;
import com.visa.Embed.Model.PowerBIClient;
import com.visa.Embed.Model.Report;

import java.io.InputStream;
import java.net.URI;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Interface for PowerBIClientWrapper
 */
public interface IPowerBIClientWrapper {

    CompletableFuture<Report> getReportsInGroupAsync(PowerBIClient powerBIClient, UUID workspaceId);

    CompletableFuture<Report> getReportInGroupAsync(PowerBIClient powerBIClient, UUID groupId, UUID reportId);

    CompletableFuture<Report> getReportAsync(PowerBIClient powerBIClient, UUID groupId, UUID reportId);

    CompletableFuture<Dataset> getDatasetsInGroupAsync(PowerBIClient powerBIClient, UUID workspaceId);

    CompletableFuture<Dashboard> getDashboardsInGroupAsync(PowerBIClient powerBIClient, UUID workspaceId);

    CompletableFuture<Void> deleteDashboardInGroupAsync(PowerBIClient powerBIClient, UUID groupId, UUID dashboardId);

    CompletableFuture<Void> deleteDatasetInGroupAsync(PowerBIClient powerBIClient, UUID groupId, String datasetId);

    CompletableFuture<Void> deleteReportInGroupAsync(PowerBIClient powerBIClient, UUID groupId, UUID reportId);

    CompletableFuture<EmbedToken> generateTokenAsync(PowerBIClient powerBIClient, GenerateTokenRequestV2 generateTokenRequestV2);

    CompletableFuture<EmbedToken> generateDashboardTokenInGroupAsync(PowerBIClient powerBIClient, UUID groupId, UUID dashboardId, GenerateTokenRequest generateTokenRequest);

    CompletableFuture<Export> getExportToFileStatusInGroupAsync(PowerBIClient powerBIClient, UUID workspaceId, UUID reportId, String exportId);

    CompletableFuture<InputStream> getFileOfExportToFileInGroupAsync(PowerBIClient powerBIClient, UUID workspaceId, UUID reportId, String exportId);

    CompletableFuture<Export> exportToFileInGroupAsync(PowerBIClient powerBIClient, UUID workspaceId, UUID reportId, ExportReportRequest exportReportRequest);

    CompletableFuture<Pages> getPagesInGroupAsync(PowerBIClient powerBIClient, UUID groupId, UUID reportId);

    CompletableFuture<Report> cloneReportInGroupAsync(PowerBIClient powerBIClient, UUID groupId, UUID reportId, CloneReportRequest requestParameters);

    PowerBIClient getPowerBIClient(URI baseUri,
            String accessToken);

    PowerBIClient getPowerBIClient(URI baseUri, String accessToken, UUID profileObjectId);

    CompletableFuture<InputStream> exportReportInGroupAsync(PowerBIClient powerBIClient, UUID workspaceId, UUID reportId);
}
