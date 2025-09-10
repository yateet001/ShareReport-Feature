package com.company.embed.EmailService.Model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class PageBookmark {

    @JsonProperty("name")
    private String name;

    @JsonProperty("state")
    private String state;

    // Default constructor
    public PageBookmark() {
    }

    // Parameterized constructor
    public PageBookmark(String name, String state) {
        this.name = name;
        this.state = state;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }
}
