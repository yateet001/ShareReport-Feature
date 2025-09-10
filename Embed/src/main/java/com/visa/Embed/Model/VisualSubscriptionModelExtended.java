package com.visa.Embed.Model;

public class VisualSubscriptionModelExtended extends VisualSubscriptionModel {
    private String tenantName;

    public VisualSubscriptionModelExtended() {}

    public VisualSubscriptionModelExtended(VisualSubscriptionModel subscription, String tenantName) {
        setDatasetName(subscription.getDatasetName());
        setTenantId(subscription.getTenantId());
        setDatasetId(subscription.getDatasetId());
        setSchema(subscription.getSchema());
        setVisibleColumns(subscription.getVisibleColumns());
        setVisualName(subscription.getVisualName());
        this.tenantName = tenantName;
    }

    public VisualSubscriptionModelExtended(VisualSubscriptionModel subscription, String tenantName, String tenantId, String datasetName) {
        setDatasetName(datasetName);
        setTenantId(tenantId);
        setDatasetId(subscription.getDatasetId());
        setSchema(subscription.getSchema());
        setVisibleColumns(subscription.getVisibleColumns());
        setVisualName(subscription.getVisualName());
        this.tenantName = tenantName;
    }

    public String getTenantName() { return tenantName; }
    public void setTenantName(String tenantName) { this.tenantName = tenantName; }
}
