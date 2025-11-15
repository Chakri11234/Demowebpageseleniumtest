# Demowebpageseleniumtest


# E-Commerce WebShop Selenium Test Suite

This repository contains the **Selenium WebDriver** automated test suite for the [Demo Web Shop](https://demowebshop.tricentis.com/) application. The tests are implemented in **Java** with **TestNG** framework for test execution and reporting.

---

## Table of Contents
1. [Project Overview](#project-overview)
2. [Test Coverage](#test-coverage)
3. [Technologies Used](#technologies-used)
4. [Project Structure](#project-structure)
5. [How to Run Tests](#how-to-run-tests)
6. [Reporting](#reporting)
7. [Screenshots](#screenshots)
8. [Author](#author)

---

## Project Overview

This test suite automates key functionalities of the Demo Web Shop application:

- Homepage category detection and navigation
- Footer link navigation
- Product selection, add-to-cart, and cart validation
- Registration negative test for form validation
- Reporting skipped items and validation errors

---

## Test Coverage

### 1. Home Page Tests
- Detects all main categories on the homepage.
- Verifies that category pages contain products.
- Checks footer links and validates the navigation.
- Takes screenshots on failures.

### 2. Cart Page Tests
- Adds specific products (e.g., "Computing and Internet") to cart.
- Captures product details (name, price, URL).
- Validates that cart counter increments correctly.
- Handles products without "Add to Cart" option and logs them in `report.txt`.
- Validates product name and price inside the cart.

### 3. Registration Page Tests
- Negative test for registration form (empty first name).
- Captures error messages and validates correct text.
- Takes screenshots on validation failures and saves to `/screenshots/`.

---

## Technologies Used
- **Java 17+**
- **Selenium WebDriver 4.x**
- **TestNG 7.x**
- **WebDriverManager** (for automatic driver management)
- **Maven** (for dependency management)
- **ChromeDriver** (latest stable version)
- **SLF4J** (logging, optional)
  
---

## Project Structure



## Running Tests with Runner.java

You can run all test cases programmatically using the **Runner.java** class.

### Steps:

1. **Ensure `testng.xml` exists at the project root**

Example `testng.xml`:

```xml
<!DOCTYPE suite SYSTEM "https://testng.org/testng-1.0.dtd" >
<suite name="ECommerceSuite">
    <test name="ECommerceTests">
        <packages>
            <package name="tests"/>
        </packages>
    </test>
</suite>
