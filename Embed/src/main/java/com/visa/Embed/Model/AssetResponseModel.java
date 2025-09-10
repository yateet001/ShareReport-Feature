package com.visa.Embed.Model;

import java.util.*;

/**
 * Class for representing dynamic dataset id update response.
 */
public class AssetResponseModel {
    private UUID dynamicDatasetId;
    private UUID assetId;

    // --- Getters & Setters ---
    public UUID getDynamicDatasetId() { return dynamicDatasetId; }
    public void setDynamicDatasetId(UUID dynamicDatasetId) { this.dynamicDatasetId = dynamicDatasetId; }

    public UUID getAssetId() { return assetId; }
    public void setAssetId(UUID assetId) { this.assetId = assetId; }
}