package com.company.embed.EmailService.Model;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public class Groups {

    @JsonProperty("odata.context")
    private String odatacontext;

    @JsonProperty("value")
    private List<Group> value;

    // Default constructor
    public Groups() {
    }

    // Parameterized constructor
    public Groups(String odatacontext, List<Group> value) {
        this.odatacontext = odatacontext;
        this.value = value;
    }

    // Getter and Setter for odatacontext
    public String getOdatacontext() {
        return odatacontext;
    }

    public void setOdatacontext(String odatacontext) {
        this.odatacontext = odatacontext;
    }

    // Getter and Setter for value
    public List<Group> getValue() {
        return value;
    }

    public void setValue(List<Group> value) {
        this.value = value;
    }
}
