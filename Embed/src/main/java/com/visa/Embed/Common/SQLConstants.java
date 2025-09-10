package com.visa.Embed.Common;

///**
// * This class will have all the constants for the SQL-related application
// */
//public final class SQLConstants {
//
//    // Prevent instantiation
//    private SQLConstants() {}
//
//    // Stored Procedure Names
//    public static final String DELETE_WORKSPACE_SP = "[dbo].[UspDeleteWorkspace]";
//    public static final String REPORTSUBSCRIPTION_SP = "[dbo].[UspReportSubscriptionTable]";
//    public static final String USERS_SP = "[dbo].[UspUserTable]";
//    public static final String ADMIN_USERS_ASSET_DETAILS_SP = "[dbo].[UspAdminUserAssetDetails]";
//    public static final String ROLES_SP = "[dbo].[UspRoleTable]";
//    public static final String USER_ROLE_MAPPINGS_SP = "[dbo].[UspUserRoleMappingTable]";
//    public static final String BRANDING_SP = "[dbo].[UspBrandDetailsTable]";
//    public static final String TENANTS_SP = "[dbo].[UspTenantTable]";
//    public static final String DATASET_BIND_SP = "[dbo].[UspDatasetBindTable]";
//    public static final String ASSET_SP = "[dbo].[UspAssetTable]";
//    public static final String UPDATE_DYNAMIC_DATASET_ID_SP = "[dbo].[UspUpdateDynamicDatasetIdForAsset]";
//    public static final String ACTIVITY_LOG_SP = "[dbo].[UspActivityLogTable]";
//    public static final String THEME_DETAILS_SP = "[dbo].[UspThemeDetailsTable]";
//    public static final String CLEAN_UP_SP = "[dbo].[UspCleanup]";
//    public static final String USER_TENANT_SP = "[dbo].[UspUserTenantTable]";
//    public static final String TENANT_LEVEL_USER_SP = "[dbo].[UspTenantLevelAccess]";
//    public static final String SERVICE_PRINCIPAL_PROFILE_SP = "[dbo].[UspServicePrincipalProfile]";
//    public static final String USER_ASSET_DETAILS = "[dbo].[UspUserAssetDetails]";
//    public static final String GROUP_DETAILS_SP = "[dbo].[UspGroupsDetails]";
//    public static final String CONFIGURATION_DETAILS = "[dbo].[UspConfigurationDetails]";
//    public static final String USER_GROUP_OPERATION_SP = "[dbo].[UspUserGroupOperation]";
//    public static final String REPORTTEMPLATELIST_SP = "[dbo].[UspReportTemplate]";
//    public static final String ASSET_GROUP_OPERATION_SP = "[dbo].[UspAssetGroupOperation]";
//    public static final String REPORT_PARAMETER_SP = "[dbo].[UspReportParameters]";
//    public static final String UPDATE_METADATA_SP = "[dbo].[UspUpdateAssetMetadata]";
//
//    // SQL Statement Types
//    public static final String INSERT = "Insert";
//    public static final String SELECT = "Select";
//    public static final String UPDATE = "Update";
//    public static final String DELETE = "Delete";
//    public static final String TRUNCATE = "Truncate";
//
//    // Roles
//    public static final String VIEWER_ROLE = "Viewer";
//
//    // SQL Error and Connection
//    public static String CONNECTION_STRING = "";  // mutable in case it’s set dynamically
//    public static final String SQL_ERROR = "SQLERROR: ";
//
//    // Parameter Names
//    public static final String STATEMENT_TYPE = "@StatementType";
//    public static final String ROLE_NAME = "@RoleName";
//    public static final String TENANT_ID = "@TenantId";
//    public static final String ROLE_ID = "@RoleId";
//    public static final String ASSET_ID = "@AssetId";
//    public static final String RLS_ROLE = "@RlsRole";
//    public static final String USER_ID = "@UserId";
//    public static final String TENANT_USERS = "@TenantUsers";
//    public static final String REFRESHED_ASSETS = "@Assets";
//    public static final String REPORT_ID = "@ReportId";
//    public static final String REPORT_PARAMETERS = "@ReportParameters";
//    public static final String TENANT_LEVEL_ROLE = "TenantLevelRole";
//    public static final String THEME_ID = "@ThemeId";
//    public static final String THEME_ID_PARAM = "ThemeId";
//    public static final String THEME_NAME = "@Name";
//    public static final String THEME_OBJECT = "@Object";
//    public static final String THEME_ID_TABLE = "@ThemeIdType";
//    public static final String GROUP_ID = "@GroupId";
//    public static final String DISPLAY_NAME = "@DisplayName";
//    public static final String DESCRIPTION = "@Description";
//    public static final String USER_GROUP_LIST = "@UserGroupList";
//    public static final String ASSET_GROUP_LIST = "@AssetGroupList";
//    public static final String ASSET_GROUP_ROLE_LIST = "@AssetGroupRoleList";
//    public static final String DYNAMIC_DATASET_ID = "@DynamicDatasetId";
//    public static final String TENANT_NAME = "@TenantName";
//    public static final String CAPACITY_ID = "@CapacityId";
//    public static final String CAN_CREATE = "@CanCreate";
//    public static final String CAN_EDIT = "@CanEdit";
//    public static final String CAN_EXPORT = "@CanExport";
//    public static final String CAN_VIEW = "@CanView";
//    public static final String BRAND_NAME = "@BrandName";
//    public static final String LOGO_URL = "@LogoUrl";
//    public static final String IMAGE_EXTENSION = "@ImageExtention";
//    public static final String COPYRIGHT_VALUE = "@CopyrightValue";
//    public static final String PRIVACY_POLICY = "@PrivacyPolicy";
//    public static final String HEADER_COLOR = "@HeaderColor";
//    public static final String HEADER_TEXT_COLOR = "@HeaderTextColor";
//    public static final String LEFT_NAV_COLOR = "@LeftNavColor";
//    public static final String LEFT_NAV_TEXT_COLOR = "@LeftNavTextColor";
//    public static final String SERVICE_PRINCIPAL_PROFILE_ID = "@ServicePrincipalProfileId";
//    public static final String DEFAULT_THEME_ID = "@DefaultThemeId";
//    public static final String DATASET_ID = "@DatasetId";
//    public static final String TENANT_ADMIN_ID = "@TenantAdminId";
//    public static final String PAGE_NUMBER = "@PageNumber";
//    public static final String PAGE_SIZE = "@PageSize";
//    public static final String ASSETS_WITH_ROLES_TABLE = "@AssetsWithRolesTable";
//    public static final String IS_ADMIN_MODIFIED = "@IsAdminModified";
//
//    public static final String CREATED_BY = "@CreatedBy";
//    public static final String CREATED_ON = "@CreatedOn";
//    public static final String MODIFIED_BY = "@ModifiedBy";
//    public static final String MODIFIED_ON = "@ModifiedOn";
//
//    // Power BI fields
//    public static final String POWERBI_CREATED_ON = "PowerBICreatedOn";
//    public static final String POWERBI_CREATED_BY = "PowerBICreatedBy";
//    public static final String POWERBI_MODIFIED_ON = "PowerBIModifiedOn";
//    public static final String POWERBI_MODIFIED_BY = "PowerBIModifiedBy";
//}

