package com.company.common.base;

import com.company.common.driver.AppiumDriverFactory;
import com.company.common.config.ConfigManager;
import com.company.common.logging.CustomLoggerFactory;
import io.appium.java_client.AppiumDriver;
import io.qameta.allure.Step;
import org.slf4j.Logger;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public abstract class BaseMobileTest {
    protected AppiumDriver driver;
    protected Logger logger;

    @BeforeMethod
    @Step("Setup AppiumDriver and Logger")
    public void setUp() {
        logger = CustomLoggerFactory.getLogger(this.getClass());
        driver = AppiumDriverFactory.createDriver(ConfigManager.getMobilePlatform());
        logger.info("AppiumDriver initialized");
    }

    @AfterMethod
    @Step("Tear down AppiumDriver")
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            logger.info("AppiumDriver quit");
        }
    }
} 