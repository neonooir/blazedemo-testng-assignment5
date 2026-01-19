package com.blazedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FlightsPage {
    private final WebDriver driver;

    private final By header = By.tagName("h3");
    private final By firstChooseBtn = By.cssSelector("table tbody tr:nth-child(1) input[type='submit']");

    public FlightsPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getHeaderText() {
        return driver.findElement(header).getText();
    }

    public PurchasePage chooseFirstFlight() {
        driver.findElement(firstChooseBtn).click();
        return new PurchasePage(driver);
    }
}
