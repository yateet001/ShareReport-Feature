package com.visa.Embed.Controllers;

import com.visa.Embed.Interface.IReportSubscriptionService;
import com.visa.Embed.Interface.IUtilityService;
import com.visa.Embed.Interface.ICustomTelemetry;
import com.visa.Embed.Model.ReportSubscriptionGet;
import com.visa.Embed.Model.ReportSubscriptionPost;
import com.visa.Embed.Model.ResponseModel;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.visa.Embed.Common.MessageConstants;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
@RequestMapping("/reports/{reportId}/subscriptions")
public class ReportSubscriptionController {
	
	private static final Logger logger = LoggerFactory.getLogger(ReportSubscriptionController.class);

    private final IReportSubscriptionService reportSubscriptionService;
    private final IUtilityService utilityService;
    private final ICustomTelemetry telemetry;
    private final ObjectMapper objectMapper;

    @Autowired
    public ReportSubscriptionController(
            IReportSubscriptionService reportSubscriptionService,
            IUtilityService utilityService,
            ICustomTelemetry telemetry,
            ObjectMapper objectMapper) {
        this.reportSubscriptionService = reportSubscriptionService;
        this.utilityService = utilityService;
        this.telemetry = telemetry;
        this.objectMapper = objectMapper;
    }

    @GetMapping
    public ResponseEntity<CompletableFuture<List<ReportSubscriptionGet>>> getReportSubscription(@PathVariable UUID reportId) {
        try {
            UUID createdByUserId = UUID.fromString(utilityService.getUserId());
            CompletableFuture<List<ReportSubscriptionGet>> subscriptions = reportSubscriptionService.getReportSubscription(createdByUserId, reportId);
            telemetry.trackTrace(MessageConstants.GET_REPORT_SUBSCRIPTION,
            		MessageConstants.GET_REPORT_SUBSCRIPTION_MESSAGE,
            		null,
            		null, 
            		objectMapper.writeValueAsString(subscriptions),
            		createdByUserId.toString());
            return ResponseEntity.ok(subscriptions);
        } catch (Exception ex) {
        	logger.error("Error fetching report subscriptions", ex);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping
    public ResponseEntity<CompletableFuture<ReportSubscriptionGet>> createReportSubscription(
            @PathVariable UUID reportId,
            @RequestBody ReportSubscriptionPost reportSubscription) {
        try {
            UUID createdByUserId = UUID.fromString(utilityService.getUserId());
            CompletableFuture<ReportSubscriptionGet> result = reportSubscriptionService.createReportSubscription(reportSubscription, createdByUserId, reportId, utilityService.getUserEmail());
            telemetry.trackTrace(MessageConstants.POST_REPORT_SUBSCRIPTION,
                    MessageConstants.POST_REPORT_SUBSCRIPTION_MESSAGE,
                    null, // TraceId (optional)
                    null, // ParentId equivalent (optional)
                    objectMapper.writeValueAsString(result),
                    createdByUserId.toString());
            return ResponseEntity.status(HttpStatus.CREATED).body(result);
        } catch (Exception ex) {
        	logger.error("Error creating report subscriptions", ex);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PutMapping("/{reportSubscriptionId}")
    public ResponseEntity<ResponseModel> updateReportSubscription(
            @PathVariable UUID reportId,
            @PathVariable UUID reportSubscriptionId,
            @RequestBody ReportSubscriptionPost reportSubscription) {
        try {
            UUID createdByUserId = UUID.fromString(utilityService.getUserId());
            reportSubscriptionService.updateReportSubscription(reportSubscription, reportSubscriptionId, createdByUserId, reportId, utilityService.getUserEmail());
            telemetry.trackTrace(MessageConstants.PUT_REPORT_SUBSCRIPTION,
                    MessageConstants.PUT_REPORT_SUBSCRIPTION_MESSAGE,
                    null, // TraceId (optional)
                    null, // ParentId equivalent (optional)
                    objectMapper.writeValueAsString(Map.of(
                            "reportSubscription", reportSubscription,
                            "reportSubscriptionId", reportSubscriptionId
                    )),
                    createdByUserId.toString());
            return ResponseEntity.ok(new ResponseModel("Report subscription updated successfully",200));
        } catch (Exception ex) {
        	logger.error("Error updating report subscriptions", ex);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @DeleteMapping("/{reportSubscriptionId}")
    public ResponseEntity<ResponseModel> deleteReportSubscription(
            @PathVariable UUID reportId,
            @PathVariable UUID reportSubscriptionId) {
        try {
            UUID createdByUserId = UUID.fromString(utilityService.getUserId());
            reportSubscriptionService.deleteReportSubscription(reportSubscriptionId, createdByUserId, reportId);
            telemetry.trackTrace(MessageConstants.DELETE_REPORT_SUBSCRIPTION,
                    MessageConstants.DELETE_REPORT_SUBSCRIPTION_MESSAGE,
                    null, // TraceId (optional)
                    null, // ParentId equivalent (optional)
                    objectMapper.writeValueAsString(Map.of("ReportId", reportSubscriptionId)),
                    createdByUserId.toString());
            return ResponseEntity.ok(new ResponseModel("Report subscription deleted successfully",200));
        } catch (Exception ex) {
        	logger.error("Error deleting report subscriptions", ex);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping("/sendemail/{reportSubscriptionId}")
	public ResponseEntity<ResponseModel> sendEmailTrigger(@PathVariable UUID reportSubscriptionId) {
        try {
            UUID triggeredByUserId = UUID.fromString(utilityService.getUserId());
            reportSubscriptionService.sendEmailTrigger(reportSubscriptionId);
            telemetry.trackTrace( MessageConstants.TRIGGER_REPORT_SUBSCRIPTION_FUNCTION,
                    MessageConstants.TRIGGER_REPORT_SUBSCRIPTION_FUNCTION_MESSAGE,
                    null, // TraceId (optional)
                    null, // ParentId equivalent (optional)
                    objectMapper.writeValueAsString(Map.of("ReportSubscriptionId", reportSubscriptionId)),
                    triggeredByUserId.toString());
            return ResponseEntity.ok(new ResponseModel("Email triggered successfully",200));
        } catch (Exception ex) {
        	logger.error("Error sending email report subscriptions", ex);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/userSubscriptions")
    public ResponseEntity<CompletableFuture<List<ReportSubscriptionGet>>> getReportSubscriptionForUser() {
        try {
            UUID createdByUserId = UUID.fromString(utilityService.getUserId());
            CompletableFuture<List<ReportSubscriptionGet>> subscriptions = reportSubscriptionService.getReportSubscriptionForUser(createdByUserId);
            telemetry.trackTrace(MessageConstants.GET_REPORT_SUBSCRIPTION,
                    MessageConstants.GET_REPORT_SUBSCRIPTION_MESSAGE,
                    null, // TraceId
                    null, // ParentId equivalent (optional)
                    objectMapper.writeValueAsString(subscriptions),
                    createdByUserId.toString());
            return ResponseEntity.ok(subscriptions);
        } catch (Exception ex) {
        	logger.error("Error fetching report subscriptions for user", ex);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}
