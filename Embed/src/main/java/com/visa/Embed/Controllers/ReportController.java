package com.visa.Embed.Controllers;

import com.visa.Embed.Common.*;
import com.visa.Embed.Interface.*;
import com.visa.Embed.Model.*;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.validation.constraints.NotNull;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.concurrent.CompletableFuture;

/**
 * Controller for Reports
 */
@RestController
@RequestMapping("/reports")
public class ReportController {

    private final IReportService reportService;
    private final IUtilityService utilityService;
    private final ICustomTelemetry telemetry;
    private final IUserDetailService userDetailService;
    private final IEmailSender emailSender;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Autowired
    public ReportController(IReportService reportService,
                            IUtilityService utilityService,
                            ICustomTelemetry telemetry,
                            IUserDetailService userDetailService,
                            IEmailSender emailSender) {
        this.reportService = reportService;
        this.utilityService = utilityService;
        this.telemetry = telemetry;
        this.userDetailService = userDetailService;
        this.emailSender = emailSender;
    }

    /**
     * Get reports list
     */
    @GetMapping
    public ResponseEntity<?> getReports(@RequestParam(defaultValue = "All") ReportTypeEnum type) {
        try {
            String userId = utilityService.getUserId();
            CompletableFuture<UserPreference> FuturePreference = userDetailService.getUserPreferences(UUID.fromString(userId));
            UserPreference preference= FuturePreference.get();
            UUID tenantId = preference.getDefaultTenant();

            CompletableFuture<List<ReportsFromDb>> reports = reportService.getReportsFromDb(tenantId, UUID.fromString(userId), type.toString());
            
            telemetry.trackTrace(MessageConstants.GET_REPORTS,
                    MessageConstants.GET_REPORTS_MESSAGE,
                    null,
                    UUID.randomUUID().toString(), // Equivalent for telemetry Id
                    objectMapper.writeValueAsString(Map.of("ReportCount", reports.get().size())),
                    userId);

            return ResponseEntity.ok(reports);

        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(JsonResponseHandler.jsonError(ex));
        }
    }

    /**
     * Get single report
     */
    @GetMapping("/{reportId}")
    public ResponseEntity<?> getReport(@PathVariable @NotNull UUID reportId) {
        try {
            String userId = utilityService.getUserId();
            CompletableFuture<ReportsFromDb> report = reportService.getReportFromDb(UUID.fromString(userId), reportId);

            telemetry.trackTrace(MessageConstants.GET_REPORT,
                    MessageConstants.GET_REPORT_MESSAGE,
                    null,
                    UUID.randomUUID().toString(),
                    objectMapper.writeValueAsString(report),
                    userId);

            return ResponseEntity.ok(report);

        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(JsonResponseHandler.jsonError(ex));
        }
    }

    /**
     * Clone report
     */
    @PostMapping("/{reportId}")
    public ResponseEntity<?> cloneReport(@PathVariable UUID reportId,
                                         @RequestBody CloneReportRequest cloneRequest) {
        try {
            String userId = utilityService.getUserId();
            CompletableFuture<UserPreference> FuturePreference = userDetailService.getUserPreferences(UUID.fromString(userId));
            UserPreference preference= FuturePreference.get();
            UUID tenantId = preference.getDefaultTenant();

            CompletableFuture<Report> report = reportService.cloneReport(UUID.fromString(userId), reportId, tenantId, cloneRequest);

            telemetry.trackTrace(MessageConstants.POST_REPORT_CLONE,
                    MessageConstants.POST_REPORT_CLONE_MESSAGE,
                    null,
                    UUID.randomUUID().toString(),
                    objectMapper.writeValueAsString(report),
                    userId);

            return ResponseEntity.ok(report);

        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(JsonResponseHandler.jsonError(ex));
        }
    }

    /**
     * Save report
     */
    @PostMapping("/{reportId}/save")
    public ResponseEntity<?> saveReport(@PathVariable UUID reportId,
                                        @RequestBody ReportSaveRequest request) {
        try {
            String userId = utilityService.getUserId();
            CompletableFuture<UserPreference> FuturePreference = userDetailService.getUserPreferences(UUID.fromString(userId));
            UserPreference preference= FuturePreference.get();
            UUID tenantId = preference.getDefaultTenant();

            CompletableFuture<ReportsFromDb> savedReport = reportService.saveReport(tenantId, UUID.fromString(userId), reportId, request);

            telemetry.trackTrace(MessageConstants.POST_REPORT_SAVE,
                    MessageConstants.POST_REPORT_SAVE_MESSAGE,
                    null,
                    UUID.randomUUID().toString(),
                    objectMapper.writeValueAsString(Map.of("ReportId", reportId)),
                    userId);

            return ResponseEntity.status(HttpStatus.CREATED).body(savedReport);

        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(JsonResponseHandler.jsonError(ex));
        }
    }

    /**
     * Delete report
     */
    @DeleteMapping("/{reportId}")
    public ResponseEntity<?> deleteReport(@PathVariable UUID reportId) {
        try {
            String userId = utilityService.getUserId();
            CompletableFuture<UserPreference> FuturePreference = userDetailService.getUserPreferences(UUID.fromString(userId));
            UserPreference preference= FuturePreference.get();
            UUID tenantId = preference.getDefaultTenant();

            reportService.deleteReport(UUID.fromString(userId), reportId, tenantId);

            telemetry.trackTrace(MessageConstants.DELETE_REPORT,
                    MessageConstants.DELETE_REPORT_MESSAGE,
                    null,
                    UUID.randomUUID().toString(),
                    objectMapper.writeValueAsString(Map.of("ReportId", reportId)),
                    userId);

            return ResponseEntity.ok(MessageConstants.REPORT_DELETION_SUCCESS);

        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(JsonResponseHandler.jsonError(ex));
        }
    }

