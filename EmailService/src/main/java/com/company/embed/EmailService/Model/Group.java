package com.company.embed.EmailService.Model;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.UUID;

public class Group {

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("name")
    private String name;

    @JsonProperty("isReadOnly")
    private Boolean isReadOnly;

    @JsonProperty("isOnDedicatedCapacity")
    private Boolean isOnDedicatedCapacity;

    @JsonProperty("capacityId")
    private UUID capacityId;

    @JsonProperty("dataflowStorageId")
    private UUID dataflowStorageId;

    @JsonProperty("defaultDatasetStorageFormat")
    private String defaultDatasetStorageFormat;

    @JsonProperty("logAnalyticsWorkspace")
    private AzureResource logAnalyticsWorkspace;

    // Default constructor
    public Group() {
    }

    // Parameterized constructor
    public Group(UUID id,
                 String name,
                 Boolean isReadOnly,
                 Boolean isOnDedicatedCapacity,
                 UUID capacityId,
                 UUID dataflowStorageId,
                 String defaultDatasetStorageFormat,
                 AzureResource logAnalyticsWorkspace) {
        this.id = id;
        this.name = name;
        this.isReadOnly = isReadOnly;
        this.isOnDedicatedCapacity = isOnDedicatedCapacity;
        this.capacityId = capacityId;
        this.dataflowStorageId = dataflowStorageId;
        this.defaultDatasetStorageFormat = defaultDatasetStorageFormat;
        this.logAnalyticsWorkspace = logAnalyticsWorkspace;
    }

    // Getters and Setters
    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Boolean getIsReadOnly() {
        return isReadOnly;
    }

    public void setIsReadOnly(Boolean isReadOnly) {
        this.isReadOnly = isReadOnly;
    }

    public Boolean getIsOnDedicatedCapacity() {
        return isOnDedicatedCapacity;
    }

    public void setIsOnDedicatedCapacity(Boolean isOnDedicatedCapacity) {
        this.isOnDedicatedCapacity = isOnDedicatedCapacity;
    }

    public UUID getCapacityId() {
        return capacityId;
    }

    public void setCapacityId(UUID capacityId) {
        this.capacityId = capacityId;
    }

    public UUID getDataflowStorageId() {
        return dataflowStorageId;
    }

    public void setDataflowStorageId(UUID dataflowStorageId) {
        this.dataflowStorageId = dataflowStorageId;
    }

    public String getDefaultDatasetStorageFormat() {
        return defaultDatasetStorageFormat;
    }

    public void setDefaultDatasetStorageFormat(String defaultDatasetStorageFormat) {
        this.defaultDatasetStorageFormat = defaultDatasetStorageFormat;
    }

    public AzureResource getLogAnalyticsWorkspace() {
        return logAnalyticsWorkspace;
    }

    public void setLogAnalyticsWorkspace(AzureResource logAnalyticsWorkspace) {
        this.logAnalyticsWorkspace = logAnalyticsWorkspace;
    }

    // Validation method
    public void validate() {
        if (logAnalyticsWorkspace != null) {
            logAnalyticsWorkspace.validate();
        }
    }
}
