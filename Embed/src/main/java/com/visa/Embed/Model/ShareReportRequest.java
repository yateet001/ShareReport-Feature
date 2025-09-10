package com.visa.Embed.Model;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * Represents a request to share a report.
 */
public class ShareReportRequest {

    /**
     * A list of users the report is shared with.
     */
    @JsonProperty("sharedWith")
    private List<SharedUser> sharedWith;

    /**
     * Indicates whether to notify by email.
     */
    @JsonProperty(value = "notifyByEmail", required = true)
    private boolean notifyByEmail;

    // Default constructor
    public ShareReportRequest() {
    }

    // Parameterized constructor
    public ShareReportRequest(List<SharedUser> sharedWith, boolean notifyByEmail) {
        this.sharedWith = sharedWith;
        this.notifyByEmail = notifyByEmail;
    }

    // Getters and Setters
    public List<SharedUser> getSharedWith() {
        return sharedWith;
    }

    public void setSharedWith(List<SharedUser> sharedWith) {
        this.sharedWith = sharedWith;
    }

    public boolean isNotifyByEmail() {
        return notifyByEmail;
    }

    public void setNotifyByEmail(boolean notifyByEmail) {
        this.notifyByEmail = notifyByEmail;
    }
}
