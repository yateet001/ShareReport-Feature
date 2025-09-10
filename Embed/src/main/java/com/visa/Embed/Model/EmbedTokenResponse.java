package com.visa.Embed.Model;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;

/**
 * Class for representing embed token response.
 */
public class EmbedTokenResponse {

    private String token;
    private UUID tokenId;
    private OffsetDateTime expiration;
    private List<UUID> datasetWithRls;
    private String warningMessage;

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

    public List<UUID> getDatasetWithRls() {
        return datasetWithRls;
    }

    public void setDatasetWithRls(List<UUID> datasetWithRls) {
        this.datasetWithRls = datasetWithRls;
    }

    public String getWarningMessage() {
        return warningMessage;
    }

    public void setWarningMessage(String warningMessage) {
        this.warningMessage = warningMessage;
    }
}