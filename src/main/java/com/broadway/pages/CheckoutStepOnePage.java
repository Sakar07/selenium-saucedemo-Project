package com.broadway.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.IOException;
import java.time.Duration;


public class CheckoutStepOnePage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By firstNameField = By.id("first-name");
    private final By lastNameField = By.id("last-name");
    private final By postalCodeField = By.id("postal-code");
    private final By continueButton = By.id("continue");
    private final By errorMessage = By.cssSelector("h3[data-test='error']");

    public CheckoutStepOnePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public boolean isLoaded() {
        return wait.until(ExpectedConditions.urlContains("checkout-step-one.html")) != null;
    }

    public CheckoutStepOnePage fillBillingInfo(String firstName, String lastName, String postalCode) {
        setFieldValue(firstNameField, firstName);
        setFieldValue(lastNameField, lastName);
        setFieldValue(postalCodeField, postalCode);
        return this;
    }


    private void setFieldValue(By locator, String value) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript(
                "const el = arguments[0];" +
                        "const val = arguments[1];" +
                        "const proto = Object.getPrototypeOf(el);" +
                        "const setter = Object.getOwnPropertyDescriptor(proto, 'value').set;" +
                        "setter.call(el, val);" +
                        "el.dispatchEvent(new Event('input', { bubbles: true }));" +
                        "el.dispatchEvent(new Event('change', { bubbles: true }));",
                element, value
        );
        wait.until(d -> value.equals(element.getAttribute("value")));
    }

    public CheckoutStepTwoPage clickContinue() {
        WebElement button = wait.until(ExpectedConditions.elementToBeClickable(continueButton));
        button.click();

        WebDriverWait longWait = new WebDriverWait(driver, Duration.ofSeconds(15));
        boolean progressed;
        try {
            progressed = longWait.until(d ->
                    d.getCurrentUrl().contains("checkout-step-two.html") || isErrorDisplayed()
            );
        } catch (org.openqa.selenium.TimeoutException e) {
            progressed = false;
        }

        if (!progressed) {
            saveDebugScreenshot();
            throw new IllegalStateException(
                    "Clicking Continue did not navigate to Step Two and no validation error appeared. "
                            + "Current URL: " + driver.getCurrentUrl()
                            + " | A screenshot was saved to checkout-debug.png in the project root.");
        }

        if (isErrorDisplayed()) {
            throw new IllegalStateException(
                    "Checkout Step One validation failed after clicking Continue. Error shown: "
                            + driver.findElement(errorMessage).getText());
        }

        return new CheckoutStepTwoPage(driver);
    }

    public boolean isErrorDisplayed() {
        return driver.findElements(errorMessage).size() > 0;
    }

    private void saveDebugScreenshot() {
        try {
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            java.nio.file.Files.copy(src.toPath(), new File("checkout-debug.png").toPath(),
                    java.nio.file.StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            System.err.println("Could not save debug screenshot: " + e.getMessage());
        }
    }
}