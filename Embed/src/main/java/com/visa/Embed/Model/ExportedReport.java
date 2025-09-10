package com.visa.Embed.Model;

import java.io.InputStream;

/**
 * Class for export report.
 */
class ExportedReport {

    private String reportName;
    private String resourceFileExtension;
    private InputStream reportStream;

    public String getReportName() {
        return reportName;
    }

    public void setReportName(String reportName) {
        this.reportName = reportName;
    }

    public String getResourceFileExtension() {
        return resourceFileExtension;
    }

    public void setResourceFileExtension(String resourceFileExtension) {
        this.resourceFileExtension = resourceFileExtension;
    }

    public InputStream getReportStream() {
        return reportStream;
    }

    public void setReportStream(InputStream reportStream) {
        this.reportStream = reportStream;
    }
}