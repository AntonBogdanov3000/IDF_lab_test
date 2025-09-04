package tests;

import com.idflab.api.ApiUtils;
import config.ConfigurationManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.*;

public class LoginTest extends BaseTest{

    private final static Logger logger = LogManager.getLogger();

    @BeforeAll
    public void befall() {
        ApiUtils.apiUserCreate();
    }

    @BeforeEach
    public void setUp(TestInfo testInfo) {
        logger.info("Test method running : {}", testInfo.getDisplayName());
    }

    @Test
    @DisplayName("Checking for user login")
    public void testLoginInApp() {
        loginPage.enterUserName(ConfigurationManager.config().username());
        loginPage.enterPassword(ConfigurationManager.config().password());
        loginPage.clickLoginButton();
        Assertions.assertTrue(userPage.isLogged());
    }

}
