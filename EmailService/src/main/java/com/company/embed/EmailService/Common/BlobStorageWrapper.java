package com.company.embed.EmailService.Common;

import com.azure.core.util.BinaryData;
import com.azure.identity.DefaultAzureCredentialBuilder;
import com.azure.storage.blob.*;
import com.azure.storage.blob.sas.BlobSasPermission;
import com.azure.storage.blob.sas.BlobServiceSasSignatureValues;
import com.azure.storage.common.StorageSharedKeyCredential;
import com.company.embed.EmailService.Interface.IBlobStorageWrapper;
import com.company.embed.EmailService.Model.BlobDetails;
import com.company.embed.EmailService.Model.Export;
import com.company.embed.EmailService.Model.VisualExportResult;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.time.OffsetDateTime;
import java.util.concurrent.CompletableFuture;

public class BlobStorageWrapper implements IBlobStorageWrapper {

    @Override
    public CompletableFuture<String> uploadToBlobAsync(
            BlobDetails blob,
            Export exportStatus,
            InputStream exportStream,
            String fileName) {

        return CompletableFuture.supplyAsync(() -> {
            try {
                // Create container client
                BlobContainerClient containerClient = new BlobContainerClientBuilder()
                        .endpoint(String.format("https://%s%s/%s",
                                blob.getStorageAccountName(),
                                blob.getStorageAccountUrl(),
                                blob.getContainerName()))
                        .credential(new DefaultAzureCredentialBuilder().build())
                        .buildClient();

                StorageSharedKeyCredential storageSharedKeyCredential = new StorageSharedKeyCredential(
                        blob.getStorageAccountName(), blob.getStorageAccountKey()
                );

                BlobClient blobClient = containerClient.getBlobClient(fileName);

                // Generate SAS token valid for 30 days
                BlobServiceSasSignatureValues sasValues = new BlobServiceSasSignatureValues(
                        OffsetDateTime.now().plusDays(30),
                        new BlobSasPermission().setReadPermission(true)
                );
                String sasToken = blobClient.generateSas(sasValues);

                // Upload the file
                blobClient.upload(BinaryData.fromStream(exportStream), true);

                // Return blob URL with SAS
                return blobClient.getBlobUrl() + "?" + sasToken;

            } catch (Exception ex) {
                ex.printStackTrace();
                return "Upload to Azure Blob Storage failed: " + ex.getMessage();
            }
        });
    }

    @Override
    public CompletableFuture<ByteArrayOutputStream> downloadBlobAsync(BlobDetails blob, String fileName) {
        return CompletableFuture.supplyAsync(() -> {
            try {
                // Create container client
                BlobContainerClient containerClient = new BlobContainerClientBuilder()
                        .endpoint(String.format("https://%s%s/%s",
                                blob.getStorageAccountName(),
                                blob.getStorageAccountUrl(),
                                blob.getContainerName()))
                        .credential(new DefaultAzureCredentialBuilder().build())
                        .buildClient();

                // Get blob client
                BlobClient blobClient = containerClient.getBlobClient(fileName);

                // Check if blob exists
                if (!blobClient.exists()) {
                    throw new RuntimeException("File does not exist in blob storage");
                }

//                // Download the content
//                BinaryData downloadResponse = blobClient.downloadContent();
//
//                // Get the content as BinaryData
//                BinaryData data = downloadResponse.getContent();
                
                // downloadContent() now directly returns BinaryData
                BinaryData data = blobClient.downloadContent();

                // Convert BinaryData to InputStream
                InputStream inputStream = data.toStream();

                // Copy to ByteArrayOutputStream
                ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
                inputStream.transferTo(outputStream);

                return outputStream;

            } catch (Exception ex) {
                throw new RuntimeException("Failed to download blob: " + ex.getMessage(), ex);
            }
        });
    }

    @Override
    public CompletableFuture<VisualExportResult> uploadToBlobAsyncVisualExport(
            BlobDetails blob,
            BlobClient containerClient1,
            InputStream memStream,
            String fileName,
            String domainName,
            String assetId,
            String groupId) {

    	return CompletableFuture.supplyAsync(() -> {
    	    VisualExportResult result = new VisualExportResult();

    	    try {
    	        BlobContainerClient containerClient = new BlobContainerClientBuilder()
    	                .endpoint(String.format("https://%s%s/%s",
    	                        blob.getStorageAccountName(),
    	                        blob.getStorageAccountUrl(),
    	                        blob.getContainerName()))
    	                .credential(new DefaultAzureCredentialBuilder().build())
    	                .buildClient();

    	        BlobClient blobClient = containerClient.getBlobClient(fileName);

    	        BlobServiceSasSignatureValues sasValues = new BlobServiceSasSignatureValues(
    	                OffsetDateTime.now().plusDays(30),
    	                new BlobSasPermission().setReadPermission(true)
    	        );
    	        StorageSharedKeyCredential storageSharedKeyCredential = new StorageSharedKeyCredential(
    	                blob.getStorageAccountName(), blob.getStorageAccountKey()
    	        );
    	        String sasToken = blobClient.generateSas(sasValues);

    	        // Use a new local variable inside lambda
    	        InputStream streamToUpload = memStream;
    	        if (!streamToUpload.markSupported()) {
    	            streamToUpload = new ByteArrayInputStream(streamToUpload.readAllBytes());
    	        }
    	        streamToUpload.mark(streamToUpload.available() + 1);

    	        blobClient.upload(BinaryData.fromStream(streamToUpload), true);

    	        int fileSizeInMB = streamToUpload.available() / 1024 / 1024;

    	        result.setMessage("Upload Successful");
    	        result.setUri(blobClient.getBlobUrl() + "?" + sasToken);

    	        if (fileSizeInMB <= 20) {
    	            streamToUpload.reset();
    	            ByteArrayOutputStream baos = new ByteArrayOutputStream();
    	            streamToUpload.transferTo(baos);
    	            result.setStream(baos);
    	        } else {
    	            result.setStream(null);
    	        }

    	    } catch (Exception ex) {
    	        result.setMessage("Upload Failed: " + ex.getMessage());
    	        result.setStream(null);
    	        result.setUri(null);
    	    }

    	    return result;
    	});

    }

}
