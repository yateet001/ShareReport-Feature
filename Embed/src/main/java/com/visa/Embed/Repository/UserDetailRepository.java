package com.visa.Embed.Repository;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.visa.Embed.Common.SQLConstants;
import com.visa.Embed.Interface.IExecuteProcedure;
import com.visa.Embed.Interface.IUserDetailsRepository;
import com.visa.Embed.Model.*;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

/**
 * Repository for storing and retrieving user detail data.
 */
@Repository
public class UserDetailRepository implements IUserDetailsRepository {

    private final IExecuteProcedure executeProcedure;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public UserDetailRepository(IExecuteProcedure executeProcedure) {
        this.executeProcedure = executeProcedure;
    }

    /**
     * Method to get user.
     */
    @Override
    public CompletableFuture<UserDetailView> getUser(UUID userId) {
        return CompletableFuture.supplyAsync(() -> {
            try {
                Map<String, Object> parameters = new HashMap<>();
                parameters.put(SQLConstants.USER_ID, userId.toString());

                CompletableFuture<List<Map<String, Object>>> FutureUsers =
                        executeProcedure.executeReadProcedure(parameters, SQLConstants.USER_DETAILS_SP);
                List<Map<String, Object>>users= FutureUsers.get();

                if (users == null || users.isEmpty()) {
                    return null;
                }

                Set<UUID> tenantIds = new HashSet<>();
                List<UserTenantView> userTenantViews = new ArrayList<>();

                for (Map<String, Object> row : users) {
                    UUID tenantId = row.get("TenantId") == null ? null : UUID.fromString(row.get("TenantId").toString());
                    UUID defaultThemeId = row.get("DefaultThemeId") == null ? null : UUID.fromString(row.get("DefaultThemeId").toString());
                    String tenantName = Objects.toString(row.get("TenantName"), null);

                    String role = Objects.toString(row.get(SQLConstants.TENANT_LEVEL_ROLE), "");
                    boolean isOwner = role.equalsIgnoreCase(TenantRole.OWNER.toString());

                    if (tenantIds.contains(tenantId)) {
                        continue;
                    }

                    // Filter rows by tenantId
                    List<Map<String, Object>> tenantRows = users.stream()
                            .filter(r -> Objects.equals(r.get("TenantId"), tenantId == null ? null : tenantId.toString()))
                            .collect(Collectors.toList());

                    Set<UUID> groupIds = new HashSet<>();
                    List<UserGroupDetails> userGroups = new ArrayList<>();

                    for (Map<String, Object> gRow : tenantRows) {
                        String groupIdStr = Objects.toString(gRow.get("GroupId"), null);
                        if (groupIdStr != null && !groupIdStr.isEmpty()) {
                            UUID groupId = UUID.fromString(groupIdStr);
                            if (!groupIds.contains(groupId)) {
                                UserGroupDetails userGroupDetails = new UserGroupDetails();
                                userGroupDetails.setGroupId(groupId);
                                userGroupDetails.setDisplayName(Objects.toString(gRow.get("DisplayName"), null));
                                userGroupDetails.setDescription(Objects.toString(gRow.get("Description"), null));
                                userGroups.add(userGroupDetails);
                                groupIds.add(groupId);
                            }
                        }
                    }

                    UserTenantView tenantDetail = new UserTenantView();
                    tenantDetail.setTenantId(tenantId);
                    tenantDetail.setTenantName(tenantName);
                    tenantDetail.setDefaultThemeId(defaultThemeId);
                    tenantDetail.setOwner(isOwner);
                    tenantDetail.setGroups(userGroups);

                    tenantIds.add(tenantId);
                    userTenantViews.add(tenantDetail);
                }

                UserDetailView userDetailView = new UserDetailView();
                userDetailView.setUserId(userId);
                userDetailView.setTenants(userTenantViews);

                return userDetailView;

            } catch (Exception ex) {
                throw new RuntimeException("Error fetching user details", ex);
            }
        });
    }

    /**
     * Method to get user preference.
     */
    @Override
    public CompletableFuture<UserPreference> getUserPreferences(UUID userId) {
        return CompletableFuture.supplyAsync(() -> {
            try {
                Map<String, Object> parameters = new HashMap<>();
                parameters.put(SQLConstants.USER_ID, userId.toString());
                parameters.put(SQLConstants.STATEMENT_TYPE, SQLConstants.SELECT);

                CompletableFuture<List<Map<String, Object>>> FutureUserPreferences =
                        executeProcedure.executeReadProcedure(parameters, SQLConstants.USER_PREFERENCES);
                List<Map<String, Object>>userPreferences= FutureUserPreferences.get();

                if (userPreferences != null && !userPreferences.isEmpty()) {
                    String json = Objects.toString(userPreferences.get(0).get("UserPreference"), null);
                    if (json != null && !json.isEmpty()) {
                        return objectMapper.readValue(json, UserPreference.class);
                    }
                }
                return null;
            } catch (Exception ex) {
                throw new RuntimeException("Error fetching user preferences", ex);
            }
        });
    }

    /**
     * Method to update user preference.
     */
    @Override
    public CompletableFuture<UserPreference> updateUserPreference(UUID userId, UserPreference userPreference) {
        return CompletableFuture.supplyAsync(() -> {
            try {
                String serializedPreference = objectMapper.writeValueAsString(userPreference);

                Map<String, Object> parameters = new HashMap<>();
                parameters.put(SQLConstants.USER_ID, userId.toString());
                parameters.put(SQLConstants.USER_PREFERENCES, serializedPreference);
                parameters.put(SQLConstants.STATEMENT_TYPE, SQLConstants.UPDATE);

                CompletableFuture<List<Map<String, Object>>> FutureUserPreferences =
                        executeProcedure.executeReadProcedure(parameters, SQLConstants.USER_PREFERENCES);
                List<Map<String, Object>>userPreferences= FutureUserPreferences.get();

                if (userPreferences != null && !userPreferences.isEmpty()) {
                    String json = Objects.toString(userPreferences.get(0).get("UserPreference"), null);
                    if (json != null && !json.isEmpty()) {
                        return objectMapper.readValue(json, UserPreference.class);
                    }
                }
                return null;
            } catch (Exception ex) {
                throw new RuntimeException("Error updating user preferences", ex);
            }
        });
    }
}