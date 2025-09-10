package com.visa.Embed.Model;

import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Class for representing the configuration for embedding a dashboard.
 */
public class DashboardEmbedConfiguration {

    @JsonProperty(required = true)
    private UUID dashboardId;

    public UUID getDashboardId() {
        return dashboardId;
    }

    public void setDashboardId(UUID dashboardId) {
        this.dashboardId = dashboardId;
    }
}