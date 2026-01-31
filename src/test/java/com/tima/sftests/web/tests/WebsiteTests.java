package com.tima.sftests.web.tests;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;
import com.tima.sftests.web.drivers.WebDriverSetup;
import com.tima.sftests.web.pages.*;
import static org.testng.Assert.*;

public class WebsiteTests {
    private WebDriver driver;
    private HomePage homePage;

    @BeforeClass
    public void setUp() {
        System.out.println("Настройка веб-тестов");
        driver = WebDriverSetup.createDriver();
        homePage = new HomePage(driver);
    }

    @Test
    public void testPageLoads() {
        homePage.load();
        assertTrue(homePage.isLoaded());
        System.out.println("Главная страница загружена");
    }

    @Test
    public void testSearchWorks() {
        homePage.load();
        homePage.search("Java");

        SearchPage searchPage = new SearchPage(driver);
        assertTrue(searchPage.getResultCount() > 0);
        System.out.println("Поиск работает, найдено результатов: " + searchPage.getResultCount());
    }

    @Test
    public void testOpenArticle() {
        homePage.load();
        homePage.search("Python");

        SearchPage searchPage = new SearchPage(driver);
        String firstTitle = searchPage.getResultTitle(0);
        searchPage.openResult(0);

        ArticlePage articlePage = new ArticlePage(driver);
        assertTrue(articlePage.hasContent());
        System.out.println("Статья открыта: " + firstTitle);
    }

    @Test
    public void testNavigation() {
        homePage.load();
        String url1 = homePage.getCurrentUrl();

        homePage.search("Test");
        String url2 = homePage.getCurrentUrl();

        assertNotEquals(url1, url2);
        System.out.println("Навигация работает: " + url1 + " -> " + url2);
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            System.out.println("Веб-драйвер закрыт");
        }
    }
}