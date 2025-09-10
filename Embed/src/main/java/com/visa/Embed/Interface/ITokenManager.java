package com.visa.Embed.Interface;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

import com.visa.Embed.Model.PowerBIClient;

public interface ITokenManager {

    /**
     * Method to get Power BI client.
     * @return CompletableFuture of PowerBIClient
     */
    CompletableFuture<PowerBIClient> getPowerBIClient();

    /**
     * Method to get access token.
     * @return CompletableFuture of String representing access token
     */
    CompletableFuture<String> getAccessToken();

    /**
     * Method to get Power BI client based on service principal profile id.
     * @param servicePrincipalProfileId ServicePrincipalProfileId of type UUID
     * @return CompletableFuture of PowerBIClient
     */
    CompletableFuture<PowerBIClient> getPowerBIClient(UUID servicePrincipalProfileId);
}
