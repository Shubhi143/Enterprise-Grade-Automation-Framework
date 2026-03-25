package com.company.mobile.screens;

import com.company.common.driver.AppiumDriverFactory;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OutstreamAdsPage extends Common {
    private AppiumDriver driver;
    
    @FindBy(id = "outstreamAdsButton")
    private WebElement outstreamAdsButton;
    
    @FindBy(id = "slotNameInput")
    private WebElement slotNameInput;
    
    @FindBy(id = "playOutstreamAdButton")
    private WebElement playOutstreamAdButton;
    
    @FindBy(id = "outstreamAdContainer")
    private WebElement outstreamAdContainer;
    
    @FindBy(id = "togglePlaybackButton")
    private WebElement togglePlaybackButton;
    
    @FindBy(id = "adSkipButton")
    private WebElement adSkipButton;
    
    @FindBy(id = "impressionEventIndicator")
    private WebElement impressionEventIndicator;
    
    @FindBy(id = "clickEventIndicator")
    private WebElement clickEventIndicator;
    
    @FindBy(id = "redirectionTitle")
    private WebElement redirectionTitle;

    public OutstreamAdsPage() {
        this.driver = AppiumDriverFactory.createDriver("android");
        PageFactory.initElements(driver, this);
    }
    
    public void clickOutstreamAdsButton() {
        outstreamAdsButton.click();
    }
    
    public void enterSlotName(String slotName) {
        slotNameInput.clear();
        slotNameInput.sendKeys(slotName);
    }
    
    public void clickPlayOutstreamAdButton() {
        playOutstreamAdButton.click();
    }
    
    public boolean isOutstreamAdDisplayed() {
        try {
            return outstreamAdContainer.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    public boolean isImpressionEventRecorded() {
        try {
            return impressionEventIndicator.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    public void clickTogglePlaybackButton() {
        togglePlaybackButton.click();
    }
    
    public void clickAdSkipButton() {
        adSkipButton.click();
    }
    
    public boolean isOutstreamVideoAdClickable() {
        try {
            return outstreamAdContainer.isEnabled();
        } catch (Exception e) {
            return false;
        }
    }
    
    public boolean isClickEventRecorded() {
        try {
            return clickEventIndicator.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    public boolean isRedirectionTitleCorrect() {
        try {
            return redirectionTitle.isDisplayed() && 
                   redirectionTitle.getText().contains("Video");
        } catch (Exception e) {
            return false;
        }
    }
} 