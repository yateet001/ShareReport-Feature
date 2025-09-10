package com.visa.Embed.Model;

/**
 * Class for representing the assets with embed token.
 */
class AssetsWithEmbedToken {

    private EmbedTokenResponse embedToken;
    private AssetWithDashboardEmbedToken assets; // Nullable in Java just by default being an object

    public EmbedTokenResponse getEmbedToken() {
        return embedToken;
    }

    public void setEmbedToken(EmbedTokenResponse embedToken) {
        this.embedToken = embedToken;
    }

    public AssetWithDashboardEmbedToken getAssets() {
        return assets;
    }

    public void setAssets(AssetWithDashboardEmbedToken assets) {
        this.assets = assets;
    }
}
