package com.visa.Embed.Model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class User {

    @JsonProperty("emailAddress")
    private String emailAddress;

    @JsonProperty("displayName")
    private String displayName;

    @JsonProperty("identifier")
    private String identifier;

    @JsonProperty("graphId")
    private String graphId;

    @JsonProperty("userType")
    private String userType;

    @JsonProperty("principalType")
    private PrincipalType principalType;

    @JsonProperty("profile")
    private ServicePrincipalProfile profile;

    // Constructors
    public User() {
    }

    public User(String identifier,
                PrincipalType principalType,
                String emailAddress,
                String displayName,
                String graphId,
                String userType,
                ServicePrincipalProfile profile) {
        this.identifier = identifier;
        this.principalType = principalType;
        this.emailAddress = emailAddress;
        this.displayName = displayName;
        this.graphId = graphId;
        this.userType = userType;
        this.profile = profile;
    }

    // Getters & Setters
    public String getEmailAddress() {
        return emailAddress;
    }
    public void setEmailAddress(String emailAddress) {
        this.emailAddress = emailAddress;
    }

    public String getDisplayName() {
        return displayName;
    }
    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }

    public String getIdentifier() {
        return identifier;
    }
    public void setIdentifier(String identifier) {
        this.identifier = identifier;
    }

    public String getGraphId() {
        return graphId;
    }
    public void setGraphId(String graphId) {
        this.graphId = graphId;
    }

    public String getUserType() {
        return userType;
    }
    public void setUserType(String userType) {
        this.userType = userType;
    }

    public PrincipalType getPrincipalType() {
        return principalType;
    }
    public void setPrincipalType(PrincipalType principalType) {
        this.principalType = principalType;
    }

    public ServicePrincipalProfile getProfile() {
        return profile;
    }
    public void setProfile(ServicePrincipalProfile profile) {
        this.profile = profile;
    }

    // Validation method
    public void validate() {
        if (identifier == null) {
            throw new ValidationException("Identifier cannot be null");
        }

        if (profile != null) {
            profile.validate();
        }
    }
}
