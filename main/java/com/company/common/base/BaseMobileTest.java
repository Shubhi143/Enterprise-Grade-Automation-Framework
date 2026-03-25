package com.company.common.base;

import com.company.common.driver.AppiumDriverFactory;
import io.appium.java_client.AppiumDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public abstract class BaseMobileTest {
    protected AppiumDriver driver;
    @BeforeMethod
    public void setUp() {
        driver = AppiumDriverFactory.getDriver();
    }
    @AfterMethod
    public void tearDown() {
        AppiumDriverFactory.quitDriver();
    }
} 