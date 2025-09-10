package com.visa.Embed.Model;

import java.util.List;

/**
 * Class for storing List of reports, datasets and dashboards along with an embed token.
 */
public class AssetWithDashboardEmbedToken {
    private List<ReportsFromDb> reports;
    private List<ReportsFromDb> datasets;
    private List<DashboardWithEmbedToken> dashboards;

    public List<ReportsFromDb> getReports() { return reports; }
    public void setReports(List<ReportsFromDb> reports) { this.reports = reports; }

    public List<ReportsFromDb> getDatasets() { return datasets; }
    public void setDatasets(List<ReportsFromDb> datasets) { this.datasets = datasets; }

    public List<DashboardWithEmbedToken> getDashboards() { return dashboards; }
    public void setDashboards(List<DashboardWithEmbedToken> dashboards) { this.dashboards = dashboards; }
}