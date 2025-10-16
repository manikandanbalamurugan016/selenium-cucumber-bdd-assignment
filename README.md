SauceDemo E2E Automation Framework
Table of Contents

Project Overview

Application Under Test

Features Automated

Technical Stack

Project Structure

Setup Instructions

How to Run Tests

Reports

Notes

Project Overview

This project is a BDD (Behavior-Driven Development) automation framework built using Selenium WebDriver + Cucumber + TestNG + Java for the SauceDemo
 website.

It demonstrates:

Page Object Model (POM) design

Feature files with Cucumber scenarios

Step definitions integrating Selenium WebDriver

Positive and negative test scenarios

Test data management via properties files

Application Under Test

SauceDemo
 — a sample e-commerce web application for practicing automation.

Features Automated

Login and Product Validation

Launch the website and validate login page

Login using standard_user / secret_sauce

Verify redirection to the Products page

Add Products and Checkout

Add any two products to the cart

Verify cart badge count

Checkout with user info (John Doe, 12345)

Validate order confirmation message

Negative Login Scenario

Attempt login with invalid credentials

Verify appropriate error message

Technical Stack

Java (latest version)

Maven (build and dependency management)

Selenium WebDriver (browser automation)

Cucumber (BDD framework)

TestNG (test execution and assertions)

WebDriverManager (driver management)

Browser: Edge or Chrome

Reporting: Cucumber HTML / Extent Reports

Project Structure
BDD-Cucumber-TestNG-Framework
│
├── src
│   ├── main
│   │   └── java
│   │       └── qumu
│   │           ├── BasePage.java
│   │           ├── BrowserSetup.java
│   │           ├── HomePage.java
│   │           ├── iniClass.java
│   │           ├── LoadProp.java
│   │           └── SamplePage.java
│   └── test
│       └── java
│           ├── browserDirectory
│           │   └── chromedriver.exe / msedgedriver.exe
│           ├── qumu
│           │   ├── StepDefinition.java
│           │   ├── Hooks.java
│           │   ├── RunnerTest.java
│           │   └── RunnerTest2.java
│           └── TestData
│               └── testdata.properties
│
├── pom.xml
├── README.md
└── features
    ├── UI-Test.feature
    └── API-Test.feature

Setup Instructions

Clone the repository

git clone <repository-url>


Import project into IDE

IntelliJ IDEA or Eclipse recommended

Import as Maven project

Install dependencies

mvn clean install


WebDriver Setup

Download EdgeDriver or ChromeDriver matching your browser version

Place the executable in:

src/test/java/browserDirectory/


Update testdata.properties

browser=edge
baseURL=https://www.saucedemo.com/
username=standard_user
password=secret_sauce
invalidUsername=invalid_user
invalidPassword=wrong_password
firstname=John
lastname=Doe
postalcode=12345
successMessage=Thank you for your order!

How to Run Tests
Using Maven + TestNG
mvn clean test

Using Cucumber Runner

Right-click on RunnerTest.java → Run

This executes all scenarios in UI-Test.feature

Tags Support

Run specific scenario by tag:

mvn test -Dcucumber.options="--tags @LoginValidation"

Reports

Cucumber HTML Report: target/cucumber-reports.html

Extent Report (if configured): target/extent-report.html
