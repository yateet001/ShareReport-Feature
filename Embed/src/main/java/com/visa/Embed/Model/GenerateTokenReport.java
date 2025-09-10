package com.visa.Embed.Model;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.UUID;

/**
 * Java equivalent of GenerateTokenRequestV2Report (C# → Java)
 */
public class GenerateTokenReport {

    @JsonProperty("allowEdit")
    private Boolean allowEdit;

    @JsonProperty("id")
    private UUID id;

    // Default constructor
    public GenerateTokenReport() {
    }

    // Constructor with fields
    public GenerateTokenReport(UUID id, Boolean allowEdit) {
        this.id = id;
        this.allowEdit = allowEdit;
    }

    // Convenience constructor (if allowEdit not needed)
    public GenerateTokenReport(UUID id) {
        this.id = id;
    }

    // Getters and setters
    public Boolean getAllowEdit() {
        return allowEdit;
    }

    public void setAllowEdit(Boolean allowEdit) {
        this.allowEdit = allowEdit;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    // Validation hook (like C# Validate method, can expand later)
    public void validate() {
        // Add validation logic if required
    }
}
