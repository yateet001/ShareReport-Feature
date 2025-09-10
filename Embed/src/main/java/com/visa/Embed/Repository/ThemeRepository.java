package com.visa.Embed.Repository;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.visa.Embed.Common.SQLConstants;
import com.visa.Embed.Interface.IExecuteProcedure;
import com.visa.Embed.Interface.IThemeRepository;
import com.visa.Embed.Model.Theme;
import com.visa.Embed.Model.ThemeObject;

import java.util.*;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

public class ThemeRepository implements IThemeRepository {

    private final IExecuteProcedure executeProcedure;
    private final ObjectMapper objectMapper;

    public ThemeRepository(IExecuteProcedure executeProcedure) {
        this.executeProcedure = executeProcedure;
        this.objectMapper = new ObjectMapper();
    }

    /**
     * Get all existing themes for a tenant.
     */
    @Override
    public CompletableFuture<List<Theme>> getThemes(UUID tenantId) {
        Map<String, Object> parameters = new HashMap<>();
        parameters.put(SQLConstants.STATEMENT_TYPE, SQLConstants.SELECT);
        parameters.put(SQLConstants.TENANT_ID, tenantId.toString());

        return executeProcedure.executeReadProcedure(parameters, SQLConstants.THEME_DETAILS_SP)
            .thenApply(rows -> {
                List<Theme> response = new ArrayList<>();
                try {
                    for (Map<String, Object> row : rows) {
                        Theme theme = new Theme();
                        theme.setThemeId(UUID.fromString((String) row.get("ThemeId")));
                        theme.setThemeName((String) row.get("Name"));
                        theme.setThemeObject(objectMapper.readValue((String) row.get("Object"), ThemeObject.class));
                        response.add(theme);
                    }
                } catch (Exception e) {
                    // Optionally log the error
                }
                return response;
            });
    }

    /**
     * Get a specific theme by themeId and tenantId.
     */
    @Override
    public CompletableFuture<Theme> getTheme(UUID tenantId, UUID themeId) {
        Map<String, Object> parameters = new HashMap<>();
        parameters.put(SQLConstants.THEME_ID, themeId.toString());
        parameters.put(SQLConstants.TENANT_ID, tenantId.toString());
        parameters.put(SQLConstants.STATEMENT_TYPE, SQLConstants.SELECT);

        return executeProcedure.executeReadProcedure(parameters, SQLConstants.THEME_DETAILS_SP)
            .thenApply(rows -> {
                if (rows.isEmpty()) {
                    throw new RuntimeException(
                        String.format("Theme with Id '%s' is not assigned to tenant with Id '%s'", themeId, tenantId)
                    );
                }

                Map<String, Object> row = rows.get(0);
                Theme theme = new Theme();
                try {
                    theme.setThemeId(UUID.fromString((String) row.get("ThemeId")));
                    theme.setThemeName((String) row.get("Name"));
                    theme.setThemeObject(objectMapper.readValue((String) row.get("Object"), ThemeObject.class));
                } catch (Exception e) {
                    throw new RuntimeException("Failed to parse theme object", e);
                }
                return theme;
            });
    }
}
