package com.company.embed.EmailService.Model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ExportReportPage {

    @JsonProperty("pageName")
    private String pageName;

    @JsonProperty("visualName")
    private String visualName;

    @JsonProperty("bookmark")
    private PageBookmark bookmark;

    // Default constructor
    public ExportReportPage() {
    }

    // Parameterized constructor
    public ExportReportPage(String pageName, String visualName, PageBookmark bookmark) {
        this.pageName = pageName;
        this.visualName = visualName;
        this.bookmark = bookmark;
    }

    // Getters and Setters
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

    public PageBookmark getBookmark() {
        return bookmark;
    }

    public void setBookmark(PageBookmark bookmark) {
        this.bookmark = bookmark;
    }

    // Validation method
    public void validate() {
        if (this.pageName == null) {
            throw new ValidationException(ValidationRules.CANNOT_BE_NULL, "PageName");
        }
    }
}
