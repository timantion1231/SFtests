package com.tima.sftests.web.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import com.tima.sftests.config.TestConfig;

public class HomePage extends BaseWebPage {

    @FindBy(id = "searchInput")
    private WebElement searchBox;

    @FindBy(css = "button[type='submit']")
    private WebElement searchButton;

    @FindBy(id = "www-wikipedia-org")
    private WebElement logo;

    public HomePage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public void load() {
        open(TestConfig.getWebsiteUrl());
    }

    public void search(String text) {
        type(searchBox, text);
        click(searchButton);
        System.out.println("Поиск выполнен для: " + text);
    }

    public boolean isLoaded() {
        return isVisible(logo) && isVisible(searchBox);
    }
}