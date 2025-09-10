package com.visa.Embed.Model;

import java.util.List;
import java.util.UUID;

/**
 * Class for storing information about an asset.
 */
public class AssetInfo {
    private String assetName;
    private UUID assetId;
    private UUID tenantId;
    private boolean canCreate;
    private boolean canEdit;
    private boolean canExport;
    private List<String> rlsRole;
    private String assetType;
    private boolean isEffectiveIdentityRolesRequired;
    private String reportType;
    private UUID datasetId;
    private String bindedDatasetId;
    private String reportPages;
    private boolean isEffectiveIdentityRequired;
    private List<ParameterMapping> reportParameter;

    public String getAssetName() { return assetName; }
    public void setAssetName(String assetName) { this.assetName = assetName; }

    public UUID getAssetId() { return assetId; }
    public void setAssetId(UUID assetId) { this.assetId = assetId; }

    public UUID getTenantId() { return tenantId; }
    public void setTenantId(UUID tenantId) { this.tenantId = tenantId; }

    public boolean isCanCreate() { return canCreate; }
    public void setCanCreate(boolean canCreate) { this.canCreate = canCreate; }

    public boolean isCanEdit() { return canEdit; }
    public void setCanEdit(boolean canEdit) { this.canEdit = canEdit; }

    public boolean isCanExport() { return canExport; }
    public void setCanExport(boolean canExport) { this.canExport = canExport; }

    public List<String> getRlsRole() { return rlsRole; }
    public void setRlsRole(List<String> rlsRole) { this.rlsRole = rlsRole; }

    public String getAssetType() { return assetType; }
    public void setAssetType(String assetType) { this.assetType = assetType; }

    public boolean isEffectiveIdentityRolesRequired() { return isEffectiveIdentityRolesRequired; }
    public void setEffectiveIdentityRolesRequired(boolean effectiveIdentityRolesRequired) {
        isEffectiveIdentityRolesRequired = effectiveIdentityRolesRequired;
    }

    public String getReportType() { return reportType; }
    public void setReportType(String reportType) { this.reportType = reportType; }

    public UUID getDatasetId() { return datasetId; }
    public void setDatasetId(UUID datasetId) { this.datasetId = datasetId; }

    public String getBindedDatasetId() { return bindedDatasetId; }
    public void setBindedDatasetId(String bindedDatasetId) { this.bindedDatasetId = bindedDatasetId; }

    public String getReportPages() { return reportPages; }
    public void setReportPages(String reportPages) { this.reportPages = reportPages; }

    public boolean isEffectiveIdentityRequired() { return isEffectiveIdentityRequired; }
    public void setEffectiveIdentityRequired(boolean effectiveIdentityRequired) {
        isEffectiveIdentityRequired = effectiveIdentityRequired;
    }

    public List<ParameterMapping> getReportParameter() { return reportParameter; }
    public void setReportParameter(List<ParameterMapping> reportParameter) { this.reportParameter = reportParameter; }
}