package com.company.embed.EmailService.Model;

/**
 * Class for representing response.
 */
public class ResponseModel {

    /**
     * Message of the response.
     */
    private String message;

    /**
     * Status code of the response.
     */
    private int statusCode;

    // Getters and Setters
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
