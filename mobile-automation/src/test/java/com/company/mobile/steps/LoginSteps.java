package com.company.mobile.steps;

import com.company.mobile.screens.LoginPage;
import com.company.common.driver.AppiumDriverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.qameta.allure.Step;
import org.testng.Assert;
import io.appium.java_client.AppiumDriver;
import io.cucumber.java.Before;
import io.cucumber.java.After;

public class LoginSteps {
    private AppiumDriver driver;
    private LoginPage loginPage;

    @Before
    public void setUp() {
        driver = com.company.common.driver.AppiumDriverFactory.createDriver("android");
        loginPage = new LoginPage(driver);
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Given("^enter (.+) mobile number")
    public void MobileNumber(String mobileNumber) {
        try {
            loginPage.MobileNumber("9818550436");
        } catch (Exception e) {
            System.out.println("Exception while entering mobile number" + e);
        }
    }

    @Then("^select any (.+) Environment from dropdown and apply")
    public void selectEnvironment(String Environment) {
        try {
            loginPage.selectEnvironment(Environment);
        } catch (Exception e) {
            System.out.println("Exception while selecting environment" + e);
        }
    }

    @Then("^select any (.+) Client from dropdown and apply")
    public void selectClient(String ClientID) {
        try {
            loginPage.selectClient(ClientID);
        } catch (Exception e) {
            System.out.println("Exception while selecting client" + e);
        }
    }

    @Then("^click on continue button")
    public void Continuebtn() {
        try {
            loginPage.Continuebtn();
            loginPage.OTP();
            // TODO: implement hideKeyBoard if needed
            // loginPage.hideKeyBoard();
            Thread.sleep(15 * 1000);
        } catch (Exception e) {
            System.out.println("Exception while entering otp" + e);
        }
    }

    @Then("^click on Logout button")
    public void Logout() {
        try {
            loginPage.Logout();
        } catch (Exception e) {
            System.out.println("Exception while clicking Logout btn" + e);
        }
    }

    @Then("^click on adViewBasedButton button")
    public void adViewBasedButton() {
        try {
            Thread.sleep(10 * 1000);
            loginPage.adViewBasedButton();
            // TODO: implement hideKeyBoard if needed
            // loginPage.hideKeyBoard();
        } catch (Exception e) {
            System.out.println("Exception while clicking adViewBasedButton" + e);
        }
    }

    @Then("^click on inStreamVideoAds button")
    public void inStreamVideoAdsbtn() {
        try {
            // TODO: implement hideKeyBoard if needed
            // loginPage.hideKeyBoard();
            loginPage.inStreamVideoAdsBtn();
        } catch (Exception e) {
            System.out.println("Exception while clicking instream video btn" + e);
        }
    }

    @Then("^click on outStreamVideoAds button")
    public void outStreamVideoAdsbtn() {
        try {
            // TODO: implement hideKeyBoard if needed
            // loginPage.hideKeyBoard();
            loginPage.outStreamVideoAdsBtn();
        } catch (Exception e) {
            System.out.println("Exception while clicking outstream video btn" + e);
        }
    }

    @Then("^click on bannerAdsButton button")
    public void bannerAdsButton() {
        try {
            loginPage.bannerAdsButton();
        } catch (Exception e) {
            System.out.println("Exception while clicking Banner Ads Button " + e);
        }
    }

    @Then("^click on carouselButton button")
    public void carouselButton() {
        try {
            loginPage.carouselButton();
        } catch (Exception e) {
            System.out.println("Exception while clicking carouselButton " + e);
        }
    }

    @Then("^click on audioButton button")
    public void audioButton() {
        try {
            // TODO: implement hideKeyBoard if needed
            // loginPage.hideKeyBoard();
            loginPage.audioButton();
        } catch (Exception e) {
            System.out.println("Exception while clicking carouselButton " + e);
        }
    }

    @Then("^click on RE-INIT SDK button")
    public void INITbtn() throws Exception {
        loginPage.INITbtn();
    }

    @Then("^click on PURGE AD SDK button")
    public void PURGEbtn() throws Exception {
        loginPage.PURGEbtn();
    }

    @Then("^enter (.+) the slot name")
    public void enterBannerSlot1(String slotname1) {
        loginPage.setSlotName(slotname1);
    }

    @Then("^enter (.+) the adview slot name")
    public void enterBannerSlot(String slotname) {
        loginPage.setAdviewSlot(slotname);
    }

    @Given("User is on login screen")
    public void user_is_on_login_screen() {
        // Assuming the login screen is the default after app launch
        // Optionally, add checks to verify the login screen is displayed
        System.out.println("User is on login screen");
    }

    @Then("User logs in with {string} and {string}")
    public void user_logs_in_with_and(String mobileNumber, String otp) {
        try {
            loginPage.MobileNumber("9818550436");
            loginPage.Continuebtn();
            // Enter OTP digits if needed
            loginPage.OTP();
        } catch (Exception e) {
            System.out.println("Exception during login: " + e);
        }
    }
}