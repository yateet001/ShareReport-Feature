package com.visa.Embed.Service;

import com.visa.Embed.Common.CustomTelemetry;
import com.visa.Embed.Interface.IUtilityService;
//import com.fasterxml.jackson.databind.ObjectMapper;
import com.visa.Embed.Common.MessageConstants;
import com.visa.Embed.Interface.IUserDetailService;
import com.visa.Embed.Interface.IAssetService;
import com.visa.Embed.Interface.ITokenManager;
import com.visa.Embed.Interface.IReportSubscriptionRepository;
import com.visa.Embed.Interface.IReportSubscriptionService;
import com.visa.Embed.Model.*;
import com.visa.Embed.Model.ReportSubscriptionGet;
import com.visa.Embed.Model.ReportSubscriptionPost;
//import com.visa.Embed.Model.ResponseModel;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.http.*;
//import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
//import org.springframework.web.client.RestTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicReference;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.URI;
//import java.time.LocalDateTime;
//import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
//import java.util.stream.Collectors;
//import reactor.core.publisher.Mono;


/**
 * Class for report subscription service.
 */
@Service
public class ReportSubscriptionService implements IReportSubscriptionService {
    
    private static final Logger logger = LoggerFactory.getLogger(ReportSubscriptionService.class);
    
    private final IReportSubscriptionRepository reportSubscriptionRepository;
    private final org.springframework.core.env.Environment configuration;
    private final HttpClient httpClient;
    private final IUtilityService utilityService;
    private final IUserDetailService userDetailService;
    private final IAssetService assetService;
    private final CustomTelemetry telemetry;

    @Autowired
    public ReportSubscriptionService(
            IReportSubscriptionRepository reportSubscriptionRepository,
            org.springframework.core.env.Environment configuration,
            ITokenManager tokenManager,
            HttpClient httpClient,
            IUtilityService utilityService,
            IUserDetailService userDetailService,
            IAssetService assetService,
            CustomTelemetry telemetry) {
        this.reportSubscriptionRepository = reportSubscriptionRepository;
        this.configuration = configuration;
        this.httpClient = httpClient;
        this.utilityService = utilityService;
        this.userDetailService = userDetailService;
        this.assetService = assetService;
        this.telemetry = telemetry;
    }

