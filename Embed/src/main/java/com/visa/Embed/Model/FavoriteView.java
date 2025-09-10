package com.visa.Embed.Model;

import java.util.*;

/**
 * Class for representing the view of Favorite.
 */
public class FavoriteView {
    private UUID tenantId;
    private List<String> favoriteReportList;

    public UUID getTenantId() {
        return tenantId;
    }
    public void setTenantId(UUID tenantId) {
        this.tenantId = tenantId;
    }

    public List<String> getFavoriteReportList() {
        return favoriteReportList;
    }
    public void setFavoriteReportList(List<String> favoriteReportList) {
        this.favoriteReportList = favoriteReportList;
    }
}