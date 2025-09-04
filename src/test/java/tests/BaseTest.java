package tests;

import com.IDFLab.browser.Browser;
import com.IDFLab.ui.pages.BooksPage;
import com.IDFLab.ui.pages.LoginPage;
import com.IDFLab.ui.pages.UserPage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.TestInstance;
import org.openqa.selenium.WebDriver;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class BaseTest {

    private final static Logger logger = LogManager.getLogger();

    WebDriver webDriver;
    protected LoginPage loginPage;
    protected UserPage userPage;
    protected BooksPage booksPage;

    @BeforeAll
    public void setUp() {
    webDriver = Browser.getWebDriver();
    logger.info("Starting tests");
    loginPage = new LoginPage(webDriver);
    userPage = new UserPage(webDriver);
    booksPage = new BooksPage(webDriver);
    }

    @AfterAll
    public void tearDown() {
        Browser.close();
        logger.info("End of tests");
    }

}
