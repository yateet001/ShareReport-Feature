package com.visa.Embed.Model;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotNull;

/**
 * Class for representing the view of a bookmark.
 */
public class BookmarkView {

    /**
     * Bookmark state of the bookmark.
     */
    private String bookmarkState;

    /**
     * Display name of the bookmark.
     */
    private String displayName;

    /**
     * Type of the bookmark.
     */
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
