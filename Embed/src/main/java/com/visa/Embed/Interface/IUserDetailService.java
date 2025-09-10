package com.visa.Embed.Interface;

import com.visa.Embed.Model.UserDetailView;
import com.visa.Embed.Model.UserPreference;
import com.visa.Embed.Model.UserPreferenceUpdateRequest;
import com.visa.Embed.Model.UserPreferenceView;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Interface for defining the functionality for user detail service.
 */
public interface IUserDetailService {

    /**
     * Method to get user.
     *
     * @param userId UserId of type UUID
     * @return UserDetailView
     */
    CompletableFuture<UserDetailView> getUser(UUID userId);

    /**
     * Method to get user preferences.
     *
     * @param userId UserId of type UUID
     * @return UserPreference
     */
    CompletableFuture<UserPreference> getUserPreferences(UUID userId);

    /**
     * Method to update user preference.
     *
     * @param userId  UserId of type UUID
     * @param request Object of UserPreferenceUpdateRequest
     * @return UserPreferenceView
     */
    CompletableFuture<UserPreferenceView> updateUserPreferences(UUID userId, UserPreferenceUpdateRequest request);
}
