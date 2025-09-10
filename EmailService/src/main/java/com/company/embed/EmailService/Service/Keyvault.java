package com.company.embed.EmailService.Service;

import com.company.embed.EmailService.Interface.IKeyvault;
import com.company.embed.EmailService.Constants.EmailConstants;
import com.azure.identity.DefaultAzureCredentialBuilder;
import com.azure.security.keyvault.secrets.SecretClient;
import com.azure.security.keyvault.secrets.SecretClientBuilder;
import com.azure.security.keyvault.secrets.models.KeyVaultSecret;
import java.util.concurrent.CompletableFuture;

public class Keyvault implements IKeyvault {

    private final String keyVaultUri;
    private SecretClient secretClient;

    private String clientId;
    private String clientSecret;
    private String connectionString;
    private String senderEmail;
    private String senderPassword;
    private String serverName;
    private String databaseName;
    private String domainName;
    private String tenantId;
    private String accountStorageName;
    private String azureBlobStorageAccountKey;
    private String servicePrincipalObjectId;
    private String functionAppUrl;

    public Keyvault(String keyVaultUri) {
        this.keyVaultUri = keyVaultUri;
        this.secretClient = new SecretClientBuilder()
                .vaultUrl(this.keyVaultUri)
                .credential(new DefaultAzureCredentialBuilder().build())
                .buildClient();
    }

    @Override
    public CompletableFuture<Void> fetchCredentials() {
        return CompletableFuture.runAsync(() -> {
            KeyVaultSecret clientIdSecret = secretClient.getSecret(EmailConstants.SECRET_KEY_CLIENT_ID);
            KeyVaultSecret clientSecretSecret = secretClient.getSecret(EmailConstants.SECRET_KEY_CLIENT_SECRET);
            KeyVaultSecret senderEmailSecret = secretClient.getSecret(EmailConstants.SECRET_KEY_SENDER_EMAIL);
            KeyVaultSecret senderPasswordSecret = secretClient.getSecret(EmailConstants.SECRET_KEY_SENDER_PASSWORD);
            KeyVaultSecret serverNameSecret = secretClient.getSecret(EmailConstants.SECRET_KEY_SERVER_NAME);
            KeyVaultSecret databaseNameSecret = secretClient.getSecret(EmailConstants.SECRET_KEY_DATABASE_NAME);
            KeyVaultSecret domainNameSecret = secretClient.getSecret(EmailConstants.SECRET_KEY_DOMAIN_NAME);
            KeyVaultSecret accountStorageNameSecret = secretClient.getSecret(EmailConstants.SECRET_KEY_ACCOUNT_STORAGE_NAME);
            KeyVaultSecret accountStorageKeySecret = secretClient.getSecret(EmailConstants.SECRET_KEY_ACCOUNT_STORAGE_KEY);
            KeyVaultSecret tenantIdSecret = secretClient.getSecret(EmailConstants.SECRET_KEY_TENANT_ID);
            KeyVaultSecret servicePrincipalObjectIdSecret = secretClient.getSecret(EmailConstants.SECRET_KEY_SERVICE_PRINCIPAL_OBJECT_ID);
            KeyVaultSecret functionAppUrlSecret = secretClient.getSecret(EmailConstants.SEND_EMAIL_NOW_FUNCTION_URL);

            clientId = clientIdSecret.getValue();
            clientSecret = clientSecretSecret.getValue();
            senderEmail = senderEmailSecret.getValue();
            senderPassword = senderPasswordSecret.getValue();
            serverName = serverNameSecret.getValue();
            databaseName = databaseNameSecret.getValue();
            domainName = domainNameSecret.getValue();
            accountStorageName = accountStorageNameSecret.getValue();
            azureBlobStorageAccountKey = accountStorageKeySecret.getValue();
            tenantId = tenantIdSecret.getValue();
            servicePrincipalObjectId = servicePrincipalObjectIdSecret.getValue();
            functionAppUrl = functionAppUrlSecret.getValue().split("/api")[0];

            connectionString = String.format(
                    "Server=%s;Authentication=Active Directory Service Principal; Encrypt=True; Database=%s; User Id=%s; Password=%s",
                    serverName, databaseName, clientId, clientSecret
            );
        });
    }

    // Implement all getters and setters required by IKeyvault
    @Override public String getClientId() { return clientId; }
    @Override public void setClientId(String clientId) { this.clientId = clientId; }
    @Override public String getClientSecret() { return clientSecret; }
    @Override public void setClientSecret(String clientSecret) { this.clientSecret = clientSecret; }
    @Override public String getConnectionString() { return connectionString; }
    @Override public void setConnectionString(String connectionString) { this.connectionString = connectionString; }
    @Override public String getSenderEmail() { return senderEmail; }
    @Override public void setSenderEmail(String senderEmail) { this.senderEmail = senderEmail; }
    @Override public String getSenderPassword() { return senderPassword; }
    @Override public void setSenderPassword(String senderPassword) { this.senderPassword = senderPassword; }
    @Override public String getServerName() { return serverName; }
    @Override public void setServerName(String serverName) { this.serverName = serverName; }
    @Override public String getDatabaseName() { return databaseName; }
    @Override public void setDatabaseName(String databaseName) { this.databaseName = databaseName; }
    @Override public String getDomainName() { return domainName; }
    @Override public void setDomainName(String domainName) { this.domainName = domainName; }
    @Override public String getTenantId() { return tenantId; }
    @Override public void setTenantId(String tenantId) { this.tenantId = tenantId; }
    @Override public String getAccountStorageName() { return accountStorageName; }
    @Override public void setAccountStorageName(String accountStorageName) { this.accountStorageName = accountStorageName; }
    @Override public String getAzureBlobStorageAccountKey() { return azureBlobStorageAccountKey; }
    @Override public void setAzureBlobStorageAccountKey(String azureBlobStorageAccountKey) { this.azureBlobStorageAccountKey = azureBlobStorageAccountKey; }
    @Override public String getServicePrincipalObjectId() { return servicePrincipalObjectId; }
    @Override public void setServicePrincipalObjectId(String servicePrincipalObjectId) { this.servicePrincipalObjectId = servicePrincipalObjectId; }
    @Override public String getFunctionAppUrl() { return functionAppUrl; }
    @Override public void setFunctionAppUrl(String functionAppUrl) { this.functionAppUrl = functionAppUrl; }
}
