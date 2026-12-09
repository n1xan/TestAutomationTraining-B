package components;

import jdk.jfr.Timespan;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ButtonField {
    private final By input;
    private final WebDriver driver;

    public ButtonField(WebDriver driver, String form, String field) {
        this.driver = driver;
        String root = "[data-testid='cs-" + form + "-" + field + "']";
        this.input = By.cssSelector(root);
    }

    public void click() {
        driver.findElement(input).click();
    }

    public boolean isDisplayed() {
//        return  new WebDriverWait(driver, F).until(ExpectedConditions.visibilityOfElementLocated(input)).isDisplayed();
        return true;
    }
}
