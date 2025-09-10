package com.visa.Embed.Service;

import com.visa.Embed.Interface.IThemeRepository;
import com.visa.Embed.Interface.IThemeService;
import com.visa.Embed.Model.Theme;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@Service
public class ThemeService implements IThemeService {

    private final IThemeRepository themeRepository;

    public ThemeService(IThemeRepository themeRepository) {
        this.themeRepository = themeRepository;
    }

    /**
     * Get all themes for a tenant.
     */
    @Override
    public CompletableFuture<List<Theme>> getThemes(UUID tenantId) {
        return themeRepository.getThemes(tenantId);
    }

    /**
     * Get a specific theme by themeId for a tenant.
     */
    @Override
    public CompletableFuture<Theme> getTheme(UUID tenantId, UUID themeId) {
        return themeRepository.getTheme(tenantId, themeId);
    }
}
