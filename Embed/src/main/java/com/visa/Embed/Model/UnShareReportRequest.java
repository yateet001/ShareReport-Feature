package com.visa.Embed.Model;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonCreator;
import jakarta.validation.constraints.NotNull;

/**
 * Represents a request to unshare a report with specific users.
 */
public class UnShareReportRequest {

    /**
     * The list of users with whom the report is currently shared.
     */
    @JsonProperty("sharedWith")
    private List<SharedUser> sharedWith;

    /**
     * Indicates whether a notification email should be sent.
     */
    @JsonProperty("notifyByEmail")
    @NotNull
    private Boolean notifyByEmail;

    // Default constructor
    public UnShareReportRequest() {
    }

    // Parameterized constructor
    @JsonCreator
    public UnShareReportRequest(List<SharedUser> sharedWith, Boolean notifyByEmail) {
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

    public Boolean getNotifyByEmail() {
        return notifyByEmail;
    }

    public void setNotifyByEmail(Boolean notifyByEmail) {
        this.notifyByEmail = notifyByEmail;
    }
}
