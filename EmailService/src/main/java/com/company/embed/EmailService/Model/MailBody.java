package com.company.embed.EmailService.Model;

import java.io.ByteArrayOutputStream;

/**
 * Class for storing details about the mail body.
 */
public class MailBody {

    private String reportName;
    private String pageName;

    /**
     * Stream representing exported content; using ByteArrayOutputStream in Java.
     */
    private ByteArrayOutputStream exportStream;

    private String url;
    private String content;
    private String brandName;

    /**
     * Optional export type.
     */
    private String exportType;

    // Getters and Setters
    public String getReportName() {
        return reportName;
    }

    public void setReportName(String reportName) {
        this.reportName = reportName;
    }

    public String getPageName() {
        return pageName;
    }

    public void setPageName(String pageName) {
        this.pageName = pageName;
    }

    public ByteArrayOutputStream getExportStream() {
        return exportStream;
    }

    public void setExportStream(ByteArrayOutputStream exportStream) {
        this.exportStream = exportStream;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getBrandName() {
        return brandName;
    }

    public void setBrandName(String brandName) {
        this.brandName = brandName;
    }

    public String getExportType() {
        return exportType;
    }

    public void setExportType(String exportType) {
        this.exportType = exportType;
    }
}
