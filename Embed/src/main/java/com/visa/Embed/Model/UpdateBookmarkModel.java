package com.visa.Embed.Model;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotNull;

/**
 * Class for updating the properties of a bookmark.
 */
public class UpdateBookmarkModel {

    private String bookmarkState;
    private String displayName;

    @JsonProperty(required = true)
    @NotNull
    private BookmarkType type;

    // Getters and Setters
    public String getBookmarkState() {
        return bookmarkState;
    }

    public void setBookmarkState(String bookmarkState) {
        this.bookmarkState = bookmarkState;
    }

    public String getDisplayName() {
        return displayName;
    }

    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }

    public BookmarkType getType() {
        return type;
    }

    public void setType(BookmarkType type) {
        this.type = type;
    }
}
