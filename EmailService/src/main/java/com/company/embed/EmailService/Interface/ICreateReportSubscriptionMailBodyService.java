package com.company.embed.EmailService.Interface;

import com.company.embed.EmailService.Model.MailBody;
import com.company.embed.EmailService.Model.ReportSubscription;
import com.company.embed.EmailService.Model.VisualExportResult;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

public interface ICreateReportSubscriptionMailBodyService {

    /**
     * Generates the email body for a report subscription.
     *
     * @param userId UUID of the user
     * @param userName Name of the user
     * @param reportSubscription Report subscription object
     * @return CompletableFuture containing the MailBody
     */
    CompletableFuture<MailBody> getMailBody(UUID userId, String userName, ReportSubscription reportSubscription);

    /**
     * Executes a DAX query with Row-Level Security (RLS) applied for visual data exports.
     *
     * @param daxQuery The DAX query to be executed
     * @param datasetName The dataset name to run the query against
     * @param exportFormat Format for the exported result (e.g., CSV, Excel)
     * @param subscriptionName Name of the subscription
     * @param domainName Domain context for execution
     * @param assetId Unique asset identifier
     * @param groupId Group identifier associated with the dataset
     * @param userId UUID of the user executing the query
     * @return CompletableFuture containing VisualExportResult
     */
    CompletableFuture<VisualExportResult> executeDAXQueryRLS(
            String daxQuery,
            String datasetName,
            String exportFormat,
            String subscriptionName,
            String domainName,
            String assetId,
            String groupId,
            UUID userId
    );
}
