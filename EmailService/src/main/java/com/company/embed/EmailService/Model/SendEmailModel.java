package com.company.embed.EmailService.Model;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.UUID;

/**
 * Model class for sending email.
 */
public class SendEmailModel {

    @JsonProperty("subject")
    private String subject;

    @JsonProperty("content")
    private String body;

    @JsonProperty("subscribers")
    private List<String> mailId;

    private UUID createdByUserId;

    private boolean hasAttachment;

    private boolean hasVisualAttachment;

    // Getters and Setters
    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getBody() {
        return body;
    }

    public void setBody(String body) {
        this.body = body;
    }

    public List<String> getMailId() {
        return mailId;
    }

    public void setMailId(List<String> mailId) {
        this.mailId = mailId;
    }

    public UUID getCreatedByUserId() {
        return createdByUserId;
    }

    public void setCreatedByUserId(UUID createdByUserId) {
        this.createdByUserId = createdByUserId;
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
}
