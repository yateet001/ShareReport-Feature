package com.visa.Embed.Interface;

import com.visa.Embed.Model.UserDetailView;
import com.visa.Embed.Model.UserPreference;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Interface for defining the functionality for user detail repository.
 */
public interface IUserDetailsRepository {

    /**
     * Method to get user.
     *
     * @param userId UserId of type GUID
     * @return CompletableFuture of UserDetailView
     */
    CompletableFuture<UserDetailView> getUser(UUID userId);

    /**
     * Method to get user preferences based on userId.
     *
     * @param userId UserId of type GUID
     * @return CompletableFuture of UserPreference (nullable)
     */
    CompletableFuture<UserPreference> getUserPreferences(UUID userId);

    /**
     * Method to update user preference.
     *
     * @param userId UserId of type GUID
     * @param userPreference Object of UserPreference
     * @return CompletableFuture of updated UserPreference
     */
    CompletableFuture<UserPreference> updateUserPreference(UUID userId, UserPreference userPreference);
}
