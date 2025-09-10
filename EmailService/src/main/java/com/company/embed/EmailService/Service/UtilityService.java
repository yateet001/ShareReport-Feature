package com.company.embed.EmailService.Service;

import com.company.embed.EmailService.Interface.IKeyvault;
import com.company.embed.EmailService.Interface.ITokenManager;
import com.company.embed.EmailService.Interface.IPowerBIClientWrapper;
import com.company.embed.EmailService.Interface.IUtilityService;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@Service
public class UtilityService implements IUtilityService {

    private final String tenantId;
    private final String clientId;
    private final String clientSecret;
    private final ITokenManager tokenManager;
    private final IPowerBIClientWrapper powerBIClientWrapper;

    public UtilityService(IKeyvault keyvault,
                          ITokenManager tokenManager,
                          IPowerBIClientWrapper powerBIClientWrapper) {
        this.tenantId = keyvault.getTenantId();
        this.clientId = keyvault.getClientId();
        this.clientSecret = keyvault.getClientSecret();
        this.tokenManager = tokenManager;
        this.powerBIClientWrapper = powerBIClientWrapper;
    }

    /**
     * Generates and returns the connection string for accessing the Power BI service.
     */
    @Override
    public String getConnectionString(String serverName, String initialCatalog) {
        String encodedServerName = URLEncoder.encode(serverName, StandardCharsets.UTF_8);
        return String.format(
                "Data Source=powerbi://api.powerbi.com/v1.0/myorg/%s;Initial Catalog=%s;User ID=app:%s@%s;Password=%s",
                encodedServerName,
                initialCatalog,
                clientId,
                tenantId,
                clientSecret
        );
    }

    /**
     * Retrieves the workspace name based on the provided tenant ID.
     */
    @Override
    public CompletableFuture<String> getWorkspaceName(String tenantId) {
        return tokenManager.getAccessToken()
                .thenCompose(token -> {
                    String powerBiApiUrl = "https://api.powerbi.com";

                    // Create Power BI client using wrapper
                    var powerBiClient = powerBIClientWrapper.getPowerBIClient(URI.create(powerBiApiUrl), token);

                    // Fetch groups asynchronously
                    return powerBIClientWrapper.getGroupsAsync(powerBiClient)
                            .thenApply(groups -> {
                                if (groups == null || groups.getValue().isEmpty()) {
                                    throw new RuntimeException("No workspaces found.");
                                }

                                // Try parsing tenantId as UUID
                                try {
                                    UUID tenantGuid = UUID.fromString(tenantId);
                                    Optional<GroupInfo> workspace = groups.getValue().stream()
                                            .filter(g -> g.getId().equals(tenantGuid))
                                            .map(g -> new GroupInfo(UUID.fromString(g.getId().toString()), g.getName()))
                                            .findFirst();

                                    if (workspace.isPresent()) {
                                        return workspace.get().getName();
                                    }
                                } catch (IllegalArgumentException e) {
                                    throw new RuntimeException("Invalid tenantId format.");
                                }

                                throw new RuntimeException("Workspace not found for the specified tenantId.");
                            });
                });
    }

    // Example DTO for workspace
    public static class GroupInfo {
        private UUID id;
        private String name;

        public GroupInfo(UUID id, String name) {
            this.id = id;
            this.name = name;
        }

        public UUID getId() {
            return id;
        }

        public String getName() {
            return name;
        }
    }
}
