package com.visa.Embed.Interface;

import com.visa.Embed.Model.Theme;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

public interface IThemeService {

    /**
     * Method to get a list of all themes for a tenant.
     *
     * @param tenantId UUID of the tenant
     * @return Theme objects
     */
    CompletableFuture<List<Theme>> getThemes(UUID tenantId);

    /**
     * Method to get a theme based on its ID for a tenant.
     *
     * @param tenantId UUID of the tenant
     * @param themeId UUID of the theme
     * @return Theme object
     */
    CompletableFuture<Theme> getTheme(UUID tenantId, UUID themeId);
}
