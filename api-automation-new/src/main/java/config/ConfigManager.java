package config;

import java.io.*;
import java.util.*;
import java.util.concurrent.locks.ReentrantLock;

public class ConfigManager {
    private static Properties props = new Properties();
    private static final ReentrantLock lock = new ReentrantLock();
    private static ConfigManager instance;

    private ConfigManager() {
        String env = System.getProperty("env", "qa");
        try (InputStream in = getClass().getClassLoader().getResourceAsStream("config/config.properties")) {
            props.load(in);
        } catch (IOException e) {
            throw new RuntimeException("Config load failed", e);
        }
    }

    public static ConfigManager getInstance() {
        if (instance == null) {
            lock.lock();
            try {
                if (instance == null) instance = new ConfigManager();
            } finally { lock.unlock(); }
        }
        return instance;
    }

    public String get(String key) { return props.getProperty(key); }
} 