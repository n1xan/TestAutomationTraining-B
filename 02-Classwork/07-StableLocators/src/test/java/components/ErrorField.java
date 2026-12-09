package components;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ErrorField {
    private final By input;
    private final WebDriver driver;

    public ErrorField(WebDriver driver, String form, String field) {
        this.driver = driver;
        String root = "[data-testid='cs-" + form + "-" + field + "']";
        this.input = By.cssSelector(root);
    }

    public String getText() {
        return driver.findElement(input).getText();
    }
}
