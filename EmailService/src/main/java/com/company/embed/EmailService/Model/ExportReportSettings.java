package com.company.embed.EmailService.Model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ExportReportSettings {

    @JsonProperty("locale")
    private String locale;

    @JsonProperty("includeHiddenPages")
    private Boolean includeHiddenPages;

    // Default constructor
    public ExportReportSettings() {
    }

    // Parameterized constructor
    public ExportReportSettings(String locale, Boolean includeHiddenPages) {
        this.locale = locale;
        this.includeHiddenPages = includeHiddenPages;
    }

    // Getters and Setters
    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public Boolean getIncludeHiddenPages() {
        return includeHiddenPages;
    }

    public void setIncludeHiddenPages(Boolean includeHiddenPages) {
        this.includeHiddenPages = includeHiddenPages;
    }
}
