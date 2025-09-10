package com.visa.Embed.Model;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.UUID;


/**
 * Represents a user with whom a report is shared.
 */
public class SharedUser {

    /**
     * The unique identifier of the user.
     */
    @JsonProperty("userId")
    private UUID userId;

    /**
     * The email address of the user.
     */
    @JsonProperty("email")
    private String email;

    // Default constructor
    public SharedUser() {
    }

    // Parameterized constructor
    public SharedUser(UUID userId, String email) {
        this.userId = userId;
        this.email = email;
    }

    // Getters and Setters
    public UUID getUserId() {
        return userId;
    }

    public void setUserId(UUID userId) {
        this.userId = userId;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
