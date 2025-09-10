package com.visa.Embed.Model;

import jakarta.validation.constraints.NotNull;
import java.util.UUID;

public class VisualExportRequest {

    @NotNull
    private String exportType;

    private String reportPageName;

    private String userName;

    private UUID userId;

    private UUID assetId;

    private VisualSubscriptionModelExtended visualData;

    // Getters and Setters
    public String getExportType() { return exportType; }
    public void setExportType(String exportType) { this.exportType = exportType; }

    public String getReportPageName() { return reportPageName; }
    public void setReportPageName(String reportPageName) { this.reportPageName = reportPageName; }

    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }

    public UUID getUserId() { return userId; }
    public void setUserId(UUID userId) { this.userId = userId; }

    public UUID getAssetId() { return assetId; }
    public void setAssetId(UUID assetId) { this.assetId = assetId; }

    public VisualSubscriptionModelExtended getVisualData() { return visualData; }
    public void setVisualData(VisualSubscriptionModelExtended visualData) { this.visualData = visualData; }
}
