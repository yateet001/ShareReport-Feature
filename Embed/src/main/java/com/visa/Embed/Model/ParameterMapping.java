package com.visa.Embed.Model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import lombok.Getter;
import lombok.Setter;

/**
 * Class for representing ParameterMapping.
 */
@Getter
@Setter
@JsonInclude(Include.NON_NULL)
public class ParameterMapping {
    private String columnName;
    private String columnLabel;
 // Getter
    public String getColumnName() {
        return columnName;
    }

    // Setter
    public void setColumnName(String columnName) {
        this.columnName = columnName;
    }

    // Getter for value
    public String getValue() {
        return columnLabel;
    }

    // Setter for value
    public void setValue(String columnLabel) {
        this.columnLabel = columnLabel;
    }
}