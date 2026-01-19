package com.blazedemo.tests;

import com.blazedemo.base.BaseTest;
import com.blazedemo.pages.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class BookingTests extends BaseTest {

    @Test
    public void TC01_searchFlights_shouldOpenFlightsPage() {
        log.info("STEP 1: Open home page");
        HomePage home = new HomePage(driver).open();

        log.info("STEP 2: Select cities and search flights");
        FlightsPage flights = home
                .selectFrom("Boston")
                .selectTo("London")
                .clickFindFlights();

        log.info("ASSERT: Header contains route");
        String actualHeader = flights.getHeaderText();
        String expectedPart = "Flights from Boston to London";
        Assert.assertTrue(actualHeader.contains(expectedPart),
                "Expected header to contain: " + expectedPart + ", but was: " + actualHeader);
    }

    @Test
    public void TC02_chooseFlight_shouldOpenPurchasePage() {
        log.info("STEP 1: Open home page and search flights");
        FlightsPage flights = new HomePage(driver).open()
                .selectFrom("Paris")
                .selectTo("Rome")
                .clickFindFlights();

        log.info("STEP 2: Choose first flight");
        PurchasePage purchase = flights.chooseFirstFlight();

        log.info("ASSERT: Purchase page header is displayed");
        String header = purchase.getHeaderText();
        Assert.assertTrue(header.toLowerCase().contains("your flight"),
                "Expected Purchase page to mention flight info, but was: " + header);
    }

    @Test
    public void TC03_purchase_shouldShowConfirmationAndId() {
        log.info("STEP 1: Open home page and search flights");
        FlightsPage flights = new HomePage(driver).open()
                .selectFrom("San Diego")
                .selectTo("New York")
                .clickFindFlights();

        log.info("STEP 2: Choose first flight");
        PurchasePage purchase = flights.chooseFirstFlight();

        log.info("STEP 3: Fill passenger & payment data");
        ConfirmationPage confirm = purchase
                .fillPassengerData("Rakhilya Kurbanaliyeva")
                .fillPaymentData()
                .clickPurchase();

        log.info("ASSERT 1: Confirmation page header is correct");
        String actualHeader = confirm.getHeaderText();
        String expectedHeader = "Thank you for your purchase today!";
        Assert.assertEquals(actualHeader.trim(), expectedHeader,
                "Expected: " + expectedHeader + " but was: " + actualHeader);

        log.info("ASSERT 2: Purchase ID is not empty");
        String id = confirm.getPurchaseId();
        Assert.assertTrue(id != null && !id.trim().isEmpty(),
                "Expected non-empty purchase ID, but got: " + id);
    }
}
