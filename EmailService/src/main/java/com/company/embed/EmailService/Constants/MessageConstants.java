package com.company.embed.EmailService.Constants;

public final class MessageConstants {

    private MessageConstants() {
        // Prevent instantiation
    }

    // Message constants
    public static final String ALL_MAIL_SEND_SUCCESS = "All mail send successfully";
    public static final String MAIL_SEND_FAILED = "Mail send failed";
    public static final String EXPORT_FAILED = "Export report failed for subscription: ";
    public static final String INVALID_USER_OR_UNASSIGNED_USER = "Either user does not exist or no asset is assigned to the user";
    public static final String USER_ASSIGNED_NO_TENANT = "User is not part of any tenant";
    public static final String COMPLETED = "Completed";
    public static final String FAILED = "Failed";
    public static final String DOWNLOADED = "Downloaded";
    public static final String STARTED = "Started";
    public static final String USER_NOT_FOUND = "User not registered!";
    public static final String INVALID_EXPORT = "Invalid export Type";
    public static final String SOMETHING_WRONG = "Something wrong";
    public static final String DOWNLOAD_FAILED = "Download failed";
    public static final String EXPORT_STATUS = "Export in progress. Please try after some time.";
    public static final String UNAUTHORIZED_ACCESS = "User does not have any authorization";
    public static final String PAGINATED_REPORT = "PaginatedReport";
    public static final String EXPORT_VISUAL = "Visual";
    public static final String ALL = "all";
    public static final String REPORT = "report";
    public static final String PAGINATED = "paginated";
    public static final String POWER_BI_REPORT = "PowerBIReport";
    public static final String EXPORT_PAGE = "Page";
    public static final String INVALID_LICENSE = "Invalid license, please contact admin.";
    public static final String LICENSE_VALIDATED = "License validated";
    public static final String SUBSCRIPTIONS_FROM_DB = " report subscriptions fetched from database";
    public static final String VALID_SUBSCRIPTIONS_FROM_DB = " valid report subscriptions fetched from database";
    public static final String INVALID_SUBSCRIPTIONS_FROM_DB = " invlid subscriptions found";
    public static final String SUBSCRIPTIONS_TO_BE_SENT = "Total report subscriptions to be sent: ";
    public static final String EXPORT_SUCCESS = "Export file operation completed for Report: ";
    public static final String MAIL_SENT = "Mail sent to: ";
    public static final String INSUFFICIENT_ACCESS = "User doesn't have enough access to perform this operation.";
    public static final String EXPORT_PROCESS_STARTED = "Export process started for report subscription : ";

    // DMV Queries
    public static final String ROLE_ID_QUERY = "SELECT [ID] FROM $SYSTEM.TMSCHEMA_ROLES WHERE [Name]='{0}'";
    public static final String TABLE_ID_QUERY = "SELECT [TableID]FROM $SYSTEM.TMSCHEMA_TABLE_PERMISSIONS WHERE [RoleID]='{0}'";
    public static final String TABLE_NAME_QUERY = "SELECT [Name] FROM $SYSTEM.TMSCHEMA_TABLES WHERE [ID] = '{tableId}'";
    public static final String FILTER_EXPRESSION_QUERY = "SELECT FilterExpression FROM $SYSTEM.TMSCHEMA_TABLE_PERMISSIONS WHERE [RoleID]='{0}' AND [TableId] = '{1}'";

    // Strings for replacing in DAX queries
    public static final String STRING_TO_REPLACE_RLS_FILTERS = "STRINGTOREPLACETOAPPLYRLSFILTERS";
    public static final String STRING_TO_REPLACE_USERNAME = "USERPRINCIPALNAME()";

    // Master role
    public static final String EMBEDFAST_MASTER_ROLE = "EmbedFASTmaster";

    // Excel export limits
    public static final int XLSX_MAX_ROWS = 1000000;
    public static final int XLSX_MAX_COLS = 16384;

    // DAX Query generation cases
    public static final String CONTAINSCASE = "Contains";
    public static final String DOESNOTCONTAINCASE = "DoesNotContain";
    public static final String STARTSWITHCASE = "StartsWith";
    public static final String DOESNOTSTARTSWITHCASE = "DoesNotStartWith";
    public static final String ISCASE = "Is";
    public static final String ISNOTCASE = "IsNot";
    public static final String LESSTHANCASE = "LessThan";
    public static final String GREATERTHANCASE = "GreaterThan";
    public static final String LESSTHANOREQUALCASE = "LessThanOrEqual";
    public static final String GREATERTHANOREQUALCASE = "GreaterThanOrEqual";
    public static final String ISBLANKCASE = "IsBlank";
    public static final String ISNOTBLANKCASE = "IsNotBlank";
    public static final String ISEMPTYCASE = "IsEmpty";
    public static final String ISNOTEMPTYCASE = "IsNotEmpty";
}
