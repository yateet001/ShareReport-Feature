package com.visa.Embed.Model;

import jakarta.validation.constraints.NotNull;
import java.util.List;
import java.util.UUID;


/**
 * Class for export file.
 */
public class ExportReportConfiguration {

    @NotNull
    private UUID reportId;

    @NotNull
    private String exportType;

    @NotNull
    private boolean isPaginated;

    private String filter;
    private String bookmarkState;
    private String pageName;
    private String visualName;
    private List<ParameterValue> reportParameter;

    public UUID getReportId() {
        return reportId;
    }

    public void setReportId(UUID reportId) {
        this.reportId = reportId;
    }

    public String getExportType() {
        return exportType;
    }

    public void setExportType(String exportType) {
        this.exportType = exportType;
    }

    public boolean isPaginated() {
        return isPaginated;
    }

    public void setPaginated(boolean paginated) {
        isPaginated = paginated;
    }

    public String getFilter() {
        return filter;
    }

    public void setFilter(String filter) {
        this.filter = filter;
    }

    public String getBookmarkState() {
        return bookmarkState;
    }

    public void setBookmarkState(String bookmarkState) {
        this.bookmarkState = bookmarkState;
    }

    public String getPageName() {
        return pageName;
    }

    public void setPageName(String pageName) {
        this.pageName = pageName;
    }

    public String getVisualName() {
        return visualName;
    }

    public void setVisualName(String visualName) {
        this.visualName = visualName;
    }

    public List<ParameterValue> getReportParameter() {
        return reportParameter;
    }

    public void setReportParameter(List<ParameterValue> reportParameter) {
        this.reportParameter = reportParameter;
    }
}
