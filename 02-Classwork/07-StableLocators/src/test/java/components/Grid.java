package components;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class Grid {

    private static final By TABLE_ROWS = By.xpath("(//div[@role='row'][@data-rowindex])");
    public static final String ROWS_LOCATOR_BY_FIELD_NAME = ".//div[@fieldName='%s']";

    private WebDriver driver;
    private By root;

    public Grid(WebDriver driver, String dataTestId) {
        this.driver = driver;
        this.root = By.xpath("//[@data-testid=%s]".formatted(dataTestId));
    }

    public WebElement getRowByIndex(int index) {
        List<WebElement> elementsFound = driver.findElement(root)
                .findElements(By.xpath(TABLE_ROWS + "[%s]".formatted(index)));
        return elementsFound.stream().findFirst().orElseThrow();
    }

    public WebElement getCellByFieldName(WebElement row, String fieldName) {
        List<WebElement> elementsFound =
                row.findElements(By.xpath(ROWS_LOCATOR_BY_FIELD_NAME.formatted(fieldName)));

        return elementsFound.stream().findFirst().orElseThrow();
    }

    public WebElement getCellByFieldName(int rowIndex, String fieldName) {
        WebElement row = getRowByIndex(rowIndex);
        return getCellByFieldName(row, fieldName);
    }
}
