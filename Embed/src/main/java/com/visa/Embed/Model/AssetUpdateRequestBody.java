package com.visa.Embed.Model;

import java.util.*;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Class for representing dynamic dataset id update.
 */
public class AssetUpdateRequestBody {
    @JsonProperty(required = true)
    private UUID dynamicDatasetId;

    @JsonProperty(required = true)
    private UUID assetId;

    // --- Getters & Setters ---
    public UUID getDynamicDatasetId() { return dynamicDatasetId; }
    public void setDynamicDatasetId(UUID dynamicDatasetId) { this.dynamicDatasetId = dynamicDatasetId; }

    public UUID getAssetId() { return assetId; }
    public void setAssetId(UUID assetId) { this.assetId = assetId; }
}