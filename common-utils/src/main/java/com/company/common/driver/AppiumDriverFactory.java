package com.company.common.driver;

import com.company.common.config.ConfigManager;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.net.MalformedURLException;
import java.net.URL;

public class AppiumDriverFactory {
    public static AppiumDriver createDriver(String platform) {
        DesiredCapabilities caps = new DesiredCapabilities();
        try {
            switch (platform.toLowerCase()) {
                case "android":
                    caps.setCapability("platformName", "Android");
                    caps.setCapability("deviceName", ConfigManager.getAndroidDeviceName());
                    String appPath = ConfigManager.getAndroidAppPath();
                    System.out.println("[AppiumDriverFactory] Setting app path: " + appPath);
                    caps.setCapability("app", appPath);
                    String automationName = ConfigManager.getAutomationName();
                    System.out.println("[AppiumDriverFactory] Setting automationName: " + automationName);
                    caps.setCapability("automationName", automationName);
                    return new AndroidDriver(new URL(ConfigManager.getAppiumServerUrl()), caps);
                case "ios":
                    caps.setCapability("platformName", "iOS");
                    caps.setCapability("deviceName", ConfigManager.getIOSDeviceName());
                    caps.setCapability("app", ConfigManager.getIOSAppPath());
                    return new IOSDriver(new URL(ConfigManager.getAppiumServerUrl()), caps);
                default:
                    throw new IllegalArgumentException("Unsupported platform: " + platform);
            }
        } catch (MalformedURLException e) {
            throw new RuntimeException("Invalid Appium server URL", e);
        }
    }
} 