package com.company.embed.EmailService.Interface;

import com.company.embed.EmailService.Model.ConfigurationModel;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public interface IConfigurationRepository {

    /**
     * Get the configuration data from DB asynchronously.
     *
     * @return CompletableFuture containing the list of ConfigurationModel
     */
    CompletableFuture<List<ConfigurationModel>> getConfigurationData();
}
