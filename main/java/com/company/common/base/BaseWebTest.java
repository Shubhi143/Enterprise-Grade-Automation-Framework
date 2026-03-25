package com.company.common.base;

import com.company.common.driver.WebDriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public abstract class BaseWebTest {
    protected WebDriver driver;
    @BeforeMethod
    public void setUp() {
        driver = WebDriverFactory.getDriver();
    }
    @AfterMethod
    public void tearDown() {
        WebDriverFactory.quitDriver();
    }
} 