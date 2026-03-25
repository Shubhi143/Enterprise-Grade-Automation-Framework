package com.company.web.tests;

import com.company.common.base.BaseWebTest;
import com.company.web.pages.LoginPage;
import com.company.web.pages.HomePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class LoginTest extends BaseWebTest {
    public static WebDriver driver;
    @BeforeTest
    public void setUp() {
        // Assumes chromedriver is in PATH
        driver = new ChromeDriver();

        driver.manage().window().maximize();
    }
    @Test(retryAnalyzer = com.company.common.utils.RetryAnalyzer.class)
    public void testLogin() throws InterruptedException {
       driver.get("https://example.com/login");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.register("testuser","testuser123@gmail.com","testuser@123");

       loginPage.login("testuser", "testuser@123");
        HomePage homePage = new HomePage(driver);
        Assert.assertTrue(homePage.getTitle().contains("Home"));
    }

    @AfterTest
    public void tearDown(){
        driver.quit();
    }
} 