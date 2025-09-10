package com.company.embed.EmailService.Model;

import java.time.LocalDateTime;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Class representing Export History.
 */
public class ExportHistory {

    private String exportId;
    private UUID reportId;
    private UUID userId;
    private UUID workspaceId;
    private String reportName;
    private String fileName;
    private String assetType;
    private String pageName;
    private String visualName;
    private String exportType;
    private String exportStatus;
    private String bookmarkState;
    private String blobUrl;
    private LocalDateTime createdDate;
    
    public ExportHistory() {}
    
    
    public ExportHistory(String exportId, UUID reportId, String exportStatus,
            String exportType, String reportName, UUID workspaceId) {
    	this.exportId = exportId;
    	this.reportId = reportId;
    	this.exportStatus = exportStatus;
    	this.exportType = exportType;
    	this.reportName = reportName;
    	this.workspaceId = workspaceId;
    }



    public ExportHistory(String exportId,
            UUID reportId,
            UUID userId,
            UUID workspaceId,
            String exportStatus,
            String exportType,
            String reportName,
            String fileName,
            LocalDateTime createdDate,
            String blobUrl) {
    	this.exportId = exportId;
    	this.reportId = reportId;
    	this.userId = userId;
    	this.workspaceId = workspaceId;
    	this.exportStatus = exportStatus;
    	this.exportType = exportType;
    	this.reportName = reportName;
    	this.fileName = fileName;
    	this.createdDate = createdDate;
    	this.blobUrl = blobUrl;
    }




	// Getters and Setters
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

    public UUID getUserId() {
        return userId;
    }

    public void setUserId(UUID userId) {
        this.userId = userId;
    }

    public UUID getWorkspaceId() {
        return workspaceId;
    }

    public void setWorkspaceId(UUID workspaceId) {
        this.workspaceId = workspaceId;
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

    public String getAssetType() {
        return assetType;
    }

    public void setAssetType(String assetType) {
        this.assetType = assetType;
    }

    public String getPageName() {
        return pageName;
    }

    public void setPageName(String pageName) {
        this.pageName = pageName;
    }

    public String getVisualName() {
        return visualName;
    }

    public void setVisualName(String visualName) {
        this.visualName = visualName;
    }

    public String getExportType() {
        return exportType;
    }

    public void setExportType(String exportType) {
        this.exportType = exportType;
    }

    public String getExportStatus() {
        return exportStatus;
    }

    public void setExportStatus(String exportStatus) {
        this.exportStatus = exportStatus;
    }

    public String getBookmarkState() {
        return bookmarkState;
    }

    public void setBookmarkState(String bookmarkState) {
        this.bookmarkState = bookmarkState;
    }

    public String getBlobUrl() {
        return blobUrl;
    }

    public void setBlobUrl(String blobUrl) {
        this.blobUrl = blobUrl;
    }

    public LocalDateTime getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(LocalDateTime createdDate) {
        this.createdDate = createdDate;
    }
}
