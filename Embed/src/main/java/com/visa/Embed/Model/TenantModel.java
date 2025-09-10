package com.visa.Embed.Model;

import java.util.UUID;

/**
 * Class for storing details about tenant.
 */
public class TenantModel {

    /**
     * A unique identifier for the tenant.
     */
    private UUID tenantId;

    /**
     * Name of the tenant.
     */
    private String tenantName;

    /**
     * Service principal profile ID.
     */
    private UUID servicePrincipalProfileId;

    public UUID getTenantId() {
        return tenantId;
    }

    public void setTenantId(UUID tenantId) {
        this.tenantId = tenantId;
    }

    public String getTenantName() {
        return tenantName;
    }

    public void setTenantName(String tenantName) {
        this.tenantName = tenantName;
    }

    public UUID getServicePrincipalProfileId() {
        return servicePrincipalProfileId;
    }

    public void setServicePrincipalProfileId(UUID servicePrincipalProfileId) {
        this.servicePrincipalProfileId = servicePrincipalProfileId;
    }
}