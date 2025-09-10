package com.example.powerbi.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

@Service
public class PowerBiService {

    @Value("${azure.tenant-id}")
    private String tenantId;

    @Value("${azure.client-id}")
    private String clientId;

    @Value("${azure.client-secret}")
    private String clientSecret;

    @Value("${powerbi.workspace-id}")
    private String workspaceId;

    @Value("${powerbi.report-id}")
    private String reportId;

    private final ObjectMapper mapper = new ObjectMapper();

    public Map<String, Object> getEmbedConfig() throws Exception {
        String accessToken = getAccessToken();
        String embedUrl = getReportEmbedUrl(accessToken);
        String embedToken = generateEmbedToken(accessToken);

        Map<String, Object> result = new HashMap<>();
        result.put("reportId", reportId);
        result.put("embedUrl", embedUrl);
        result.put("embedToken", embedToken);
        return result;
    }

    private String getAccessToken() throws Exception {
        String url = "https://login.microsoftonline.com/" + tenantId + "/oauth2/v2.0/token";
        String body = "grant_type=client_credentials"
                + "&client_id=" + clientId
                + "&client_secret=" + clientSecret
                + "&scope=https://analysis.windows.net/powerbi/api/.default";

        HttpURLConnection conn = (HttpURLConnection) new URL(url).openConnection();
        conn.setRequestMethod("POST");
        conn.setDoOutput(true);
        conn.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");

        try (OutputStream os = conn.getOutputStream()) {
            os.write(body.getBytes(StandardCharsets.UTF_8));
        }

        JsonNode json = mapper.readTree(conn.getInputStream());
        return json.get("access_token").asText();
    }

    private String getReportEmbedUrl(String accessToken) throws Exception {
        String url = "https://api.powerbi.com/v1.0/myorg/groups/" + workspaceId + "/reports/" + reportId;
        HttpURLConnection conn = (HttpURLConnection) new URL(url).openConnection();
        conn.setRequestProperty("Authorization", "Bearer " + accessToken);
        conn.setRequestMethod("GET");

        JsonNode json = mapper.readTree(conn.getInputStream());
        return json.get("embedUrl").asText();
    }

    private String generateEmbedToken(String accessToken) throws Exception {
        String url = "https://api.powerbi.com/v1.0/myorg/groups/" + workspaceId + "/reports/" + reportId + "/GenerateToken";
        HttpURLConnection conn = (HttpURLConnection) new URL(url).openConnection();
        conn.setRequestMethod("POST");
        conn.setDoOutput(true);
        conn.setRequestProperty("Authorization", "Bearer " + accessToken);
        conn.setRequestProperty("Content-Type", "application/json");

        String body = "{ \"accessLevel\": \"view\" }";
        try (OutputStream os = conn.getOutputStream()) {
            os.write(body.getBytes(StandardCharsets.UTF_8));
        }

        JsonNode json = mapper.readTree(conn.getInputStream());
        return json.get("token").asText();
    }
}
