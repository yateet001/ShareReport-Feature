package com.visa.Embed.Model;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.UUID;

public class GenerateTokenRequestV2TargetWorkspace {

    @JsonProperty("id")
    private UUID id;

    // Default constructor
    public GenerateTokenRequestV2TargetWorkspace() {
    }

    // Constructor with parameter
    public GenerateTokenRequestV2TargetWorkspace(UUID id) {
        this.id = id;
    }

    // Getter and Setter
    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    // Validate method (empty as in C# version)
    public void validate() {
        // Add validation logic if needed
    }
}
