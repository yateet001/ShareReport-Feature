package com.visa.Embed.Model;
/**
 * Class for representing response for Configuration model.
 */
public class ConfigurationModel {

    /**
     * A property for configuration type.
     */
    private String configurationType;

    /**
     * A property for configuration value.
     */
    private String configurationValue;

    // Getters and Setters
    public String getConfigurationType() {
        return configurationType;
    }

    public void setConfigurationType(String configurationType) {
        this.configurationType = configurationType;
    }

    public String getConfigurationValue() {
        return configurationValue;
    }

    public void setConfigurationValue(String configurationValue) {
        this.configurationValue = configurationValue;
    }
}
