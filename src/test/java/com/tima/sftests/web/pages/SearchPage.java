package com.tima.sftests.web.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import java.util.List;

public class SearchPage extends BaseWebPage {

    @FindBy(css = ".mw-search-result-heading a")
    private List<WebElement> results;

    public SearchPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public int getResultCount() {
        return results.size();
    }

    public void openResult(int index) {
        if (index < results.size()) {
            click(results.get(index));
        }
    }

    public String getResultTitle(int index) {
        if (index < results.size()) {
            return getText(results.get(index));
        }
        return "";
    }
}