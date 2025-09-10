package com.company.embed.EmailService.Model;
 
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.LocalDateTime;
import java.util.UUID;

public class Export {

    @JsonProperty("id")
    private String id;

    @JsonProperty("createdDateTime")
    private LocalDateTime createdDateTime;

    @JsonProperty("lastActionDateTime")
    private LocalDateTime lastActionDateTime;

    @JsonProperty("reportId")
    private UUID reportId;

    @JsonProperty("reportName")
    private String reportName;

    @JsonProperty("status")
    private ExportState status;

    @JsonProperty("percentComplete")
    private Integer percentComplete;

    @JsonProperty("resourceLocation")
    private String resourceLocation;

    @JsonProperty("ResourceFileExtension")
    private String resourceFileExtension;

    @JsonProperty("expirationTime")
    private LocalDateTime expirationTime;

    // Default constructor
    public Export() {
    }

    // Parameterized constructor
    public Export(String id,
                  LocalDateTime createdDateTime,
                  LocalDateTime lastActionDateTime,
                  UUID reportId,
                  String reportName,
                  ExportState status,
                  Integer percentComplete,
                  String resourceLocation,
                  String resourceFileExtension,
                  LocalDateTime expirationTime) {
        this.id = id;
        this.createdDateTime = createdDateTime;
        this.lastActionDateTime = lastActionDateTime;
        this.reportId = reportId;
        this.reportName = reportName;
        this.status = status;
        this.percentComplete = percentComplete;
        this.resourceLocation = resourceLocation;
        this.resourceFileExtension = resourceFileExtension;
        this.expirationTime = expirationTime;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public LocalDateTime getCreatedDateTime() { return createdDateTime; }
    public void setCreatedDateTime(LocalDateTime createdDateTime) { this.createdDateTime = createdDateTime; }

    public LocalDateTime getLastActionDateTime() { return lastActionDateTime; }
    public void setLastActionDateTime(LocalDateTime lastActionDateTime) { this.lastActionDateTime = lastActionDateTime; }

    public UUID getReportId() { return reportId; }
    public void setReportId(UUID reportId) { this.reportId = reportId; }

    public String getReportName() { return reportName; }
    public void setReportName(String reportName) { this.reportName = reportName; }

    public ExportState getStatus() { return status; }
    public void setStatus(ExportState status) { this.status = status; }

    public Integer getPercentComplete() { return percentComplete; }
    public void setPercentComplete(Integer percentComplete) { this.percentComplete = percentComplete; }

    public String getResourceLocation() { return resourceLocation; }
    public void setResourceLocation(String resourceLocation) { this.resourceLocation = resourceLocation; }

    public String getResourceFileExtension() { return resourceFileExtension; }
    public void setResourceFileExtension(String resourceFileExtension) { this.resourceFileExtension = resourceFileExtension; }

    public LocalDateTime getExpirationTime() { return expirationTime; }
    public void setExpirationTime(LocalDateTime expirationTime) { this.expirationTime = expirationTime; }

    // Validation logic
    public void validate() {
        if (percentComplete != null && percentComplete > 100) {
            throw new ValidationException("PercentComplete cannot be greater than 100");
        }
        if (percentComplete != null && percentComplete < 0) {
            throw new ValidationException("PercentComplete cannot be less than 0");
        }
    }
}
