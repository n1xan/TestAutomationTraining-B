package utils;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public final class Waits {
    private final WebDriverWait wait;

    public Waits(WebDriver driver) {
        wait = new WebDriverWait(driver, TestConfig.timeout(), TestConfig.pollingTime());
        wait.ignoring(StaleElementReferenceException.class);
    }

    // Escape hatch for conditions that have no dedicated method below.
    public WebDriverWait getWait() {
        return this.wait;
    }

    public WebElement visible(By locator, String what) {
        wait.withMessage(what + " is not visible (" + locator + ")");
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public WebElement clickable(By locator, String what) {
        wait.withMessage(what + " is not clickable (" + locator + ")");
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    public void invisible(By locator, String what) {
        wait.withMessage(what + " is still visible (" + locator + ")");
        wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    public void urlContains(String fragment) {
        wait.withMessage("URL does not contain '" + fragment + "'");
        wait.until(ExpectedConditions.urlContains(fragment));
    }
}
