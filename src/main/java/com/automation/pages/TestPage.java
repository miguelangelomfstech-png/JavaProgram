package com.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.List;

public class TestPage extends BasePage {

    // Locators
    private By usernameInput = By.id("usernameInput");
    private By submitBtn = By.id("submitBtn");
    private By termsCheckbox = By.name("termsCheckbox"); // Locator matching HTML
    private By genderRadio1 = By.cssSelector("input[type='radio'][value='option1']");
    private By countrySelect = By.id("countrySelect");
    private By dataTable = By.tagName("table");
    private By link = By.linkText("Click Me Link");
    private By submitMessage = By.id("msg");

    public TestPage(WebDriver driver) {
        super(driver);
    }

    public void enterUsername(String username) {
        sendKeys(usernameInput, username);
    }

    public void clickSubmit() {
        click(submitBtn);
    }

    public String getSubmitMessage() {
        return getText(submitMessage);
    }

    public void toggleTermsCheckbox() {
        click(termsCheckbox);
    }

    public boolean isTermsSelected() {
        return waitForElement(termsCheckbox).isSelected();
    }

    public void selectGenderMale() {
        click(genderRadio1);
    }

    public boolean isMaleSelected() {
        return waitForElement(genderRadio1).isSelected();
    }

    public void selectCountry(String country) {
        selectByVisibleText(countrySelect, country);
    }

    public String getSelectedCountry() {
        // Simple way to get selected option for demo
        return waitForElement(countrySelect).getAttribute("value");
    }

    public int getRowCount() {
        WebElement table = waitForElement(dataTable);
        return table.findElements(By.tagName("tr")).size();
    }

    public void clickLink() {
        click(link);
    }
}
