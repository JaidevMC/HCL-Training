package com.example.BookNest.controller;

import com.example.BookNest.config.AppProperties;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

// Testing Spring Boot DevTools restart
@RestController
public class AppConfigController {

    private final AppProperties appProperties;

    public AppConfigController(AppProperties appProperties) {
        this.appProperties = appProperties;
    }

    @GetMapping("/api/config")
    public AppProperties getConfig() {
        return appProperties;
    }
}