package com.visa.Embed.Interface;

import com.visa.Embed.Model.*;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

public interface IReportService {

    /**
     * Method to get all reports from database which has been assigned to user.
     */
    CompletableFuture<List<ReportsFromDb>> getReportsFromDb(UUID tenantId, UUID userId, String type);

    /**
     * Method to clone a report in same workspace.
     */
    CompletableFuture<Report> cloneReport(UUID userId, UUID reportId, UUID tenantId, CloneReportRequest request);

    /**
     * Method to save a report in database created by user with edit, export and view access.
     */
    CompletableFuture<ReportsFromDb> saveReport(UUID tenantId, UUID userId, UUID reportId, ReportSaveRequest request);

    /**
     * Method to delete a report from workspace as well as database.
     */
    CompletableFuture<Void> deleteReport(UUID userId, UUID reportId, UUID tenantId);

    /**
     * Method to get a report from database.
     */
    CompletableFuture<ReportsFromDb> getReportFromDb(UUID userId, UUID reportId);

    /**
     * Method to get shared reports for calling users from the database.
     */
    CompletableFuture<List<ReportsFromDb>> getSharedReportsFromDb(UUID tenantId, UUID userId);

    /**
     * Method to share a report with other users.
     */
    CompletableFuture<Void> shareReport(UUID userId, UUID reportId, UUID tenantId, ShareReportRequest request, UUID targetUserId);

    /**
     * Method to unshare report with the User.
     */
    CompletableFuture<Void> unshareReport(UUID userId, UUID reportId, UUID tenantId, UUID targetUserId);

    /**
     * Method to get list of users with which report is shared.
     */
    CompletableFuture<List<UserModel>> getSharedWith(UUID userId, UUID reportId, UUID tenantId);
}
