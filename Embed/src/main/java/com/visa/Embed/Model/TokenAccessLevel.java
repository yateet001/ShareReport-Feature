package com.visa.Embed.Model;

import com.fasterxml.jackson.annotation.JsonValue;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import java.util.Objects;

@JsonSerialize(using = TokenAccessLevelSerializer.class)
@JsonDeserialize(using = TokenAccessLevelDeserializer.class) // Assuming you have a converter
public final class TokenAccessLevel {

    public static final TokenAccessLevel VIEW = new TokenAccessLevel("View");
    public static final TokenAccessLevel EDIT = new TokenAccessLevel("Edit");
    public static final TokenAccessLevel CREATE = new TokenAccessLevel("Create");

    private final String underlyingValue;

    private TokenAccessLevel(String underlyingValue) {
        this.underlyingValue = underlyingValue;
    }

    @JsonValue
    @Override
    public String toString() {
        return underlyingValue;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof TokenAccessLevel)) return false;
        TokenAccessLevel other = (TokenAccessLevel) obj;
        return Objects.equals(this.underlyingValue, other.underlyingValue);
    }

    @Override
    public int hashCode() {
        return Objects.hash(underlyingValue);
    }

    // Optional: static factory for dynamic values
    public static TokenAccessLevel fromString(String value) {
        if (value == null) return null;
        switch (value) {
            case "View": return VIEW;
            case "Edit": return EDIT;
            case "Create": return CREATE;
            default: return new TokenAccessLevel(value);
        }
    }

    public String getUnderlyingValue() {
        return underlyingValue;
    }
}
