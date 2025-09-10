package com.visa.Embed.Model;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public class Pages {

    @JsonProperty("odata.context")
    private String odataContext;

    @JsonProperty("value")
    private List<Page> value;

    // Default constructor
    public Pages() {
    }

    // Parameterized constructor
    public Pages(String odataContext, List<Page> value) {
        this.odataContext = odataContext;
        this.value = value;
    }

    // Getters and Setters
    public String getOdataContext() {
        return odataContext;
    }

    public void setOdataContext(String odataContext) {
        this.odataContext = odataContext;
    }

    public List<Page> getValue() {
        return value;
    }

    public void setValue(List<Page> value) {
        this.value = value;
    }
}
