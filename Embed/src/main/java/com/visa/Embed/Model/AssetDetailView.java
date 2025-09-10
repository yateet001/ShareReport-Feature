package com.visa.Embed.Model;

import java.util.*;

/**
 * Class for storing details of an asset.
 */
public class AssetDetailView {
    private UUID assetId;
    private String assetName;
    private String assetType;
    private List<String> rlsRole;
    private UUID roleId;
    private String roleName;
    private Boolean canCreate;
    private Boolean canEdit;
    private Boolean canExport;
    private Boolean canView;

    // --- Getters & Setters ---
    public UUID getAssetId() { return assetId; }
    public void setAssetId(UUID assetId) { this.assetId = assetId; }

    public String getAssetName() { return assetName; }
    public void setAssetName(String assetName) { this.assetName = assetName; }

    public String getAssetType() { return assetType; }
    public void setAssetType(String assetType) { this.assetType = assetType; }

    public List<String> getRlsRole() { return rlsRole; }
    public void setRlsRole(List<String> rlsRole) { this.rlsRole = rlsRole; }

    public UUID getRoleId() { return roleId; }
    public void setRoleId(UUID roleId) { this.roleId = roleId; }

    public String getRoleName() { return roleName; }
    public void setRoleName(String roleName) { this.roleName = roleName; }

    public Boolean getCanCreate() { return canCreate; }
    public void setCanCreate(Boolean canCreate) { this.canCreate = canCreate; }

    public Boolean getCanEdit() { return canEdit; }
    public void setCanEdit(Boolean canEdit) { this.canEdit = canEdit; }

    public Boolean getCanExport() { return canExport; }
    public void setCanExport(Boolean canExport) { this.canExport = canExport; }

    public Boolean getCanView() { return canView; }
    public void setCanView(Boolean canView) { this.canView = canView; }
}