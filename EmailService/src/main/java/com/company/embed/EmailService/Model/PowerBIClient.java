package com.company.embed.EmailService.Model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;

import java.net.URI;
import java.net.http.HttpClient;
import java.time.Duration;
import java.util.UUID;

public class PowerBIClient implements AutoCloseable {

    private final HttpClient httpClient;
    private final URI baseUri;
    private final String accessToken;
    private final UUID servicePrincipalProfileId; // optional header
    private final ObjectMapper mapper;

    // Operations
    private final ReportsOperations reports;
    private final GroupsOperations groups;

    public PowerBIClient(String accessToken) {
        this(URI.create("https://api.powerbi.com/v1.0/myorg/"), accessToken, null);
    }

    public PowerBIClient(URI baseUri, String accessToken) {
        this(baseUri, accessToken, null);
    }

    public PowerBIClient(URI baseUri, String accessToken, UUID servicePrincipalProfileId) {
        if (baseUri == null) throw new IllegalArgumentException("baseUri cannot be null");
        if (accessToken == null || accessToken.isBlank()) throw new IllegalArgumentException("accessToken cannot be null/blank");

        this.baseUri = baseUri;
        this.accessToken = accessToken;
        this.servicePrincipalProfileId = servicePrincipalProfileId;

        this.httpClient = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(30))
                .build();

        this.mapper = new ObjectMapper()
                .setSerializationInclusion(JsonInclude.Include.NON_NULL)
                .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false)
                .enable(SerializationFeature.INDENT_OUTPUT);

        this.reports = new ReportsOperations(this);
        this.groups  = new GroupsOperations(this);
    }

    /* package-private getters used by operations */
    HttpClient getHttpClient() { return httpClient; }
    URI getBaseUri() { return baseUri; }
    String getAccessToken() { return accessToken; }
    UUID getServicePrincipalProfileId() { return servicePrincipalProfileId; }
    ObjectMapper getMapper() { return mapper; }

    /* public operations accessors */
    public ReportsOperations getReports() { return reports; }
    public GroupsOperations  getGroups()  { return groups; }

    @Override
    public void close() { /* nothing to close for HttpClient */ }
}
