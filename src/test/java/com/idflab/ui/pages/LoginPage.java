package com.idflab.ui.pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage{

    private final static Logger logger = LogManager.getLogger();

    public LoginPage(WebDriver webDriver) {
        super(webDriver);
    }

    @FindBy(xpath = "//input[@id='userName']")
    WebElement userNameInput;

    @FindBy(xpath = "//input[@id='password']")
    WebElement passwordInput;

    @FindBy(xpath = "//button[@id='login']")
    WebElement loginButton;

    @FindBy(xpath = "//span[text()='Book Store']")
    WebElement bookStoreTab;


    public void enterUserName(String userName) {
        logger.info("Entering username");
        userNameInput.sendKeys(userName);
    }

    public void enterPassword(String password) {
        logger.info("Entering password");
        passwordInput.sendKeys(password);
    }

    public void clickLoginButton() {
        JavascriptExecutor executor = (JavascriptExecutor) webDriver;
        executor.executeScript("arguments[0].scrollIntoView();", loginButton);
        logger.info("Clicking 'Login' button");
        loginButton.click();
    }

    public void clickBookStoreTab() {
        JavascriptExecutor executor = (JavascriptExecutor) webDriver;
        executor.executeScript("arguments[0].scrollIntoView();", bookStoreTab);
        logger.info("Clicking 'Book store' tab");
        bookStoreTab.click();
    }

}
