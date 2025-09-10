package com.visa.Embed.Interface;

import com.visa.Embed.Model.Bookmark;
import com.visa.Embed.Model.BookmarkView;
import com.visa.Embed.Model.SharedBookmarkView;
import com.visa.Embed.Model.BookmarkType;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Interface for defining the functionality for bookmark repository.
 */
public interface IBookmarkRepository {

    /**
     * Get all the bookmarks of a report.
     *
     * @param reportId ReportId of type UUID
     * @param userId   UserId of type UUID
     * @return List of bookmarks
     */
    CompletableFuture<List<Bookmark>> getBookmarks(UUID reportId, UUID userId);

    /**
     * Get a bookmark of a report.
     *
     * @param reportId   ReportId of type UUID
     * @param bookmarkId BookmarkId of type UUID
     * @param userId     UserId of type UUID
     * @return Bookmark
     */
    CompletableFuture<Bookmark> getBookmark(UUID reportId, UUID bookmarkId, UUID userId);

    /**
     * Create a bookmark of a report.
     *
     * @param newBookmark New bookmark of type BookmarkView
     * @param reportId    ReportId of type UUID
     * @param userId      UserId of type UUID
     * @return BookmarkId as string
     */
    CompletableFuture<String> createBookmark(BookmarkView newBookmark, UUID reportId, UUID userId);

    /**
     * Share/unshare a bookmark of a report.
     *
     * @param sharedBookmark Expected bookmark related details
     * @param userId         UserId of type UUID
     * @param actionType     Action to determine whether to share or unshare
     * @return List of affected BookmarkIds
     */
    CompletableFuture<List<String>> shareBookmarkAction(SharedBookmarkView sharedBookmark, UUID userId, String actionType);

    /**
     * Get users associated with a bookmark.
     *
     * @param reportId        ReportId of the bookmark
     * @param reportBookmarkId BookmarkId of the bookmark
     * @param userId          UserId of type UUID
     * @return List of UserIds as strings
     */
    CompletableFuture<List<String>> getBookmarkUsers(UUID reportId, UUID reportBookmarkId, UUID userId);

    /**
     * Update existing bookmark of a report.
     *
     * @param reportId     ReportId of type UUID
     * @param bookmarkId   BookmarkId of type UUID
     * @param userId       UserId of type UUID
     * @param bookmarkState Bookmark state
     * @param displayName  Display name
     * @param type         Bookmark type
     */
    CompletableFuture<Void> editExistingBookmark(UUID reportId, UUID bookmarkId, UUID userId,
                                                 String bookmarkState, String displayName, BookmarkType type);

    /**
     * Delete existing bookmark of a report.
     *
     * @param reportId   ReportId of type UUID
     * @param bookmarkId BookmarkId of type UUID
     * @param userId     UserId of type UUID
     */
    CompletableFuture<Void> deleteBookmark(UUID reportId, UUID bookmarkId, UUID userId);
}

