package com.visa.Embed.Controllers;

import com.visa.Embed.Common.*;
import com.visa.Embed.Interface.IUserDetailService;
import com.visa.Embed.Interface.IUtilityService;
import com.visa.Embed.Model.*;
import com.visa.Embed.Interface.ICustomTelemetry;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

/**
 * Controller for user detail.
 */
@RestController
@RequestMapping("/api/v1") // equivalent to [ApiVersion("1.0")]
public class UserDetailController {

    private final IUserDetailService userDetailService;
    private final IUtilityService utilityService;
    private final Logger logger = LoggerFactory.getLogger(UserDetailController.class);
    private final ICustomTelemetry telemetry;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public UserDetailController(
            IUserDetailService userDetailService,
            IUtilityService utilityService,
            ICustomTelemetry telemetry
    ) {
        this.userDetailService = userDetailService;
        this.utilityService = utilityService;
        this.telemetry = telemetry;
    }

    /**
     * Retrieves a list of all users associated with any requested tenant.
     */
    @GetMapping("/userDetail")
    public ResponseEntity<?> getUser() {
        try {
            String userId = utilityService.getUserId();
            UserDetailView userDetail = userDetailService.getUser(UUID.fromString(userId)).get(); // assuming CompletableFuture
            telemetry.trackTrace(
                    MessageConstants.GET_USER_DETAILS,
                    MessageConstants.GET_USER_DETAILS_MESSAGE,
                    null,
                    "RequestTelemetryId", // Replace with actual request trace id (use Spring Sleuth/Tracing)
                    objectMapper.writeValueAsString(userDetail),
                    userId
            );
            return ResponseEntity.ok(userDetail);
        } catch (Exception ex) {
            logger.error(ex.getMessage(), ex);
            if (ex instanceof java.net.http.HttpTimeoutException) {
                return ResponseEntity.status(HttpStatus.REQUEST_TIMEOUT).body(JsonResponseHandler.jsonError(ex));
            }
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(JsonResponseHandler.jsonError(ex));
        }
    }

    /**
     * Updates the preferences of the current user based on the provided User Preferences object.
     */
    @PatchMapping("/users/me/preferences")
    public ResponseEntity<?> updateUserPreference(@Valid @RequestBody UserPreferenceUpdateRequest request) {
        try {
            String userId = utilityService.getUserId();
            UserPreferenceView updatedUserPreference = userDetailService
                    .updateUserPreferences(UUID.fromString(userId), request).get();

            telemetry.trackTrace(
                    MessageConstants.UPDATE_USER_PREFERENCE,
                    MessageConstants.UPDATE_USER_PREFERENCE_MESSAGE,
                    null,
                    "RequestTelemetryId", // Replace with actual request trace id
                    objectMapper.writeValueAsString(updatedUserPreference),
                    userId
            );
            return ResponseEntity.ok(updatedUserPreference);
        } catch (Exception ex) {
            logger.error(ex.getMessage(), ex);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(JsonResponseHandler.jsonError(ex));
        }
    }
}
