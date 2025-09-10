package com.company.embed.EmailService.Constants;

public final class SQLConstants {

    private SQLConstants() {
        // Prevent instantiation
    }

    /**
     * These are constants to define statement types when calling stored procedures
     * of Bookmark related data.
     */
    public static final String SELECT = "Select";
    public static final String INSERT = "Insert";

    /**
     * These are constants to call stored procedures of bookmark related data.
     */
    public static final String REPORTSUBSCRIPTION_SP = "[dbo].[UspReportSubscriptionTable]";
    public static final String USER_ASSET_DETAILS = "[dbo].[UspUserAssetDetails]";
    public static final String SERVICE_PRINCIPAL_PROFILE_SP = "[dbo].[UspServicePrincipalProfile]";
    public static final String BRANDING_SP = "[dbo].[UspBrandDetailsTable]";
    public static final String EXPORT_HISTORY_SP = "[dbo].[UspExportHistoryTable]";
    public static final String CONFIGURATION_DETAILS_SP = "[dbo].[UspConfigurationDetails]";
    public static final String CLEANUP_SP = "[dbo].[UspCleanupExportHistoryAndReportSubscription]";

    /**
     * The name of the stored procedure to get the RLS roles of the user on the dataset.
     */
    public static final String USERDATASETROLES_SP = "[dbo].[UspUserDatasetRoles_VisSubRLS]";

    /**
     * SQL Stored Procedure Parameters.
     */
    public static final String USER_ID = "@UserId";
    public static final String ASSET_ID = "@AssetId";
    public static final String THEME_ID = "@ThemeId";
    public static final String CREATED_BY_USER_ID = "@CreatedByUserId";
    public static final String REPORT_SUBSCRIPTION_ID = "@ReportSubscriptionId";
    public static final String SUBSCRIPTION_NAME = "@SubscriptionName";
    public static final String BOOKMARK_STATE = "@BookmarkState";
    public static final String REPORT_BOOKMARK_ID = "@ReportBookmarkId";
    public static final String REPORT_BOOKMARK_TYPE = "@Type";
    public static final String REPORT_DISPLAY_NAME = "@DisplayName";
    public static final String MODIFIED_BY_USER_ID = "@ModifiedByUserId";
    public static final String SUBJECT = "@Subject";
    public static final String CONTENT = "@Content";
    public static final String SUBSCRIBERS = "@Subscribers";
    public static final String SCHEDULE = "@Schedule";
    public static final String IS_ACTIVE = "@IsActive";
    public static final String REPORT_ID = "@ReportId";
    public static final String ASSET_NAME = "@AssetName";
    public static final String ASSET_TYPE = "@AssetType";
    public static final String DATASET_ID = "@DatasetId";
    public static final String EMBED_URL = "@EmbedUrl";
    public static final String WEB_URL = "@WebUrl";
    public static final String REPORT_TYPE = "@ReportType";
    public static final String TENANT_ID = "@TenantId";
    public static final String IS_EFFECTIVE_IDENTITY_REQUIRED = "@IsEffectiveIdentityRequired";
    public static final String IS_EFFECTIVE_IDENTITY_ROLES_REQUIRED = "@IsEffectiveIdentityRolesRequired";
    public static final String ROLES_SUPPORTED = "@RolesSupported";
    public static final String REPORT_PAGES = "@ReportPages";
    public static final String STATEMENT_TYPE = "@StatementType";
    public static final String RLS_ROLE = "@RlsRole";
    public static final String SQL_ERROR = "SQLERROR: ";
    public static final String REPORT_PAGE_NAME = "@ReportPageName";
    public static final String EXPORT_ID = "@ExportID";
    public static final String EXPORT_FORMAT = "@ExportFormat";
    public static final String EXPORT_RESULT = "@ExportResult";
    public static final String REPORT_NAME = "@ReportName";
    public static final String PAGE_NAME = "@ReportPageName";
    public static final String VISUAL_NAME = "@VisualName";
    public static final String BLOB_URL = "@BlobUrl";
    public static final String REPORT_SUBSCRIPTION_START_DATE = "@StartDateTime";
    public static final String REPORT_SUBSCRIPTION_END_DATE = "@EndDateTime";
    public static final String TIME_ZONE = "@TimeZone";
    public static final String REPORT_PARAMETER = "@ReportParameter";
    public static final String FILE_NAME = "@FileName";
    public static final String CREATED_DATE = "@CreatedDate";
    public static final String RETURN_VALUE = "@ReturnValue";
}
