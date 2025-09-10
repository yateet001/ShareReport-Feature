package com.visa.Embed.Model;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;
/**
 * Class for export status request parameters.
 */
class ExportStatusRequestParams {

    @NotNull
    @JsonProperty(required = true)
    private UUID reportId;

    @NotNull
    private String exportId;

    public UUID getReportId() {
        return reportId;
    }

    public void setReportId(UUID reportId) {
        this.reportId = reportId;
    }

    public String getExportId() {
        return exportId;
    }

    public void setExportId(String exportId) {
        this.exportId = exportId;
    }
}
