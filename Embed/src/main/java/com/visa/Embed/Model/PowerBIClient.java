package com.visa.Embed.Model;

import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.URI;

/**
 * Custom wrapper for Power BI REST API.
 */
public class PowerBIClient {

    private final String accessToken;
    private final HttpClient httpClient;

    public PowerBIClient(String accessToken) {
        this.accessToken = accessToken;
        this.httpClient = HttpClient.newHttpClient();
    }

    /**
     * Example method to get reports from a workspace.
     * @param workspaceId Workspace ID
     * @return JSON response as string
     * @throws Exception
     */
    public String getReports(String workspaceId) throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(new URI("https://api.powerbi.com/v1.0/myorg/groups/" + workspaceId + "/reports"))
                .header("Authorization", "Bearer " + accessToken)
                .GET()
                .build();

        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
        return response.body();
    }

    /**
     * Add more methods for other Power BI API calls (datasets, dashboards, etc.)
     */
}
