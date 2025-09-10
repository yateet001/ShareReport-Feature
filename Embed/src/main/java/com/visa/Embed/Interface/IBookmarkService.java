package com.visa.Embed.Interface;

import com.visa.Embed.Model.Bookmark;
import com.visa.Embed.Model.BookmarkView;
import com.visa.Embed.Model.SharedBookmarkView;
import com.visa.Embed.Model.SharedBookmarkStatus;
import com.visa.Embed.Model.BookmarkType;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Interface for defining the functionality for bookmark service.
 */
public interface IBookmarkService {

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
     * @param reportId         ReportId of type UUID
     * @param reportBookmarkId ReportBookmarkId of type UUID
     * @param userId           UserId of type UUID
     * @return Bookmark
     */
    CompletableFuture<Bookmark> getBookmark(UUID reportId, UUID reportBookmarkId, UUID userId);

    /**
     * Create a bookmark of a report.
     *
     * @param newBookmark New bookmark of type BookmarkView
     * @param reportId    ReportId of type UUID
     * @param userId      UserId of type UUID
     * @return Created Bookmark model
     */
    CompletableFuture<Bookmark> createBookmark(BookmarkView newBookmark, UUID reportId, UUID userId);

    /**
     * Share/unshare a bookmark of a report.
     *
     * @param sharedBookmark Bookmark details and person to share with
     * @param userId         UserId of type UUID
     * @param actionType     Action type ("share" or "unshare")
     * @return SharedBookmarkStatus model
     */
    CompletableFuture<SharedBookmarkStatus> shareBookmarkAction(SharedBookmarkView sharedBookmark, UUID userId, String actionType);

    /**
     * Get users associated with a bookmark.
     *
     * @param reportId         ReportId of the bookmark
     * @param reportBookmarkId BookmarkId of the bookmark
     * @param userId           UserId of type UUID
     * @return List of UserIds as strings
     */
    CompletableFuture<List<String>> getBookmarkUsers(UUID reportId, UUID reportBookmarkId, UUID userId);

    /**
     * Update an existing bookmark of a report.
     *
     * @param reportId      ReportId of type UUID
     * @param bookmarkId    BookmarkId of type UUID
     * @param userId        UserId of type UUID
     * @param bookmarkState Bookmark state
     * @param displayName   Display name
     * @param type          Bookmark type
     * @return Updated bookmark model
     */
    CompletableFuture<Bookmark> editBookmark(UUID reportId, UUID bookmarkId, UUID userId,
                                             String bookmarkState, String displayName, BookmarkType type);

    /**
     * Delete an existing bookmark of a report.
     *
     * @param reportId   ReportId of type UUID
     * @param bookmarkId BookmarkId of type UUID
     * @param userId     UserId of type UUID
     */
    CompletableFuture<Void> deleteBookmark(UUID reportId, UUID bookmarkId, UUID userId);
}
