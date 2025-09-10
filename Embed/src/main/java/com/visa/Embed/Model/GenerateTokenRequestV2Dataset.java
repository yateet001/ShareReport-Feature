package com.visa.Embed.Model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class GenerateTokenRequestV2Dataset {

    @JsonProperty("id")
    private String id;

    @JsonProperty("xmlaPermissions")
    private XmlaPermissions xmlaPermissions; // Nullable in Java by default

    // Default constructor
    public GenerateTokenRequestV2Dataset() {}

    // Parameterized constructor
    public GenerateTokenRequestV2Dataset(String id, XmlaPermissions xmlaPermissions) {
        this.id = id;
        this.xmlaPermissions = xmlaPermissions;
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public XmlaPermissions getXmlaPermissions() {
        return xmlaPermissions;
    }

    public void setXmlaPermissions(XmlaPermissions xmlaPermissions) {
        this.xmlaPermissions = xmlaPermissions;
    }

    // Validation method
    public void validate() {
        if (this.id == null) {
            throw new IllegalArgumentException("Validation failed: 'Id' cannot be null.");
        }
    }
}
