package com.visa.Embed.Controllers;

import com.visa.Embed.Common.*;
import com.visa.Embed.Interface.*;
import com.visa.Embed.Model.*;
import com.azure.core.exception.HttpRequestException;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Controller for embed token.
 */
@RestController
@RequestMapping("/api/v1") // equivalent of [ApiVersion("1.0")]
public class EmbedTokenController {

    private final IEmbedConfigService embedConfigService;
    private final IUtilityService utilityService;
    private final IUserDetailService userDetailService;
    private final ICustomTelemetry telemetry;
    private final Logger logger = LoggerFactory.getLogger(EmbedTokenController.class);

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Autowired
    public EmbedTokenController(IEmbedConfigService embedConfigService,
                                IUtilityService utilityService,
                                IUserDetailService userDetailService,
                                ICustomTelemetry telemetry) {
        this.embedConfigService = embedConfigService;
        this.utilityService = utilityService;
        this.userDetailService = userDetailService;
        this.telemetry = telemetry;
    }

    /**
     * Generates an embed token for reports.
     */
    @PostMapping("/reports/generateEmbedToken")
    public ResponseEntity<?> getReportEmbedToken(@Valid @RequestBody EmbedConfigReportRequestBody requestBody) {
        try {
            UUID userId = UUID.fromString(utilityService.getUserId());
            String username = utilityService.getUserEmail();
            CompletableFuture<UserPreference> FuturePreference = userDetailService.getUserPreferences(userId);
            UserPreference preference = FuturePreference.get();
            UUID tenantId = preference.getDefaultTenant();

            CompletableFuture<EmbedTokenResponse> reportDatasetEmbedToken =
                    embedConfigService.getReportEmbedToken(tenantId, userId, requestBody, username);

            telemetry.trackTrace(
                    MessageConstants.POST_REPORT_EMBED_TOKEN,
                    MessageConstants.POST_REPORT_EMBED_TOKEN_MESSAGE,
                    null,
                    null,
                    objectMapper.writeValueAsString(reportDatasetEmbedToken),
                    userId.toString()
            );

            return ResponseEntity.ok(reportDatasetEmbedToken);

        } catch (HttpRequestException ex) {
            logger.error(ex.getMessage(), ex);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(JsonResponseHandler.jsonError(ex));
        } catch (Exception ex) {
            logger.error(ex.getMessage(), ex);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(JsonResponseHandler.jsonError(ex));
        }
    }

    /**
     * Generates an embed token for dashboards.
     */
    @PostMapping("/dashboards/generateEmbedToken")
    public ResponseEntity<?> getDashboardEmbedToken(@Valid @RequestBody DashboardEmbedConfiguration requestBody) {
        try {
            UUID userId = UUID.fromString(utilityService.getUserId());
            CompletableFuture<UserPreference> FuturePreference = userDetailService.getUserPreferences(userId);
            UserPreference preference = FuturePreference.get();
            UUID tenantId = preference.getDefaultTenant();

            CompletableFuture<EmbedToken> dashboardEmbedToken =
                    embedConfigService.getDashboardEmbedToken(tenantId, userId, requestBody.getDashboardId());

            telemetry.trackTrace(
                    MessageConstants.POST_DASHBOARD_EMBED_TOKEN,
                    MessageConstants.POST_DASHBOARD_EMBED_TOKEN_MESSAGE,
                    null,
                    null,
                    objectMapper.writeValueAsString(dashboardEmbedToken),
                    userId.toString()
            );

            return ResponseEntity.ok(dashboardEmbedToken);

        } catch (HttpRequestException ex) {
            logger.error(ex.getMessage(), ex);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(JsonResponseHandler.jsonError(ex));
        } catch (Exception ex) {
            logger.error(ex.getMessage(), ex);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(JsonResponseHandler.jsonError(ex));
        }
    }

    /**
     * Generates an embed token for datasets.
     */
    @PostMapping("/datasets/generateEmbedTokenForCreate")
    public ResponseEntity<?> getDatasetEmbedToken(@Valid @RequestBody DatasetEmbedConfiguration requestBody) {
        try {
            UUID userId = UUID.fromString(utilityService.getUserId());
            String username = utilityService.getUserEmail();
            CompletableFuture<UserPreference> FuturePreference = userDetailService.getUserPreferences(userId);
            UserPreference preference = FuturePreference.get();
            UUID tenantId = preference.getDefaultTenant();

            CompletableFuture<EmbedToken> res = embedConfigService.getDatasetEmbedToken(tenantId, userId, requestBody.getDatasetId(), username);

            telemetry.trackTrace(
                    MessageConstants.POST_REPORT_DATASET_EMBED_TOKEN,
                    MessageConstants.POST_REPORT_DATASET_EMBED_TOKEN_MESSAGE,
                    null,
                    null,
                    objectMapper.writeValueAsString(res),
                    userId.toString()
            );

            return ResponseEntity.ok(res);

        } catch (HttpRequestException ex) {
            logger.error(ex.getMessage(), ex);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(JsonResponseHandler.jsonError(ex));
        } catch (Exception ex) {
            logger.error(ex.getMessage(), ex);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(JsonResponseHandler.jsonError(ex));
        }
    }

    /**
     * Generates an embed token for all assets.
     */
    @PostMapping("/assetsWithEmbedToken")
    public ResponseEntity<?> getAssetsWithEmbedTokenV2() {
        try {
            UUID userId = UUID.fromString(utilityService.getUserId());
            CompletableFuture<UserPreference> FuturePreference = userDetailService.getUserPreferences(userId);
            UserPreference preference = FuturePreference.get();
            UUID tenantId = preference.getDefaultTenant();
            String username = utilityService.getUserEmail();

            CompletableFuture<List<AssetWithEmbedTokenV2>> res = embedConfigService.getAssetsWithEmbedTokenV2(tenantId, userId, username);

            telemetry.trackTrace(
                    MessageConstants.POST_ASSETS_EMBED_TOKEN,
                    MessageConstants.POST_ASSETS_EMBED_TOKEN_MESSAGE,
                    null,
                    null,
                    objectMapper.writeValueAsString(res),
                    userId.toString()
            );

            return ResponseEntity.ok(res);

        } catch (HttpRequestException ex) {
            logger.error(ex.getMessage(), ex);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(JsonResponseHandler.jsonError(ex));
        } catch (Exception ex) {
            logger.error(ex.getMessage(), ex);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(JsonResponseHandler.jsonError(ex));
        }
    }
}
