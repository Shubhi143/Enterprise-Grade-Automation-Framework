package com.company.common.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.DocumentBuilder;
import org.w3c.dom.Document;
import org.w3c.dom.NodeList;
import java.io.File;

public class ConfigManager {
    private static final Properties props = new Properties();
    private static String apkPathFromXml = null;

    static {
        // Load config.properties as before
        try (InputStream input = ConfigManager.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (input != null) {
                props.load(input);
            }
        } catch (IOException e) {
            // Ignore if not found
        }
        // Try to load configuration.xml for <apkPath>
        try {
            InputStream xmlInput = ConfigManager.class.getClassLoader().getResourceAsStream("configuration.xml");
            if (xmlInput != null) {
                DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
                DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
                Document doc = dBuilder.parse(xmlInput);
                doc.getDocumentElement().normalize();
                NodeList apkPathNodes = doc.getElementsByTagName("apkPath");
                if (apkPathNodes.getLength() > 0) {
                    apkPathFromXml = apkPathNodes.item(0).getTextContent();
                }
            }
        } catch (Exception e) {
            // Ignore if not found or parse error
        }
    }

    public static String getBrowser() { return props.getProperty("browser", "chrome"); }
    public static String getChromeDriverPath() { return props.getProperty("chrome.driver.path", "drivers/chromedriver"); }
    public static String getGeckoDriverPath() { return props.getProperty("gecko.driver.path", "drivers/geckodriver"); }
    public static String getApiBaseUrl() { return props.getProperty("api.base.url", "http://localhost:8080"); }
    public static String getAppiumServerUrl() { return props.getProperty("appium.server.url", "http://localhost:4723/wd/hub"); }
    public static String getAndroidDeviceName() { return props.getProperty("android.device.name", "emulator-5554"); }
    public static String getAndroidAppPath() {
        if (apkPathFromXml != null && !apkPathFromXml.isEmpty()) {
            return apkPathFromXml;
        }
        return props.getProperty("android.app.path", "apps/app.apk");
    }
    public static String getIOSDeviceName() { return props.getProperty("ios.device.name", "iPhone Simulator"); }
    public static String getIOSAppPath() { return props.getProperty("ios.app.path", "apps/app.app"); }
    public static String getMobilePlatform() { return props.getProperty("mobile.platform", "android"); }
    public static String getAutomationName() {
        String value = props.getProperty("automationName", "UiAutomator2");
        System.out.println("[ConfigManager] automationName loaded: " + value);
        return value;
    }
} 