package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.Waits;


public abstract class FormPage<TForm> extends BasePage {

    protected FormPage(WebDriver driver, Waits wait) {
        super(driver, wait);
    }

    protected static final By NEXT_BUTTON = By.xpath("//*[@data-testid='cs-new-request-wizard-next']");
    protected static final By CANCEL_BUTTON = By.xpath("//*[@data-testid='cs-new-request-wizard-cancel']");

    public abstract void fillForm(TForm formData);
    public abstract void submitForm();
}
