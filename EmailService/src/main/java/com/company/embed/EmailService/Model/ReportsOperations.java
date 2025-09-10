package com.company.embed.EmailService.Model;

import java.io.InputStream;
import java.net.URI;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpClient;
import java.nio.charset.StandardCharsets;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

public class ReportsOperations {
    private final PowerBIClient client;

    ReportsOperations(PowerBIClient client) {
        this.client = client;
    }

    public CompletableFuture<Export> exportToFileInGroupAsync(UUID workspaceId,
                                                              UUID reportId,
                                                              ExportReportRequest exportReportRequest) {
        try {
            String path = String.format("/v1.0/myorg/groups/%s/reports/%s/ExportTo", workspaceId, reportId);
            URI uri = client.getBaseUri().resolve(path);

            String body = client.getMapper().writeValueAsString(exportReportRequest);

            HttpRequest.Builder builder = HttpRequest.newBuilder()
                    .uri(uri)
                    .header("Authorization", "Bearer " + client.getAccessToken())
                    .header("Content-Type", "application/json");

            if (client.getServicePrincipalProfileId() != null) {
                builder.header("X-PowerBI-Profile-Id", client.getServicePrincipalProfileId().toString());
            }

            HttpRequest request = builder.POST(HttpRequest.BodyPublishers.ofString(body, StandardCharsets.UTF_8))
                                         .build();

            HttpClient http = client.getHttpClient();
            return http.sendAsync(request, HttpResponse.BodyHandlers.ofString())
                    .thenApply(resp -> {
                        int code = resp.statusCode();
                        if (code != 202 && code != 200) {
                            throw new RuntimeException("ExportToFile failed: " + code + " - " + resp.body());
                        }
                        try {
                            return client.getMapper().readValue(resp.body(), Export.class);
                        } catch (Exception e) {
                            throw new RuntimeException("Failed to parse Export response", e);
                        }
                    });
        } catch (Exception e) {
            CompletableFuture<Export> cf = new CompletableFuture<>();
            cf.completeExceptionally(e);
            return cf;
        }
    }

    public Export getExportToFileStatusInGroup(UUID workspaceId, UUID reportId, String exportId) {
        try {
            String path = String.format("/v1.0/myorg/groups/%s/reports/%s/exports/%s", workspaceId, reportId, exportId);
            URI uri = client.getBaseUri().resolve(path);

            HttpRequest.Builder builder = HttpRequest.newBuilder()
                    .uri(uri)
                    .header("Authorization", "Bearer " + client.getAccessToken())
                    .GET();

            if (client.getServicePrincipalProfileId() != null) {
                builder.header("X-PowerBI-Profile-Id", client.getServicePrincipalProfileId().toString());
            }

            HttpResponse<String> resp = client.getHttpClient().send(builder.build(), HttpResponse.BodyHandlers.ofString());
            if (resp.statusCode() != 200) {
                throw new RuntimeException("Get export status failed: " + resp.statusCode() + " - " + resp.body());
            }
            return client.getMapper().readValue(resp.body(), Export.class);
        } catch (Exception e) {
            throw new RuntimeException("Error getting export status", e);
        }
    }

    public InputStream getFileOfExportToFileInGroup(UUID workspaceId, UUID reportId, String exportId) {
        try {
            String path = String.format("/v1.0/myorg/groups/%s/reports/%s/exports/%s/file", workspaceId, reportId, exportId);
            URI uri = client.getBaseUri().resolve(path);

            HttpRequest.Builder builder = HttpRequest.newBuilder()
                    .uri(uri)
                    .header("Authorization", "Bearer " + client.getAccessToken())
                    .GET();

            if (client.getServicePrincipalProfileId() != null) {
                builder.header("X-PowerBI-Profile-Id", client.getServicePrincipalProfileId().toString());
            }

            HttpResponse<InputStream> resp =
                    client.getHttpClient().send(builder.build(), HttpResponse.BodyHandlers.ofInputStream());

            if (resp.statusCode() != 200) {
                throw new RuntimeException("Get export file failed: " + resp.statusCode());
            }
            return resp.body(); // Caller must close the stream.
        } catch (Exception e) {
            throw new RuntimeException("Error getting export file", e);
        }
    }
}
