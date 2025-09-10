package com.visa.Embed.Interface;

import com.visa.Embed.Model.*;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Interface for defining the functionality for report subscription service.
 */
public interface IReportSubscriptionService {

    /**
     * Method to get report subscription.
     *
     * @param createdByUserId CreatedByUserId of type UUID
     * @param reportId        ReportId of type UUID
     * @return List of report subscription
     */
    CompletableFuture<List<ReportSubscriptionGet>> getReportSubscription(UUID createdByUserId, UUID reportId);

    /**
     * Method to create report subscription.
     *
     * @param reportSubscription Report subscription of type ReportSubscriptionPost
     * @param createdByUserId    CreatedByUserId of type UUID
     * @param reportId           ReportId of type UUID
     * @param userName           UserName who created report
     * @return ReportSubscriptionGet
     */
    CompletableFuture<ReportSubscriptionGet> createReportSubscription(
            ReportSubscriptionPost reportSubscription,
            UUID createdByUserId,
            UUID reportId,
            String userName);

    /**
     * Method to get report subscription for a user.
     *
     * @param createdByUserId CreatedByUserId of type UUID
     * @return List of report subscription
     */
    CompletableFuture<List<ReportSubscriptionGet>> getReportSubscriptionForUser(UUID createdByUserId);

    /**
     * Method to update a report subscription.
     *
     * @param reportSubscription ReportSubscriptionPost
     * @param reportSubscriptionId ReportSubscriptionId of type UUID
     * @param createdByUserId    CreatedByUserId of type UUID
     * @param reportId           ReportId of type UUID
     * @param userName           UserName who created report
     * @return CompletableFuture<Void>
     */
    CompletableFuture<Void> updateReportSubscription(
            ReportSubscriptionPost reportSubscription,
            UUID reportSubscriptionId,
            UUID createdByUserId,
            UUID reportId,
            String userName);

    /**
     * Method to delete report subscription.
     *
     * @param reportSubscriptionId ReportSubscriptionId of type UUID
     * @param createdByUserId      CreatedByUserId of type UUID
     * @param reportId             ReportId of type UUID
     * @return CompletableFuture<Void>
     */
    CompletableFuture<Void> deleteReportSubscription(UUID reportSubscriptionId, UUID createdByUserId, UUID reportId);

    /**
     * Method to send report subscription mail.
     *
     * @param reportSubscriptionId ReportSubscriptionId of type UUID
     * @return CompletableFuture<Void>
     */
    CompletableFuture<Void> sendEmailTrigger(UUID reportSubscriptionId);

    /**
     * Method to check valid email address.
     *
     * @param email Email Id of type string
     * @return True/False
     */
    boolean isValidEmail(String email);

    /**
     * Method to validate time zone.
     *
     * @param timezone Time zone of type string
     * @return Boolean value
     */
    boolean isValidTimezoneFormat(String timezone);

    /**
     * Generates a DAX query string for the specified visual subscription,
     * optionally including RLS (Row-Level Security) logic.
     *
     * @param reportSubscription The extended visual subscription model
     * @param isRLSEnabled       Indicates whether RLS is enabled
     * @return The generated DAX query string
     */
    String generateDAXQuery(VisualSubscriptionModelExtended reportSubscription, boolean isRLSEnabled);

    /**
     * Validates a DAX query by executing it using AdomdClient equivalent
     * to ensure it is syntactically and semantically correct.
     *
     * @param daxQuery   The DAX query string to validate
     * @param tenantId   The unique identifier of the tenant
     * @param datasetName The dataset name
     * @return CompletableFuture<Boolean> indicating query validity
     */
    CompletableFuture<Boolean> validateDAXQueryRLS(String daxQuery, String tenantId, String datasetName);
}
