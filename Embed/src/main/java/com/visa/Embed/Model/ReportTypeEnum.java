package com.visa.Embed.Model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * Enum for report type.
 */
public enum ReportTypeEnum {
    ALL("all"),
    REPORT("report"),
    PAGINATED("paginated");

    private final String value;

    ReportTypeEnum(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static ReportTypeEnum fromValue(String value) {
        for (ReportTypeEnum type : ReportTypeEnum.values()) {
            if (type.value.equalsIgnoreCase(value)) {
                return type;
            }
        }
        throw new IllegalArgumentException("Unknown ReportTypeEnum: " + value);
    }
}