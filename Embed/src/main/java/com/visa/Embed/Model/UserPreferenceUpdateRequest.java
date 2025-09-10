package com.visa.Embed.Model;

import java.util.*;

/**
 * Class for representing update request of user preference.
 */
public class UserPreferenceUpdateRequest {
    private UUID defaultTenant;
    private List<ThemeTenantMap> theme;
    private List<FavoriteTenantMap> favorite;

    public UUID getDefaultTenant() {
        return defaultTenant;
    }
    public void setDefaultTenant(UUID defaultTenant) {
        this.defaultTenant = defaultTenant;
    }

    public List<ThemeTenantMap> getTheme() {
        return theme;
    }
    public void setTheme(List<ThemeTenantMap> theme) {
        this.theme = theme;
    }

    public List<FavoriteTenantMap> getFavorite() {
        return favorite;
    }
    public void setFavorite(List<FavoriteTenantMap> favorite) {
        this.favorite = favorite;
    }
}