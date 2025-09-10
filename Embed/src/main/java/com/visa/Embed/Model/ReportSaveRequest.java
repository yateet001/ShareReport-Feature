package com.visa.Embed.Model;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.LocalDateTime;


public class ReportSaveRequest {

    @JsonProperty(required = true)
    private LocalDateTime timestamp;

    @JsonProperty(required = true)
    private boolean isCreated;

    // Default constructor
    public ReportSaveRequest() {
    }

    // Parameterized constructor
    public ReportSaveRequest(LocalDateTime timestamp, boolean isCreated) {
        this.timestamp = timestamp;
        this.isCreated = isCreated;
    }

    // Getters and Setters
    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public boolean isCreated() {
        return isCreated;
    }

    public void setCreated(boolean created) {
        isCreated = created;
    }
}
