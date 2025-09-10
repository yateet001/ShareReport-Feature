package com.company.embed.EmailService.Model;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.concurrent.CompletableFuture;

public class GroupsOperations {
    private final PowerBIClient client;

    GroupsOperations(PowerBIClient client) {
        this.client = client;
    }

    public CompletableFuture<Groups> getGroupsAsync() {
        try {
            String path = "/v1.0/myorg/groups";
            URI uri = client.getBaseUri().resolve(path);

            HttpRequest.Builder builder = HttpRequest.newBuilder()
                    .uri(uri)
                    .header("Authorization", "Bearer " + client.getAccessToken())
                    .GET();

            if (client.getServicePrincipalProfileId() != null) {
                builder.header("X-PowerBI-Profile-Id", client.getServicePrincipalProfileId().toString());
            }

            HttpClient http = client.getHttpClient();
            return http.sendAsync(builder.build(), HttpResponse.BodyHandlers.ofString())
                    .thenApply(resp -> {
                        if (resp.statusCode() != 200) {
                            throw new RuntimeException("Get groups failed: " + resp.statusCode() + " - " + resp.body());
                        }
                        try {
                            return client.getMapper().readValue(resp.body(), Groups.class);
                        } catch (Exception e) {
                            throw new RuntimeException("Failed to parse Groups response", e);
                        }
                    });
        } catch (Exception e) {
            CompletableFuture<Groups> cf = new CompletableFuture<>();
            cf.completeExceptionally(e);
            return cf;
        }
    }
}
