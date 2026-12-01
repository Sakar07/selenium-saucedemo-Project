package com.broadway.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;


public class CheckoutCompletePage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By completeHeader = By.className("complete-header");
    private final By completeText = By.className("complete-text");
    private final By backHomeButton = By.id("back-to-products");

    public CheckoutCompletePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public boolean isLoaded() {
        return wait.until(ExpectedConditions.urlContains("checkout-complete.html")) != null;
    }

    public String getConfirmationHeaderText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(completeHeader)).getText();
    }

    public String getConfirmationBodyText() {
        return driver.findElement(completeText).getText();
    }

    public InventoryPage clickBackHome() {
        driver.findElement(backHomeButton).click();
        return new InventoryPage(driver);
    }
}
