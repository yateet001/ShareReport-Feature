package com.visa.Embed.Model;

import jakarta.validation.constraints.NotNull;
import java.util.UUID;

/**
 * Class for storing details about theme.
 */
public class Theme {

    /**
     * A unique identifier for the theme.
     */
    @NotNull
    private UUID themeId;

    /**
     * Name of the theme.
     */
    private String themeName;

    /**
     * The theme object details.
     */
    private ThemeObject themeObject;

    // Getters and Setters
    public UUID getThemeId() {
        return themeId;
    }

    public void setThemeId(UUID themeId) {
        this.themeId = themeId;
    }

    public String getThemeName() {
        return themeName;
    }

    public void setThemeName(String themeName) {
        this.themeName = themeName;
    }

    public ThemeObject getThemeObject() {
        return themeObject;
    }

    public void setThemeObject(ThemeObject themeObject) {
        this.themeObject = themeObject;
    }
}