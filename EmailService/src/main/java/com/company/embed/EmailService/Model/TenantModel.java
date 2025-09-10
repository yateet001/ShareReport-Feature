package com.company.embed.EmailService.Model;

import java.util.UUID;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Column;

/**
 * Model class representing a Tenant.
 */
@Entity
public class TenantModel {

    @Id
    private UUID tenantId;

    @Column(nullable = false)
    private String tenantName;

    private UUID servicePrincipalProfileId;

    // Getters and Setters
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