    /**
     * Get shared reports
     */
    @GetMapping("/shared")
    public ResponseEntity<?> getSharedReports() {
        try {
            String userId = utilityService.getUserId();
            CompletableFuture<UserPreference> FuturePreference = userDetailService.getUserPreferences(UUID.fromString(userId));
            UserPreference preference= FuturePreference.get();
            UUID tenantId = preference.getDefaultTenant();

            CompletableFuture<List<ReportsFromDb>> reports = reportService.getSharedReportsFromDb(tenantId, UUID.fromString(userId));

            telemetry.trackTrace(MessageConstants.GET_SHARED_REPORTS,
                    MessageConstants.GET_SHARED_REPORTS_MESSAGE,
                    null,
                    UUID.randomUUID().toString(),
                    objectMapper.writeValueAsString(Map.of("ReportCount", reports.get().size())),
                    userId);

            return ResponseEntity.ok(reports);

        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(JsonResponseHandler.jsonError(ex));
        }
    }

    /**
     * Share report
     */
    @PostMapping("/{reportId}/share")
    public ResponseEntity<?> share(@PathVariable UUID reportId,
                                   @RequestBody ShareReportRequest shareRequest) {
        try {
            String userId = utilityService.getUserId();
            CompletableFuture<UserPreference> FuturePreference = userDetailService.getUserPreferences(UUID.fromString(userId));
            UserPreference preference= FuturePreference.get();
            UUID tenantId = preference.getDefaultTenant();

            for (SharedUser eachUser : shareRequest.getSharedWith()) {
                UUID targetUserId = eachUser.getUserId();
                String targetEmail = eachUser.getEmail();

                reportService.shareReport(UUID.fromString(userId), reportId, tenantId, shareRequest, targetUserId);

                if (shareRequest.isNotifyByEmail()) {
                    CompletableFuture<ReportsFromDb> singleReport = reportService.getReportFromDb(UUID.fromString(userId), reportId);
                    String subject = MessageConstants.SHARE_EMAIL_MESSAGE_SUBJECT;
                    emailSender.sendEmailAsync(targetEmail, subject, singleReport.get().getAssetName(),
                            reportId, tenantId, "share");
                }
            }

            telemetry.trackTrace(MessageConstants.POST_REPORT_SHARE,
                    MessageConstants.POST_REPORT_SHARE_MESSAGE,
                    null,
                    UUID.randomUUID().toString(),
                    objectMapper.writeValueAsString(Map.of("ReportId", reportId)),
                    userId);

            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(JsonResponseHandler.createdResponse(MessageConstants.REPORT_SHARE_SUCCESS));

        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(JsonResponseHandler.jsonError(ex));
        }
    }

    /**
     * Get shared-with users
     */
    @GetMapping("/{reportId}/shared-with")
    public ResponseEntity<?> getSharedWith(@PathVariable UUID reportId) {
        try {
            String userId = utilityService.getUserId();
            CompletableFuture<UserPreference> FuturePreference = userDetailService.getUserPreferences(UUID.fromString(userId));
            UserPreference preference= FuturePreference.get();
            UUID tenantId = preference.getDefaultTenant();

            CompletableFuture<List<UserModel>> userDetails = reportService.getSharedWith(UUID.fromString(userId), reportId, tenantId);

            telemetry.trackTrace(MessageConstants.GET_REPORT_SHARED_WITH,
                    MessageConstants.GET_REPORT_SHARED_WITH_MESSAGE,
                    null,
                    UUID.randomUUID().toString(),
                    objectMapper.writeValueAsString(Map.of("ReportId", reportId)),
                    userId);

            return ResponseEntity.ok(userDetails);

        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(JsonResponseHandler.jsonError(ex));
        }
    }

    /**
     * Unshare report
     */
    @DeleteMapping("/{reportId}/unshare")
    public ResponseEntity<?> unshare(@PathVariable UUID reportId,
                                     @RequestBody UnShareReportRequest unshareRequest) {
        try {
            String userId = utilityService.getUserId();
            CompletableFuture<UserPreference> FuturePreference = userDetailService.getUserPreferences(UUID.fromString(userId));
            UserPreference preference= FuturePreference.get();
            UUID tenantId = preference.getDefaultTenant();

            for (SharedUser eachUser : unshareRequest.getSharedWith()) {
                UUID targetUserId = eachUser.getUserId();
                String targetEmail = eachUser.getEmail();

                reportService.unshareReport(UUID.fromString(userId), reportId, tenantId, targetUserId);

                if (unshareRequest.getNotifyByEmail()) {
                    CompletableFuture<ReportsFromDb> singleReport = reportService.getReportFromDb(UUID.fromString(userId), reportId);
                    String subject = MessageConstants.UNSHARE_EMAIL_MESSAGE_SUBJECT;
                    emailSender.sendEmailAsync(targetEmail, subject, singleReport.get().getAssetName(),
                            reportId, tenantId, "unshare");
                }
            }

            telemetry.trackTrace(MessageConstants.DELETE_REPORT_SHARE,
                    MessageConstants.DELETE_REPORT_UNSHARE_MESSAGE,
                    null,
                    UUID.randomUUID().toString(),
                    objectMapper.writeValueAsString(Map.of("ReportId", reportId)),
                    userId);

            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(JsonResponseHandler.createdResponse(MessageConstants.REPORT_UNSHARE_SUCCESS));

        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(JsonResponseHandler.jsonError(ex));
        }
    }
}
