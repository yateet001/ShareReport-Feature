package com.company.embed.EmailService.Model;

/**
 * Class for representing response for Configuration model.
 */
public class ConfigurationModel {

    /**
     * A public property of type String that has both a getter and a setter method,
     * which allows for getting and setting the value of the ConfigurationType property.
     */
    private String configurationType;

    /**
     * A public property of type String that has both a getter and a setter method,
     * which allows for getting and setting the value of the ConfigurationValue property.
     */
    private String configurationValue;

    // --- Getters and Setters ---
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
