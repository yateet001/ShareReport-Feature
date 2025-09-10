package com.visa.Embed.Model;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

/**
 * Class for representing details about an asset.
 */
public class AssetModel {
    private String tenantAssetId;
    private UUID tenantId;
    private UUID assetId;
    private String assetType;
    private Boolean isEffectiveIdentityRolesRequired;
    private String assetName;
    private String embedUrl;
    private String webUrl;
    private String datasetId;
    private String reportType;
    private String reportPages;
    private List<ParameterMapping> reportParameter;
    private Boolean isEffectiveIdentityRequired;
    private String rolesSupported;
    private Boolean isRefreshable;
    private String createdBy;
    private String modifiedBy;
    private LocalDateTime createdOn;
    private LocalDateTime modifiedOn;
    private boolean isReportTemplate;

    // --- Getters & Setters ---
    public String getTenantAssetId() { return tenantAssetId; }
    public void setTenantAssetId(String tenantAssetId) { this.tenantAssetId = tenantAssetId; }

    public UUID getTenantId() { return tenantId; }
    public void setTenantId(UUID tenantId) { this.tenantId = tenantId; }

    public UUID getAssetId() { return assetId; }
    public void setAssetId(UUID assetId) { this.assetId = assetId; }

    public String getAssetType() { return assetType; }
    public void setAssetType(String assetType) { this.assetType = assetType; }

    public Boolean getIsEffectiveIdentityRolesRequired() { return isEffectiveIdentityRolesRequired; }
    public void setIsEffectiveIdentityRolesRequired(Boolean isEffectiveIdentityRolesRequired) { this.isEffectiveIdentityRolesRequired = isEffectiveIdentityRolesRequired; }

    public String getAssetName() { return assetName; }
    public void setAssetName(String assetName) { this.assetName = assetName; }

    public String getEmbedUrl() { return embedUrl; }
    public void setEmbedUrl(String embedUrl) { this.embedUrl = embedUrl; }

    public String getWebUrl() { return webUrl; }
    public void setWebUrl(String webUrl) { this.webUrl = webUrl; }

    public String getDatasetId() { return datasetId; }
    public void setDatasetId(String datasetId) { this.datasetId = datasetId; }

    public String getReportType() { return reportType; }
    public void setReportType(String reportType) { this.reportType = reportType; }

    public String getReportPages() { return reportPages; }
    public void setReportPages(String reportPages) { this.reportPages = reportPages; }

    public List<ParameterMapping> getReportParameter() { return reportParameter; }
    public void setReportParameter(List<ParameterMapping> reportParameter) { this.reportParameter = reportParameter; }

    public Boolean getIsEffectiveIdentityRequired() { return isEffectiveIdentityRequired; }
    public void setIsEffectiveIdentityRequired(Boolean isEffectiveIdentityRequired) { this.isEffectiveIdentityRequired = isEffectiveIdentityRequired; }

    public String getRolesSupported() { return rolesSupported; }
    public void setRolesSupported(String rolesSupported) { this.rolesSupported = rolesSupported; }

    public Boolean getIsRefreshable() { return isRefreshable; }
    public void setIsRefreshable(Boolean isRefreshable) { this.isRefreshable = isRefreshable; }

    public String getCreatedBy() { return createdBy; }
    public void setCreatedBy(String createdBy) { this.createdBy = createdBy; }

    public String getModifiedBy() { return modifiedBy; }
    public void setModifiedBy(String modifiedBy) { this.modifiedBy = modifiedBy; }

    public LocalDateTime getCreatedOn() { return createdOn; }
    public void setCreatedOn(LocalDateTime createdOn) { this.createdOn = createdOn; }

    public LocalDateTime getModifiedOn() { return modifiedOn; }
    public void setModifiedOn(LocalDateTime modifiedOn) { this.modifiedOn = modifiedOn; }

    public boolean isReportTemplate() { return isReportTemplate; }
    public void setReportTemplate(boolean reportTemplate) { isReportTemplate = reportTemplate; }
}