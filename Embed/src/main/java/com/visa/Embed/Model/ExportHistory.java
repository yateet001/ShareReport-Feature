package com.visa.Embed.Model;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Class for storing export history details.
 */
class ExportHistory {

    private String exportId;
    private UUID reportId;
    private UUID tenantId;
    private String reportName;
    private String fileName;
    private String reportPageName;
    private String visualName;
    private String bookmarkState;
    private String exportFormat;
    private LocalDateTime createdDate;

    public String getExportId() {
        return exportId;
    }

    public void setExportId(String exportId) {
        this.exportId = exportId;
    }

    public UUID getReportId() {
        return reportId;
    }

    public void setReportId(UUID reportId) {
        this.reportId = reportId;
    }

    public UUID getTenantId() {
        return tenantId;
    }

    public void setTenantId(UUID tenantId) {
        this.tenantId = tenantId;
    }

    public String getReportName() {
        return reportName;
    }

    public void setReportName(String reportName) {
        this.reportName = reportName;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getReportPageName() {
        return reportPageName;
    }

    public void setReportPageName(String reportPageName) {
        this.reportPageName = reportPageName;
    }

    public String getVisualName() {
        return visualName;
    }

    public void setVisualName(String visualName) {
        this.visualName = visualName;
    }

    public String getBookmarkState() {
        return bookmarkState;
    }

    public void setBookmarkState(String bookmarkState) {
        this.bookmarkState = bookmarkState;
    }

    public String getExportFormat() {
        return exportFormat;
    }

    public void setExportFormat(String exportFormat) {
        this.exportFormat = exportFormat;
    }

    public LocalDateTime getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(LocalDateTime createdDate) {
        this.createdDate = createdDate;
    }
}
