package com.idflab.ui.pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import java.util.ArrayList;
import java.util.List;

public class UserPage extends BasePage{

    private final static Logger logger = LogManager.getLogger();

    public UserPage(WebDriver webDriver) {
        super(webDriver);
    }

    @FindBy(xpath = "//label[@id='userName-label']")
    WebElement usernameLabel;

    @FindBy(xpath = "//button[text()='Log out']")
    WebElement logoutButton;

    public boolean isLogged() {
        logger.info("Check user is logged");
        List<Boolean> locatorsVisible = new ArrayList<>();
        locatorsVisible.add(usernameLabel.isDisplayed());
        locatorsVisible.add(logoutButton.isDisplayed());
        return locatorsVisible.stream().allMatch(b -> b);
    }

}
