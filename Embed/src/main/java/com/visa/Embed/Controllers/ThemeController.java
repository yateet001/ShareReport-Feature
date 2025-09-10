package com.visa.Embed.Controllers;

import com.visa.Embed.Model.Theme;
import com.visa.Embed.Common.MessageConstants;
import com.visa.Embed.Interface.ICustomTelemetry;
import com.visa.Embed.Interface.IThemeService;
import com.visa.Embed.Interface.IUtilityService;
import com.visa.Embed.Common.JsonResponseHandler;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
 
/**
 * Controller for theme.
 */
@RestController
@RequestMapping("/tenants/{tenantId}/themes")
public class ThemeController {

    private final Logger logger = LoggerFactory.getLogger(ThemeController.class);
    private final IThemeService themeService;
    private final IUtilityService utilityService;
    private final ICustomTelemetry telemetry;

    /**
     * Constructor for theme controller.
     */
    public ThemeController(IThemeService themeService,
                           IUtilityService utilityService,
                           ICustomTelemetry telemetry) {
        this.themeService = themeService;
        this.utilityService = utilityService;
        this.telemetry = telemetry;
    }

    /**
     * Retrieves a list of available themes for a specific tenant.
     *
     * @param tenantId ID of the tenant for which themes are fetched.
     * @return List of themes.
     */
    @GetMapping
    public ResponseEntity<?> getThemes(@PathVariable UUID tenantId) {
        try {
        	 CompletableFuture<List<Theme>> themes = themeService.getThemes(tenantId);

            telemetry.trackTrace(
                    MessageConstants.GET_THEMES,
                    MessageConstants.GET_THEMES_MESSAGE,
                    null,
                    null, // TODO: Add request ID if available
                    "{\"ThemeCount\": " + ((List<Theme>) themes).size() + "}",
                    utilityService.getUserId()
            );

            return ResponseEntity.ok(themes);

        } catch (Exception ex) {
            logger.error("Error in getThemes: {}", ex.getMessage(), ex);

            if (ex instanceof java.net.http.HttpTimeoutException) {
                return ResponseEntity.status(HttpStatus.REQUEST_TIMEOUT)
                        .body(JsonResponseHandler.jsonError(ex));
            }

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(JsonResponseHandler.jsonError(ex));
        }
    }

    /**
     * Retrieves details of the requested theme for a specific tenant.
     *
     * @param tenantId ID of the tenant.
     * @param themeId ID of the theme.
     * @return Theme details.
     */
    @GetMapping("/{themeId}")
    public ResponseEntity<?> getTheme(@PathVariable UUID tenantId,
                                      @PathVariable UUID themeId) {
        try {
            CompletableFuture<Theme> theme = themeService.getTheme(tenantId, themeId);

            telemetry.trackTrace(
                    MessageConstants.GET_THEME,
                    MessageConstants.GET_THEME_MESSAGE,
                    null,
                    null, // TODO: Add request ID if available
                    "{\"theme\": \"" + theme + "\"}",
                    utilityService.getUserId()
            );

            return ResponseEntity.ok(theme);

        } catch (Exception ex) {
            logger.error("Error in getTheme: {}", ex.getMessage(), ex);

            if (ex instanceof java.util.NoSuchElementException) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(JsonResponseHandler.jsonError(ex));
            }

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(JsonResponseHandler.jsonError(ex));
        }
    }
}