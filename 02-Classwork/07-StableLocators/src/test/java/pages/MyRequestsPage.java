package pages;

import base.BasePage;
import components.Grid;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.Waits;

import java.util.List;

public class MyRequestsPage extends BasePage {

    private static final By TABLE_ROWS = By.xpath("(//div[@role='row'][@data-rowindex])");
    public static final String ROWS_LOCATOR_BY_FIELD_NAME = ".//div[@fieldName='%s']";
    public Grid getRequestsGrid = new Grid(driver, "grid");

    public String getLatestRequestTitle() {
        return getRequestsGrid.getCellByFieldName(0, "title").getText();
    }

    public String getLatestRequestPriority() {
        return getRequestsGrid.getCellByFieldName(0, "priority").getText();
    }

    public String getLatestRequestStatus() {
        return getRequestsGrid.getCellByFieldName(0, "status").getText();
    }

    public MyRequestsPage(WebDriver driver, Waits wait) {
        super(driver, wait);
    }
}