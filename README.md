Automation Exercise - Selenium Test Suite

Automated UI tests for automationexercise.com, built with Selenium WebDriver and TestNG, covering test cases from the site's official Test Cases page.

Overview

This project automates several test scenarios from Automation Exercise, verifying key site functionality such as registration validation, contact form submission, product browsing, search, and newsletter subscription.

Tech Stack
Java – programming language
Selenium WebDriver – browser automation
TestNG – test framework and execution
Maven – dependency management and build tool
ExtentReports – test reporting and HTML report generation
Page Object Model (POM) – design pattern used to structure the framework
Project Structure
src
 └── test
      └── java
           ├── tests/          # Test classes
           ├── pages/          # Page Object classes (Page Object Model)
           └── utils/          # Utility/helper classes
pom.xml                        # Maven dependencies and build configuration
Prerequisites

Before running the tests, make sure you have:

Java JDK installed (version 17+ recommended)
Maven installed
A supported browser (Chrome/Firefox) with matching WebDriver
How to Run the Tests
Clone the repository:
bash
   git clone <your-repo-url>
   cd <your-repo-name>
Run the tests using Maven:
bash
   mvn clean test
Open the generated ExtentReports HTML report (path depends on your configuration, e.g.):
   test-output/ExtentReport.html
Test Cases Covered
#	Test Case	Description
5	Register User with existing email	Verify error message when signing up with an already-registered email
6	Contact Us Form	Submit the contact form and verify success message
7	Verify Test Cases Page	Confirm navigation to the Test Cases page
8	Verify All Products and product detail page	Browse products list and validate product detail page
9	Search Product	Search for a product and verify search results
10	Verify Subscription in home page	Subscribe via the footer newsletter form and verify success message

Full test case descriptions are available on the official Test Cases page.

Reporting

Test execution results are captured using ExtentReports, generating a clear, visual HTML report showing pass/fail status, execution time, and logs for each test case.

Notes

This project is part of a personal learning exercise to practice:

Selenium WebDriver fundamentals
Page Object Model (POM) design pattern
TestNG test structuring
ExtentReports integration
Clean project setup with Maven
