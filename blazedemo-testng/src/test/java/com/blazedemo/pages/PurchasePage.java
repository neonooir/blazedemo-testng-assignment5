package com.blazedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PurchasePage {
    private final WebDriver driver;

    private final By header = By.tagName("h2");

    private final By name = By.id("inputName");
    private final By address = By.id("address");
    private final By city = By.id("city");
    private final By state = By.id("state");
    private final By zip = By.id("zipCode");

    private final By cardType = By.id("cardType");
    private final By cardNumber = By.id("creditCardNumber");
    private final By month = By.id("creditCardMonth");
    private final By year = By.id("creditCardYear");
    private final By nameOnCard = By.id("nameOnCard");
    private final By rememberMe = By.id("rememberMe");

    private final By purchaseBtn = By.cssSelector("input[type='submit']");

    public PurchasePage(WebDriver driver) {
        this.driver = driver;
    }

    public String getHeaderText() {
        return driver.findElement(header).getText();
    }

    public PurchasePage fillPassengerData(String fullName) {
        driver.findElement(name).clear();
        driver.findElement(name).sendKeys(fullName);
        driver.findElement(address).sendKeys("Test address 1");
        driver.findElement(city).sendKeys("Astana");
        driver.findElement(state).sendKeys("KZ");
        driver.findElement(zip).sendKeys("010000");
        return this;
    }

    public PurchasePage fillPaymentData() {
        driver.findElement(cardType).sendKeys("Visa");
        driver.findElement(cardNumber).sendKeys("4111111111111111");

        driver.findElement(month).clear();
        driver.findElement(month).sendKeys("12");

        driver.findElement(year).clear();
        driver.findElement(year).sendKeys("2030");

        driver.findElement(nameOnCard).sendKeys("Test User");

        // Checkbox might already be selected; clicking toggles. We'll click only if not selected.
        try {
            if (!driver.findElement(rememberMe).isSelected()) {
                driver.findElement(rememberMe).click();
            }
        } catch (Exception ignored) {
            // If checkbox not found, ignore
        }

        return this;
    }

    public ConfirmationPage clickPurchase() {
        driver.findElement(purchaseBtn).click();
        return new ConfirmationPage(driver);
    }
}