    /**
     * Method to check valid email address.
     */
    public boolean isValidEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            return false;
        }

        try {
            // Simple email validation regex
            String emailPattern = "^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$";
            return email.matches(emailPattern);
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Method to validate time zone.
     */
    public boolean isValidTimezoneFormat(String timezone) {
        String timezonePattern = "^\\(UTC([+-](1[0-2]|0?\\d):[0-5]\\d)\\)(?:\\s+.+)?$";
        try {
            return timezone.matches(timezonePattern);
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Runs DMV (Dynamic Management View) queries to retrieve RLS (Row-Level Security) filter details for each role and populates the subscriptionCreatorRLSfilters list.
     */
    private CompletableFuture<List<List<String>>> runDMVQueriesForRLSfilters(
            List<List<String>> subscriptionCreatorRLSfilters,
            ReportSubscriptionPostVisual reportSubscriptionPostVis,
            List<String> rlsRoles,
            UUID createdByUserId,
            String datasetName) {
        
        List<CompletableFuture<Void>> futures = new ArrayList<>();
        
        for (String role : rlsRoles) {
            telemetry.trackTrace(
                "FetchingRoleId",
                "Fetching RoleId for role '" + role + "'",
                null,
                null,
                "{\"role\":\"" + role + "\"}",
                createdByUserId.toString()
            );
            
            String roleIdQuery = String.format(MessageConstants.ROLE_ID_QUERY, role);
            CompletableFuture<List<String>> roleIdsFuture = reportSubscriptionRepository
                .getDMVResult(roleIdQuery, reportSubscriptionPostVis.getVisualSubscription().getTenantId(), datasetName);
            
            futures.add(roleIdsFuture.thenAccept(roleIdsResultList -> {
                try {
                    telemetry.trackTrace(
                        "FetchingTableIds",
                        "Fetching TableIds for RoleId '" + roleIdsResultList.get(0) + "'",
                        null,
                        null,
                        "{\"roleId\":\"" + roleIdsResultList.get(0) + "\"}",
                        createdByUserId.toString()
                    );
                    
                    String tableIdQuery = String.format(MessageConstants.TABLE_ID_QUERY, roleIdsResultList.get(0));
                    CompletableFuture<List<String>> tableIdsFuture = reportSubscriptionRepository
                        .getDMVResult(tableIdQuery, reportSubscriptionPostVis.getVisualSubscription().getTenantId(), datasetName);
                    
                    tableIdsFuture.thenAccept(tableIdsResultList -> {
                        List<String> currentRoleFilters = new ArrayList<>();
                        
                        for (String tableId : tableIdsResultList) {
                            telemetry.trackTrace(
                                "FetchingTableName",
                                "Fetching TableName for TableId '" + tableId + "'",
                                null,
                                null,
                                "{\"tableId\":\"" + tableId + "\"}",
                                createdByUserId.toString()
                            );
                            
                            String tableNameQuery = String.format(MessageConstants.TABLE_NAME_QUERY, tableId);
                            CompletableFuture<List<String>> tableNamesFuture = reportSubscriptionRepository
                                .getDMVResult(tableNameQuery, reportSubscriptionPostVis.getVisualSubscription().getTenantId(), datasetName);
                            
                            tableNamesFuture.thenAccept(tableNamesResultList -> {
                                currentRoleFilters.add(tableNamesResultList.get(0));
                                
                                telemetry.trackTrace(
                                    "FetchingFilterExpression",
                                    "Fetching FilterExpression for RoleId '" + roleIdsResultList.get(0) + "' and TableId '" + tableId + "'",
                                    null,
                                    null,
                                    "{\"roleId\":\"" + roleIdsResultList.get(0) + "\",\"tableId\":\"" + tableId + "\"}",
                                    createdByUserId.toString()
                                );
                                
                                String filterExpressionQuery = String.format(MessageConstants.FILTER_EXPRESSION_QUERY, roleIdsResultList.get(0), tableId);
                                CompletableFuture<List<String>> filterExpressionFuture = reportSubscriptionRepository
                                    .getDMVResult(filterExpressionQuery, reportSubscriptionPostVis.getVisualSubscription().getTenantId(), datasetName);
                                
                                filterExpressionFuture.thenAccept(filterExpressionResultList -> {
                                    currentRoleFilters.add(filterExpressionResultList.get(0));
                                    subscriptionCreatorRLSfilters.add(new ArrayList<>(currentRoleFilters));
                                    currentRoleFilters.clear();
                                });
                            });
                        }
                    });
                } catch (Exception e) {
                    logger.error("Error processing role: " + role, e);
                }
            }));
        }
        
        return CompletableFuture.allOf(futures.toArray(new CompletableFuture[0]))
            .thenApply(v -> subscriptionCreatorRLSfilters);
    }

    /**
     * Method to create report subscription.
     */
    public CompletableFuture<ReportSubscriptionGet> createReportSubscription(
            ReportSubscriptionPost reportSubscription,
            UUID createdByUserId,
            UUID reportId,
            String userName) {
        
        try {
            // Validate cron schedule
            if (!isValidCronExpression(reportSubscription.getSchedule())) {
                throw new HttpClientErrorException(HttpStatus.BAD_REQUEST,
                		MessageConstants.INVALID_SCHEDULE_CREATE
                );
            }
            
            if (reportSubscription.getSubscriptionName() == null || reportSubscription.getSubscriptionName().trim().isEmpty()) {
                throw new HttpClientErrorException(HttpStatus.BAD_REQUEST,
                		MessageConstants.INVALID_SUBSCRIPTION_NAME );
            }
            
            if (reportSubscription.getSubscribers() == null || reportSubscription.getSubscribers().isEmpty()) {
                throw new HttpClientErrorException( HttpStatus.BAD_REQUEST,
                		MessageConstants.INVALID_SUBSCRIBERS_NAME);
            }
            
            if (!isValidTimezoneFormat(reportSubscription.getTimeZone()) && 
                !reportSubscription.getTimeZone().equals("(UTC) Coordinated Universal Time")) {
                throw new HttpClientErrorException(HttpStatus.BAD_REQUEST,
                		MessageConstants.INVALID_TIMEZONE_FORMAT_CREATE);
            }
            
            return userDetailService.getUserPreferences(createdByUserId)
                .thenCompose(preference -> {
                    UUID tenantId = preference.getDefaultTenant();
                    
                    if (tenantId == null) {
                        throw new HttpClientErrorException(HttpStatus.BAD_REQUEST,
                        		MessageConstants.USER_NOT_ASSIGNED_TO_TENANT);
                    }
                    
                    CompletableFuture<Asset> assetsFuture = assetService.getAssetsFromDb(tenantId, createdByUserId);
                    CompletableFuture<List<AssetModel>> tenantAssetsFuture = assetService.getTenantAssetsFromDb(tenantId);
                    
                    return CompletableFuture.allOf(assetsFuture, tenantAssetsFuture)
                        .thenCompose(v -> {
                            Asset assets = assetsFuture.join();
                            List<AssetModel> tenantAssets = tenantAssetsFuture.join();
                            AtomicReference<ReportsFromDb> selectedReport = new AtomicReference<>(null);
                           //ReportsFromDb selectedReport=null;
                            
                            if (assets != null) {
                            	assets.getReports().forEach(report -> {
                                    if (report.getAssetId().equals(reportId)) {
                                        selectedReport.set(report);
                                    }
                                });
                            	ReportsFromDb reportFound = selectedReport.get();
                                if (reportFound != null && !reportFound.isCanExport()) {
                                    throw new HttpClientErrorException(HttpStatus.FORBIDDEN,
                                    		MessageConstants.NO_EXPORT_ACCESS);
                                }
                            }
                            
                            AssetModel datasetForSelectedReport = null;
                            String datasetName = null;
                            
                            if (selectedReport != null && 
                                !selectedReport.get().getReportType().equals(MessageConstants.PAGINATED_REPORT)) {
                                datasetForSelectedReport = tenantAssets.stream()
                                    .filter(x -> x.getAssetId().equals(UUID.fromString(selectedReport.get().getDatasetId())))
                                    .findFirst()
                                    .orElse(null);
                                datasetName = datasetForSelectedReport != null ? datasetForSelectedReport.getAssetName() : "";
                            }
                            
                            // Validate emails
                            List<String> invalidEmails = new ArrayList<>();
                            for (Subscriber subscriber : reportSubscription.getSubscribers()) {
                                String email = subscriber.getEmail().replace(" ", "");
                                if (!isValidEmail(email)) {
                                    invalidEmails.add(email);
                                }
                            }
                            
                            if (!invalidEmails.isEmpty()) {
                                String invalidEmailsStr = String.join(",", invalidEmails);
                                throw new HttpClientErrorException( HttpStatus.BAD_REQUEST,
                                		invalidEmailsStr + MessageConstants.INVALID_EMAIL_CREATE);
                            }
                            
                            String tenantName = "";
                            if (reportSubscription.isHasVisualAttachment()) {
                                tenantName = utilityService.getWorkspaceName(tenantId.toString()).join();
                            }
                            
                            ReportSubscriptionPostVisual reportSubscriptionPostVis = new ReportSubscriptionPostVisual();
                            reportSubscriptionPostVis.setSubscriptionName(reportSubscription.getSubscriptionName());
                            reportSubscriptionPostVis.setReportPageName(reportSubscription.getReportPageName());
                            reportSubscriptionPostVis.setSubject(reportSubscription.getSubject());
                            reportSubscriptionPostVis.setContent(reportSubscription.getContent());
                            reportSubscriptionPostVis.setSubscribers(reportSubscription.getSubscribers());
                            reportSubscriptionPostVis.setStartDateTime(reportSubscription.getStartDateTime());
                            reportSubscriptionPostVis.setEndDateTime(reportSubscription.getEndDateTime());
                            reportSubscriptionPostVis.setTimeZone(reportSubscription.getTimeZone());
                            reportSubscriptionPostVis.setSchedule(reportSubscription.getSchedule());
                            reportSubscriptionPostVis.setBookmarkState(reportSubscription.getBookmarkState());
                            reportSubscriptionPostVis.setActive(reportSubscription.isActive());
                            reportSubscriptionPostVis.setHasAttachment(reportSubscription.isHasAttachment());
                            reportSubscriptionPostVis.setHasVisualAttachment(reportSubscription.isHasVisualAttachment());
                            reportSubscriptionPostVis.setReportParameter(reportSubscription.getReportParameter());
                            
                            if (reportSubscription.isHasVisualAttachment()) {
                                VisualSubscriptionModelExtended visualSubscription = new VisualSubscriptionModelExtended(
                                    reportSubscription.getVisualSubscription(), 
                                    tenantName, 
                                    tenantId.toString(), 
                                    datasetName
                                );
                                reportSubscriptionPostVis.setVisualSubscription(visualSubscription);
                            }
                            
                            reportSubscriptionPostVis.setRecipientSpecific(reportSubscription.isRecipientSpecific());
                            reportSubscriptionPostVis.setExportFormat(reportSubscription.getExportFormat());
                            
                            String visualSubscriptionDAXQuery = "";
                            
                            if (reportSubscription.isHasVisualAttachment()) {
                                telemetry.trackTrace(
                                    "ReportSubscriptionDAXGenerationStarted",
                                    "Started DAX generation for visual subscription.",
                                    null,
                                    null,
                                    "{\"createdByUserId\":\"" + createdByUserId + "\",\"reportId\":\"" + reportId + "\",\"userName\":\"" + userName + "\",\"hasVisualAttachment\":" + reportSubscription.isHasVisualAttachment() + ",\"exportFormat\":\"" + reportSubscription.getExportFormat() + "\"}",
                                    createdByUserId.toString()
                                );
                                
                                List<String> rlsRoles = new ArrayList<>();
                                List<List<String>> subscriptionCreatorRLSfilters = new ArrayList<>();
                                boolean isOwner = false;
                                
                                if (datasetForSelectedReport != null &&
                                    datasetForSelectedReport.getIsEffectiveIdentityRolesRequired() &&
                                    (reportSubscription.getExportFormat().equals("csv") || reportSubscription.getExportFormat().equals("xlsx"))) {
                                    
                                    telemetry.trackTrace(
                                        "FetchingRLSRoles",
                                        "Fetching RLS roles for user " + createdByUserId + " on tenant " + reportSubscriptionPostVis.getVisualSubscription().getTenantId() + " and dataset " + reportSubscriptionPostVis.getVisualSubscription().getDatasetId(),
                                        null,
                                        null,
                                        "{\"createdByUserId\":\"" + createdByUserId + "\",\"tenantId\":\"" + reportSubscriptionPostVis.getVisualSubscription().getTenantId() + "\",\"datasetId\":\"" + reportSubscriptionPostVis.getVisualSubscription().getDatasetId() + "\"}",
                                        createdByUserId.toString()
                                    );
                                    
                                    rlsRoles = reportSubscriptionRepository.getUserDatasetRLSRoles(
                                        createdByUserId,
                                        UUID.fromString(reportSubscriptionPostVis.getVisualSubscription().getTenantId()),
                                        UUID.fromString(reportSubscriptionPostVis.getVisualSubscription().getDatasetId())
                                    ).join();
                                    
                                    for (String role : rlsRoles) {
                                        if (role.equalsIgnoreCase(MessageConstants.EmbedFAST_MASTER_ROLE)) {
                                            isOwner = true;
                                            break;
                                        }
                                    }
                                    
                                    if (!isOwner) {
                                        subscriptionCreatorRLSfilters = runDMVQueriesForRLSfilters(
                                            subscriptionCreatorRLSfilters,
                                            reportSubscriptionPostVis,
                                            rlsRoles,
                                            createdByUserId,
                                            datasetName
                                        ).join();
                                        
                                        List<String> rlsClauses = new ArrayList<>();
                                        if (subscriptionCreatorRLSfilters != null) {
                                            for (List<String> filterDetail : subscriptionCreatorRLSfilters) {
                                                if (filterDetail != null && filterDetail.size() == 2) {
                                                    String tableName = filterDetail.get(0);
                                                    String daxCondition = filterDetail.get(1);
                                                    String safeTableName = tableName.replace("'", "''");
                                                    rlsClauses.add("FILTER('" + safeTableName + "', " + daxCondition + ")");
                                                }
                                            }
                                        }
                                        
                                        String filterExpressionString = String.join(", ", rlsClauses);
                                        visualSubscriptionDAXQuery = generateDAXQuery(reportSubscriptionPostVis.getVisualSubscription(), true);
                                        visualSubscriptionDAXQuery = visualSubscriptionDAXQuery.replace("STRINGTOREPLACETOAPPLYRLSFILTERS", filterExpressionString);
                                        visualSubscriptionDAXQuery = visualSubscriptionDAXQuery.replace("USERPRINCIPALNAME()", "\"" + userName + "\"");
                                    } else {
                                        visualSubscriptionDAXQuery = generateDAXQuery(reportSubscriptionPostVis.getVisualSubscription(), false);
                                    }
                                } else {
                                    visualSubscriptionDAXQuery = generateDAXQuery(reportSubscriptionPostVis.getVisualSubscription(), false);
                                }
                                
                                boolean validateDAX = false;
                                String testQuery = wrapSummarizeColumnsWithTopN(visualSubscriptionDAXQuery, 1);
                                
                                validateDAX = validateDAXQueryRLS(testQuery, reportSubscriptionPostVis.getVisualSubscription().getTenantId(), datasetName).join();
                                
                                if (!validateDAX) {
                                    logger.error("DAX validation failed for user {}, report {}, DAX: {}", createdByUserId, reportId, testQuery);
                                    telemetry.trackTrace(
                                        "ReportSubscriptionDAXValidationFailed",
                                        "DAX validation failed for visual subscription.",
                                        null,
                                        null,
                                        "{\"createdByUserId\":\"" + createdByUserId + "\",\"reportId\":\"" + reportId + "\",\"userName\":\"" + userName + "\",\"testQuery\":\"" + testQuery + "\"}",
                                        createdByUserId.toString()
                                    );
                                    throw new HttpClientErrorException(HttpStatus.BAD_REQUEST,
                                    		MessageConstants.INVALID_DAX_QUERY);
                                }
                                
                                telemetry.trackTrace(
                                    "ReportSubscriptionDAXGenerationCompleted",
                                    "DAX generation and validation completed for visual subscription.",
                                    null,
                                    null,
                                    "{\"createdByUserId\":\"" + createdByUserId + "\",\"reportId\":\"" + reportId + "\",\"userName\":\"" + userName + "\",\"visualSubscriptionDAXQuery\":\"" + visualSubscriptionDAXQuery + "\"}",
                                    createdByUserId.toString()
                                );
                            }
                            
                            String reportSubscriptionId = reportSubscriptionRepository.createReportSubscription(
                                reportSubscriptionPostVis, createdByUserId, userName, reportId, visualSubscriptionDAXQuery
                            ).join();
                            
                            ReportSubscriptionGet result = new ReportSubscriptionGet();
                            result.setReportSubscriptionId(UUID.fromString(reportSubscriptionId));
                            result.setBookmarkState(reportSubscriptionPostVis.getBookmarkState());
                            result.setContent(reportSubscriptionPostVis.getContent());
                            result.setCreatedByUserEmail(userName);
                            result.setCreatedByUserId(createdByUserId);
                            result.setActive(reportSubscriptionPostVis.isActive());
                            result.setReportId(reportId);
                            result.setReportPageName(reportSubscriptionPostVis.getReportPageName());
                            result.setSchedule(reportSubscriptionPostVis.getSchedule());
                            result.setSubject(reportSubscriptionPostVis.getSubject());
                            result.setSubscribers(reportSubscriptionPostVis.getSubscribers());
                            result.setSubscriptionName(reportSubscriptionPostVis.getSubscriptionName());
                            result.setStartDateTime(reportSubscriptionPostVis.getStartDateTime());
                            result.setEndDateTime(reportSubscriptionPostVis.getEndDateTime());
                            result.setTimeZone(reportSubscriptionPostVis.getTimeZone());
                            result.setReportParameter(reportSubscriptionPostVis.getReportParameter());
                            result.setHasAttachment(reportSubscriptionPostVis.isHasAttachment());
                            result.setHasVisualAttachment(reportSubscriptionPostVis.isHasVisualAttachment());
                            result.setVisualSubscription(reportSubscriptionPostVis.getVisualSubscription());
                            result.setDaxQuery(visualSubscriptionDAXQuery);
                            result.setRecipientSpecific(reportSubscriptionPostVis.isRecipientSpecific());
                            result.setExportFormat(reportSubscriptionPostVis.getExportFormat());
                            
                            return CompletableFuture.completedFuture(result);
                        });
                });
        } catch (Exception e) {
            return CompletableFuture.failedFuture(e);
        }
    }

    /**
     * Wraps a DAX query containing either a SUMMARIZECOLUMNS or TOPN construct with a TOPN clause limiting the result set to a specified number of rows.
     */
    private static String wrapSummarizeColumnsWithTopN(String daxQuery, int topNValue) {
        if (daxQuery == null || daxQuery.trim().isEmpty()) {
            throw new IllegalArgumentException("Input query cannot be null or empty.");
        }
        
        daxQuery = daxQuery.trim();
        
        // Check if it's already a TOPN query
        Pattern topnPattern = Pattern.compile("(?i)^EVALUATE\\s*TOPN\\s*\\(\\s*(\\d+)\\s*,(.*)\\)$", Pattern.DOTALL);
        Matcher topnMatch = topnPattern.matcher(daxQuery);
        
        if (topnMatch.matches()) {
            String innerQuery = topnMatch.group(2).trim();
            return "EVALUATE\nTOPN(" + topNValue + ", " + innerQuery + ")\n".trim();
        }
        
        // Check if it's a SUMMARIZECOLUMNS query
        Pattern pattern = Pattern.compile("(?i)^EVALUATE\\s*(SUMMARIZECOLUMNS\\s*\\(.*\\))\\s*$", Pattern.DOTALL);
        Matcher match = pattern.matcher(daxQuery);
        
        if (!match.matches()) {
            throw new IllegalArgumentException("Input query is not in the expected 'EVALUATE SUMMARIZECOLUMNS(...)' or TOPN format.");
        }
        
        String summarizeColumnsPart = match.group(1).trim();
        
        return "EVALUATE\nVAR BaseTable =\n    " + summarizeColumnsPart + "\nVAR TopNTable =\n    TOPN(" + topNValue + ", BaseTable)\nRETURN\n    TopNTable\n".trim();
    }

    /**
     * Method to fetch all the available subscription details for a user (current user) from Database
     */
    public CompletableFuture<List<ReportSubscriptionGet>> getReportSubscription(UUID createdByUserId, UUID reportId) {
        return reportSubscriptionRepository.getReportSubscription(createdByUserId, reportId);
    }

    /**
     * Method to update an existing subscription.
     */
    public CompletableFuture<Void> updateReportSubscription(
            ReportSubscriptionPost reportSubscription,
            UUID reportSubscriptionId,
            UUID createdByUserId,
            UUID reportId,
            String userName) {
        
        // Similar implementation to createReportSubscription but for update
        // This is a simplified version - you'll need to implement the full logic
        return CompletableFuture.runAsync(() -> {
            // Implementation here
        });
    }

    /**
     * Method to delete a report subscription.
     */
    public CompletableFuture<Void> deleteReportSubscription(UUID reportSubscriptionId, UUID createdByUserId, UUID reportId) {
        return reportSubscriptionRepository.deleteReportSubscription(reportSubscriptionId, createdByUserId, reportId);
    }

    /**
     * Method to Trigger report subscription email.
     */
    public CompletableFuture<Void> sendEmailTrigger(UUID reportSubscriptionId) {
        return reportSubscriptionRepository.getReportSubscription(reportSubscriptionId)
            .thenCompose(reportSubscription -> {
                try {
                    String url = configuration.getProperty(configuration.getProperty("SEND_EMAIL_NOW_FUNCTION_URL")) + 
                                configuration.getProperty("APP_KEY");
                    
                    HttpRequest request = HttpRequest.newBuilder()
                        .uri(URI.create(url))
                        .header("Accept", "application/json")
                        .POST(HttpRequest.BodyPublishers.ofString(convertToJson(reportSubscription)))
                        .build();
                    
                    return httpClient.sendAsync(request, HttpResponse.BodyHandlers.ofString())
                        .thenAccept(response -> {
                            if (response.statusCode() != 200) {
                                throw new HttpClientErrorException(HttpStatus.valueOf(response.statusCode()),
                                		MessageConstants.TRIGGER_REPORT_SUBSCRIPTION_FUNCTION_FAILED_MESSAGE+ 
                                        " | Response body: " + response.body() 
                                    );
                            }
                        });
                } catch (Exception e) {
                    return CompletableFuture.failedFuture(e);
                }
            });
    }

    /**
     * Generates a DAX query string based on the provided reportSubscription and the RLS (Row-Level Security) setting.
     */
    public String generateDAXQuery(VisualSubscriptionModelExtended reportSubscription, boolean isRLSEnabled) {
        // This is a simplified version - you'll need to implement the full DAX generation logic
        // based on your specific requirements
        StringBuilder daxQuery = new StringBuilder("SUMMARIZECOLUMNS(");
        
        // Add columns, filters, and measures logic here
        // This is a placeholder - implement the full logic as needed
        
        daxQuery.append(")");
        
        if (isRLSEnabled) {
            daxQuery.insert(0, "EVALUATE ");
        } else {
            daxQuery.insert(0, "EVALUATE ");
        }
        
        return daxQuery.toString();
    }

    /**
     * Validates a DAX query by executing it using the appropriate client to ensure it is syntactically and semantically correct for the specified dataset.
     */
    public CompletableFuture<Boolean> validateDAXQueryRLS(String daxQuery, String tenantId, String datasetName) {
        return CompletableFuture.supplyAsync(() -> {
            try {
                // Implement DAX validation logic here
                // This might involve calling an external service or using a DAX validation library
                return true;
            } catch (Exception e) {
                logger.error("Error validating DAX query", e);
                return false;
            }
        });
    }

    /*
     * Method to fetch all the available subscription details for a user (current user) from Database
     */
    public CompletableFuture<List<ReportSubscriptionGet>> getReportSubscriptionForUser(UUID createdByUserId) {
        return reportSubscriptionRepository.getReportSubscriptionForUser(createdByUserId);
    }

    // Helper methods
    private boolean isValidCronExpression(String cronExpression) {
        String cronRegex = "^(\\S+\\s+){4}\\S+$"; // basic 5-part cron
        return cronExpression != null && cronExpression.matches(cronRegex);
    }

    private String convertToJson(Object obj) {
        // Implement JSON conversion logic here
        // You might want to use Jackson or Gson
        return "{}"; // Placeholder
    }
}
