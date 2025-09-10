package com.company.embed.EmailService.Interface;

import java.util.concurrent.CompletableFuture;

public interface IKeyvault {

    /**
     * Asynchronously fetches secrets and credentials from Azure Key Vault.
     * @return CompletableFuture representing the asynchronous operation.
     */
    CompletableFuture<Void> fetchCredentials();

    String getClientId();
    void setClientId(String clientId);

    String getClientSecret();
    void setClientSecret(String clientSecret);

    String getConnectionString();
    void setConnectionString(String connectionString);

    String getSenderEmail();
    void setSenderEmail(String senderEmail);

    String getSenderPassword();
    void setSenderPassword(String senderPassword);

    String getServerName();
    void setServerName(String serverName);

    String getDatabaseName();
    void setDatabaseName(String databaseName);

    String getDomainName();
    void setDomainName(String domainName);

    String getTenantId();
    void setTenantId(String tenantId);

    String getAccountStorageName();
    void setAccountStorageName(String accountStorageName);

    String getAzureBlobStorageAccountKey();
    void setAzureBlobStorageAccountKey(String azureBlobStorageAccountKey);

    String getServicePrincipalObjectId();
    void setServicePrincipalObjectId(String servicePrincipalObjectId);

    String getFunctionAppUrl();
    void setFunctionAppUrl(String functionAppUrl);
}
