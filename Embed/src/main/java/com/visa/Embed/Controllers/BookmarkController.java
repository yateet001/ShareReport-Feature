package com.visa.Embed.Controllers;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.visa.Embed.Model.*;
import com.visa.Embed.Interface.IBookmarkService;
import com.visa.Embed.Interface.IUtilityService;
import com.visa.Embed.Interface.ICustomTelemetry;
import com.visa.Embed.Common.MessageConstants;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/reports/{reportId}/bookmarks")
public class BookmarkController {

    private final IBookmarkService bookmarkService;
    private final IUtilityService utilityService;
    private final ICustomTelemetry telemetry;
    private final ObjectMapper objectMapper;

    @Autowired
    public BookmarkController(IBookmarkService bookmarkService,
                              IUtilityService utilityService,
                              ICustomTelemetry telemetry,
                              ObjectMapper objectMapper) {
        this.bookmarkService = bookmarkService;
        this.utilityService = utilityService;
        this.telemetry = telemetry;
        this.objectMapper = objectMapper;
    }

    @GetMapping
    public ResponseEntity<CompletableFuture<List<Bookmark>>> getBookmarks(@PathVariable UUID reportId) {
        try {
            String userId = utilityService.getUserId();
            CompletableFuture<List<Bookmark>> bookmarksFuture = bookmarkService.getBookmarks(reportId, UUID.fromString(userId));
            
            // Safely extract the list for telemetry (non-blocking alternative shown below)
            List<Bookmark> bookmarks = bookmarksFuture.join();
            
            telemetry.trackTrace(MessageConstants.GET_REPORT_BOOKMARKS,
                    MessageConstants.GET_REPORT_BOOKMARKS_MESSAGE,
                    null,
                    null, /* ParentId equivalent if needed(The ParentId comes from RequestTelemetry().Id, which is specific to Application Insights in ASP.NET. 
                    In Java Spring Boot, there isn’t a direct equivalent built-in. That’s why I initially set it to null.
                    If you want an equivalent, you can generate or pass a request/trace ID yourself, e.g., via a request header, or use a UUID for the current request:)*/
                    objectMapper.writeValueAsString(new BookmarkCount(bookmarks.size())),
                    userId.toString());
            return ResponseEntity.ok(bookmarksFuture);
        } catch (Exception ex) {
            return ResponseEntity.status(500).body(null);
        }
    }

    @GetMapping("/{bookmarkId}")
    public ResponseEntity<CompletableFuture<Bookmark>> getBookmark(@PathVariable UUID reportId,
                                                @PathVariable UUID bookmarkId) {
        try {
            String userId = utilityService.getUserId();
            CompletableFuture<Bookmark> bookmark = bookmarkService.getBookmark(reportId, bookmarkId, UUID.fromString(userId));
            telemetry.trackTrace(MessageConstants.GET_REPORT_BOOKMARK,
                    MessageConstants.GET_REPORT_BOOKMARK_MESSAGE,
                    null,
                    null, /* ParentId equivalent if needed(The ParentId comes from RequestTelemetry().Id, which is specific to Application Insights in ASP.NET. 
                    In Java Spring Boot, there isn’t a direct equivalent built-in. That’s why I initially set it to null.
                    If you want an equivalent, you can generate or pass a request/trace ID yourself, e.g., via a request header, or use a UUID for the current request:)*/
                    objectMapper.writeValueAsString(bookmark),
                    userId.toString());
            return ResponseEntity.ok(bookmark);
        } catch (Exception ex) {
            return ResponseEntity.status(500).body(null);
        }
    }

    @PostMapping
    public ResponseEntity<CompletableFuture<Bookmark>> createBookmark(@PathVariable UUID reportId,
                                                   @Valid @RequestBody BookmarkView bookmark) {
        try {
            String userId = utilityService.getUserId();
            CompletableFuture<Bookmark> createdBookmark = bookmarkService.createBookmark(bookmark, reportId,  UUID.fromString(userId));
            telemetry.trackTrace(MessageConstants.POST_REPORT_BOOKMARK,
                    MessageConstants.POST_REPORT_BOOKMARK_MESSAGE,
                    null,
                    null, /* ParentId equivalent if needed(The ParentId comes from RequestTelemetry().Id, which is specific to Application Insights in ASP.NET. 
                    In Java Spring Boot, there isn’t a direct equivalent built-in. That’s why I initially set it to null.
                    If you want an equivalent, you can generate or pass a request/trace ID yourself, e.g., via a request header, or use a UUID for the current request:)*/
                    objectMapper.writeValueAsString(createdBookmark),
                    userId.toString());
            return ResponseEntity.status(201).body(createdBookmark);
        } catch (Exception ex) {
            return ResponseEntity.status(500).body(null);
        }
    }

