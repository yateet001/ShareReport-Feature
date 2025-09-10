package com.visa.Embed.Model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Max;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Class for representing a request to create a new subscription for a report (POST request).
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ReportSubscriptionPost {

    @Max(255)
    private String subscriptionName;

    private String bookmarkState;
    private String schedule;
    private List<Subscriber> subscribers;

    @Max(500)
    private String subject;

    private String content;

    @JsonProperty(required = true)
    private boolean isActive;

    @JsonProperty(required = true)
    private LocalDateTime startDateTime;

    @JsonProperty(required = true)
    private LocalDateTime endDateTime;

    private String reportPageName;
    private String timeZone;
    private List<ParameterValue> reportParameter;

    @JsonProperty(required = true)
    private boolean hasAttachment;

    @JsonProperty(required = true)
    private boolean hasVisualAttachment;

    private VisualSubscriptionModel visualSubscription;

    @JsonProperty(required = true)
    private boolean isRecipientSpecific;

    private String exportFormat;

    // Getters and setters
    public String getSubscriptionName() {
        return subscriptionName;
    }

    public void setSubscriptionName(String subscriptionName) {
        this.subscriptionName = subscriptionName;
    }

    public String getBookmarkState() {
        return bookmarkState;
    }

    public void setBookmarkState(String bookmarkState) {
        this.bookmarkState = bookmarkState;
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

    public String getReportPageName() {
        return reportPageName;
    }

    public void setReportPageName(String reportPageName) {
        this.reportPageName = reportPageName;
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

    public VisualSubscriptionModel getVisualSubscription() {
        return visualSubscription;
    }

    public void setVisualSubscription(VisualSubscriptionModel visualSubscription) {
        this.visualSubscription = visualSubscription;
    }

    public boolean isRecipientSpecific() {
        return isRecipientSpecific;
    }

    public void setRecipientSpecific(boolean recipientSpecific) {
        isRecipientSpecific = recipientSpecific;
    }

    public String getExportFormat() {
        return exportFormat;
    }

    public void setExportFormat(String exportFormat) {
        this.exportFormat = exportFormat;
    }
}
