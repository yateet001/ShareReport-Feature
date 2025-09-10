package com.visa.Embed.Interface;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Defines an interface for sending emails asynchronously.
 */
public interface IEmailSender {

    /**
     * Sends an email asynchronously with the specified parameters.
     *
     * @param email      The recipient's email address.
     * @param subject    The subject of the email.
     * @param reportName The name of the report being shared.
     * @param reportId   The unique identifier of the report.
     * @param tenantId   The unique identifier of the tenant.
     * @param action     The action related to the email.
     * @return A CompletableFuture representing the asynchronous operation.
     */
    CompletableFuture<Void> sendEmailAsync(String email,
                                           String subject,
                                           String reportName,
                                           UUID reportId,
                                           UUID tenantId,
                                           String action);
}
