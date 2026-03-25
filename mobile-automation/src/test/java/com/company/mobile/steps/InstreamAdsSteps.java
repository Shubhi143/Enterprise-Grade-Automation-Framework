package com.company.mobile.steps;

import com.company.mobile.screens.LoginPage;
import com.company.common.driver.AppiumDriverFactory;
import io.appium.java_client.AppiumDriver;
import io.cucumber.java.en.Given;
import io.cucumber.java.Before;
import io.cucumber.java.After;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;
import org.openqa.selenium.By;

public class InstreamAdsSteps {
    private AppiumDriver driver;
    private LoginPage loginPage;

    @Before
    public void setUp() {
        driver = AppiumDriverFactory.createDriver("android");
        loginPage = new LoginPage(driver);
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Given("enter mobile number")
    public void enter_mobile_number() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//android.widget.EditText[@text='Enter Your Mobile Number']")));
            loginPage.MobileNumber("9818550436");
        } catch (Exception e) {
            System.out.println("Exception while entering mobile number: " + e);
        }
    }

    // TODO: Implement other steps for full end-to-end flow as needed
}
@Then("^enter the  instream slot name")
public void slotname() {
    slotname("AUTOMATION_VMAX_VIDEO");}
@Then("^click on play stream button")
public void streambtn() {
    streambtns();
}
@Then("^verify that Instream video Ad is played")
public void InstreamAd() {
    try {
        String[] obj = getADBLogsOnSearchString("ad_playback_start", false);
        if (obj.length == 0) {
            Assert.assertTrue(false, "Play back is not started");
        }
        log.info("Instream video Ads got played successfully ");
        }
    catch(Exception e) {
        log.info("Exception caught while getting instream adb logs");
        }
        }
@Then("^verify that impression event is recorded for Instream video Ads")
public void impressionLogging() {
    try {
        String[] strarry = getADBLogsOnSearchString("impression_recorded", false);
        if(ObjectUtils.isEmpty(strarry)){
            log.info("Impression is null and  not recorded");
            Assert.assertTrue(false, "Impression is null");
        }
        log.info("Impression  recorded  successfully");
    }
    catch(Exception e)
    {
        log.info("Impression is null and  not recorded");

    }
}
@Then("^verify that skip event is recorded for Instream video Ads")
public void skipAd() {
    try
    {skipAds();
        String[] obj = getADBLogsOnSearchString("ad_skip", false);
        if (obj.length == 0) {
            Assert.assertTrue(false, "ad skip event is null");
        }
        log.info("ad skip event recorded successfully ");
    }
    catch(Exception e)
    {
        log.info("ad skip event caught error >> "+ e);
    }
}
@Then("^verify that click event is recorded for Instream video Ads")
public void clickLogging()  {
    try {
        clickAds();
        String[] obj = getADBLogsOnSearchString("ad_click:", false);
        if (ObjectUtils.isEmpty(obj)) {
            Assert.assertTrue(false, "Click event is not recorded ");
        }
        log.info("Click event recorded");
    } catch (Exception e) {
        log.info("Error while clicking interstitial ads");
    }
}
@Then("^verify that click redirection is happening for Instream video Ads")
public void  verifyRedirectionTitle()  {
    try {
        String actual = getBannerRedirectionTitle();
        Assert.assertEquals(actual, "Google", "Title of Image Redirection");
        getAndroidDriver().pressKey(new KeyEvent(AndroidKey.BACK));
    } catch (Exception e) {
        log.info("Exception caught while getting redirection title>>" + e);
    }
}


