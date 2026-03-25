package com.company.common.driver;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import java.net.URL;
import com.company.common.config.ConfigManager;

public class AppiumDriverFactory {
    private static final ThreadLocal<AppiumDriver> driver = new ThreadLocal<>();
    public static AppiumDriver getDriver() {
        if (driver.get() == null) {
            try {
                DesiredCapabilities caps = new DesiredCapabilities();
                // Set capabilities from config
                driver.set(new AndroidDriver(new URL(ConfigManager.get("appium.url")), caps));
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
        return driver.get();
    }
    public static void quitDriver() {
        if (driver.get() != null) {
            driver.get().quit();
            driver.remove();
        }
    }
} 