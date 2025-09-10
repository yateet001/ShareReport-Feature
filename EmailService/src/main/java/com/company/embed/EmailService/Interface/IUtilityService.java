package com.company.embed.EmailService.Interface;

import java.util.concurrent.CompletableFuture;

public interface IUtilityService {

    /**
     * Generates and returns the connection string for accessing the Power BI service
     * using the specified server and initial catalog.
     *
     * @param serverName    The name of the Power BI server instance.
     * @param initialCatalog The initial catalog (i.e., dataset or database) within the workspace to connect to.
     * @return A formatted connection string containing the server name, initial catalog,
     *         client ID, tenant ID, and client secret for authentication.
     */
    String getConnectionString(String serverName, String initialCatalog);

    /**
     * Retrieves the name of the Power BI workspace associated with the given tenant ID.
     *
     * @param tenantId The tenant ID used to identify the workspace.
     * @return A CompletableFuture representing the asynchronous operation, 
     *         with the workspace name as the result.
     */
    CompletableFuture<String> getWorkspaceName(String tenantId);
}
