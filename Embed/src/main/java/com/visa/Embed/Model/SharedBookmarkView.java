package com.visa.Embed.Model;

import java.util.List;

/**
 * Class for representing the view of a SharedBookmark.
 */
public class SharedBookmarkView {

    private String reportBookmarkId;
    private String reportId;
    private List<String> shareWithUsers;

    // Getters and Setters
    public String getReportBookmarkId() {
        return reportBookmarkId;
    }

    public void setReportBookmarkId(String reportBookmarkId) {
        this.reportBookmarkId = reportBookmarkId;
    }

    public String getReportId() {
        return reportId;
    }

    public void setReportId(String reportId) {
        this.reportId = reportId;
    }

    public List<String> getShareWithUsers() {
        return shareWithUsers;
    }

    public void setShareWithUsers(List<String> shareWithUsers) {
        this.shareWithUsers = shareWithUsers;
    }
}
