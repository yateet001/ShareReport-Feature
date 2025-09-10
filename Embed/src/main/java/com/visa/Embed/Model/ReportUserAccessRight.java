package com.visa.Embed.Model;

import com.fasterxml.jackson.annotation.JsonValue;
import java.util.Objects;

public final class ReportUserAccessRight {

    public static final ReportUserAccessRight NONE = new ReportUserAccessRight("None");
    public static final ReportUserAccessRight READ = new ReportUserAccessRight("Read");
    public static final ReportUserAccessRight READ_WRITE = new ReportUserAccessRight("ReadWrite");
    public static final ReportUserAccessRight READ_RESHARE = new ReportUserAccessRight("ReadReshare");
    public static final ReportUserAccessRight READ_COPY = new ReportUserAccessRight("ReadCopy");
    public static final ReportUserAccessRight OWNER = new ReportUserAccessRight("Owner");

    private final String value;

    private ReportUserAccessRight(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    // Factory to allow implicit-style creation from String
    public static ReportUserAccessRight fromString(String value) {
        if (value == null) return null;

        switch (value) {
            case "None": return NONE;
            case "Read": return READ;
            case "ReadWrite": return READ_WRITE;
            case "ReadReshare": return READ_RESHARE;
            case "ReadCopy": return READ_COPY;
            case "Owner": return OWNER;
            default: return new ReportUserAccessRight(value); // allow forward compatibility
        }
    }

    @Override
    public String toString() {
        return value;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof ReportUserAccessRight)) return false;
        ReportUserAccessRight other = (ReportUserAccessRight) obj;
        return Objects.equals(value, other.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }
}
