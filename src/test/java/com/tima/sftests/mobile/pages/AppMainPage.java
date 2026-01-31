package com.tima.sftests.mobile.pages;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AppMainPage extends BaseMobilePage {

    @FindBy(id = "org.wikipedia:id/search_container")
    private WebElement searchBox;

    @FindBy(id = "org.wikipedia:id/search_src_text")
    private WebElement searchInput;

    @FindBy(id = "org.wikipedia:id/page_list_item_title")
    private WebElement firstResult;

    @FindBy(id = "org.wikipedia:id/view_page_title_text")
    private WebElement articleTitle;

    public AppMainPage(AndroidDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public boolean isAppOpen() {
        return isVisible(searchBox);
    }

    public void search(String text) {
        click(searchBox);
        type(searchInput, text);
        System.out.println("Поиск в приложении: " + text);
    }

    public void openFirstResult() {
        click(firstResult);
    }

    public String getFirstResultText() {
        return getText(firstResult);
    }

    public String getArticleTitle() {
        return getText(articleTitle);
    }
}