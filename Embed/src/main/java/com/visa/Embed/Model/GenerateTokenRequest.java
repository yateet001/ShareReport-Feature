package com.visa.Embed.Model;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Collections;
import java.util.List;

public class GenerateTokenRequest {
    @JsonProperty("accessLevel")
    private TokenAccessLevel accessLevel;

    @JsonProperty("datasetId")
    private String datasetId;

    @JsonProperty("allowSaveAs")
    private Boolean allowSaveAs;

    @JsonProperty("identities")
    private List<EffectiveIdentity> identities;

    @JsonProperty("lifetimeInMinutes")
    private Integer lifetimeInMinutes;

    public GenerateTokenRequest(TokenAccessLevel accessLevel, String datasetId, Boolean allowSaveAs, EffectiveIdentity identity, Integer lifetimeInMinutes) {
        this.accessLevel = accessLevel;
        this.datasetId = datasetId;
        this.allowSaveAs = allowSaveAs;
        this.identities = Collections.singletonList(identity);
        this.lifetimeInMinutes = lifetimeInMinutes;
    }

    public GenerateTokenRequest(TokenAccessLevel accessLevel, Boolean allowSaveAs, EffectiveIdentity identity, Integer lifetimeInMinutes) {
        this(accessLevel, null, allowSaveAs, identity, lifetimeInMinutes);
    }

    public GenerateTokenRequest(TokenAccessLevel accessLevel, String datasetId, EffectiveIdentity identity) {
        this(accessLevel, datasetId, null, identity, null);
    }

    public GenerateTokenRequest(TokenAccessLevel accessLevel, EffectiveIdentity identity) {
        this(accessLevel, null, null, identity, null);
    }

    public GenerateTokenRequest() {
    }
    public GenerateTokenRequest(TokenAccessLevel accessLevel) {
    	this.accessLevel=accessLevel;
    }

    public GenerateTokenRequest(TokenAccessLevel accessLevel, String datasetId, Boolean allowSaveAs, List<EffectiveIdentity> identities, Integer lifetimeInMinutes) {
        this.accessLevel = accessLevel;
        this.datasetId = datasetId;
        this.allowSaveAs = allowSaveAs;
        this.identities = identities;
        this.lifetimeInMinutes = lifetimeInMinutes;
    }

    // Getters and setters
    public TokenAccessLevel getAccessLevel() { return accessLevel; }
    public void setAccessLevel(TokenAccessLevel accessLevel) { this.accessLevel = accessLevel; }

    public String getDatasetId() { return datasetId; }
    public void setDatasetId(String datasetId) { this.datasetId = datasetId; }

    public Boolean getAllowSaveAs() { return allowSaveAs; }
    public void setAllowSaveAs(Boolean allowSaveAs) { this.allowSaveAs = allowSaveAs; }

    public List<EffectiveIdentity> getIdentities() { return identities; }
    public void setIdentities(List<EffectiveIdentity> identities) { this.identities = identities; }

    public Integer getLifetimeInMinutes() { return lifetimeInMinutes; }
    public void setLifetimeInMinutes(Integer lifetimeInMinutes) { this.lifetimeInMinutes = lifetimeInMinutes; }
}
