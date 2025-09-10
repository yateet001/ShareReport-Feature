package com.visa.Embed.Model;

import java.util.UUID;

public class Dataset {
    private UUID id;
    private String name;
    private String configuredBy;
    private String webUrl;

    public Dataset() {}

    public Dataset(UUID id, String name, String configuredBy, String webUrl) {
        this.id = id;
        this.name = name;
        this.configuredBy = configuredBy;
        this.webUrl = webUrl;
    }

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getConfiguredBy() { return configuredBy; }
    public void setConfiguredBy(String configuredBy) { this.configuredBy = configuredBy; }

    public String getWebUrl() { return webUrl; }
    public void setWebUrl(String webUrl) { this.webUrl = webUrl; }
}
