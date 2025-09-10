package com.visa.Embed.Model;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

/**
 * Class for Storing details about assets fetched from database.
 */
public class ReportsFromDb {
    private UUID tenantId;
    private UUID assetId;
    private String assetType;
    private String assetName;
    private String embedUrl;
    private String webUrl;
    private String datasetId;
    private String bindedDatasetId;
    private String reportType;
    private List<Object> reportPages;
    private String isEffectiveIdentityRolesRequired;
    private String isEffectiveIdentityRequired;
    private boolean isReportTemplate;
    private boolean canView;
    private boolean canCreate;
    private boolean canEdit;
    private boolean canExport;
    private LocalDateTime createdOn;
    private LocalDateTime modifiedOn;
    private String createdBy;
    private String modifiedBy;
    private List<ParameterMapping> reportParameter;

    public UUID getTenantId() { return tenantId; }
    public void setTenantId(UUID tenantId) { this.tenantId = tenantId; }

    public UUID getAssetId() { return assetId; }
    public void setAssetId(UUID assetId) { this.assetId = assetId; }

    public String getAssetType() { return assetType; }
    public void setAssetType(String assetType) { this.assetType = assetType; }

    public String getAssetName() { return assetName; }
    public void setAssetName(String assetName) { this.assetName = assetName; }

    public String getEmbedUrl() { return embedUrl; }
    public void setEmbedUrl(String embedUrl) { this.embedUrl = embedUrl; }

    public String getWebUrl() { return webUrl; }
    public void setWebUrl(String webUrl) { this.webUrl = webUrl; }

    public String getDatasetId() { return datasetId; }
    public void setDatasetId(String datasetId) { this.datasetId = datasetId; }

    public String getBindedDatasetId() { return bindedDatasetId; }
    public void setBindedDatasetId(String bindedDatasetId) { this.bindedDatasetId = bindedDatasetId; }

    public String getReportType() { return reportType; }
    public void setReportType(String reportType) { this.reportType = reportType; }

    public List<Object> getReportPages() { return reportPages; }
    public void setReportPages(List<Object> reportPages) { this.reportPages = reportPages; }

    public String getIsEffectiveIdentityRolesRequired() { return isEffectiveIdentityRolesRequired; }
    public void setIsEffectiveIdentityRolesRequired(String isEffectiveIdentityRolesRequired) {
        this.isEffectiveIdentityRolesRequired = isEffectiveIdentityRolesRequired;
    }

    public String getIsEffectiveIdentityRequired() { return isEffectiveIdentityRequired; }
    public void setIsEffectiveIdentityRequired(String isEffectiveIdentityRequired) {
        this.isEffectiveIdentityRequired = isEffectiveIdentityRequired;
    }

    public boolean isReportTemplate() { return isReportTemplate; }
    public void setReportTemplate(boolean reportTemplate) { isReportTemplate = reportTemplate; }

    public boolean isCanView() { return canView; }
    public void setCanView(boolean canView) { this.canView = canView; }

    public boolean isCanCreate() { return canCreate; }
    public void setCanCreate(boolean canCreate) { this.canCreate = canCreate; }

    public boolean isCanEdit() { return canEdit; }
    public void setCanEdit(boolean canEdit) { this.canEdit = canEdit; }

    public boolean isCanExport() { return canExport; }
    public void setCanExport(boolean canExport) { this.canExport = canExport; }

    public LocalDateTime getCreatedOn() { return createdOn; }
    public void setCreatedOn(LocalDateTime createdOn) { this.createdOn = createdOn; }

    public LocalDateTime getModifiedOn() { return modifiedOn; }
    public void setModifiedOn(LocalDateTime modifiedOn) { this.modifiedOn = modifiedOn; }

    public String getCreatedBy() { return createdBy; }
    public void setCreatedBy(String createdBy) { this.createdBy = createdBy; }

    public String getModifiedBy() { return modifiedBy; }
    public void setModifiedBy(String modifiedBy) { this.modifiedBy = modifiedBy; }

    public List<ParameterMapping> getReportParameter() { return reportParameter; }
    public void setReportParameter(List<ParameterMapping> reportParameter) { this.reportParameter = reportParameter; }
}