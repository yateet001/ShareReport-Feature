package com.company.embed.EmailService.Repository;

import com.company.embed.EmailService.Constants.SQLConstants;
import com.company.embed.EmailService.Interface.IConfigurationRepository;
import com.company.embed.EmailService.Interface.IExecuteProcedure;
import com.company.embed.EmailService.Model.ConfigurationModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

@Repository
public class ConfigurationRepository implements IConfigurationRepository {

    private final IExecuteProcedure executeProcedure;

    @Autowired
    public ConfigurationRepository(IExecuteProcedure executeProcedure) {
        this.executeProcedure = executeProcedure;
    }

    @Override
    public CompletableFuture<List<ConfigurationModel>> getConfigurationData() {
        return CompletableFuture.supplyAsync(() -> {
            Map<String, Object> parameters = new HashMap<>();
            parameters.put(SQLConstants.STATEMENT_TYPE, SQLConstants.SELECT);

            List<ConfigurationModel> configDataList = new ArrayList<>();

            try (ResultSet rs = executeProcedure.executeReadProcedure(parameters, SQLConstants.CONFIGURATION_DETAILS_SP).join()) {
                while (rs.next()) {
                    ConfigurationModel configData = new ConfigurationModel();
                    configData.setConfigurationType(rs.getString("ConfigurationType"));
                    configData.setConfigurationValue(rs.getString("ConfigurationValue"));
                    configDataList.add(configData);
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }

            return configDataList;
        });
    }

}
