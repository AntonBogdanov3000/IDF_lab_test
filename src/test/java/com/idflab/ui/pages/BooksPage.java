package com.idflab.ui.pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import java.util.ArrayList;
import java.util.List;

public class BooksPage extends BasePage{

    private final static Logger logger = LogManager.getLogger();

    public BooksPage(WebDriver webDriver) {
        super(webDriver);
    }

    @FindBy(xpath = "//span[@class='mr-2']/a")
    List<WebElement> bookTitles;

    public List<String> getBookTitlesFromPage() {
        List<String> titles = new ArrayList<>();
        bookTitles.forEach(webElement -> titles.add(webElement.getText()));
        logger.info("Getting books titles from Books page : {}", titles);
        return titles;
    }

}
