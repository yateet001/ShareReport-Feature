package com.visa.Embed.Model;

/**
 * Class representing a subscriber.
 */
public class Subscriber {

    private String email;
    private String id;

    public Subscriber() {}

    public Subscriber(String email, String id) {
        this.email = email;
        this.id = id;
    }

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
