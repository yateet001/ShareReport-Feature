package com.visa.Embed.Model;

import java.util.*;

/**
 * Class for representing the view of user preference.
 */
public class UserPreferenceView {
    private UUID userId;
    private UUID defaultTenant;
    private List<ThemeTenantMap> theme;
    private List<FavoriteView> favorite;

    public UUID getUserId() {
        return userId;
    }
    public void setUserId(UUID userId) {
        this.userId = userId;
    }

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

    public List<FavoriteView> getFavorite() {
        return favorite;
    }
    public void setFavorite(List<FavoriteView> favorite) {
        this.favorite = favorite;
    }
}