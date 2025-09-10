package com.visa.Embed.Model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

/**
 * Class for storing information about shared bookmarks.
 */
@Getter
@Setter
@JsonInclude(Include.NON_NULL)
public class SharedBookmark {
    public UUID ReportBookmarkId;
    public UUID ReportId;
    public String ShareWithUser;
    public String ModifiedByUserId;
    public String SuccessStatus;
    
 // Getters and Setters
    public UUID getReportBookmarkId() {
        return ReportBookmarkId;
    }

    public void setReportBookmarkId(UUID reportBookmarkId) {
        this.ReportBookmarkId = reportBookmarkId;
    }

    public UUID getReportId() {
        return ReportId;
    }

    public void setReportId(UUID reportId) {
        this.ReportId = reportId;
    }

    public String getShareWithUser() {
        return ShareWithUser;
    }

    public void setShareWithUser(String shareWithUser) {
        this.ShareWithUser = shareWithUser;
    }

    public String getModifiedByUserId() {
        return ModifiedByUserId;
    }

    public void setModifiedByUserId(String modifiedByUserId) {
        this.ModifiedByUserId = modifiedByUserId;
    }

    public String getSuccessStatus() {
        return SuccessStatus;
    }

    public void setSuccessStatus(String successStatus) {
        this.SuccessStatus = successStatus;
    }
}