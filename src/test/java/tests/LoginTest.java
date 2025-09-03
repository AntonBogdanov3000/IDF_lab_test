package tests;

import config.ConfigurationManager;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class LoginTest extends BaseTest{

    @Test
    @DisplayName("Checking for user login")
    public void testLoginInApp() {
        loginPage.enterUserName(ConfigurationManager.config().username());
        loginPage.enterPassword(ConfigurationManager.config().password());
        loginPage.clickLoginButton();
        Assertions.assertTrue(userPage.isLogged());
    }

}
