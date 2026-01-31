package com.tima.sftests.web.drivers;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import com.tima.sftests.config.TestConfig;

public class WebDriverSetup {

    public static WebDriver createDriver() {
        String browser = TestConfig.getBrowser().toLowerCase();
        System.out.println("Создание драйвера для браузера: " + browser);

        WebDriver driver;

        if (browser.equals("firefox")) {
            WebDriverManager.firefoxdriver().setup();
            driver = new org.openqa.selenium.firefox.FirefoxDriver();
        } else {
            WebDriverManager.chromedriver().setup();
            ChromeOptions options = new ChromeOptions();
            if (TestConfig.isHeadless()) {
                options.addArguments("--headless");
            }
            driver = new ChromeDriver(options);
        }

        driver.manage().window().maximize();
        return driver;
    }
}