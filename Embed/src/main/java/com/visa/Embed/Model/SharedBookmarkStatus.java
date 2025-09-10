package com.visa.Embed.Model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

/**
 * Class for storing information about shared bookmark status.
 */
@Getter
@Setter
@JsonInclude(Include.NON_NULL)
public class SharedBookmarkStatus {
    public List<SharedBookmark> Bookmark;
    public String SuccessStatus;
    
 // Getters and Setters
    public List<SharedBookmark> getBookmark() {
        return Bookmark;
    }

    public void setBookmark(List<SharedBookmark> bookmark) {
        this.Bookmark = bookmark;
    }

    public String getSuccessStatus() {
        return SuccessStatus;
    }

    public void setSuccessStatus(String successStatus) {
        this.SuccessStatus = successStatus;
    }
}