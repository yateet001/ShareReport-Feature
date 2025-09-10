package com.visa.Embed.Model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import java.util.Objects;

public final class XmlaPermissions {

    public static final XmlaPermissions OFF = new XmlaPermissions("Off");
    public static final XmlaPermissions READ_ONLY = new XmlaPermissions("ReadOnly");

    private final String underlyingValue;

    private XmlaPermissions(String value) {
        this.underlyingValue = value;
    }

    @JsonValue
    @Override
    public String toString() {
        return underlyingValue;
    }

    @JsonCreator
    public static XmlaPermissions fromString(String value) {
        if (value == null) return null;
        switch (value) {
            case "Off":
                return OFF;
            case "ReadOnly":
                return READ_ONLY;
            default:
                return new XmlaPermissions(value); // Allow extensibility
        }
    }

    public boolean equals(XmlaPermissions other) {
        return other != null && Objects.equals(this.underlyingValue, other.underlyingValue);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj instanceof XmlaPermissions) {
            return equals((XmlaPermissions) obj);
        }
        return false;
    }

    @Override
    public int hashCode() {
        return Objects.hash(underlyingValue);
    }
}
