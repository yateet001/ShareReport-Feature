package com.company.embed.EmailService.Interface;

import com.company.embed.EmailService.Model.PowerBIClient;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

public interface ITokenManager {

    /**
     * Retrieves a PowerBIClient instance using the given service principal profile ID.
     *
     * @param servicePrincipalProfileId the UUID of the service principal profile
     * @return a CompletableFuture containing the PowerBIClient instance
     */
    CompletableFuture<PowerBIClient> getPowerBIClient(UUID servicePrincipalProfileId);

    /**
     * Retrieves a PowerBIClient instance using default credentials.
     *
     * @return a CompletableFuture containing the PowerBIClient instance
     */
    CompletableFuture<PowerBIClient> getPowerBIClient();

    /**
     * Retrieves an access token for Power BI API.
     *
     * @return a CompletableFuture containing the access token string
     */
    CompletableFuture<String> getAccessToken();
}
