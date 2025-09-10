package com.visa.Embed.Model;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.UUID;

public class ServicePrincipalProfile {

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("displayName")
    private String displayName;

    // Constructors
    public ServicePrincipalProfile() {
    }

    public ServicePrincipalProfile(UUID id, String displayName) {
        this.id = id;
        this.displayName = displayName;
    }

    // Getters and Setters
    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getDisplayName() {
        return displayName;
    }

    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }

    // Validation
    public void validate() {
        // no-op (kept for compatibility with C# version)
    }
}
