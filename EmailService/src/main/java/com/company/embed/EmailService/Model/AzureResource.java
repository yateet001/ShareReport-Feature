package com.company.embed.EmailService.Model;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.UUID;

public class AzureResource {

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("subscriptionId")
    private UUID subscriptionId;

    @JsonProperty("resourceGroup")
    private String resourceGroup;

    @JsonProperty("resourceName")
    private String resourceName;

    // Default constructor
    public AzureResource() {
    }

    // Parameterized constructor
    public AzureResource(UUID subscriptionId, String resourceGroup, String resourceName, UUID id) {
        this.id = id;
        this.subscriptionId = subscriptionId;
        this.resourceGroup = resourceGroup;
        this.resourceName = resourceName;
    }

    // Getters and Setters
    public UUID getId() {
        return id;
    }

    // Keeping setter private to match C#'s "private set"
    private void setId(UUID id) {
        this.id = id;
    }

    public UUID getSubscriptionId() {
        return subscriptionId;
    }

    public void setSubscriptionId(UUID subscriptionId) {
        this.subscriptionId = subscriptionId;
    }

    public String getResourceGroup() {
        return resourceGroup;
    }

    public void setResourceGroup(String resourceGroup) {
        this.resourceGroup = resourceGroup;
    }

    public String getResourceName() {
        return resourceName;
    }

    public void setResourceName(String resourceName) {
        this.resourceName = resourceName;
    }

    // Validation method
    public void validate() {
        if (resourceGroup == null) {
            throw new ValidationException("ResourceGroup cannot be null");
        }

        if (resourceName == null) {
            throw new ValidationException("ResourceName cannot be null");
        }
    }
}
