package com.company.embed.EmailService.Model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Class for storing report parameters.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ReportParameterModel {

    private String columnName;

    @JsonProperty("ColumnLabel") // explicitly map JSON property
    private String columnLabel;

    // Getters and Setters
    public String getColumnName() { return columnName; }
    public void setColumnName(String columnName) { this.columnName = columnName; }

    public String getColumnLabel() { return columnLabel; }
    public void setColumnLabel(String columnLabel) { this.columnLabel = columnLabel; }
}