package com.visa.Embed.Interface;
import org.springframework.stereotype.Repository;

import com.visa.Embed.Model.ReportSubscriptionGet;
import com.visa.Embed.Model.ReportSubscriptionPostVisual;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Interface for defining the functionality for report service.
 * 
 * @author MAQ Software
 * @since 17/1/2023
 * 
 * Revision History:
 * MAQ Software - 1/19/2023  - Updated name of model used
 * MAQ Software - 10/16/2023 - Updated methods to be async
 * MAQ Software - 12/2/2024  - Added for users subscription
 * MAQ Software - 16/06/2025 - Visual Exports with RLS and Large Exports
 */
@Repository
public interface IReportSubscriptionRepository {

    /**
     * Method to get all the report subscriptions related to userId.
     *
     * @param createdByUserId CreatedByUserId of type UUID
     * @param reportId ReportId of type UUID
     * @return CompletableFuture containing List of report subscription
     */
    CompletableFuture<List<ReportSubscriptionGet>> getReportSubscription(UUID createdByUserId, UUID reportId);

    /**
     * Method to get report subscription.
     *
     * @param reportSubscriptionId Report subscription id of type UUID
     * @return CompletableFuture containing report subscription
     */
    CompletableFuture<ReportSubscriptionGet> getReportSubscription(UUID reportSubscriptionId);

    /**
     * Method to create a report subscription.
     *
     * @param subscriptionData Object of type ReportSubscriptionPost
     * @param createdByUserId CreatedByUserId of type UUID
     * @param createdByUserName createdByUserName of type string
     * @param reportId ReportId of type UUID
     * @param visualSubscriptionDAXQuery DAX query for the subscription
     * @return CompletableFuture containing created subscription id as string
     */
    CompletableFuture<String> createReportSubscription(
            ReportSubscriptionPostVisual subscriptionData,
            UUID createdByUserId,
            String createdByUserName,
            UUID reportId,
            String visualSubscriptionDAXQuery);

    /**
     * Method to get report subscription.
     *
     * @param createdByUserId CreatedByUserId of type UUID
     * @return CompletableFuture containing List of report subscription
     */
    CompletableFuture<List<ReportSubscriptionGet>> getReportSubscriptionForUser(UUID createdByUserId);

    /**
     * Method to update the report subscription.
     *
     * @param reportSubscription Object of type ReportSubscriptionPost
     * @param reportSubscriptionId ReportSubscriptionId of type UUID
     * @param createdByUserId CreatedByUserId of type UUID
     * @param createdByUserName createdByUserName of type string
     * @param reportId ReportId of type UUID
     * @param visualSubscriptionDAXQuery DAX query for the subscription
     * @return CompletableFuture representing completion of update
     */
    CompletableFuture<Void> updateReportSubscription(
            ReportSubscriptionPostVisual reportSubscription,
            UUID reportSubscriptionId,
            UUID createdByUserId,
            String createdByUserName,
            UUID reportId,
            String visualSubscriptionDAXQuery);

    /**
     * Method to delete report subscription.
     *
     * @param reportSubscriptionId Report subscription id of type UUID
     * @param createdByUserId CreatedByUserId of type UUID
     * @param reportId ReportId of type UUID
     * @return CompletableFuture representing completion of deletion
     */
    CompletableFuture<Void> deleteReportSubscription(
            UUID reportSubscriptionId,
            UUID createdByUserId,
            UUID reportId);

    /**
     * Retrieves the Row-Level Security (RLS) roles assigned to the specified user for a given dataset.
     *
     * @param userId The unique identifier of the user
     * @param tenantId The unique identifier of the tenant
     * @param assetId The unique identifier of the dataset (asset)
     * @return CompletableFuture containing list of RLS role names assigned to the user
     */
    CompletableFuture<List<String>> getUserDatasetRLSRoles(
            UUID userId,
            UUID tenantId,
            UUID assetId);

    /**
     * Method to execute the DMV query on the semantic model and return the results.
     *
     * @param query The DMV query to execute
     * @param tenantId The unique identifier of the tenant
     * @param datasetName The name of the dataset on which to execute the query
     * @return CompletableFuture containing list of strings representing the results
     */
    CompletableFuture<List<String>> getDMVResult(
            String query,
            String tenantId,
            String datasetName);
}