package com.visa.Embed.Model;

import java.util.UUID;

/**
 * Class for storing information about a dashboard along with an embed token.
 */
public class DashboardWithEmbedToken {
    private UUID id;
    private String displayName;
    private String webUrl;
    private String embedUrl;
    private String embedToken;

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public String getDisplayName() { return displayName; }
    public void setDisplayName(String displayName) { this.displayName = displayName; }

    public String getWebUrl() { return webUrl; }
    public void setWebUrl(String webUrl) { this.webUrl = webUrl; }

    public String getEmbedUrl() { return embedUrl; }
    public void setEmbedUrl(String embedUrl) { this.embedUrl = embedUrl; }

    public String getEmbedToken() { return embedToken; }
    public void setEmbedToken(String embedToken) { this.embedToken = embedToken; }
}