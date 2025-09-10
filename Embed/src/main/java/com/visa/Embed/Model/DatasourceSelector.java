package com.visa.Embed.Model;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

public class DatasourceSelector {

    @JsonProperty("datasourceType")
    private String datasourceType;

    @JsonProperty("connectionDetails")
    private DatasourceConnectionDetails connectionDetails;

    // Default constructor
    public DatasourceSelector() {
    }

    // Parameterized constructor
    public DatasourceSelector(String datasourceType, DatasourceConnectionDetails connectionDetails) {
        this.datasourceType = datasourceType;
        this.connectionDetails = connectionDetails;
    }

    // Getters and Setters
    public String getDatasourceType() {
        return datasourceType;
    }

    public void setDatasourceType(String datasourceType) {
        this.datasourceType = datasourceType;
    }

    public DatasourceConnectionDetails getConnectionDetails() {
        return connectionDetails;
    }

    public void setConnectionDetails(DatasourceConnectionDetails connectionDetails) {
        this.connectionDetails = connectionDetails;
    }

    // Validation method
    public void validate() {
        if (datasourceType == null) {
            throw new IllegalArgumentException("DatasourceType cannot be null");
        }

        if (connectionDetails == null) {
            throw new IllegalArgumentException("ConnectionDetails cannot be null");
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof DatasourceSelector)) return false;
        DatasourceSelector that = (DatasourceSelector) o;
        return Objects.equals(datasourceType, that.datasourceType) &&
               Objects.equals(connectionDetails, that.connectionDetails);
    }

    @Override
    public int hashCode() {
        return Objects.hash(datasourceType, connectionDetails);
    }

    @Override
    public String toString() {
        return "DatasourceSelector{" +
                "datasourceType='" + datasourceType + '\'' +
                ", connectionDetails=" + connectionDetails +
                '}';
    }
}
