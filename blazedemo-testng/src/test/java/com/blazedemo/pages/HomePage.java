package com.blazedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class HomePage {
    private final WebDriver driver;

    private final By fromSelect = By.name("fromPort");
    private final By toSelect = By.name("toPort");
    private final By findFlightsBtn = By.cssSelector("input[type='submit']");

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public HomePage open() {
        driver.get("https://blazedemo.com");
        return this;
    }

    public HomePage selectFrom(String city) {
        new Select(driver.findElement(fromSelect)).selectByVisibleText(city);
        return this;
    }

    public HomePage selectTo(String city) {
        new Select(driver.findElement(toSelect)).selectByVisibleText(city);
        return this;
    }

    public FlightsPage clickFindFlights() {
        driver.findElement(findFlightsBtn).click();
        return new FlightsPage(driver);
    }
}
