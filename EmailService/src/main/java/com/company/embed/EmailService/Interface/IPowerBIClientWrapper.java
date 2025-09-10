package com.company.embed.EmailService.Interface;

import java.io.InputStream;
import java.net.URI;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

import com.company.embed.EmailService.Model.Export;
import com.company.embed.EmailService.Model.ExportReportRequest;
import com.company.embed.EmailService.Model.Groups;
import com.company.embed.EmailService.Model.PowerBIClient;

public interface IPowerBIClientWrapper {

    /**
     * Retrieves the export status of a report file in a given workspace.
     */
    Export getExportToFileStatusInGroup(PowerBIClient powerBIClient,
                                        UUID workspaceId,
                                        UUID reportId,
                                        String exportId);

    /**
     * Retrieves the exported report file stream from a Power BI workspace.
     */
    InputStream getFileOfExportToFileInGroup(PowerBIClient powerBIClient,
                                             UUID workspaceId,
                                             UUID reportId,
                                             String exportId);

    /**
     * Initiates an asynchronous export operation for a report in a Power BI workspace.
     */
    CompletableFuture<Export> exportToFileInGroupAsync(PowerBIClient powerBIClient,
                                                       UUID workspaceId,
                                                       UUID assetId,
                                                       ExportReportRequest exportReportRequest);

    /**
     * Creates and returns a PowerBIClient instance using a base URI, access token, and service principal profile ID.
     */
    PowerBIClient getPowerBIClient(URI baseUri,
                                   String accessToken,
                                   UUID servicePrincipalProfileId);

    /**
     * Creates and returns a PowerBIClient instance using a base URI and access token.
     */
    PowerBIClient getPowerBIClient(URI baseUri,
                                   String accessToken);

    /**
     * Retrieves the list of groups asynchronously.
     */
    CompletableFuture<Groups> getGroupsAsync(PowerBIClient powerBIClient);
}
