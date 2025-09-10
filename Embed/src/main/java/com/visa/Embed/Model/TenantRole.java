package com.visa.Embed.Model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * Enum for tenant level role.
 */
public enum TenantRole {
    OWNER("Owner"),
    EXPORTER("Exporter"),
    CONTRIBUTOR("Contributor"),
    VIEWER("Viewer");

    private final String value;

    TenantRole(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static TenantRole fromValue(String value) {
        for (TenantRole role : TenantRole.values()) {
            if (role.value.equalsIgnoreCase(value)) {
                return role;
            }
        }
        throw new IllegalArgumentException("Unknown role: " + value);
    }
}