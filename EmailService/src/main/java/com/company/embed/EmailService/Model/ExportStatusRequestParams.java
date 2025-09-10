package com.company.embed.EmailService.Model;

import java.util.UUID;

/**
 * Class for export status request parameters.
 */
public class ExportStatusRequestParams {

    private UUID reportId;
    private String exportId;

    public UUID getReportId() { return reportId; }
    public void setReportId(UUID reportId) { this.reportId = reportId; }

    public String getExportId() { return exportId; }
    public void setExportId(String exportId) { this.exportId = exportId; }
}