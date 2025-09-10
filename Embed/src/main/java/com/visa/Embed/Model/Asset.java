package com.visa.Embed.Model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

/**
 * Class for storing list of reports, dashboards, datasets fetched from
 * database.
 */
@Getter
@Setter
@JsonInclude(Include.NON_NULL)
public class Asset {
	 private List<ReportsFromDb> reports;
	    private List<ReportsFromDb> dashboards;
	    private List<ReportsFromDb> datasets;

	    public List<ReportsFromDb> getReports() {
	        return reports;
	    }

	    public void setReports(List<ReportsFromDb> reports) {
	        this.reports = reports;
	    }

	    public List<ReportsFromDb> getDashboards() {
	        return dashboards;
	    }

	    public void setDashboards(List<ReportsFromDb> dashboards) {
	        this.dashboards = dashboards;
	    }

	    public List<ReportsFromDb> getDatasets() {
	        return datasets;
	    }

	    public void setDatasets(List<ReportsFromDb> datasets) {
	        this.datasets = datasets;
	    }
}