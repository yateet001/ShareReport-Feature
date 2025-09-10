package com.company.embed.EmailService.Service;

import com.company.embed.EmailService.Constants.MessageConstants;
import com.company.embed.EmailService.Interface.IBlobStorageWrapper;
import com.company.embed.EmailService.Interface.ICreateReportSubscriptionMailBodyService;
import com.company.embed.EmailService.Interface.IExecuteProcedure;
import com.company.embed.EmailService.Interface.IPowerBIClientWrapper;
import com.company.embed.EmailService.Interface.ITokenManager;
import com.company.embed.EmailService.Model.*;
import com.company.embed.EmailService.Repository.*;
import com.company.embed.EmailService.Interface.IUtilityService;
import com.azure.storage.blob.*;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.slf4j.Logger;

import com.azure.core.http.HttpClient;


import java.io.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;

public class CreateReportSubscriptionMailBodyService implements ICreateReportSubscriptionMailBodyService {

    private final ExportRepository exportRepository;
    private final BrandDetailRepository brandDetailRepository;
    private final Keyvault keyvault;
    private final Logger logger;
    private final IExecuteProcedure executeProcedure;
    private final HttpClient httpClient;
    private final ITokenManager tokenManager;
    private final IPowerBIClientWrapper powerBIClientWrapper;
    private final IBlobStorageWrapper blobStorageWrapper;
    private final IUtilityService utilityService;

    public CreateReportSubscriptionMailBodyService(HttpClient client,
                                                   Logger logger,
                                                   Keyvault keyvault,
                                                   Properties configuration,
                                                   IPowerBIClientWrapper powerBIClientWrapper,
                                                   IExecuteProcedure executeProcedure,
                                                   ITokenManager tokenManager,
                                                   IBlobStorageWrapper blobStorageWrapper,
                                                   IUtilityService utilityService) {
        this.keyvault = keyvault;
        this.logger = logger;
        this.executeProcedure = executeProcedure;
        this.brandDetailRepository = new BrandDetailRepository(executeProcedure);
        this.powerBIClientWrapper = powerBIClientWrapper;
        this.tokenManager = tokenManager;
        this.blobStorageWrapper = blobStorageWrapper;
        this.exportRepository = new ExportRepository(logger,configuration,keyvault, executeProcedure, powerBIClientWrapper, tokenManager, blobStorageWrapper);
        this.httpClient = client;
        this.utilityService = utilityService;
    }

    @Override
    public CompletableFuture<MailBody> getMailBody(UUID userId, String userName, ReportSubscription reportSubscription) {
        return CompletableFuture.supplyAsync(() -> {
            try {
                logger.info("GetMailBody started for userId={}, userName={}, subscriptionId={}",
                        userId, userName, reportSubscription.getReportSubscriptionId());

                // Example logic: fetch brand + report info
                UserDetails user = new UserDetails(userId, executeProcedure, logger);
                AssetInfo report = user.assetWithRole(reportSubscription.getReportId()).join();
                BrandDetail brandDetail = brandDetailRepository.getBrandDetails().join();

                // Visual attachment path (DAX query execution)
                if (reportSubscription.isHasAttachment()) {
                    logger.info("Processing visual attachment for subscriptionId={}", reportSubscription.getReportSubscriptionId());

                    String datasetName = reportSubscription.getVisualSubscription().getDatasetName();
                    String exportFormat = reportSubscription.getExportFormat();

                    // Execute a dummy DAX (replace with real XMLA/JDBC execution in Java)
                    CompletableFuture<VisualExportResult> exportStream = executeDAXQueryRLS(
                            "EVALUATE ROW(\"Sample\", 1)",
                            datasetName,
                            exportFormat,
                            reportSubscription.getSubscriptionName(),
                            keyvault.getDomainName(),
                            reportSubscription.getReportId().toString(),
                            reportSubscription.getVisualSubscription().getTenantId(),
                            userId
                    );

                    MailBody mailBody = new MailBody();
                    mailBody.setReportName(report != null ? report.getAssetName() : "Default Report");
                    mailBody.setPageName(reportSubscription.getReportPageName());
                    mailBody.setExportStream(new ByteArrayOutputStream());
                    mailBody.setUrl("https://storage.blob/..." /* replace with Blob URL */);
                    mailBody.setContent(reportSubscription.getContent());
                    mailBody.setBrandName(brandDetail != null ? brandDetail.getBrandName() : "");
                    mailBody.setExportType(exportFormat);
                    return mailBody;
                }

                // Fallback: normal export path
                // TODO: Implement ExportRepository calls (GetExportID, GetStatus, etc.)

                return new MailBody(); // placeholder
            } catch (Exception ex) {
                logger.error("Error in GetMailBody: {}", ex.getMessage(), ex);
                throw new RuntimeException(ex);
            }
        });
    }

