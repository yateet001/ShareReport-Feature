package com.visa.Embed.Model;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public class GenerateTokenRequestV2 {

    @JsonProperty("datasets")
    private List<GenerateTokenRequestV2Dataset> datasets;

    @JsonProperty("reports")
    private List<GenerateTokenRequestV2Report> reports;

    @JsonProperty("targetWorkspaces")
    private List<GenerateTokenRequestV2TargetWorkspace> targetWorkspaces;

    @JsonProperty("identities")
    private List<EffectiveIdentity> identities;

    @JsonProperty("lifetimeInMinutes")
    private Integer lifetimeInMinutes;

    @JsonProperty("datasourceIdentities")
    private List<DatasourceIdentity> datasourceIdentities;

    // Default constructor
    public GenerateTokenRequestV2() {}

    // Parameterized constructor
    public GenerateTokenRequestV2(
            List<GenerateTokenRequestV2Dataset> datasets,
            List<GenerateTokenRequestV2Report> reports,
            List<GenerateTokenRequestV2TargetWorkspace> targetWorkspaces,
            List<EffectiveIdentity> identities,
            Integer lifetimeInMinutes,
            List<DatasourceIdentity> datasourceIdentities) {
        this.datasets = datasets;
        this.reports = reports;
        this.targetWorkspaces = targetWorkspaces;
        this.identities = identities;
        this.lifetimeInMinutes = lifetimeInMinutes;
        this.datasourceIdentities = datasourceIdentities;
    }

    // Getters and Setters
    public List<GenerateTokenRequestV2Dataset> getDatasets() {
        return datasets;
    }

    public void setDatasets(List<GenerateTokenRequestV2Dataset> datasets) {
        this.datasets = datasets;
    }

    public List<GenerateTokenRequestV2Report> getReports() {
        return reports;
    }

    public void setReports(List<GenerateTokenRequestV2Report> reports) {
        this.reports = reports;
    }

    public List<GenerateTokenRequestV2TargetWorkspace> getTargetWorkspaces() {
        return targetWorkspaces;
    }

    public void setTargetWorkspaces(List<GenerateTokenRequestV2TargetWorkspace> targetWorkspaces) {
        this.targetWorkspaces = targetWorkspaces;
    }

    public List<EffectiveIdentity> getIdentities() {
        return identities;
    }

    public void setIdentities(List<EffectiveIdentity> identities) {
        this.identities = identities;
    }

    public Integer getLifetimeInMinutes() {
        return lifetimeInMinutes;
    }

    public void setLifetimeInMinutes(Integer lifetimeInMinutes) {
        this.lifetimeInMinutes = lifetimeInMinutes;
    }

    public List<DatasourceIdentity> getDatasourceIdentities() {
        return datasourceIdentities;
    }

    public void setDatasourceIdentities(List<DatasourceIdentity> datasourceIdentities) {
        this.datasourceIdentities = datasourceIdentities;
    }
}
