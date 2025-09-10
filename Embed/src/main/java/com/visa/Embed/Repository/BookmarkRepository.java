package com.visa.Embed.Repository;

import com.visa.Embed.Common.SQLConstants;
import com.visa.Embed.Interface.IBookmarkRepository;
import com.visa.Embed.Interface.*;
import com.visa.Embed.Model.*;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

/**
 * Repository for storing and retrieving bookmark data.
 */
@Repository
public class BookmarkRepository implements IBookmarkRepository {

    private final IExecuteProcedure executeProcedure;

    public BookmarkRepository(IExecuteProcedure executeProcedure) {
        this.executeProcedure = executeProcedure;
    }

    @Override
    public CompletableFuture<List<Bookmark>> getBookmarks(UUID reportId, UUID userId) {
        return executeProcedure.executeReadProcedure(buildParamsForSelect(reportId, userId), SQLConstants.BOOKMARK_SP)
                .thenApply(result -> result.stream().map(dr -> {
                    Bookmark bookmark = new Bookmark();
                    bookmark.setReportBookmarkId(UUID.fromString((String) dr.get("ReportBookmarkId")));
                    bookmark.setReportId(UUID.fromString((String) dr.get("ReportId")));
                    bookmark.setBookmarkState((String) dr.get("BookmarkState"));
                    bookmark.setDisplayName((String) dr.get("DisplayName"));
                    bookmark.setModifiedByUserId((String) dr.get("ModifiedByUserId"));
                    bookmark.setType(BookmarkType.valueOf((String) dr.get("Type")));
                    return bookmark;
                }).collect(Collectors.toList()));
    }

    @Override
    public CompletableFuture<Bookmark> getBookmark(UUID reportId, UUID bookmarkId, UUID userId) {
        Map<String, Object> parameters = new HashMap<>();
        parameters.put(SQLConstants.REPORT_ID, reportId.toString());
        parameters.put(SQLConstants.MODIFIED_BY_USER_ID, userId.toString());
        parameters.put(SQLConstants.REPORT_BOOKMARK_ID, bookmarkId.toString());
        parameters.put(SQLConstants.STATEMENT_TYPE, SQLConstants.SELECT);

        return executeProcedure.executeReadProcedure(parameters, SQLConstants.BOOKMARK_SP)
                .thenApply(result -> {
                    if (result.isEmpty()) {
                        throw new RuntimeException("No user can view bookmark");
                    }
                    Map<String, Object> dr = result.get(0);
                    Bookmark bookmark = new Bookmark();
                    bookmark.setReportBookmarkId(UUID.fromString((String) dr.get("ReportBookmarkId")));
                    bookmark.setReportId(UUID.fromString((String) dr.get("ReportId")));
                    bookmark.setBookmarkState((String) dr.get("BookmarkState"));
                    bookmark.setDisplayName((String) dr.get("DisplayName"));
                    bookmark.setModifiedByUserId((String) dr.get("ModifiedByUserId"));
                    bookmark.setType(BookmarkType.valueOf((String) dr.get("Type")));
                    return bookmark;
                });
    }

    @Override
    public CompletableFuture<String> createBookmark(BookmarkView newBookmark, UUID reportId, UUID userId) {
        Map<String, Object> parameters = new HashMap<>();
        parameters.put(SQLConstants.BOOKMARK_STATE, newBookmark.getBookmarkState());
        parameters.put(SQLConstants.REPORT_DISPLAY_NAME, newBookmark.getDisplayName());
        parameters.put(SQLConstants.REPORT_BOOKMARK_TYPE, newBookmark.getType().name());
        parameters.put(SQLConstants.REPORT_ID, reportId.toString());
        parameters.put(SQLConstants.MODIFIED_BY_USER_ID, userId.toString());
        parameters.put(SQLConstants.STATEMENT_TYPE, SQLConstants.INSERT);

        return executeProcedure.executeOutputWriteProcedure(parameters, SQLConstants.BOOKMARK_SP);
    }

