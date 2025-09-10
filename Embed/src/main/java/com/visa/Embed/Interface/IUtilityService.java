package com.visa.Embed.Interface;

import java.util.concurrent.CompletableFuture;

public interface IUtilityService {

    /**
     * Retrieves the user ID from the request context if available.
     * 
     * @return The user ID as a string.
     * @throws RuntimeException if the user ID is null or not found in the context.
     */
    String getUserId();

    /**
     * Generates and returns the connection string for accessing the Power BI service using the provided server name.
     *
     * @param serverName   The name of the server to connect to within the Power BI service.
     * @param initialCatalog The name of the initial catalog to connect in the workspace.
     * @return A formatted connection string.
     */
    String getConnectionString(String serverName, String initialCatalog);

    /**
     * Retrieves the workspace name based on the provided tenant ID.
     *
     * @param tenantId The tenant ID to filter workspaces.
     * @return A CompletableFuture resolving to the workspace name.
     * @throws RuntimeException if no workspaces are found or if tenantId parsing fails.
     */
    CompletableFuture<String> getWorkspaceName(String tenantId);

    /**
     * Retrieves the dataset name based on the provided tenant ID and dataset ID.
     *
     * @param tenantId  The tenant ID to filter workspaces.
     * @param datasetId The dataset ID to filter workspaces.
     * @return A CompletableFuture resolving to the dataset name.
     * @throws RuntimeException if no datasets are found or tenantId parsing fails.
     */
    CompletableFuture<String> getDatasetName(String tenantId, String datasetId);

    /**
     * Retrieves the user email from the request context if available.
     *
     * @return The user email as a string.
     * @throws RuntimeException if the user email is null or not found in the context.
     */
    String getUserEmail();

    /**
     * Asynchronously retrieves the Tabular model and server instance for the specified workspace and dataset.
     *
     * @param workspaceId The workspace ID where the dataset is located.
     * @param datasetId   The dataset ID to retrieve the model for.
     * @return A CompletableFuture resolving to a Pair containing the Model and Server.
     * @throws RuntimeException if retrieval fails.
     */
//    CompletableFuture<Pair<Microsoft.AnalysisServices.Tabular.Model, 
//                           Microsoft.AnalysisServices.Tabular.Server>> getModelAsync(String workspaceId, String datasetId);
}
