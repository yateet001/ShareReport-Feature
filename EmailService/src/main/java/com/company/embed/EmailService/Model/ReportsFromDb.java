package com.company.embed.EmailService.Model;

import java.util.*;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * Class for storing details about assets fetched from database.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ReportsFromDb {

    private UUID tenantId;
    private UUID assetId;
    private String assetType;
    private String assetName;
    private String embedUrl;
    private String webUrl;
    private String datasetId;
    private String reportType;
    private List<Map<String, Object>> reportPages; // ExpandoObject → Map<String,Object>
    private String isEffectiveIdentityRolesRequired;
    private String isEffectiveIdentityRequired;
    private List<String> reportParameter;

    // Getters and Setters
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

    public String getReportType() { return reportType; }
    public void setReportType(String reportType) { this.reportType = reportType; }

    public List<Map<String, Object>> getReportPages() { return reportPages; }
    public void setReportPages(List<Map<String, Object>> reportPages) { this.reportPages = reportPages; }

    public String getIsEffectiveIdentityRolesRequired() { return isEffectiveIdentityRolesRequired; }
    public void setIsEffectiveIdentityRolesRequired(String isEffectiveIdentityRolesRequired) {
        this.isEffectiveIdentityRolesRequired = isEffectiveIdentityRolesRequired;
    }

    public String getIsEffectiveIdentityRequired() { return isEffectiveIdentityRequired; }
    public void setIsEffectiveIdentityRequired(String isEffectiveIdentityRequired) {
        this.isEffectiveIdentityRequired = isEffectiveIdentityRequired;
    }

    public List<String> getReportParameter() { return reportParameter; }
    public void setReportParameter(List<String> reportParameter) { this.reportParameter = reportParameter; }
}