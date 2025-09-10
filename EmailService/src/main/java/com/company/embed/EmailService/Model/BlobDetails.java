package com.company.embed.EmailService.Model;

/**
 * Class for blob storage details.
 */
public class BlobDetails {

    private String storageAccountName;
    private String storageAccountUrl;
    private String containerName;
    private String storageAccountKey;
    
    public BlobDetails() {}

    public BlobDetails(String storageAccountName, String storageAccountUrl, String containerName,
			String storageAccountKey) {
		this.storageAccountName=storageAccountName;
		this.storageAccountUrl=storageAccountUrl;
		this.containerName=containerName;
		this.storageAccountKey=storageAccountKey;
	}
	public String getStorageAccountName() { return storageAccountName; }
    public void setStorageAccountName(String storageAccountName) { this.storageAccountName = storageAccountName; }

    public String getStorageAccountUrl() { return storageAccountUrl; }
    public void setStorageAccountUrl(String storageAccountUrl) { this.storageAccountUrl = storageAccountUrl; }

    public String getContainerName() { return containerName; }
    public void setContainerName(String containerName) { this.containerName = containerName; }

    public String getStorageAccountKey() { return storageAccountKey; }
    public void setStorageAccountKey(String storageAccountKey) { this.storageAccountKey = storageAccountKey; }
}