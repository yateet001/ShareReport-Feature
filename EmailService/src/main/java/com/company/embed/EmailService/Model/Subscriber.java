package com.company.embed.EmailService.Model;

/**
 * Class representing a subscriber.
 */
public class Subscriber {

    /**
     * Email of the subscriber.
     */
    private String email;

    /**
     * Unique ID of the subscriber.
     */
    private String id;

    // Getters and Setters
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
}