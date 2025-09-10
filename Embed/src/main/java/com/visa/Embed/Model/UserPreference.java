package com.visa.Embed.Model;

import java.util.*;

/**
 * Class for representing user preferences.
 */
public class UserPreference {
    private UUID defaultTenant;
    private Map<UUID, UUID> theme;
    private Map<UUID, List<String>> favorite;

    public UUID getDefaultTenant() {
        return defaultTenant;
    }
    public void setDefaultTenant(UUID defaultTenant) {
        this.defaultTenant = defaultTenant;
    }

    public Map<UUID, UUID> getTheme() {
        return theme;
    }
    public void setTheme(Map<UUID, UUID> theme) {
        this.theme = theme;
    }

    public Map<UUID, List<String>> getFavorite() {
        return favorite;
    }
    public void setFavorite(Map<UUID, List<String>> favorite) {
        this.favorite = favorite;
    }
}