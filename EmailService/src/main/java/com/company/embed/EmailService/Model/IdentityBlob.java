package com.company.embed.EmailService.Model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class IdentityBlob {

    @JsonProperty("value")
    private String value;

    // Default constructor
    public IdentityBlob() {
    }

    // Parameterized constructor
    public IdentityBlob(String value) {
        this.value = value;
    }

    // Getter and Setter
    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    // Validation logic
    public void validate() {
        if (value == null) {
            throw new ValidationException("Value cannot be null");
        }
    }
}
