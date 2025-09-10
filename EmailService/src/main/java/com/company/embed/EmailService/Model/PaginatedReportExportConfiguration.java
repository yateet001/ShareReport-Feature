package com.company.embed.EmailService.Model;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

public class PaginatedReportExportConfiguration {

    @JsonProperty("identities")
    private List<EffectiveIdentity> identities;

    @JsonProperty("formatSettings")
    private Map<String, String> formatSettings;

    @JsonProperty("parameterValues")
    private List<ParameterValue> parameterValues;

    // Default constructor
    public PaginatedReportExportConfiguration() {
    }

    // Parameterized constructor
    public PaginatedReportExportConfiguration(List<EffectiveIdentity> identities,
                                              Map<String, String> formatSettings,
                                              List<ParameterValue> parameterValues) {
        this.identities = identities;
        this.formatSettings = formatSettings;
        this.parameterValues = parameterValues;
    }

    // Getters and Setters
    public List<EffectiveIdentity> getIdentities() {
        return identities;
    }

    public void setIdentities(List<EffectiveIdentity> identities) {
        this.identities = identities;
    }

    public Map<String, String> getFormatSettings() {
        return formatSettings;
    }

    public void setFormatSettings(Map<String, String> formatSettings) {
        this.formatSettings = formatSettings;
    }

    public List<ParameterValue> getParameterValues() {
        return parameterValues;
    }

    public void setParameterValues(List<ParameterValue> parameterValues) {
        this.parameterValues = parameterValues;
    }
}
