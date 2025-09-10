package com.company.embed.EmailService.Model;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public class PowerBIReportExportConfiguration {

    @JsonProperty("settings")
    private ExportReportSettings settings;

    @JsonProperty("datasetToBind")
    private String datasetToBind;

    @JsonProperty("defaultBookmark")
    private PageBookmark defaultBookmark;

    @JsonProperty("reportLevelFilters")
    private List<ExportFilter> reportLevelFilters;

    @JsonProperty("pages")
    private List<ExportReportPage> pages;

    @JsonProperty("identities")
    private List<EffectiveIdentity> identities;

    // Default constructor
    public PowerBIReportExportConfiguration() {
    }

    // Parameterized constructor
    public PowerBIReportExportConfiguration(ExportReportSettings settings,
                                            String datasetToBind,
                                            PageBookmark defaultBookmark,
                                            List<ExportFilter> reportLevelFilters,
                                            List<ExportReportPage> pages,
                                            List<EffectiveIdentity> identities) {
        this.settings = settings;
        this.datasetToBind = datasetToBind;
        this.defaultBookmark = defaultBookmark;
        this.reportLevelFilters = reportLevelFilters;
        this.pages = pages;
        this.identities = identities;
    }

    // Getters and Setters
    public ExportReportSettings getSettings() {
        return settings;
    }

    public void setSettings(ExportReportSettings settings) {
        this.settings = settings;
    }

    public String getDatasetToBind() {
        return datasetToBind;
    }

    public void setDatasetToBind(String datasetToBind) {
        this.datasetToBind = datasetToBind;
    }

    public PageBookmark getDefaultBookmark() {
        return defaultBookmark;
    }

    public void setDefaultBookmark(PageBookmark defaultBookmark) {
        this.defaultBookmark = defaultBookmark;
    }

    public List<ExportFilter> getReportLevelFilters() {
        return reportLevelFilters;
    }

    public void setReportLevelFilters(List<ExportFilter> reportLevelFilters) {
        this.reportLevelFilters = reportLevelFilters;
    }

    public List<ExportReportPage> getPages() {
        return pages;
    }

    public void setPages(List<ExportReportPage> pages) {
        this.pages = pages;
    }

    public List<EffectiveIdentity> getIdentities() {
        return identities;
    }

    public void setIdentities(List<EffectiveIdentity> identities) {
        this.identities = identities;
    }
}
