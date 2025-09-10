package com.visa.Embed.Model;

import java.util.*;

/**
 * Class for storing tenant asset details.
 */
public class TenantAssetModel {
    private UUID tenantId;
    private String tenantName;
    private List<Object> reports;
    private List<Object> dashboards;
    private List<Object> datasets;

    // --- Getters & Setters ---
    public UUID getTenantId() { return tenantId; }
    public void setTenantId(UUID tenantId) { this.tenantId = tenantId; }

    public String getTenantName() { return tenantName; }
    public void setTenantName(String tenantName) { this.tenantName = tenantName; }

    public List<Object> getReports() { return reports; }
    public void setReports(List<Object> reports) { this.reports = reports; }

    public List<Object> getDashboards() { return dashboards; }
    public void setDashboards(List<Object> dashboards) { this.dashboards = dashboards; }

    public List<Object> getDatasets() { return datasets; }
    public void setDatasets(List<Object> datasets) { this.datasets = datasets; }
}