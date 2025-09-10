package com.visa.Embed.Model;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.UUID;

/**
 * Represents a request to clone a Power BI report.
 */
public class CloneReportRequest {

    @JsonProperty("name")
    private String name;

    @JsonProperty("targetWorkspaceId")
    private UUID targetWorkspaceId;

    @JsonProperty("targetModelId")
    private String targetModelId;

    // Default constructor
    public CloneReportRequest() {
    }

    // Constructor with parameters
    public CloneReportRequest(String name, UUID targetWorkspaceId, String targetModelId) {
        this.name = name;
        this.targetWorkspaceId = targetWorkspaceId;
        this.targetModelId = targetModelId;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public UUID getTargetWorkspaceId() {
        return targetWorkspaceId;
    }

    public void setTargetWorkspaceId(UUID targetWorkspaceId) {
        this.targetWorkspaceId = targetWorkspaceId;
    }

    public String getTargetModelId() {
        return targetModelId;
    }

    public void setTargetModelId(String targetModelId) {
        this.targetModelId = targetModelId;
    }

    /**
     * Validate the request.
     * Ensures required fields are not null.
     */
    public void validate() {
        if (this.name == null) {
            throw new ValidationException("Name cannot be null.");
        }
    }
}