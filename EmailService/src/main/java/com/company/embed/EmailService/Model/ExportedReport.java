package com.company.embed.EmailService.Model;

import java.util.List;

/**
 * Class for exported report.
 */
public class ExportedReport {

    private List<ParameterValue> reportParameter;

    public List<ParameterValue> getReportParameter() { return reportParameter; }
    public void setReportParameter(List<ParameterValue> reportParameter) { this.reportParameter = reportParameter; }
}