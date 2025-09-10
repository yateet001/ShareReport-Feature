package com.visa.Embed.Model;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

/**
 * Class for storing details about report subscription (GET response).
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ReportSubscriptionGet {

    private UUID reportSubscriptionId;
    private String subscriptionName;
    private UUID reportId;
    private String bookmarkState;
    private UUID createdByUserId;
    private String createdByUserEmail;
    private String schedule;
    private List<Subscriber> subscribers;
    private String subject;
    private String content;
    private boolean isActive;
    private String reportPageName;
    private LocalDateTime startDateTime;
    private LocalDateTime endDateTime;
    private String timeZone;
    private List<ParameterValue> reportParameter;
    private boolean hasAttachment;
    private boolean hasVisualAttachment;
    private VisualSubscriptionModelExtended visualSubscription;
    private String daxQuery;
    private boolean isRecipientSpecific;
    private Boolean areValidReportParameters;
    private String exportFormat;

    // Getters and setters
    public UUID getReportSubscriptionId() {
        return reportSubscriptionId;
    }

    public void setReportSubscriptionId(UUID reportSubscriptionId) {
        this.reportSubscriptionId = reportSubscriptionId;
    }

    public String getSubscriptionName() {
        return subscriptionName;
    }

    public void setSubscriptionName(String subscriptionName) {
        this.subscriptionName = subscriptionName;
    }

    public UUID getReportId() {
        return reportId;
    }

    public void setReportId(UUID reportId) {
        this.reportId = reportId;
    }

    public String getBookmarkState() {
        return bookmarkState;
    }

    public void setBookmarkState(String bookmarkState) {
        this.bookmarkState = bookmarkState;
    }

    public UUID getCreatedByUserId() {
        return createdByUserId;
    }

    public void setCreatedByUserId(UUID createdByUserId) {
        this.createdByUserId = createdByUserId;
    }

    public String getCreatedByUserEmail() {
        return createdByUserEmail;
    }

    public void setCreatedByUserEmail(String createdByUserEmail) {
        this.createdByUserEmail = createdByUserEmail;
    }

    public String getSchedule() {
        return schedule;
    }

    public void setSchedule(String schedule) {
        this.schedule = schedule;
    }

    public List<Subscriber> getSubscribers() {
        return subscribers;
    }

    public void setSubscribers(List<Subscriber> subscribers) {
        this.subscribers = subscribers;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    public String getReportPageName() {
        return reportPageName;
    }

    public void setReportPageName(String reportPageName) {
        this.reportPageName = reportPageName;
    }

    public LocalDateTime getStartDateTime() {
        return startDateTime;
    }

    public void setStartDateTime(LocalDateTime startDateTime) {
        this.startDateTime = startDateTime;
    }

    public LocalDateTime getEndDateTime() {
        return endDateTime;
    }

    public void setEndDateTime(LocalDateTime endDateTime) {
        this.endDateTime = endDateTime;
    }

    public String getTimeZone() {
        return timeZone;
    }

    public void setTimeZone(String timeZone) {
        this.timeZone = timeZone;
    }

    public List<ParameterValue> getReportParameter() {
        return reportParameter;
    }

    public void setReportParameter(List<ParameterValue> reportParameter) {
        this.reportParameter = reportParameter;
    }

    public boolean isHasAttachment() {
        return hasAttachment;
    }

    public void setHasAttachment(boolean hasAttachment) {
        this.hasAttachment = hasAttachment;
    }

    public boolean isHasVisualAttachment() {
        return hasVisualAttachment;
    }

    public void setHasVisualAttachment(boolean hasVisualAttachment) {
        this.hasVisualAttachment = hasVisualAttachment;
    }

    public VisualSubscriptionModelExtended getVisualSubscription() {
        return visualSubscription;
    }

    public void setVisualSubscription(VisualSubscriptionModelExtended visualSubscription) {
        this.visualSubscription = visualSubscription;
    }

    public String getDaxQuery() {
        return daxQuery;
    }

    public void setDaxQuery(String daxQuery) {
        this.daxQuery = daxQuery;
    }

    public boolean isRecipientSpecific() {
        return isRecipientSpecific;
    }

    public void setRecipientSpecific(boolean recipientSpecific) {
        isRecipientSpecific = recipientSpecific;
    }

    public Boolean getAreValidReportParameters() {
        return areValidReportParameters;
    }

    public void setAreValidReportParameters(Boolean areValidReportParameters) {
        this.areValidReportParameters = areValidReportParameters;
    }

    public String getExportFormat() {
        return exportFormat;
    }

    public void setExportFormat(String exportFormat) {
        this.exportFormat = exportFormat;
    }
}

