package com.company.embed.EmailService.Model;

import java.util.List;

public class VisualSubscriptionModel {
    private String datasetName;
    private String tenantId;
    private String datasetId;
    private Schema schema;
    private List<CustomTargetType> visibleColumns;
    private String visualName;

    // Getters and Setters
    public String getDatasetName() { return datasetName; }
    public void setDatasetName(String datasetName) { this.datasetName = datasetName; }

    public String getTenantId() { return tenantId; }
    public void setTenantId(String tenantId) { this.tenantId = tenantId; }

    public String getDatasetId() { return datasetId; }
    public void setDatasetId(String datasetId) { this.datasetId = datasetId; }

    public Schema getSchema() { return schema; }
    public void setSchema(Schema schema) { this.schema = schema; }

    public List<CustomTargetType> getVisibleColumns() { return visibleColumns; }
    public void setVisibleColumns(List<CustomTargetType> visibleColumns) { this.visibleColumns = visibleColumns; }

    public String getVisualName() { return visualName; }
    public void setVisualName(String visualName) { this.visualName = visualName; }
}