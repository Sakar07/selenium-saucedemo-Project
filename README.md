# Selenium SauceDemo Automation Assignment

Automated UI test suite for **[saucedemo.com](https://www.saucedemo.com/)** built with
**Selenium WebDriver 4**, **JUnit 5**, and **Maven**, using the **Page Object Model (POM)**
design pattern.

## What's covered

| # | Scenario | Test class |
|---|---|---|
| 1 | Login with an invalid (locked-out) user | `LoginInvalidUserTest` |
| 2 | Login with a valid user | `LoginValidUserTest` |
| 3 | Filter products by Name (Z→A) and Price (low→high) | `FilterProductsTest` |
| 4 | Add multiple items to the cart | `AddToCartTest` |
| 5 | Complete checkout end-to-end | `CheckoutTest` |

## Project structure

```
selenium-saucedemo-assignment/
├── pom.xml
├── README.md
└── src/
    ├── main/java/com/broadway/pages/     # Page Object classes
    │   ├── LoginPage.java
    │   ├── InventoryPage.java
    │   ├── CartPage.java
    │   ├── CheckoutStepOnePage.java
    │   ├── CheckoutStepTwoPage.java
    │   └── CheckoutCompletePage.java
    └── test/java/com/broadway/tests/     # Test classes
        ├── BaseTest.java                 # WebDriver setup/teardown, shared credentials
        ├── LoginInvalidUserTest.java
        ├── LoginValidUserTest.java
        ├── FilterProductsTest.java
        ├── AddToCartTest.java
        └── CheckoutTest.java
```

## Prerequisites

- **Java 17+** (JDK, not just JRE) — check with `java -version`
- **Maven 3.8+** — check with `mvn -version`
- **Google Chrome** installed on the machine running the tests

You do **not** need to manually download ChromeDriver. Selenium 4 ships with
**Selenium Manager**, which automatically detects your installed Chrome version
and downloads the matching driver binary the first time you run the tests.

## Setup

1. Unzip this project.
2. Open a terminal in the project's root folder (where `pom.xml` lives).
3. Install dependencies:
   ```
   mvn clean install -DskipTests
   ```

## Running the tests

Run the entire suite:
```
mvn test
```

Run a single test class:
```
mvn test -Dtest=LoginValidUserTest
```

Each test:
1. Launches a new maximized Chrome browser window (`@BeforeEach`)
2. Navigates to `https://www.saucedemo.com/` and executes the scenario steps
3. Asserts the expected outcome with JUnit 5 assertions
4. Closes the browser (`@AfterEach`), regardless of pass/fail

### Running headless (e.g., in CI / no display available)

Open `src/test/java/com/broadway/tests/BaseTest.java` and uncomment this line
inside `setUp()`:
```java
options.addArguments("--headless=new");
```

## Test accounts used

SauceDemo provides several standard test accounts (documented on its own login
page). This suite uses:

| Username | Password | Used for |
|---|---|---|
| `standard_user` | `secret_sauce` | Valid login, filtering, cart, checkout |
| `locked_out_user` | `secret_sauce` | Invalid login scenario |

## Design notes

- **Page Object Model**: each page of the app has its own class encapsulating its
  locators and actions, so tests read like a series of user steps rather than
  raw Selenium calls, and a UI change only requires updating one class.
- **Explicit waits** (`WebDriverWait` + `ExpectedConditions`) are used throughout
  instead of `Thread.sleep()`, so tests wait exactly as long as needed and no
  longer, which keeps the suite both fast and reliable.
- **Assertions** use JUnit 5's `Assertions` class, with descriptive failure
  messages so a failing test tells you exactly what was expected vs. what
  happened.
- Scenario 3 in the original assignment mentions filtering by "Size and Price,"
  but SauceDemo's actual sort dropdown only offers Name (A–Z / Z–A) and Price
  (low–high / high–low) — there is no separate "Size" filter on the site. This
  suite implements the Name (Z→A) and Price (low→high) options as described in
  the assignment's numbered steps, and this discrepancy is noted in
  `FilterProductsTest.java`.

## Submission

To submit per the assignment instructions, either:
- Re-zip this folder and send it, **or**
- Push this project to a GitHub repository and share the repo link.