/**
 * This class contains all the constants for the application.
 */
public class SQLConstants {

    // Stored procedure names
    public static final String BOOKMARK_SP = "[dbo].[UspReportBookmarkTable]";
    public static final String SHARE_WITH_BOOKMARK_SP = "[dbo].[UspShareWithBookmarkTable]";
    public static final String USERS_SP = "[dbo].[UspUserTable]";
    public static final String BRANDING_SP = "[dbo].[UspBrandDetailsTable]";
    public static final String USER_ROLE_MAPPINGS_SP = "[dbo].[UspUserRoleMappingTable]";
    public static final String REPORTSUBSCRIPTION_SP = "[dbo].[UspReportSubscriptionTable]";
    public static final String EXPORT_HISTORY_SP = "[dbo].[UspExportHistoryTable]";
    public static final String ROLE_SP = "[dbo].[UspRoleTable]";
    public static final String ASSET_SP = "[dbo].[UspAssetTable]";
    public static final String DELETE_ASSET_SP = "[dbo].[UspDeleteAsset]";
    public static final String THEME_DETAILS_SP = "[dbo].[UspThemeDetailsTable]";
    public static final String REPORT_PARAMETER_SP = "[dbo].[UspThemeDetailsTable]";
    public static final String SERVICE_PRINCIPAL_PROFILE_SP = "[dbo].[UspServicePrincipalProfile]";
    public static final String USER_ASSET_DETAILS_SP = "[dbo].[UspUserAssetDetails]";
    public static final String USERDATASETROLES_SP = "[dbo].[UspUserDatasetRoles_VisSubRLS]";
    public static final String REPORT_PARAMETERS_DETAILS_SP = "[dbo].[UspReportParameters]";
    public static final String USER_METADATA_SP = "[dbo].[UspAssetMetadata]";
    public static final String SHARED_REPORT_SP = "[dbo].[UspSharedReport]";
    public static final String ROLES_SP = "[dbo].[UspRoleTable]";
    public static final String CONFIGURATION_DETAILS_SP = "[dbo].[UspConfigurationDetails]";
    public static final String USER_PREFERENCES = "[dbo].[UspUserPreference]";
    public static final String USER_DETAILS_SP = "[dbo].[UspUserDetails]";

