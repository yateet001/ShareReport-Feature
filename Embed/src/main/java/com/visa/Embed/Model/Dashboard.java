package com.visa.Embed.Model;

import java.util.UUID;

public class Dashboard {
    private UUID id;
    private String displayName;
    private String webUrl;

    public Dashboard() {}

    public Dashboard(UUID id, String displayName, String webUrl) {
        this.id = id;
        this.displayName = displayName;
        this.webUrl = webUrl;
    }

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public String getDisplayName() { return displayName; }
    public void setDisplayName(String displayName) { this.displayName = displayName; }

    public String getWebUrl() { return webUrl; }
    public void setWebUrl(String webUrl) { this.webUrl = webUrl; }
}
