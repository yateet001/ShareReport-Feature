package com.company.embed.EmailService.Model;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public class EffectiveIdentity {

    @JsonProperty("username")
    private String username;

    @JsonProperty("auditableContext")
    private String auditableContext;

    @JsonProperty("datasets")
    private List<String> datasets;

    @JsonProperty("roles")
    private List<String> roles;

    @JsonProperty("customData")
    private String customData;

    @JsonProperty("identityBlob")
    private IdentityBlob identityBlob;

    @JsonProperty("reports")
    private List<String> reports;

    // Default constructor
    public EffectiveIdentity(String username2, List<String> rolesList, List<String> datasetIds) {
    	this.username=username2;
    	this.roles=rolesList;
    	this.datasets=datasetIds;
    }

    // Parameterized constructor
    public EffectiveIdentity(String username,
                             String auditableContext,
                             List<String> datasets,
                             List<String> roles,
                             String customData,
                             IdentityBlob identityBlob,
                             List<String> reports) {
        this.username = username;
        this.auditableContext = auditableContext;
        this.datasets = datasets;
        this.roles = roles;
        this.customData = customData;
        this.identityBlob = identityBlob;
        this.reports = reports;
    }

    public EffectiveIdentity(String username2) {
		this.username=username2;
	}

	// Getters and Setters
    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getAuditableContext() {
        return auditableContext;
    }

    public void setAuditableContext(String auditableContext) {
        this.auditableContext = auditableContext;
    }

    public List<String> getDatasets() {
        return datasets;
    }

    public void setDatasets(List<String> datasets) {
        this.datasets = datasets;
    }

    public List<String> getRoles() {
        return roles;
    }

    public void setRoles(List<String> roles) {
        this.roles = roles;
    }

    public String getCustomData() {
        return customData;
    }

    public void setCustomData(String customData) {
        this.customData = customData;
    }

    public IdentityBlob getIdentityBlob() {
        return identityBlob;
    }

    public void setIdentityBlob(IdentityBlob identityBlob) {
        this.identityBlob = identityBlob;
    }

    public List<String> getReports() {
        return reports;
    }

    public void setReports(List<String> reports) {
        this.reports = reports;
    }

    // Validation logic
    public void validate() {
        if (username == null) {
            throw new ValidationException("Username cannot be null");
        }
        if (identityBlob != null) {
            identityBlob.validate();
        }
    }
}
