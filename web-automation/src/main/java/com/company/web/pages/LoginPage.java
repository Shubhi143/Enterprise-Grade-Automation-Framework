package com.company.web.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
    private WebDriver driver;
    @FindBy(id = "name")
    private WebElement usernameInput;
    @FindBy(id = "password")
    private WebElement passwordInput;
    @FindBy(xpath = "//button[text()='Login']")
    private WebElement loginButton;
@FindBy(id = "email")
private WebElement emailid;



@FindBy(xpath = "//button[text()='Register']")
private WebElement registerbtn;
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
    public void register(String username, String email, String password) throws InterruptedException {
        usernameInput.sendKeys(username);
        Thread.sleep(2000);
        emailid.sendKeys(email);
        Thread.sleep(2000);
        passwordInput.sendKeys(password);
        Thread.sleep(2000);
        registerbtn.click();
        Thread.sleep(2000);


    }
    public void login(String email, String password) {
//        usernameInput.sendKeys(username);
        emailid.sendKeys(email);
        passwordInput.sendKeys(password);
        loginButton.click();
    }
} 