package com.visa.Embed.Model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ReportUser extends User {

    @JsonProperty("reportUserAccessRight")
    private ReportUserAccessRight reportUserAccessRight;

    // Constructors
    public ReportUser() {
    }

    public ReportUser(String identifier,
                      PrincipalType principalType,
                      ReportUserAccessRight reportUserAccessRight,
                      String emailAddress,
                      String displayName,
                      String graphId,
                      String userType,
                      ServicePrincipalProfile profile) {
        super(identifier, principalType, emailAddress, displayName, graphId, userType, profile);
        this.reportUserAccessRight = reportUserAccessRight;
    }

    // Getter & Setter
    public ReportUserAccessRight getReportUserAccessRight() {
        return reportUserAccessRight;
    }

    public void setReportUserAccessRight(ReportUserAccessRight reportUserAccessRight) {
        this.reportUserAccessRight = reportUserAccessRight;
    }

    // Validation
    @Override
    public void validate() {
        super.validate();
    }
}
