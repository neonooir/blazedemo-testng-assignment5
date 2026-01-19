package com.blazedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ConfirmationPage {
    private final WebDriver driver;

    private final By header = By.tagName("h1");
    private final By idValue = By.cssSelector("table tr:nth-child(1) td:nth-child(2)");

    public ConfirmationPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getHeaderText() {
        return driver.findElement(header).getText();
    }

    public String getPurchaseId() {
        return driver.findElement(idValue).getText();
    }
}
