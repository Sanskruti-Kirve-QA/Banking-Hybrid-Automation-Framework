
# Banking Hybrid Automation Framework (UI + API)

An end-to-end **Hybrid Test Automation Framework** built from scratch in **Java 17**, **Selenium WebDriver 4**, **Rest Assured**, **TestNG**, and **ExtentReports**, integrated with **GitHub Actions CI/CD** for the ParaBank Online Banking application.

[![Banking Hybrid Automation CI](https://github.com/Sanskruti-Kirve-QA/Banking-Hybrid-Automation-Framework/actions/workflows/maven.yml/badge.svg)](https://github.com/Sanskruti-Kirve-QA/Banking-Hybrid-Automation-Framework/actions/workflows/maven.yml)

## Tech Stack
* **Language:** Java 17
* **UI Automation:** Selenium WebDriver 4 (Page Object Model + Explicit AJAX Waits)
* **API Automation:** Rest Assured (JSON validation & UI-to-API cross-verification)
* **Test Runner & Data-Driven Testing:** TestNG (`@DataProvider`, `ITestListener`, XML Suites)
* **Reporting:** ExtentReports 5 (Dark Spark HTML Report + Auto Failure Screenshots)
* **Build & CI/CD:** Maven + GitHub Actions (Headless Chrome execution + Artifact upload)

## Project Structure
```text
├── .github/workflows/maven.yml       # GitHub Actions CI/CD pipeline
├── src/main/java/com/banking/qa/
│   ├── api/BankingApiClient.java     # Rest Assured service client
│   ├── base/BaseTest.java            # WebDriver lifecycle & screenshot helper
│   ├── listeners/TestListener.java   # TestNG listener for ExtentReports
│   ├── pages/                        # Page Object Model classes
│   └── utils/                        # ConfigReader & ExtentManager
├── src/main/resources/config.properties
├── src/test/java/com/banking/qa/tests/
│   ├── ui/                           # LoginTest & BankingFlowTest
│   └── api/                          # HybridBankingApiTest (UI + API)
└── src/test/resources/testng.xml
```

## How to Run Locally
```bash
# Run full suite in standard Chrome
mvn test

# Run full suite in Headless Chrome (CI mode)
mvn test -Dheadless=true
```

## Test Execution Report
![ExtentReports Dashboard](docs/extent-report.png)
