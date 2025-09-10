package com.company.embed.EmailService.Model;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.UUID;

/**
 * Class for exported report details.
 */
public class ExportedReportDetails {

    private UUID reportId;
    private String reportName;
    private String fileName;
    private String blobUrl;
    private String extension;
    private ByteArrayOutputStream stream;
    private ByteArrayInputStream byteArrayInputStream;
    

    public ExportedReportDetails(UUID assetId,
            String assetName,
            String fileName,
            String blobUrl,
            String resourceFileExtension,
            ByteArrayInputStream byteArrayInputStream) {
    	this.reportId = assetId;
    	this.reportName = assetName;
    	this.fileName = fileName;
    	this.blobUrl = blobUrl;
    	this.extension = resourceFileExtension;
    	this.byteArrayInputStream = byteArrayInputStream;
    }
	public UUID getReportId() { return reportId; }
    public void setReportId(UUID reportId) { this.reportId = reportId; }

    public String getReportName() { return reportName; }
    public void setReportName(String reportName) { this.reportName = reportName; }

    public String getFileName() { return fileName; }
    public void setFileName(String fileName) { this.fileName = fileName; }

    public String getBlobUrl() { return blobUrl; }
    public void setBlobUrl(String blobUrl) { this.blobUrl = blobUrl; }

    public String getExtension() { return extension; }
    public void setExtension(String extension) { this.extension = extension; }

    public ByteArrayOutputStream getStream() { return stream; }
    public void setStream(ByteArrayOutputStream stream) { this.stream = stream; }
}