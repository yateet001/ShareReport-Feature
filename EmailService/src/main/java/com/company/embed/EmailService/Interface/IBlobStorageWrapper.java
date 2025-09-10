package com.company.embed.EmailService.Interface;

import com.azure.storage.blob.BlobClient;
import com.company.embed.EmailService.Model.BlobDetails;
import com.company.embed.EmailService.Model.Export;
import com.company.embed.EmailService.Model.VisualExportResult;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.concurrent.CompletableFuture;

/**
 * Interface for handling upload and download operations with Azure Blob Storage.
 */
public interface IBlobStorageWrapper {

    /**
     * Asynchronously uploads a file to Azure Blob Storage.
     *
     * @param blob          Details of the target blob container and storage account.
     * @param exportStatus  The export status object containing report metadata.
     * @param exportStream  InputStream of the exported file content.
     * @param fileName      The name to assign to the uploaded file.
     * @return Returns a CompletableFuture containing the URI or name of the uploaded blob as a String.
     */
    CompletableFuture<String> uploadToBlobAsync(BlobDetails blob, Export exportStatus, InputStream exportStream, String fileName);

    /**
     * Asynchronously downloads a file from Azure Blob Storage.
     *
     * @param blob      Details of the source blob container and storage account.
     * @param fileName  The name of the file to be downloaded.
     * @return Returns a CompletableFuture containing the downloaded file as a ByteArrayOutputStream.
     */
    CompletableFuture<ByteArrayOutputStream> downloadBlobAsync(BlobDetails blob, String fileName);

    /**
     * Asynchronously uploads a visual export file to Azure Blob Storage.
     *
     * @param blob               Details of the target blob including connection and container info.
     * @param blobClientOptions  Options for configuring the BlobClient behavior.
     * @param memStream          InputStream containing the data to be uploaded.
     * @param fileName           The name of the file to be uploaded to blob storage.
     * @param domainName         The domain associated with the export.
     * @param assetId            The unique identifier of the asset.
     * @param groupId            The group identifier associated with the export.
     * @return A CompletableFuture containing a VisualExportResult with the result of the upload operation.
     */
    CompletableFuture<VisualExportResult> uploadToBlobAsyncVisualExport(
            BlobDetails blob,
            BlobClient blobClientOptions,
            InputStream memStream,
            String fileName,
            String domainName,
            String assetId,
            String groupId
    );
}
