package com.visa.Embed.Model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import java.util.Objects;

public final class PrincipalType {

    public static final PrincipalType NONE = new PrincipalType("None");
    public static final PrincipalType USER = new PrincipalType("User");
    public static final PrincipalType GROUP = new PrincipalType("Group");
    public static final PrincipalType APP = new PrincipalType("App");

    private final String value;

    private PrincipalType(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static PrincipalType fromValue(String value) {
        if (value == null) {
            return null;
        }
        switch (value) {
            case "None": return NONE;
            case "User": return USER;
            case "Group": return GROUP;
            case "App": return APP;
            default: return new PrincipalType(value); // fallback for unknown values
        }
    }

    @Override
    public String toString() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof PrincipalType)) return false;
        PrincipalType that = (PrincipalType) o;
        return Objects.equals(value, that.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }
}
