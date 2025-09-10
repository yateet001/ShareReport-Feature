package com.visa.Embed.Model;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.OffsetDateTime;
import java.util.UUID;

/**
 * Represents a Power BI embed token response.
 */
public class EmbedToken {
	
	@JsonProperty("token")
    private String token;

    @JsonProperty("tokenId")
    private UUID tokenId;

    @JsonProperty("expiration")
    private OffsetDateTime expiration;
    
    // Default constructor
    public EmbedToken() {
    }

    // Parameterized constructor
    public EmbedToken(String token, UUID tokenId, OffsetDateTime expiration) {
        this.token = token;
        this.tokenId = tokenId;
        this.expiration = expiration;
    }
    
    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public UUID getTokenId() {
        return tokenId;
    }

    public void setTokenId(UUID tokenId) {
        this.tokenId = tokenId;
    }

    public OffsetDateTime getExpiration() {
        return expiration;
    }

    public void setExpiration(OffsetDateTime expiration) {
        this.expiration = expiration;
    }
    
    /**
     * Validate the EmbedToken object.
     */
    public void validate() {
        if (token == null) {
            throw new IllegalArgumentException("Token cannot be null");
        }
    }
}
