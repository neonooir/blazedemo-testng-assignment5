# BlazeDemo TestNG Automation

## Tech Stack
- Java 17
- Selenium 4
- TestNG
- Log4j2 (logs/test.log)
- Extent Reports (reports/ExtentReport.html)

## How to Run
1. Install Java 17 and Maven
2. Open the project folder
3. Run tests:

```bash
mvn clean test
```

## Outputs
- Logs: `logs/test.log`
- HTML report: `reports/ExtentReport.html`
- Screenshots on failure: `screenshots/`

## Test Suite
- TC01_searchFlights_shouldOpenFlightsPage
- TC02_chooseFlight_shouldOpenPurchasePage
- TC03_purchase_shouldShowConfirmationAndId
