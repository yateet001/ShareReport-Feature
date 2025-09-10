package com.company.embed.EmailService.Constants;

public final class EmailConstants {

    private EmailConstants() {
        // Prevent instantiation
    }

    public static final String CRON_15_MIN = "0 */15 * * * *";

    public static final String CRON_EVERY_DAY = "0 0 0 * * *";

    public static final String SUBSCRIPTION_FUNCTION_TRIGGERED =
            "GetSubscriptionDetails FunctionApp triggered at:";

    public static final String CLEANUP_FUNCTION_TRIGGERED =
            "CleanupExportHistoryAndReportSubscription FunctionApp triggered at:";

    public static final String DIRECTORY_BASE_PATH = System.getProperty("user.dir");

    public static final String CONFIGURATION_FILE = "host.json";

    public static final String INFORMATION_SEND_EMAIL_FUNCTION_TRIGGERED =
            "C# HTTP trigger function processed a request.";

    public static final String METHOD_GET = "get";

    public static final String METHOD_POST = "post";

    public static final String DEFAULT_REPORT_NAME = "Report";

    public static final String SECRET_KEY_CLIENT_ID = "ClientId";

    public static final String SECRET_KEY_CLIENT_SECRET = "ClientSecret";

    public static final String SECRET_KEY_SENDER_EMAIL = "SenderEmail";

    public static final String SECRET_KEY_SENDER_PASSWORD = "EmailPassword";

    public static final String SECRET_KEY_SERVER_NAME = "ServerName";

    public static final String SECRET_KEY_DATABASE_NAME = "DatabaseName";

    public static final String SECRET_KEY_DOMAIN_NAME = "DomainName";

    public static final String SECRET_KEY_TENANT_ID = "TenantId";

    public static final String SECRET_KEY_ACCOUNT_STORAGE_NAME = "AzureBlobStorageAccountName";

    public static final String SECRET_KEY_ACCOUNT_STORAGE_KEY = "AzureBlobStorageAccountKey";

    public static final String SECRET_KEY_SERVICE_PRINCIPAL_OBJECT_ID = "ServicePrincipalObjectId";

    public static final String LICENSE_ID = "LicenseID";

    public static final String SEND_EMAIL_NOW_FUNCTION_URL = "SendEmailNowFunctionURL";

    public static final String ENVIRONMENT = "Environment";
}
