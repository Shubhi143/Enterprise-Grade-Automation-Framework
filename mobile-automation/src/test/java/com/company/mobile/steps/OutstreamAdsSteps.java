package com.company.mobile.steps;

import com.company.mobile.screens.OutstreamAdsPage;
import io.cucumber.java.en.Then;
import io.qameta.allure.Step;
import org.testng.Assert;

public class OutstreamAdsSteps {
    private final OutstreamAdsPage outstreamAdsPage = new OutstreamAdsPage();

    @Then("click on outStreamVideoAds button")
    @Step("Click on outStream Video Ads button")
    public void clickOutstreamVideoAdsButton() {
        outstreamAdsPage.clickOutstreamAdsButton();
    }

    @Then("enter the valid slot name")
    @Step("Enter valid slot name")
    public void enterValidSlotName() {
        outstreamAdsPage.enterSlotName("test_slot_outstream");
    }

    @Then("click play outstream ad button")
    @Step("Click play outstream ad button")
    public void clickPlayOutstreamAdButton() {
        outstreamAdsPage.clickPlayOutstreamAdButton();
    }

    @Then("verify that outstream Video Ad is displayed successfully")
    @Step("Verify outstream Video Ad is displayed")
    public void verifyOutstreamVideoAdDisplayed() {
        Assert.assertTrue(outstreamAdsPage.isOutstreamAdDisplayed(), 
            "Outstream Video Ad should be displayed");
    }

    @Then("verify that outstreamVideo Ad Impression event is recorded")
    @Step("Verify outstream Video Ad Impression event")
    public void verifyOutstreamVideoAdImpressionEvent() {
        Assert.assertTrue(outstreamAdsPage.isImpressionEventRecorded(), 
            "Outstream Video Ad Impression event should be recorded");
    }

    @Then("click on TogglePlayback button")
    @Step("Click on TogglePlayback button")
    public void clickTogglePlaybackButton() {
        outstreamAdsPage.clickTogglePlaybackButton();
    }

    @Then("click on AdSkip button")
    @Step("Click on AdSkip button")
    public void clickAdSkipButton() {
        outstreamAdsPage.clickAdSkipButton();
    }

    @Then("verify that Outstream video ad is clickable")
    @Step("Verify Outstream video ad is clickable")
    public void verifyOutstreamVideoAdClickable() {
        Assert.assertTrue(outstreamAdsPage.isOutstreamVideoAdClickable(), 
            "Outstream Video Ad should be clickable");
    }

    @Then("verify that outstreamVideo Ad Click event is recorded")
    @Step("Verify outstream Video Ad Click event")
    public void verifyOutstreamVideoAdClickEvent() {
        Assert.assertTrue(outstreamAdsPage.isClickEventRecorded(), 
            "Outstream Video Ad Click event should be recorded");
    }

    @Then("verify redirection title for Video Ad")
    @Step("Verify redirection title for Video Ad")
    public void verifyRedirectionTitleForVideoAd() {
        Assert.assertTrue(outstreamAdsPage.isRedirectionTitleCorrect(), 
            "Redirection title should be correct for Video Ad");
    }
} 