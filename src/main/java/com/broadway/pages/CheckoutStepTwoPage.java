package com.broadway.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;


public class CheckoutStepTwoPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By finishButton = By.id("finish");
    private final By summarySubtotal = By.className("summary_subtotal_label");
    private final By summaryTotal = By.className("summary_total_label");
    private final By cartItems = By.className("cart_item");

    public CheckoutStepTwoPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public boolean isLoaded() {
        return wait.until(ExpectedConditions.urlContains("checkout-step-two.html")) != null;
    }

    public int getItemCount() {
        return driver.findElements(cartItems).size();
    }

    public String getSubtotalText() {
        return driver.findElement(summarySubtotal).getText();
    }

    public String getTotalText() {
        return driver.findElement(summaryTotal).getText();
    }

    public CheckoutCompletePage clickFinish() {
        wait.until(ExpectedConditions.elementToBeClickable(finishButton)).click();
        return new CheckoutCompletePage(driver);
    }
}