package com.visa.Embed.Model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Page {

    @JsonProperty("name")
    private String name;

    @JsonProperty("displayName")
    private String displayName;

    @JsonProperty("order")
    private Integer order; // nullable int -> Integer

    // Default constructor
    public Page() {
    }

    // Parameterized constructor
    public Page(String name, String displayName, Integer order) {
        this.name = name;
        this.displayName = displayName;
        this.order = order;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDisplayName() {
        return displayName;
    }

    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }

    public Integer getOrder() {
        return order;
    }

    public void setOrder(Integer order) {
        this.order = order;
    }
}
