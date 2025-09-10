package com.visa.Embed.Service;


import com.visa.Embed.Interface.IBookmarkRepository;
import com.visa.Embed.Interface.IBookmarkService;
import com.visa.Embed.Model.*;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Class for bookmark service.
 */
@Service
public class BookmarkService implements IBookmarkService {

    private final IBookmarkRepository bookmarkRepository;

    /**
     * Constructor for bookmark service.
     *
     * @param bookmarkRepository Repository providing functionality related to bookmarks
     */
    public BookmarkService(IBookmarkRepository bookmarkRepository) {
        this.bookmarkRepository = bookmarkRepository;
    }

    @Override
    public CompletableFuture<List<Bookmark>> getBookmarks(UUID reportId, UUID userId) {
        return bookmarkRepository.getBookmarks(reportId, userId);
    }

    @Override
    public CompletableFuture<Bookmark> getBookmark(UUID reportId, UUID reportBookmarkId, UUID userId) {
        return bookmarkRepository.getBookmark(reportId, reportBookmarkId, userId);
    }

    @Override
    public CompletableFuture<Bookmark> createBookmark(BookmarkView newBookmark, UUID reportId, UUID userId) {
        return bookmarkRepository.createBookmark(newBookmark, reportId, userId)
                .thenApply(bookmarkId -> {
                    Bookmark bookmark = new Bookmark();
                    bookmark.setReportId(reportId);
                    bookmark.setModifiedByUserId(userId.toString());
                    bookmark.setBookmarkState(newBookmark.getBookmarkState());
                    bookmark.setDisplayName(newBookmark.getDisplayName());
                    bookmark.setReportBookmarkId(UUID.fromString(bookmarkId));
                    bookmark.setType(newBookmark.getType());
                    return bookmark;
                });
    }

    @Override
    public CompletableFuture<SharedBookmarkStatus> shareBookmarkAction(SharedBookmarkView sharedBookmark,
                                                                       UUID userId,
                                                                       String actionType) {
        return bookmarkRepository.shareBookmarkAction(sharedBookmark, userId, actionType)
                .thenApply(bookmarkIds -> {
                    List<SharedBookmark> sharedBookmarks = new ArrayList<>();
                    boolean isCompletelySuccessful = true;

                    for (int i = 0; i < bookmarkIds.size(); i++) {
                        SharedBookmark newSharedBookmark = new SharedBookmark();
                        newSharedBookmark.setReportId(UUID.fromString(sharedBookmark.getReportId()));
                        newSharedBookmark.setModifiedByUserId(userId.toString());
                        newSharedBookmark.setShareWithUser(sharedBookmark.getShareWithUsers().get(i));
                        newSharedBookmark.setReportBookmarkId(UUID.fromString(sharedBookmark.getReportBookmarkId()));

                        String status = bookmarkIds.get(i);
                        if (status.contains("201") || status.contains("200")) {
                            newSharedBookmark.setSuccessStatus("Successful");
                        } else {
                            newSharedBookmark.setSuccessStatus(status);
                            isCompletelySuccessful = false;
                        }
                        sharedBookmarks.add(newSharedBookmark);
                    }

                    SharedBookmarkStatus newSharedBookmarkStatus = new SharedBookmarkStatus();
                    newSharedBookmarkStatus.setBookmark(sharedBookmarks);
                    newSharedBookmarkStatus.setSuccessStatus(isCompletelySuccessful ? "Successful" : "Partial Successful");

                    return newSharedBookmarkStatus;
                });
    }

    @Override
    public CompletableFuture<List<String>> getBookmarkUsers(UUID reportId, UUID reportBookmarkId, UUID userId) {
        return bookmarkRepository.getBookmarkUsers(reportId, reportBookmarkId, userId);
    }

    @Override
    public CompletableFuture<Bookmark> editBookmark(UUID reportId, UUID bookmarkId, UUID userId,
                                                    String bookmarkState, String displayName, BookmarkType type) {
        return bookmarkRepository.editExistingBookmark(reportId, bookmarkId, userId, bookmarkState, displayName, type)
                .thenApply(v -> {
                    Bookmark bookmark = new Bookmark();
                    bookmark.setDisplayName(displayName);
                    bookmark.setReportId(reportId);
                    bookmark.setReportBookmarkId(bookmarkId);
                    bookmark.setBookmarkState(bookmarkState);
                    bookmark.setModifiedByUserId(userId.toString());
                    bookmark.setType(type);
                    return bookmark;
                });
    }

    @Override
    public CompletableFuture<Void> deleteBookmark(UUID reportId, UUID bookmarkId, UUID userId) {
        return bookmarkRepository.deleteBookmark(reportId, bookmarkId, userId);
    }
}
