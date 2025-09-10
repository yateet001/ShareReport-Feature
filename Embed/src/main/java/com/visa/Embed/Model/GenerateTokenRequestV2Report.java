package com.visa.Embed.Model;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.UUID;

public class GenerateTokenRequestV2Report {

    @JsonProperty("allowEdit")
    private Boolean allowEdit;

    @JsonProperty("id")
    private UUID id;

    // Default constructor
    public GenerateTokenRequestV2Report() {
    }

    // Constructor with parameters
    public GenerateTokenRequestV2Report(UUID id, Boolean allowEdit) {
        this.id = id;
        this.allowEdit = allowEdit;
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

    // Validate method (empty for now, like C# version)
    public void validate() {
        // Add validation logic if needed
    }
}
