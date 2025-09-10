package com.visa.Embed.Model;

import java.util.UUID;

import jakarta.validation.constraints.NotNull;

/**
 * Class for representing the theme and tenant mapping.
 */
public class ThemeTenantMap {

    private UUID themeId;
    @NotNull
    private UUID tenantId;

    public UUID getThemeId() {
        return themeId;
    }

    public void setThemeId(UUID themeId) {
        this.themeId = themeId;
    }

    public UUID getTenantId() {
        return tenantId;
    }

    public void setTenantId(UUID tenantId) {
        this.tenantId = tenantId;
    }
}
