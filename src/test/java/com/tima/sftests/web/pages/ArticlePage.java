package com.tima.sftests.web.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ArticlePage extends BaseWebPage {

    @FindBy(id = "firstHeading")
    private WebElement title;

    @FindBy(id = "mw-content-text")
    private WebElement content;

    public ArticlePage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public String getArticleTitle() {
        return getText(title);
    }

    public boolean hasContent() {
        return isVisible(content);
    }
}