package com.company.embed.EmailService.Model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ExportFilter {

    @JsonProperty("filter")
    private String filter;

    // Default constructor
    public ExportFilter() {
    }

    // Parameterized constructor
    public ExportFilter(String filter) {
        this.filter = filter;
    }

    // Getter and Setter
    public String getFilter() {
        return filter;
    }

    public void setFilter(String filter) {
        this.filter = filter;
    }
}
