package com.company.embed.EmailService.Common;

import com.company.embed.EmailService.Interface.IPowerBIClientWrapper;
import com.company.embed.EmailService.Model.Export;
import com.company.embed.EmailService.Model.ExportReportRequest;
import com.company.embed.EmailService.Model.Groups;
import com.company.embed.EmailService.Model.PowerBIClient;

import java.io.InputStream;
import java.net.URI;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

public class PowerBIClientWrapper implements IPowerBIClientWrapper {

    @Override
    public CompletableFuture<Export> exportToFileInGroupAsync(PowerBIClient powerBIClient,
                                                              UUID workspaceId,
                                                              UUID assetId,
                                                              ExportReportRequest exportReportRequest) {
        return powerBIClient.getReports().exportToFileInGroupAsync(workspaceId, assetId, exportReportRequest);
    }

    @Override
    public Export getExportToFileStatusInGroup(PowerBIClient powerBIClient,
                                               UUID workspaceId,
                                               UUID reportId,
                                               String exportId) {
        return powerBIClient.getReports().getExportToFileStatusInGroup(workspaceId, reportId, exportId);
    }

    @Override
    public InputStream getFileOfExportToFileInGroup(PowerBIClient powerBIClient,
                                                    UUID workspaceId,
                                                    UUID reportId,
                                                    String exportId) {
        return powerBIClient.getReports().getFileOfExportToFileInGroup(workspaceId, reportId, exportId);
    }

    @Override
    public PowerBIClient getPowerBIClient(URI baseUri, String accessToken, UUID servicePrincipalProfileId) {
        return new PowerBIClient(baseUri, accessToken, servicePrincipalProfileId);
    }

    @Override
    public PowerBIClient getPowerBIClient(URI baseUri, String accessToken) {
        return new PowerBIClient(baseUri, accessToken);
    }

    @Override
    public CompletableFuture<Groups> getGroupsAsync(PowerBIClient powerBIClient) {
        return powerBIClient.getGroups().getGroupsAsync();
    }
}
