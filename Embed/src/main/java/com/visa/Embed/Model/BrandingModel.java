package com.visa.Embed.Model;

/**
 * Class for storing information about branding.
 */
public class BrandingModel {

    /** Brand name */
    private String brandName;

    /** Logo URL */
    private String logoUrl;

    /** Image extension */
    private String imageExtension;

    /** Copyright text */
    private String copyrightValue;

    /** Privacy policy URL */
    private String privacyPolicy;

    /** Header background color */
    private String headerColor;

    /** Header text color */
    private String headerTextColor;

    /** Left navigation background color */
    private String leftNavColor;

    /** Left navigation text color */
    private String leftNavTextColor;

    // Getters and Setters
    public String getBrandName() {
        return brandName;
    }

    public void setBrandName(String brandName) {
        this.brandName = brandName;
    }

    public String getLogoUrl() {
        return logoUrl;
    }

    public void setLogoUrl(String logoUrl) {
        this.logoUrl = logoUrl;
    }

    public String getImageExtension() {
        return imageExtension;
    }

    public void setImageExtension(String imageExtension) {
        this.imageExtension = imageExtension;
    }

    public String getCopyrightValue() {
        return copyrightValue;
    }

    public void setCopyrightValue(String copyrightValue) {
        this.copyrightValue = copyrightValue;
    }

    public String getPrivacyPolicy() {
        return privacyPolicy;
    }

    public void setPrivacyPolicy(String privacyPolicy) {
        this.privacyPolicy = privacyPolicy;
    }

    public String getHeaderColor() {
        return headerColor;
    }

    public void setHeaderColor(String headerColor) {
        this.headerColor = headerColor;
    }

    public String getHeaderTextColor() {
        return headerTextColor;
    }

    public void setHeaderTextColor(String headerTextColor) {
        this.headerTextColor = headerTextColor;
    }

    public String getLeftNavColor() {
        return leftNavColor;
    }

    public void setLeftNavColor(String leftNavColor) {
        this.leftNavColor = leftNavColor;
    }

    public String getLeftNavTextColor() {
        return leftNavTextColor;
    }

    public void setLeftNavTextColor(String leftNavTextColor) {
        this.leftNavTextColor = leftNavTextColor;
    }
}
