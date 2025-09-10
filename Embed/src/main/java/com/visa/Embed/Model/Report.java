package com.visa.Embed.Model;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.UUID;

public class Report {

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("name")
    private String name;

    @JsonProperty("datasetId")
    private String datasetId;

    @JsonProperty("appId")
    private String appId;

    @JsonProperty("description")
    private String description;

    @JsonProperty("reportType")
    private String reportType;

    @JsonProperty("originalReportId")
    private UUID originalReportId;

    @JsonProperty("webUrl")
    private String webUrl;

    @JsonProperty("embedUrl")
    private String embedUrl;

    @JsonProperty("users")
    private List<ReportUser> users;

    @JsonProperty("subscriptions")
    private List<Subscription> subscriptions;

    // Constructors
    public Report() {
    }

    public Report(UUID id, String name, String datasetId, String appId,
                  String description, String reportType, UUID originalReportId,
                  String webUrl, String embedUrl,
                  List<ReportUser> users, List<Subscription> subscriptions) {
        this.id = id;
        this.name = name;
        this.datasetId = datasetId;
        this.appId = appId;
        this.description = description;
        this.reportType = reportType;
        this.originalReportId = originalReportId;
        this.webUrl = webUrl;
        this.embedUrl = embedUrl;
        this.users = users;
        this.subscriptions = subscriptions;
    }

    // Getters and Setters
    public UUID getId() {
        return id;
    }
    public void setId(UUID id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getDatasetId() {
        return datasetId;
    }
    public void setDatasetId(String datasetId) {
        this.datasetId = datasetId;
    }

    public String getAppId() {
        return appId;
    }
    public void setAppId(String appId) {
        this.appId = appId;
    }

    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }

    public String getReportType() {
        return reportType;
    }
    public void setReportType(String reportType) {
        this.reportType = reportType;
    }

    public UUID getOriginalReportId() {
        return originalReportId;
    }
    public void setOriginalReportId(UUID originalReportId) {
        this.originalReportId = originalReportId;
    }

    public String getWebUrl() {
        return webUrl;
    }
    public void setWebUrl(String webUrl) {
        this.webUrl = webUrl;
    }

    public String getEmbedUrl() {
        return embedUrl;
    }
    public void setEmbedUrl(String embedUrl) {
        this.embedUrl = embedUrl;
    }

    public List<ReportUser> getUsers() {
        return users;
    }
    public void setUsers(List<ReportUser> users) {
        this.users = users;
    }

    public List<Subscription> getSubscriptions() {
        return subscriptions;
    }
    public void setSubscriptions(List<Subscription> subscriptions) {
        this.subscriptions = subscriptions;
    }

    // Validation method
    public void validate() {
        if (users != null) {
            for (ReportUser user : users) {
                if (user != null) {
                    user.validate();
                }
            }
        }

        if (subscriptions != null) {
            for (Subscription subscription : subscriptions) {
                if (subscription != null) {
                    subscription.validate();
                }
            }
        }
    }
}
