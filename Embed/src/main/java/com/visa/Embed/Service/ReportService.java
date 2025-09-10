package com.visa.Embed.Service;

import com.visa.Embed.Interface.IReportService;
import com.visa.Embed.Interface.IReportRepository;
import com.visa.Embed.Model.*;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Class for report service.
 */
public class ReportService implements IReportService {

    private final IReportRepository reportRepository;

    /**
     * Constructor for report service.
     * @param reportRepository An object of a repository class that provides functionality related to report
     */
    public ReportService(IReportRepository reportRepository) {
        this.reportRepository = reportRepository;
    }

    /**
     * Method to get reports from database.
     */
    @Override
    public CompletableFuture<List<ReportsFromDb>> getReportsFromDb(UUID tenantId, UUID userId, String type) {
        return reportRepository.getReportsFromDb(tenantId, userId, type);
    }

    /**
     * Method to add report.
     */
    @Override
    public CompletableFuture<Report> cloneReport(UUID userId, UUID reportId, UUID tenantId, CloneReportRequest request) {
        UserDetails user = new UserDetails(userId);
        return reportRepository.cloneReport(user, reportId, tenantId, request);
    }

    /**
     * Method to save a report.
     */
    @Override
    public CompletableFuture<ReportsFromDb> saveReport(UUID tenantId, UUID userId, UUID reportId, ReportSaveRequest request) {
        UserDetails user = new UserDetails(userId);
        return reportRepository.saveReport(tenantId, user, reportId, request);
    }

    /**
     * Method to delete a report.
     */
    @Override
    public CompletableFuture<Void> deleteReport(UUID userId, UUID reportId, UUID tenantId) {
        UserDetails user = new UserDetails(userId);
        return reportRepository.deleteReport(user, reportId, tenantId);
    }

    /**
     * Method to get report from database.
     */
    @Override
    public CompletableFuture<ReportsFromDb> getReportFromDb(UUID userId, UUID reportId) {
        return reportRepository.getReportFromDb(userId, reportId);
    }

    /**
     * Method to get shared reports for the calling user from database.
     */
    @Override
    public CompletableFuture<List<ReportsFromDb>> getSharedReportsFromDb(UUID tenantId, UUID userId) {
        return reportRepository.getSharedReportsFromDb(tenantId, userId);
    }

    /**
     * Method to share a report with other users.
     */
    @Override
    public CompletableFuture<Void> shareReport(UUID userId, UUID reportId, UUID tenantId, ShareReportRequest request, UUID targetUserId) {
        UserDetails user = new UserDetails(userId);
        return reportRepository.shareReport(user, reportId, tenantId, request, targetUserId);
    }

    /**
     * Method to get list of users with which report is shared.
     */
    @Override
    public CompletableFuture<List<UserModel>> getSharedWith(UUID userId, UUID reportId, UUID tenantId) {
        return reportRepository.getSharedWith(userId, reportId, tenantId);
    }

    /**
     * Method to unshare report with the User.
     */
    @Override
    public CompletableFuture<Void> unshareReport(UUID userId, UUID reportId, UUID tenantId, UUID targetUserId) {
        UserDetails user = new UserDetails(userId);
        return reportRepository.unshareReport(user, reportId, tenantId, targetUserId);
    }
}
