package com.tima.sftests.mobile.tests;

import io.appium.java_client.android.AndroidDriver;
import org.testng.annotations.*;
import com.tima.sftests.mobile.drivers.AppiumDriverSetup;
import com.tima.sftests.mobile.pages.AppMainPage;
import static org.testng.Assert.*;

public class MobileAppTests {
    private AndroidDriver driver;
    private AppMainPage appPage;

    @BeforeClass
    public void setUp() {
        System.out.println("Настройка мобильных тестов");
        driver = AppiumDriverSetup.createDriver();
        appPage = new AppMainPage(driver);
        waitForApp(3);
    }

    private void waitForApp(int seconds) {
        try {
            System.out.println("Ожидание " + seconds + " секунд");
            Thread.sleep(seconds * 1000L);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @Test
    public void testAppLaunches() {
        assertTrue(appPage.isAppOpen());
        System.out.println("Приложение запущено");
    }

    @Test
    public void testSearchInApp() {
        appPage.search("Java");
        waitForApp(2);

        String result = appPage.getFirstResultText();
        assertNotNull(result);
        System.out.println("Найден результат: " + result);
    }

    @Test
    public void testOpenArticle() {
        appPage.search("Python");
        waitForApp(2);

        appPage.openFirstResult();
        waitForApp(3);

        String title = appPage.getArticleTitle();
        assertNotNull(title);
        System.out.println("Статья открыта: " + title);
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            System.out.println("Appium драйвер закрыт");
        }
    }
}