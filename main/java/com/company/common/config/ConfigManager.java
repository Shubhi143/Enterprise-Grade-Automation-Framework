package com.company.common.config;

import java.io.InputStream;
import java.util.Properties;

public class ConfigManager {
    private static final Properties props = new Properties();
    static {
        String env = System.getProperty("env", "qa");
        try (InputStream input = ConfigManager.class.getClassLoader()
                .getResourceAsStream("config/config-" + env + ".properties")) {
            props.load(input);
        } catch (Exception e) {
            throw new RuntimeException("Failed to load config for env: " + env, e);
        }
    }
    public static String get(String key) {
        return props.getProperty(key);
    }
} 