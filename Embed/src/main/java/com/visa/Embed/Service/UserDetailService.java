package com.visa.Embed.Service;

import com.visa.Embed.Common.MessageConstants;
import com.visa.Embed.Interface.IUserDetailService;
import com.visa.Embed.Interface.IThemeService;
import com.visa.Embed.Interface.IReportService;
import com.visa.Embed.Interface.IBrandingDetailRepository;
import com.visa.Embed.Interface.IConfigurationRepository;
import com.visa.Embed.Interface.IUserDetailsRepository;
import com.visa.Embed.Model.*;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

/**
 * Service for user details.
 */
@Service
public class UserDetailService implements IUserDetailService {

    private final IUserDetailsRepository userDetailRepository;
    private final IThemeService themeService;
    private final IBrandingDetailRepository brandingDetailRepository;
    private final IReportService reportService;
    private final IConfigurationRepository configurationRepository;

    public UserDetailService(
            IUserDetailsRepository userDetailRepository,
            IThemeService themeService,
            IReportService reportService,
            IBrandingDetailRepository brandingDetailRepository,
            IConfigurationRepository configurationRepository) {
        this.userDetailRepository = userDetailRepository;
        this.themeService = themeService;
        this.brandingDetailRepository = brandingDetailRepository;
        this.reportService = reportService;
        this.configurationRepository = configurationRepository;
    }

    /**
     * Method to get user based on userId.
     */
    @Override
    public CompletableFuture<UserDetailView> getUser(UUID userId) {
        return userDetailRepository.getUser(userId).thenCompose(users -> {
            if (users == null) {
                throw new WebClientResponseException(
                        MessageConstants.USER_NOT_FOUND,
                        HttpStatus.NOT_FOUND.value(),
                        HttpStatus.NOT_FOUND.getReasonPhrase(),
                        null,
                        null,
                        null
                );
            }
            return getUserPreferences(userId).thenApply(prefs -> {
                users.setPreferences(prefs);
                return users;
            });
        });
    }

    /**
     * Method to get user preferences.
     */
    @Override
    public CompletableFuture<UserPreference> getUserPreferences(UUID userId) {
        CompletableFuture<UserPreference> prefFuture = userDetailRepository.getUserPreferences(userId);
        CompletableFuture<UserDetailView> userFuture = userDetailRepository.getUser(userId);

        return prefFuture.thenCombine(userFuture, (pref, user) -> {
        	UserPreference userPreference = (pref != null) ? pref : new UserPreference();

            // Set default tenant if missing
            if (userPreference.getDefaultTenant() == null && !user.getTenants().isEmpty()) {
                UUID firstTenant = user.getTenants().get(0).getTenantId();
                userPreference.setDefaultTenant(firstTenant);
                userDetailRepository.updateUserPreference(userId, userPreference);
            }

            // Validate theme mappings
            if (userPreference.getTheme() != null) {
                for (UUID tenantId : new HashSet<>(userPreference.getTheme().keySet())) {
                    UUID themeId = userPreference.getTheme().get(tenantId);
                    try {
                        if (themeId != null) {
                            themeService.getTheme(tenantId, themeId);
                        }
                    } catch (Exception e) {
                        userPreference.getTheme().remove(tenantId);
                        userDetailRepository.updateUserPreference(userId, userPreference);
                    }
                }
            }

            // Validate favorites
            if (userPreference.getFavorite() != null && userPreference.getDefaultTenant() != null) {
                UUID defaultTenant = userPreference.getDefaultTenant();
                if (userPreference.getFavorite().containsKey(defaultTenant)) {
                    List<String> favReports = userPreference.getFavorite().get(defaultTenant);
                    List<ReportsFromDb> reportsFromDb = reportService.getReportsFromDb(defaultTenant, userId, ReportTypeEnum.ALL.toString()).join();

                    List<String> updatedFavList = favReports.stream()
                            .filter(reportId -> reportsFromDb.stream()
                                    .anyMatch(r -> r.getAssetId().toString().equals(reportId)))
                            .collect(Collectors.toList());

                    if (!updatedFavList.equals(favReports)) {
                        userPreference.getFavorite().put(defaultTenant, updatedFavList);
                        userDetailRepository.updateUserPreference(userId, userPreference);
                    }
                }
            }

            // Ensure tenant access
            if (user.getTenants().stream().noneMatch(t -> t.getTenantId().equals(userPreference.getDefaultTenant()))) {
                UUID firstTenant = user.getTenants().get(0).getTenantId();
                userPreference.setDefaultTenant(firstTenant);
                userDetailRepository.updateUserPreference(userId, userPreference);
            }

            // Restrict favorites dictionary to default tenant only
            if (userPreference.getDefaultTenant() != null) {
                UUID defaultTenant = userPreference.getDefaultTenant();
                if (userPreference.getFavorite() != null && userPreference.getFavorite().containsKey(defaultTenant)) {
                    userPreference.setFavorite(Map.of(defaultTenant, userPreference.getFavorite().get(defaultTenant)));
                } else {
                    userPreference.setFavorite(Map.of(defaultTenant, new ArrayList<>()));
                }
            }
            return userPreference;
        });
    }

