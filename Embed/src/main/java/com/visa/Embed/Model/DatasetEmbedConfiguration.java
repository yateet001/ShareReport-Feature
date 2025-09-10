package com.visa.Embed.Model;

import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Class for representing the configuration for embedding a dataset.
 */
public class DatasetEmbedConfiguration {

    @JsonProperty(required = true)
    private UUID datasetId;

    public UUID getDatasetId() {
        return datasetId;
    }

    public void setDatasetId(UUID datasetId) {
        this.datasetId = datasetId;
    }
}