    public CompletableFuture<VisualExportResult> executeDAXQueryRLS(
            String daxQuery,
            String datasetName,
            String exportFormat,
            String subscriptionName,
            String domainName,
            String assetId,
            String groupId,
            UUID userId) {

        return CompletableFuture.supplyAsync(() -> {
            try {
                // Step 1: Get workspace and connection string
                CompletableFuture<String> workspaceName = utilityService.getWorkspaceName(groupId);
                String connectionString = utilityService.getConnectionString(workspaceName.get(), datasetName);

                try (Connection connection = DriverManager.getConnection(connectionString)) {

                    PreparedStatement stmt = connection.prepareStatement(daxQuery);
                    ResultSet rs = stmt.executeQuery();

                    String fileExtension;
                    if ("xlsx".equalsIgnoreCase(exportFormat)) {
                        fileExtension = ".xlsx";
                    } else if ("csv".equalsIgnoreCase(exportFormat)) {
                        fileExtension = ".csv";
                    } else {
                        throw new IllegalArgumentException("Invalid export type");
                    }

                    ByteArrayOutputStream memStream = new ByteArrayOutputStream();
                    String fileName;

                    if (".xlsx".equals(fileExtension)) {
                        Workbook workbook = new XSSFWorkbook();
                        Sheet sheet = workbook.createSheet("Results");

                        ResultSetMetaData meta = rs.getMetaData();
                        int colCount = meta.getColumnCount();

                        Row headerRow = sheet.createRow(0);
                        for (int col = 1; col <= colCount; col++) {
                            Cell cell = headerRow.createCell(col - 1);
                            cell.setCellValue(meta.getColumnName(col));
                        }

                        int rowIndex = 1;
                        while (rs.next() && rowIndex <= MessageConstants.XLSX_MAX_ROWS) {
                            Row row = sheet.createRow(rowIndex++);
                            for (int col = 1; col <= colCount && col <= MessageConstants.XLSX_MAX_COLS; col++) {
                                Cell cell = row.createCell(col - 1);
                                cell.setCellValue(rs.getString(col));
                            }
                        }

                        workbook.write(memStream);
                        workbook.close();

                        fileName = buildFileName(groupId, userId, assetId, fileExtension);
                    } else {
                        try (BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(memStream))) {
                            ResultSetMetaData meta = rs.getMetaData();
                            int colCount = meta.getColumnCount();

                            while (rs.next()) {
                                StringBuilder row = new StringBuilder();
                                for (int col = 1; col <= colCount; col++) {
                                    String value = rs.getString(col);
                                    if (value != null) {
                                        value = value.replace(",", " ");
                                    }
                                    row.append(value != null ? value : "").append(",");
                                }
                                writer.write(row.toString());
                                writer.newLine();
                            }
                        }
                        fileName = buildFileName(groupId, userId, assetId, fileExtension);
                    }

                    BlobClient blobServiceClient = new BlobClientBuilder()
                            .httpClient(httpClient)
                            .connectionString(System.getenv("AZURE_STORAGE_CONNECTION_STRING"))
                            .buildClient();

                    ByteArrayOutputStream uploadStream = new ByteArrayOutputStream();

                    return exportRepository.getExportedVisual(
                            blobServiceClient,
                            uploadStream,
                            fileName,
                            domainName,
                            assetId,
                            groupId
                    ).get();
                }
            } catch (Exception ex) {
                throw new CompletionException(ex);
            }
        });
    }
    private String buildFileName(String groupId, UUID userId, String assetId, String fileExtension) {
        String uniqueId = UUID.randomUUID().toString().substring(0, 8);
        String date = new SimpleDateFormat("yyyyMMdd").format(new Date());
        String time = new SimpleDateFormat("HHmmss").format(new Date());
        return String.format("%s/%s/%s/%s/Export%s_%s%s",
                groupId, date, userId, assetId, time, uniqueId, fileExtension);
    }

}
