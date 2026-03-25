package com.company.common.base;

import com.company.common.driver.WebDriverFactory;
import com.company.common.config.ConfigManager;
import com.company.common.logging.CustomLoggerFactory;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public abstract class BaseWebTest {
    protected WebDriver driver;
    protected Logger logger;

    @BeforeMethod
    @Step("Setup WebDriver and Logger")
    public void setUp() {
        logger = CustomLoggerFactory.getLogger(this.getClass());
        driver = WebDriverFactory.createDriver(ConfigManager.getBrowser());
        logger.info("WebDriver initialized");
    }

    @AfterMethod
    @Step("Tear down WebDriver")
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            logger.info("WebDriver quit");
        }
    }
} 