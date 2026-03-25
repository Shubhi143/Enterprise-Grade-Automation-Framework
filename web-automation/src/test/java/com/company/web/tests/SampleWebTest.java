//package com.company.web.tests;
//
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.testng.Assert;
//import org.testng.annotations.AfterClass;
//import org.testng.annotations.BeforeClass;
//import org.testng.annotations.Test;
//
//public class SampleWebTest {
//    private WebDriver driver;
//
//    @BeforeClass
//    public void setUp() {
//        // Assumes chromedriver is in PATH
//        driver = new ChromeDriver();
//    }
//
//    @Test
//    public void testGoogleTitle() {
//        driver.get("https://www.google.com");
//        String title = driver.getTitle();
//        Assert.assertTrue(title.contains("Google"), "Title should contain 'Google'");
//    }
//
//    @AfterClass
//    public void tearDown() {
//        if (driver != null) {
//            driver.quit();
//        }
//    }
//}