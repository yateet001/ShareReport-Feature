package com.visa.Embed.Model;

import com.fasterxml.jackson.annotation.JsonProperty;

public enum FileFormat {

    @JsonProperty("PPTX")
    PPTX,

    @JsonProperty("PDF")
    PDF,

    @JsonProperty("PNG")
    PNG,

    @JsonProperty("IMAGE")
    IMAGE,

    @JsonProperty("XLSX")
    XLSX,

    @JsonProperty("DOCX")
    DOCX,

    @JsonProperty("CSV")
    CSV,

    @JsonProperty("XML")
    XML,

    @JsonProperty("MHTML")
    MHTML,

    @JsonProperty("ACCESSIBLEPDF")
    ACCESSIBLEPDF
}
