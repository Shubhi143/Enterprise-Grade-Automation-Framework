package com.company.mobile.screens;

import com.company.common.driver.AppiumDriverFactory;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class InstreamAdsPage extends Common {
    private AppiumDriver driver;
    
    @FindBy(id = "instreamVideoAdsButton")
    private WebElement instreamVideoAdsButton;
    
    @FindBy(id = "slotNameInput")
    private WebElement slotNameInput;
    
    @FindBy(id = "playStreamButton")
    private WebElement playStreamButton;
    
    @FindBy(id = "instreamAdContainer")
    private WebElement instreamAdContainer;
    
    @FindBy(id = "skipAdButton")
    private WebElement skipAdButton;
    
    @FindBy(id = "impressionEventIndicator")
    private WebElement impressionEventIndicator;
    
    @FindBy(id = "clickEventIndicator")
    private WebElement clickEventIndicator;
    
    @FindBy(id = "redirectionTitle")
    private WebElement redirectionTitle;

    public InstreamAdsPage() {
        this.driver = AppiumDriverFactory.createDriver("android");
        PageFactory.initElements(driver, this);
    }
    
    public void clickInstreamVideoAdsButton() {
        instreamVideoAdsButton.click();
    }
    
    public void enterSlotName(String slotName) {
        slotNameInput.clear();
        slotNameInput.sendKeys(slotName);
    }
    
    public void clickPlayStreamButton() {
        playStreamButton.click();
    }
    
    public boolean isInstreamVideoAdDisplayed() {
        try {
            return instreamAdContainer.isDisplayed();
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
    
    public void clickSkipAdButton() {
        skipAdButton.click();
    }
    
    public boolean isInstreamVideoAdClickable() {
        try {
            return instreamAdContainer.isEnabled();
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
                   redirectionTitle.getText().contains("Instream");
        } catch (Exception e) {
            return false;
        }
    }
} 