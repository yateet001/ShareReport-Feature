package com.visa.Embed.Interface;

import com.visa.Embed.Model.*;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Interface for defining the functionality for report repository.
 */
public interface IReportRepository {

    /**
     * Method to get all reports from database which have been assigned to user.
     */
    CompletableFuture<List<ReportsFromDb>> getReportsFromDb(UUID tenantId, UUID userId, String type);

    /**
     * Method to clone a report in the same workspace.
     */
    CompletableFuture<Report> cloneReport(IUserDetails user, UUID reportId, UUID tenantId, CloneReportRequest request);

    /**
     * Method to save a report in database created by user with edit, export and view access.
     */
    CompletableFuture<ReportsFromDb> saveReport(UUID tenantId, IUserDetails user, UUID reportId, ReportSaveRequest request);

    /**
     * Method to delete a report from workspace as well as database.
     */
    CompletableFuture<Void> deleteReport(IUserDetails user, UUID reportId, UUID tenantId);

    /**
     * Method to get a report from database.
     */
    CompletableFuture<ReportsFromDb> getReportFromDb(UUID userId, UUID reportId);

    /**
     * Method to get shared reports for the calling user from database.
     */
    CompletableFuture<List<ReportsFromDb>> getSharedReportsFromDb(UUID tenantId, UUID userId);

    /**
     * Method to share a report with another user.
     */
    CompletableFuture<Void> shareReport(IUserDetails user, UUID reportId, UUID tenantId, ShareReportRequest request, UUID targetUserId);

    /**
     * Method to unshare a report with another user.
     */
    CompletableFuture<Void> unshareReport(IUserDetails user, UUID reportId, UUID tenantId, UUID targetUserId);

    /**
     * Method to get the list of users with whom the report is shared.
     */
    CompletableFuture<List<UserModel>> getSharedWith(UUID userId, UUID reportId, UUID tenantId);
}
