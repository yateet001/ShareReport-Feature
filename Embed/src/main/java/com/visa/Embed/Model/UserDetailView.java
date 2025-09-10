package com.visa.Embed.Model;

import java.util.*;

/**
 * Class for representing the view of user detail.
 */
public class UserDetailView {
    private UUID userId;
    private List<UserTenantView> tenants;
    private UserPreference preferences;

    public UUID getUserId() {
        return userId;
    }
    public void setUserId(UUID userId) {
        this.userId = userId;
    }

    public List<UserTenantView> getTenants() {
        return tenants;
    }
    public void setTenants(List<UserTenantView> tenants) {
        this.tenants = tenants;
    }

    public UserPreference getPreferences() {
        return preferences;
    }
    public void setPreferences(UserPreference preferences) {
        this.preferences = preferences;
    }
}