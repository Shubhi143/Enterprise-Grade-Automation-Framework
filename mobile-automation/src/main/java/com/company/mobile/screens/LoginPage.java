package com.company.mobile.screens;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LoginPage {
    private final AppiumDriver driver;
    private static final Logger log = LoggerFactory.getLogger(LoginPage.class);

    By MobileNumber = By.xpath("//android.widget.EditText[@text='Enter Your Mobile Number']");
    By ClientID1 = By.xpath("//android.widget.Spinner[contains(@resource-id,'spClient')]");
    By WynkMusic = By.xpath("//android.widget.TextView[@text='Wynk Music']");
    By Xstream = By.xpath("//android.widget.TextView[@text='Xstream']");
    By AirtelThanks = By.xpath("//android.widget.TextView[@text='Airtel Thanks']");
    By Environment = By.xpath("//android.widget.Spinner[@resource-id,'spEnvironment']");
    By PREPROD = By.xpath("//android.widget.TextView[@text='PREPROD']");
    By STAG = By.xpath("//android.widget.TextView[@text='STAGE']");
    By PROD = By.xpath("//android.widget.TextView[@text='PRODUCTION']");
    By OTP1 = By.xpath("//android.widget.EditText[contains(@resource-id,'edit1')]");
    By enterSlotName= By.id( "com.example.airtelads:id/slotIdNumber");
    By enterAdviewSlotName= By.id("com.example.airtelads:id/slotIdInput");
    By OTP2 = By.xpath("//android.widget.EditText[contains(@resource-id,'edit2')]");
    By OTP3 = By.xpath("//android.widget.EditText[contains(@resource-id,'edit3')]");
    By OTP4 = By.xpath("//android.widget.EditText[contains(@resource-id,'edit4')]");
    By Continuebtn = By.xpath("//android.widget.Button[@text='CONTINUE']");
    By Logout = By.xpath("//android.widget.Button[contains(@resource-id,'logOutButton')]");
    By INITbtn = By.xpath("//android.widget.Button[contains(@resource-id,'initSDK')]");
    By PURGEbtn = By.xpath("//android.widget.Button[contains(@resource-id,'btnPurgeAd')]");
    By adViewBasedButton = By.xpath("//android.widget.Button[contains(@resource-id,'adViewBasedButton')]");
    By inStreamVideoAdsBtn = By.id("com.example.airtelads:id/inStreamVideoAdsButton");
    By outStreamVideoAdsBtn = By.xpath("//android.widget.Button[contains(@resource-id,'outStreamVideoAdsButton')]");
    By bannerAdsButton = By.xpath("//android.widget.Button[contains(@resource-id,'bannerAdsButton')]");
    By carouselButton = By.xpath("//android.widget.Button[contains(@resource-id,'carouselButton')]");
    By AudioButton = By.xpath("//android.widget.Button[contains(@resource-id,'audioButton')]");

    public LoginPage(AppiumDriver driver) {
        this.driver = driver;
    }

    public void MobileNumber(String mobileNumber) {
        driver.findElement(MobileNumber).sendKeys(mobileNumber);
        log.info("Mobile Number is Entered");
    }
    public void selectEnvironment(String environment){
        By env = By.xpath("//android.widget.TextView[@text='" + environment + "']");
        driver.findElement(env).click();
        driver.findElement(env).click();
        log.info("PREPROD Environment is selected");
    }
    public void selectClient(String clientID) {
        By client = By.xpath("//android.widget.TextView[@text='" + clientID + "']");
        driver.findElement(client).click();
        driver.findElement(client).click();
        log.info("Wynk music is selected");
    }
    public void Continuebtn(){
        driver.findElement(Continuebtn).click();
        log.info("Continue button is Clicked");
    }
    public void OTP() {
        // Wait for the OTP fields to be visible before entering values
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(OTP1));
        wait.until(ExpectedConditions.visibilityOfElementLocated(OTP2));
        wait.until(ExpectedConditions.visibilityOfElementLocated(OTP3));
        wait.until(ExpectedConditions.visibilityOfElementLocated(OTP4));
        driver.findElement(OTP1).sendKeys("0");
        driver.findElement(OTP2).sendKeys("0");
        driver.findElement(OTP3).sendKeys("0");
        driver.findElement(OTP4).sendKeys("0");
        log.info("OTP is valid");
    }
    public void Logout(){
        driver.findElement(Logout).click();
        log.info("Logout button is Clicked");
    }
    public void adViewBasedButton() {
        driver.findElement(adViewBasedButton).click();
        log.info("adViewBased Button is clicked");
    }
    public void inStreamVideoAdsBtn()  {
        driver.findElement(inStreamVideoAdsBtn).click();
        log.info("Instream Button is clicked");
    }
    public void outStreamVideoAdsBtn()  {
        driver.findElement(outStreamVideoAdsBtn).click();
        log.info("Outstream button is Clicked");
    }
    public void bannerAdsButton()  {
        driver.findElement(bannerAdsButton).click();
        log.info("Banner ads Button is clicked");
    }
    public void carouselButton() {
        driver.findElement(carouselButton).click();
        log.info("Carousal ads Button is clicked");
    }
    public void audioButton() {
        driver.findElement(AudioButton).click();
        log.info("Audio ad Button is clicked");
    }
    public void INITbtn() {
        driver.findElement(INITbtn).click();
        log.info("INIT button is Clicked");
    }
    public void PURGEbtn() {
        driver.findElement(PURGEbtn).click();
        log.info("PURGE button is Clicked");
    }
    public void setSlotName(String slotName) {
        try {
            driver.findElement(enterSlotName).sendKeys(slotName);
            log.info("Slot Name added");
        }
        catch(Exception e)
        {
            log.info("Exception while adding slot name");
        }
    }
    public void setAdviewSlot(String slotname)  {
        try {
            driver.findElement(enterAdviewSlotName).sendKeys(slotname);
            log.info(" Entered adview slotname ");
        }
        catch(Exception e){
            log.info("Exception while adding slotname");
        }
    }
}