    @PostMapping("/shareWithSpecificUsers")
    public ResponseEntity<CompletableFuture<SharedBookmarkStatus>> shareBookmarkWithUser(@Valid @RequestBody SharedBookmarkView bookmark) {
        try {
            String userId = utilityService.getUserId();
            CompletableFuture<SharedBookmarkStatus> shared = bookmarkService.shareBookmarkAction(bookmark, UUID.fromString(userId), "Share");
            telemetry.trackTrace(MessageConstants.POST_REPORT_BOOKMARK,
                    MessageConstants.POST_REPORT_BOOKMARK_MESSAGE,
                    null,
                    null, /* ParentId equivalent if needed(The ParentId comes from RequestTelemetry().Id, which is specific to Application Insights in ASP.NET. 
                    In Java Spring Boot, there isn’t a direct equivalent built-in. That’s why I initially set it to null.
                    If you want an equivalent, you can generate or pass a request/trace ID yourself, e.g., via a request header, or use a UUID for the current request:)*/
                    objectMapper.writeValueAsString(shared),
                    userId.toString());
            return ResponseEntity.status(201).body(shared);
        } catch (Exception ex) {
            return ResponseEntity.status(500).body(null);
        }
    }

    @DeleteMapping("/removeSpecificUsers")
    public ResponseEntity<CompletableFuture<SharedBookmarkStatus>> removeUserFromBookmark(@Valid @RequestBody SharedBookmarkView bookmark) {
        try {
            String userId = utilityService.getUserId();
            CompletableFuture<SharedBookmarkStatus> removed = bookmarkService.shareBookmarkAction(bookmark,  UUID.fromString(userId), "Delete");
            telemetry.trackTrace(MessageConstants.POST_REPORT_BOOKMARK,
                    MessageConstants.POST_REPORT_BOOKMARK_MESSAGE,
                    null,
                    null, /* ParentId equivalent if needed(The ParentId comes from RequestTelemetry().Id, which is specific to Application Insights in ASP.NET. 
                    In Java Spring Boot, there isn’t a direct equivalent built-in. That’s why I initially set it to null.
                    If you want an equivalent, you can generate or pass a request/trace ID yourself, e.g., via a request header, or use a UUID for the current request:)*/
                    objectMapper.writeValueAsString(removed),
                    userId.toString());
            return ResponseEntity.ok(removed);
        } catch (Exception ex) {
            return ResponseEntity.status(500).body(null);
        }
    }

    @PutMapping("/{bookmarkId}")
    public ResponseEntity<CompletableFuture<Bookmark>> editBookmark(@PathVariable UUID reportId,
                                                 @PathVariable UUID bookmarkId,
                                                 @Valid @RequestBody UpdateBookmarkModel bookmark) {
        try {
            String userId = utilityService.getUserId();
            CompletableFuture<Bookmark> updatedBookmark = bookmarkService.editBookmark(reportId, bookmarkId, UUID.fromString(userId),
                    bookmark.getBookmarkState(), bookmark.getDisplayName(), bookmark.getType());
            telemetry.trackTrace(MessageConstants.PUT_REPORT_BOOKMARK,
                    MessageConstants.PUT_REPORT_BOOKMARK_MESSAGE,
                    null,
                    null, /* ParentId equivalent if needed(The ParentId comes from RequestTelemetry().Id, which is specific to Application Insights in ASP.NET. 
                    In Java Spring Boot, there isn’t a direct equivalent built-in. That’s why I initially set it to null.
                    If you want an equivalent, you can generate or pass a request/trace ID yourself, e.g., via a request header, or use a UUID for the current request:)*/
                    objectMapper.writeValueAsString(bookmark),
                    userId.toString());
            return ResponseEntity.ok(updatedBookmark);
        } catch (Exception ex) {
            return ResponseEntity.status(500).body(null);
        }
    }

    @DeleteMapping("/{bookmarkId}")
    public ResponseEntity<ResponseModel> deleteBookmark(@PathVariable UUID reportId,
                                                        @PathVariable UUID bookmarkId) {
        try {
            String userId = utilityService.getUserId();
            bookmarkService.deleteBookmark(reportId, bookmarkId,  UUID.fromString(userId));
            telemetry.trackTrace(MessageConstants.DELETE_REPORT_BOOKMARK,
                    MessageConstants.DELETE_REPORT_BOOKMARK_MESSAGE,
                    null,
                    null, /* ParentId equivalent if needed(The ParentId comes from RequestTelemetry().Id, which is specific to Application Insights in ASP.NET. 
                    In Java Spring Boot, there isn’t a direct equivalent built-in. That’s why I initially set it to null.
                    If you want an equivalent, you can generate or pass a request/trace ID yourself, e.g., via a request header, or use a UUID for the current request:)*/
                    objectMapper.writeValueAsString(new DeleteInfo(reportId, bookmarkId)),
                    userId.toString());
            return ResponseEntity.ok(new ResponseModel("Bookmark deleted successfully",200));
        } catch (Exception ex) {
            return ResponseEntity.status(500).body(null);
        }
    }

    // Helper classes for telemetry payloads
    private record BookmarkCount(int count) {}
    private record DeleteInfo(UUID reportId, UUID bookmarkId) {}
}
