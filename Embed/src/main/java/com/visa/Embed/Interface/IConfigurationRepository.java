package com.visa.Embed.Interface;

import com.visa.Embed.Model.ConfigurationModel;

import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * Defines the interface for a repository that contains configuration details.
 */
public interface IConfigurationRepository {

    /**
     * Get the configuration data from DB.
     *
     * @return CompletableFuture containing a list of ConfigurationModel.
     */
    CompletableFuture<List<ConfigurationModel>> getConfigurationData();
}
