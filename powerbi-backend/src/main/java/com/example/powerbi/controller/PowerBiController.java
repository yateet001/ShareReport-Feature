package com.example.powerbi.controller;

import com.example.powerbi.service.PowerBiService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class PowerBiController {

    private final PowerBiService powerBiService;

    public PowerBiController(PowerBiService powerBiService) {
        this.powerBiService = powerBiService;
    }

    @GetMapping("/embed-info")
    public Map<String, Object> getEmbedInfo() throws Exception {
        return powerBiService.getEmbedConfig();
    }
}
