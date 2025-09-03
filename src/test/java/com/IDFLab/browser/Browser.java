package com.IDFLab.browser;

import config.ConfigurationManager;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import java.time.Duration;

public class Browser {

    private static WebDriver webDriver;
    private static int DEFAULT_WAIT_IN_SECONDS = 10;

    public static void init(){
        WebDriverManager.chromedriver().driverVersion(ConfigurationManager.config().chromeDriver()).setup();
        webDriver = new ChromeDriver();
        webDriver.get(ConfigurationManager.config().baseUrl());
        webDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(DEFAULT_WAIT_IN_SECONDS));
        webDriver.manage().window().maximize();
    }

    public static WebDriver getWebDriver(){
        if(webDriver == null) {
            init();
        }
        return webDriver;
    }

    public static void close(){
        if (webDriver != null){
            webDriver.quit();
            webDriver = null;
        }
    }

}