    @Override
    public CompletableFuture<List<String>> shareBookmarkAction(SharedBookmarkView sharedBookmark, UUID userId, String actionType) {
        List<CompletableFuture<String>> futures = new ArrayList<>();

        for (String user : sharedBookmark.getShareWithUsers()) {
            Map<String, Object> parameters = new HashMap<>();
            parameters.put(SQLConstants.REPORT_BOOKMARK_ID, sharedBookmark.getReportBookmarkId());
            parameters.put(SQLConstants.REPORT_ID, sharedBookmark.getReportId());
            parameters.put(SQLConstants.MODIFIED_BY_USER_ID, userId.toString());
            parameters.put(SQLConstants.STATEMENT_TYPE, actionType.equals("Share") ? SQLConstants.INSERT : SQLConstants.DELETE);
            parameters.put(SQLConstants.SHARE_WITH_USER, user);

            futures.add(executeProcedure.executeOutputWriteProcedure(parameters, SQLConstants.SHARE_WITH_BOOKMARK_SP));
        }

        return CompletableFuture.allOf(futures.toArray(new CompletableFuture[0]))
                .thenApply(v -> futures.stream().map(CompletableFuture::join).collect(Collectors.toList()));
    }

    @Override
    public CompletableFuture<List<String>> getBookmarkUsers(UUID reportId, UUID reportBookmarkId, UUID userId) {
        Map<String, Object> parameters = new HashMap<>();
        parameters.put(SQLConstants.REPORT_ID, reportId.toString());
        parameters.put(SQLConstants.MODIFIED_BY_USER_ID, userId.toString());
        parameters.put(SQLConstants.REPORT_BOOKMARK_ID, reportBookmarkId.toString());
        parameters.put(SQLConstants.STATEMENT_TYPE, SQLConstants.SELECT);

        return executeProcedure.executeReadProcedure(parameters, SQLConstants.SHARE_WITH_BOOKMARK_SP)
                .thenApply(result -> result.stream().map(dr -> dr.get("User").toString()).collect(Collectors.toList()));
    }

    @Override
    public CompletableFuture<Void> editExistingBookmark(UUID reportId, UUID bookmarkId, UUID userId, String bookmarkState, String displayName, BookmarkType type) {
        Map<String, Object> parameters = new HashMap<>();
        parameters.put(SQLConstants.REPORT_ID, reportId.toString());
        parameters.put(SQLConstants.MODIFIED_BY_USER_ID, userId.toString());
        parameters.put(SQLConstants.REPORT_BOOKMARK_ID, bookmarkId.toString());
        parameters.put(SQLConstants.BOOKMARK_STATE, bookmarkState);
        parameters.put(SQLConstants.REPORT_DISPLAY_NAME, displayName);
        parameters.put(SQLConstants.REPORT_BOOKMARK_TYPE, type.name());
        parameters.put(SQLConstants.STATEMENT_TYPE, SQLConstants.UPDATE);

        return executeProcedure.executeWriteProcedure(parameters, SQLConstants.BOOKMARK_SP).thenApply(result -> null);
    }

    @Override
    public CompletableFuture<Void> deleteBookmark(UUID reportId, UUID bookmarkId, UUID userId) {
        Map<String, Object> parameters = new HashMap<>();
        parameters.put(SQLConstants.REPORT_ID, reportId.toString());
        parameters.put(SQLConstants.MODIFIED_BY_USER_ID, userId.toString());
        parameters.put(SQLConstants.REPORT_BOOKMARK_ID, bookmarkId.toString());
        parameters.put(SQLConstants.STATEMENT_TYPE, SQLConstants.DELETE);

        return executeProcedure.executeWriteProcedure(parameters, SQLConstants.BOOKMARK_SP).thenApply(result -> null);
    }

    // Helper method
    private Map<String, Object> buildParamsForSelect(UUID reportId, UUID userId) {
        Map<String, Object> parameters = new HashMap<>();
        parameters.put(SQLConstants.REPORT_ID, reportId.toString());
        parameters.put(SQLConstants.MODIFIED_BY_USER_ID, userId.toString());
        parameters.put(SQLConstants.STATEMENT_TYPE, SQLConstants.SELECT);
        return parameters;
    }
}
