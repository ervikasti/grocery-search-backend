package com.grocerysearch.grocery.config;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import java.util.Map;

@Configuration
@EnableConfigurationProperties
public class ApplicationConfig {
    private Map<String,String> baseurl;

    public Map<String, String> getBaseurl() {
        return baseurl;
    }

    public void setBaseurl(Map<String, String> baseurl) {
        this.baseurl = baseurl;
    }
}
