package com.visa.Embed.Model;

import java.util.List;
import java.util.UUID;

/**
 * Class for storing details of an embed config report.
 */
public class EmbedConfigReportRequestBody {

    /**
     * A public property of type list of UUID that has both a getter and a setter method,
     * which allows for getting and setting the value of the ReportIds property.
     */
    private List<UUID> reportIds;

    /**
     * A public property of type list of UUID that has both a getter and a setter method,
     * which allows for getting and setting the value of the DatasetIds property.
     */
    private List<UUID> datasetIds;

    public List<UUID> getReportIds() {
        return reportIds;
    }

    public void setReportIds(List<UUID> reportIds) {
        this.reportIds = reportIds;
    }

    public List<UUID> getDatasetIds() {
        return datasetIds;
    }

    public void setDatasetIds(List<UUID> datasetIds) {
        this.datasetIds = datasetIds;
    }
}