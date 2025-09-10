package com.company.embed.EmailService.Model;

/**
 * Class representing details of a brand.
 */
public class BrandDetail {

    /**
     * A public property of type String that has both a getter and a setter method,
     * which allows for getting and setting the value of the BrandName property.
     */
    private String brandName;

    /**
     * A public property of type String that has both a getter and a setter method,
     * which allows for getting and setting the value of the LogoUrl property.
     */
    private String logoUrl;

    /**
     * A public property of type String that has both a getter and a setter method,
     * which allows for getting and setting the value of the ImageExtension property.
     */
    private String imageExtension;

    // --- Getters and Setters ---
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
}
