package com.company.embed.EmailService.Model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ExportReportRequest {

    @JsonProperty("format")
    private FileFormat format;

    @JsonProperty("powerBIReportConfiguration")
    private PowerBIReportExportConfiguration powerBIReportConfiguration;

    @JsonProperty("paginatedReportConfiguration")
    private PaginatedReportExportConfiguration paginatedReportConfiguration;

    // Default constructor
    public ExportReportRequest() {
    }

    // Parameterized constructor
    public ExportReportRequest(FileFormat format,
                               PowerBIReportExportConfiguration powerBIReportConfiguration,
                               PaginatedReportExportConfiguration paginatedReportConfiguration) {
        this.format = format;
        this.powerBIReportConfiguration = powerBIReportConfiguration;
        this.paginatedReportConfiguration = paginatedReportConfiguration;
    }

    // Getters and Setters
    public FileFormat getFormat() {
        return format;
    }

    public void setFormat(FileFormat format) {
        this.format = format;
    }

    public PowerBIReportExportConfiguration getPowerBIReportConfiguration() {
        return powerBIReportConfiguration;
    }

    public void setPowerBIReportConfiguration(PowerBIReportExportConfiguration powerBIReportConfiguration) {
        this.powerBIReportConfiguration = powerBIReportConfiguration;
    }

    public PaginatedReportExportConfiguration getPaginatedReportConfiguration() {
        return paginatedReportConfiguration;
    }

    public void setPaginatedReportConfiguration(PaginatedReportExportConfiguration paginatedReportConfiguration) {
        this.paginatedReportConfiguration = paginatedReportConfiguration;
    }

    // Validation method
    public void validate() {
        // left empty for now, same as C#
    }
}
