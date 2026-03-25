package com.company.web.tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class HomePageTest {
    WebDriver driver;

    @BeforeTest
    public void setup() {
        System.out.println("===== Test Execution Started =====");

        // Setup ChromeDriver automatically (if WebDriverManager is used)
        // WebDriverManager.chromedriver().setup();
        System.out.println("Initializing ChromeDriver...");

        // Create a new instance of ChromeDriver
        driver = new ChromeDriver();
        System.out.println("ChromeDriver initialized successfully.");

        // Maximize the window
        driver.manage().window().maximize();
        System.out.println("Browser window maximized.");

        // Set implicit wait
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        System.out.println("Implicit wait set to 5 seconds.");
    }

    // Launch vmax and perform login action
    @Test(description = "launching the vmax portal", priority = 1)
    public void LaunchVmax() throws InterruptedException {
        System.out.println("Navigating to VMAX login page...");

        // Launch the URL
        driver.get("https://setup-uat.adtech.airtel.com/admin/login");
        System.out.println("Page opened: " + driver.getCurrentUrl());

        // Create WebDriverWait (max 10 seconds wait)
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        System.out.println("Explicit wait of 10 seconds initialized.");

        // Wait for the realm name input
        System.out.println("Waiting for the realm name input field...");
        WebElement searchbox = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='realmname']")));
        System.out.println("Realm name input field found.");
        searchbox.sendKeys("airtel");
        System.out.println("Entered text 'airtel' into realm name field.");

        // Wait for the Next button
        System.out.println("Waiting for the 'Next' button...");
        WebElement nextBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Next']")));
        System.out.println("'Next' button is clickable now.");
        nextBtn.click();
        System.out.println("Clicked on 'Next' button.");
    }


    @Test(description = "")

    @AfterTest
    public void quitDriver() {
        System.out.println("Closing the browser...");
        if (driver != null) {
            driver.quit(); // closes all windows and ends WebDriver session
            System.out.println("Browser closed successfully.");
        }
        System.out.println("===== Test Execution Finished =====");
    }
}
