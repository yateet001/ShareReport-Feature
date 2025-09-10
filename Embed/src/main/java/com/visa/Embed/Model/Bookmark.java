package com.visa.Embed.Model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

/**
 * Class for storing information about a bookmark.
 */
@Getter
@Setter
@JsonInclude(Include.NON_NULL)
public class Bookmark {
    public UUID ReportId;
    public UUID BookmarkId;
    public String modifiedByUserId;
    public String BookmarkState;
    public String DisplayName;
    public BookmarkType Type;
    
 // Getters and Setters
    public UUID getReportId() {
        return ReportId;
    }

    public void setReportId(UUID reportId) {
        this.ReportId = reportId;
    }
    
    public UUID getReportBookmarkId() {
        return BookmarkId;
    }

    public void setReportBookmarkId(UUID bookmarkId) {
        this.BookmarkId = bookmarkId;
    }

    public String getModifiedByUserId() {
        return modifiedByUserId;
    }

    public void setModifiedByUserId(String modifiedByUserId) {
        this.modifiedByUserId = modifiedByUserId;
    }

    public String getBookmarkState() {
        return BookmarkState;
    }

    public void setBookmarkState(String bookmarkState) {
        this.BookmarkState = bookmarkState;
    }

    public String getDisplayName() {
        return DisplayName;
    }

    public void setDisplayName(String displayName) {
        this.DisplayName = displayName;
    }

    public BookmarkType getType() {
        return Type;
    }

    public void setType(BookmarkType type) {
        this.Type = type;
    }
}