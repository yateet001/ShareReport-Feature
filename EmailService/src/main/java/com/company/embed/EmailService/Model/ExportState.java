package com.company.embed.EmailService.Model;

import com.fasterxml.jackson.annotation.JsonProperty;

public enum ExportState {

    @JsonProperty("Undefined")
    UNDEFINED,

    @JsonProperty("NotStarted")
    NOT_STARTED,

    @JsonProperty("Running")
    RUNNING,

    @JsonProperty("Succeeded")
    SUCCEEDED,

    @JsonProperty("Failed")
    FAILED
}
