package com.visa.Embed.Model;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;
import java.util.Objects;

public class Subscription {

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("title")
    private String title;

    @JsonProperty("artifactId")
    private UUID artifactId; // nullable in Java by default

    @JsonProperty("artifactDisplayName")
    private String artifactDisplayName;

    @JsonProperty("subArtifactDisplayName")
    private String subArtifactDisplayName;

    @JsonProperty("artifactType")
    private String artifactType;

    @JsonProperty("isEnabled")
    private Boolean isEnabled;

    @JsonProperty("frequency")
    private String frequency;

    @JsonProperty("startDate")
    private OffsetDateTime startDate;

    @JsonProperty("endDate")
    private OffsetDateTime endDate;

    @JsonProperty("linkToContent")
    private Boolean linkToContent;

    @JsonProperty("previewImage")
    private Boolean previewImage;

    @JsonProperty("attachmentFormat")
    private String attachmentFormat;

    @JsonProperty("users")
    private List<SubscriptionUser> users;

    // Constructors
    public Subscription() {
    }

    public Subscription(UUID id,
                        String title,
                        UUID artifactId,
                        String artifactDisplayName,
                        String subArtifactDisplayName,
                        String artifactType,
                        Boolean isEnabled,
                        String frequency,
                        OffsetDateTime startDate,
                        OffsetDateTime endDate,
                        Boolean linkToContent,
                        Boolean previewImage,
                        String attachmentFormat,
                        List<SubscriptionUser> users) {
        this.id = id;
        this.title = title;
        this.artifactId = artifactId;
        this.artifactDisplayName = artifactDisplayName;
        this.subArtifactDisplayName = subArtifactDisplayName;
        this.artifactType = artifactType;
        this.isEnabled = isEnabled;
        this.frequency = frequency;
        this.startDate = startDate;
        this.endDate = endDate;
        this.linkToContent = linkToContent;
        this.previewImage = previewImage;
        this.attachmentFormat = attachmentFormat;
        this.users = users;
    }

    // Getters and setters
    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public UUID getArtifactId() { return artifactId; }
    public void setArtifactId(UUID artifactId) { this.artifactId = artifactId; }

    public String getArtifactDisplayName() { return artifactDisplayName; }
    public void setArtifactDisplayName(String artifactDisplayName) { this.artifactDisplayName = artifactDisplayName; }

    public String getSubArtifactDisplayName() { return subArtifactDisplayName; }
    public void setSubArtifactDisplayName(String subArtifactDisplayName) { this.subArtifactDisplayName = subArtifactDisplayName; }

    public String getArtifactType() { return artifactType; }
    public void setArtifactType(String artifactType) { this.artifactType = artifactType; }

    public Boolean getEnabled() { return isEnabled; }
    public void setEnabled(Boolean enabled) { isEnabled = enabled; }

    public String getFrequency() { return frequency; }
    public void setFrequency(String frequency) { this.frequency = frequency; }

    public OffsetDateTime getStartDate() { return startDate; }
    public void setStartDate(OffsetDateTime startDate) { this.startDate = startDate; }

    public OffsetDateTime getEndDate() { return endDate; }
    public void setEndDate(OffsetDateTime endDate) { this.endDate = endDate; }

    public Boolean getLinkToContent() { return linkToContent; }
    public void setLinkToContent(Boolean linkToContent) { this.linkToContent = linkToContent; }

    public Boolean getPreviewImage() { return previewImage; }
    public void setPreviewImage(Boolean previewImage) { this.previewImage = previewImage; }

    public String getAttachmentFormat() { return attachmentFormat; }
    public void setAttachmentFormat(String attachmentFormat) { this.attachmentFormat = attachmentFormat; }

    public List<SubscriptionUser> getUsers() { return users; }
    public void setUsers(List<SubscriptionUser> users) { this.users = users; }

    // Validation logic
    public void validate() {
        if (users == null) return;
        for (SubscriptionUser user : users) {
            if (user != null) {
                user.validate();
            }
        }
    }

    @Override
    public String toString() {
        return "Subscription{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", artifactId=" + artifactId +
                ", artifactDisplayName='" + artifactDisplayName + '\'' +
                ", subArtifactDisplayName='" + subArtifactDisplayName + '\'' +
                ", artifactType='" + artifactType + '\'' +
                ", isEnabled=" + isEnabled +
                ", frequency='" + frequency + '\'' +
                ", startDate=" + startDate +
                ", endDate=" + endDate +
                ", linkToContent=" + linkToContent +
                ", previewImage=" + previewImage +
                ", attachmentFormat='" + attachmentFormat + '\'' +
                ", users=" + users +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Subscription)) return false;
        Subscription that = (Subscription) o;
        return Objects.equals(id, that.id) &&
               Objects.equals(title, that.title) &&
               Objects.equals(artifactId, that.artifactId) &&
               Objects.equals(artifactDisplayName, that.artifactDisplayName) &&
               Objects.equals(subArtifactDisplayName, that.subArtifactDisplayName) &&
               Objects.equals(artifactType, that.artifactType) &&
               Objects.equals(isEnabled, that.isEnabled) &&
               Objects.equals(frequency, that.frequency) &&
               Objects.equals(startDate, that.startDate) &&
               Objects.equals(endDate, that.endDate) &&
               Objects.equals(linkToContent, that.linkToContent) &&
               Objects.equals(previewImage, that.previewImage) &&
               Objects.equals(attachmentFormat, that.attachmentFormat) &&
               Objects.equals(users, that.users);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, title, artifactId, artifactDisplayName, subArtifactDisplayName,
                artifactType, isEnabled, frequency, startDate, endDate,
                linkToContent, previewImage, attachmentFormat, users);
    }
}
