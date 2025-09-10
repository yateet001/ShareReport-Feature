package com.visa.Embed.Model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * Enum representing the export state.
 */
public enum ExportState {
    Undefined("Undefined"),
    NotStarted("NotStarted"),
    Running("Running"),
    Succeeded("Succeeded"),
    Failed("Failed");

    private final String value;

    ExportState(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static ExportState fromValue(String value) {
        for (ExportState state : ExportState.values()) {
            if (state.value.equalsIgnoreCase(value)) {
                return state;
            }
        }
        throw new IllegalArgumentException("Unknown export state: " + value);
    }
}
