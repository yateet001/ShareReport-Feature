package com.visa.Embed.Model;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Objects;

public class DatasourceIdentity {

    @JsonProperty("identityBlob")
    private String identityBlob;

    @JsonProperty("datasources")
    private List<DatasourceSelector> datasources;

    // Default constructor
    public DatasourceIdentity() {
    }

    // Parameterized constructor
    public DatasourceIdentity(String identityBlob, List<DatasourceSelector> datasources) {
        this.identityBlob = identityBlob;
        this.datasources = datasources;
    }

    // Getters and Setters
    public String getIdentityBlob() {
        return identityBlob;
    }

    public void setIdentityBlob(String identityBlob) {
        this.identityBlob = identityBlob;
    }

    public List<DatasourceSelector> getDatasources() {
        return datasources;
    }

    public void setDatasources(List<DatasourceSelector> datasources) {
        this.datasources = datasources;
    }

    // Validation method
    public void validate() {
        if (identityBlob == null) {
            throw new IllegalArgumentException("IdentityBlob cannot be null");
        }

        if (datasources == null) {
            throw new IllegalArgumentException("Datasources cannot be null");
        }

        for (DatasourceSelector datasource : datasources) {
            if (datasource != null) {
                datasource.validate();
            }
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof DatasourceIdentity)) return false;
        DatasourceIdentity that = (DatasourceIdentity) o;
        return Objects.equals(identityBlob, that.identityBlob) &&
               Objects.equals(datasources, that.datasources);
    }

    @Override
    public int hashCode() {
        return Objects.hash(identityBlob, datasources);
    }

    @Override
    public String toString() {
        return "DatasourceIdentity{" +
                "identityBlob='" + identityBlob + '\'' +
                ", datasources=" + datasources +
                '}';
    }
}