    // Statement types
    public static final String INSERT = "Insert";
    public static final String SELECT = "Select";
    public static final String UPDATE = "Update";
    public static final String DELETE = "Delete";

    // Connection string (initialized once)
    private static String connectionString;

    public static String getConnectionString() {
        if (connectionString == null) {
            throw new IllegalStateException("Connection string has not been initialized.");
        }
        return connectionString;
    }

    public static void initializeConnectionString(String connStr) {
        if (connectionString == null) {
            connectionString = connStr;
        } else {
            throw new IllegalStateException("Connection string has already been initialized.");
        }
    }

    // SQL Parameters
    public static final String ROLE_ID = "@RoleId";
    public static final String ROLE_NAME = "@RoleName";
    public static final String USER_ID = "@UserId";
    public static final String SHARED_WITH = "@SharedWith";
    public static final String SHARED_BY = "@SharedBy";
    public static final String ASSET_ID = "@AssetId";
    public static final String THEME_ID = "@ThemeId";
    public static final String CREATED_BY_USER_ID = "@CreatedByUserId";
    public static final String CREATED_BY_USER_NAME = "@CreatedByUserEmail";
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
    public static final String SUBSCRIBERS_ID = "@SubscribersId";
    public static final String SCHEDULE = "@Schedule";
    public static final String IS_ACTIVE = "@IsActive";
    public static final String REPORT_ID = "@ReportId";
    public static final String SHARE_WITH_USER = "@ShareWithUserName";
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
    public static final String CREATED_ON = "@CreatedOn";
    public static final String MODIFIED_ON = "@ModifiedOn";
    public static final String CREATED_BY = "@CreatedBy";
    public static final String MODIFIED_BY = "@ModifiedBy";
    public static final String STATEMENT_TYPE = "@StatementType";
    public static final String PAGINATED_EXPORT_TYPE = "@PaginatedExportType";
    public static final String RLS_ROLE = "@RlsRole";
    public static final String SQL_ERROR = "SQLERROR: ";
    public static final String REPORT_PAGE_NAME = "@ReportPageName";
    public static final String EXPORT_ID = "@ExportID";
    public static final String EXPORT_FORMAT = "@ExportFormat";
    public static final String EXPORT_RESULT = "@ExportResult";
    public static final String REPORT_NAME = "@ReportName";
    public static final String FILE_NAME = "@FileName";
    public static final String PAGE_NAME = "@ReportPageName";
    public static final String VISUAL_NAME = "@VisualName";
    public static final String REPORT_PARAMETERS = "@ReportParameter";
    public static final String BLOB_URL = "@BlobUrl";
    public static final String CREATED_DATE = "@CreatedDate";
    public static final String REPORT_SUBSCRIPTION_START_DATE = "@StartDateTime";
    public static final String REPORT_SUBSCRIPTION_END_DATE = "@EndDateTime";
    public static final String TIME_ZONE = "@TimeZone";
    public static final String TENANT_LEVEL_ROLE = "TenantLevelRole";
    public static final String HAS_ATTACHMENT = "@HasAttachment";
    public static final String HAS_VISUAL_ATTACHMENT = "@HasVisualAttachment";
    public static final String VISUAL_SUBSCRIPTION = "@VisualAttachment";
    public static final String DAXQUERY = "@DAXQuery";
    public static final String IS_RECIPIENT_SPECIFIC = "@IsRecipientSpecific";

    // Table field names
    public static final String CREATEDBY = "CreatedBy";
    public static final String MODIFIEDBY = "ModifiedBy";
    public static final String CREATEDON = "CreatedOn";
    public static final String MODIFIEDON = "ModifiedOn";
    public static final String SHARED_WITH_COLUMN = "SharedWith";
    public static final String SHARED_BY_COLUMN = "SharedBy";
    public static final String REPORT_ID_COLUMN = "ReportId";
    public static final String TENANT_ID_COLUMN = "TenantId";
    public static final String CREATED_DATE_COLUMN = "CreatedDate";
}
