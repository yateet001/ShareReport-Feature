package com.visa.Embed.Model;

import java.util.*;

import jakarta.validation.constraints.NotNull;

/**
 * Class for representing favorite tenant mapping.
 */
public class FavoriteTenantMap {

    @NotNull
    private UUID tenantId;
    private String favoriteReport;

    public UUID getTenantId() {
        return tenantId;
    }

    public void setTenantId(UUID tenantId) {
        this.tenantId = tenantId;
    }

    public String getFavoriteReport() {
        return favoriteReport;
    }

    public void setFavoriteReport(String favoriteReport) {
        this.favoriteReport = favoriteReport;
    }
}
