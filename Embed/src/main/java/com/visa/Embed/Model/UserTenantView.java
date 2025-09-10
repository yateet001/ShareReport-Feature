package com.visa.Embed.Model;

import java.util.*;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class UserTenantView {

    // Nullable Guid? -> UUID (nullable in Java by default)
    private UUID tenantId;

    // string -> String
    private String tenantName;

    // bool -> boolean
    private boolean isOwner;

    // string? -> String (nullable by default in Java)
    private String tenantLevelRole;

    // List<AssetDetailView> -> List<AssetDetailView>
    private List<AssetDetailView> assets;
    
    //Default theme ID (nullable).
    private UUID defaultThemeId;

    // --- Getters & Setters ---
    public UUID getTenantId() {
        return tenantId;
    }

    public void setTenantId(UUID tenantId) {
        this.tenantId = tenantId;
    }

    public String getTenantName() {
        return tenantName;
    }

    public void setTenantName(String tenantName) {
        this.tenantName = tenantName;
    }

    public boolean isOwner() {
        return isOwner;
    }

    public void setOwner(boolean owner) {
        isOwner = owner;
    }

    public String getTenantLevelRole() {
        return tenantLevelRole;
    }

    public void setTenantLevelRole(String tenantLevelRole) {
        this.tenantLevelRole = tenantLevelRole;
    }

    public List<AssetDetailView> getAssets() {
        return assets;
    }

    public void setAssets(List<AssetDetailView> assets) {
        this.assets = assets;
    }
    
    
    private List<UserGroupDetails> groups;

    public UUID getDefaultThemeId() {
        return defaultThemeId;
    }

    public void setDefaultThemeId(UUID defaultThemeId) {
        this.defaultThemeId = defaultThemeId;
    }


    public List<UserGroupDetails> getGroups() {
        return groups;
    }

    public void setGroups(List<UserGroupDetails> groups) {
        this.groups = groups;
    }
}
 