    /**
     * Method to update user preference.
     */
    @Override
    public CompletableFuture<UserPreferenceView> updateUserPreferences(UUID userId, UserPreferenceUpdateRequest request) {
        CompletableFuture<UserDetailView> userFuture = userDetailRepository.getUser(userId);
        CompletableFuture<UserPreference> oldPrefFuture = userDetailRepository.getUserPreferences(userId);
        CompletableFuture<List<ConfigurationModel>> configFuture = configurationRepository.getConfigurationData();

        return userFuture.thenCombine(oldPrefFuture, (user, opref) -> {
        	UserPreference oldPref = (opref != null) ? opref : new UserPreference();

            // validate tenant access
            if (request.getDefaultTenant() != null &&
                    user.getTenants().stream().noneMatch(t -> t.getTenantId().equals(request.getDefaultTenant()))) {
                throw new WebClientResponseException(
                        MessageConstants.USER_NOT_ASSIGNED_TO_TENANT,
                        HttpStatus.BAD_REQUEST.value(),
                        HttpStatus.BAD_REQUEST.getReasonPhrase(),
                        null,
                        null,
                        null
                );
            } else if (request.getDefaultTenant() != null) {
                oldPref.setDefaultTenant(request.getDefaultTenant());
            }

            // ensure non-null maps
            if (oldPref.getTheme() == null) {
                oldPref.setTheme(new HashMap<>());
            }
            if (oldPref.getFavorite() == null) {
                oldPref.setFavorite(new HashMap<>());
            }

            // update themes
            if (request.getTheme() != null) {
                for (ThemeTenantMap theme : request.getTheme()) {
                    if (theme.getThemeId() != null) {
                        themeService.getTheme(theme.getTenantId(), theme.getThemeId());
                    }
                    oldPref.getTheme().put(theme.getTenantId(), theme.getThemeId());
                }
            }

            // handle favorites
            configFuture.thenAccept(configList -> {
                int favLimit = configList.stream()
                        .filter(c -> "FavoritesCount".equals(c.getConfigurationType()))
                        .map(ConfigurationModel::getConfigurationValue)
                        .mapToInt(val -> {
                            try {
                                return Integer.parseInt(val);
                            } catch (NumberFormatException e) {
                                return 0;
                            }
                        })
                        .findFirst()
                        .orElse(0);

                if (request.getFavorite() != null) {
                    for (FavoriteTenantMap fav : request.getFavorite()) {
                        List<String> favList = oldPref.getFavorite().getOrDefault(fav.getTenantId(), new ArrayList<>());

                        if (favList.contains(fav.getFavoriteReport())) {
                            favList.remove(fav.getFavoriteReport());
                        } else {
                            if (favList.size() >= favLimit) {
                                throw new WebClientResponseException(
                                        MessageConstants.FAVORITE_LIMIT_EXCEED,
                                        HttpStatus.BAD_REQUEST.value(),
                                        HttpStatus.BAD_REQUEST.getReasonPhrase(),
                                        null,
                                        null,
                                        null
                                );
                            }
                            favList.add(fav.getFavoriteReport());
                        }
                        oldPref.getFavorite().put(fav.getTenantId(), favList);
                    }
                }
            });

            return userDetailRepository.updateUserPreference(userId, oldPref).join();
        }).thenApply(updatedPref -> {
            List<ThemeTenantMap> themes = new ArrayList<>();
            List<FavoriteView> favorites = new ArrayList<>();

            if (updatedPref.getTheme() != null) {
                for (Map.Entry<UUID, UUID> entry : updatedPref.getTheme().entrySet()) {
                	ThemeTenantMap map = new ThemeTenantMap();
                	map.setThemeId(entry.getKey());
                	map.setTenantId(entry.getValue());
                	themes.add(map);

                    //themes.add(new ThemeTenantMap(entry.getKey(), entry.getValue()));
                }
            }
            if (request.getFavorite() != null) {
                for (FavoriteTenantMap fav : request.getFavorite()) {
                	FavoriteView fv = new FavoriteView();
                	fv.setTenantId(fav.getTenantId());
                	fv.setFavoriteReportList(updatedPref.getFavorite().get(fav.getTenantId()));
                	favorites.add(fv);

                    //favorites.add(new FavoriteView(fav.getTenantId(), updatedPref.getFavorite().get(fav.getTenantId())));
                }
            }

            UserPreferenceView result = new UserPreferenceView();
            result.setUserId(userId);
            result.setTheme(themes);
            result.setFavorite(favorites);
            result.setDefaultTenant(updatedPref.getDefaultTenant());
            return result;
        });
    }
}
