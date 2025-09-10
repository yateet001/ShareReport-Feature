package com.visa.Embed.Model;

public class ResponseModel {
    private String message;
    private int statusCode;

    // Default constructor
    public ResponseModel() {
        this.message = "Success Message";
        this.statusCode = 200;
    }

    // Parameterized constructor
    public ResponseModel(String message, int statusCode) {
        this.message = message;
        this.statusCode = statusCode;
    }

    // Getters & Setters
    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public int getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(int statusCode) {
        this.statusCode = statusCode;
    }
}
