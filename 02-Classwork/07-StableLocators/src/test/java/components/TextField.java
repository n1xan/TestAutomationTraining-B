package components;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class TextField {
    private final By input;
    private final By error;
    private final By charCount;
    private final WebDriver driver;

    public TextField(WebDriver driver, String form, String field) {
        this.driver = driver;
        String root = "[data-testid='cs-" + form + "-" + field + "']";
        this.input = By.cssSelector(root + " input, " + root + " textarea:not([aria-hidden])");
        this.error = By.cssSelector("[data-testid='cs-" + form + "-error-" + field + "']");
        this.charCount = By.cssSelector("[data-testid='cs-" + form + "-char-count-"
                + field + "']");
    }

    public void typeText(String text) {
        driver.findElement(input).sendKeys(text);
    }

    public String getError() {
        return driver.findElement(error).getText();
    }

    public String getCharCount() {
        return driver.findElement(charCount).getText();
    }
}
