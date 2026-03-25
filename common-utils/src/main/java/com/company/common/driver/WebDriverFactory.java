package com.company.common.driver;

import com.company.common.config.ConfigManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class WebDriverFactory {
    public static WebDriver createDriver(String browser) {
        switch (browser.toLowerCase()) {
            case "chrome":
                System.setProperty("webdriver.chrome.driver", ConfigManager.getChromeDriverPath());
                return new ChromeDriver();
            case "firefox":
                System.setProperty("webdriver.gecko.driver", ConfigManager.getGeckoDriverPath());
                return new FirefoxDriver();
            default:
                throw new IllegalArgumentException("Unsupported browser: " + browser);
        }
    }
} 