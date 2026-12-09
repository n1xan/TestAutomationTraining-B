package pages;

import components.ButtonField;
import components.ErrorField;
import components.TextField;
import data.LoginFromData;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.Waits;

public class LoginPage extends FormPage<LoginFromData> {
    // The data-testid is on the MUI wrapper, the real <input> is inside it.
    private final TextField emailField = new TextField(driver, "login", "email");
    private final TextField passwordField = new TextField(driver, "login", "password");
    private final ButtonField loginButtonField = new ButtonField(driver, "login", "submit");
    private final ErrorField loginErrorField = new ErrorField(driver, "login", "error");

    private final String url;

    public LoginPage(WebDriver driver, Waits wait, String baseUrl) {
        super(driver, wait);
        this.url = baseUrl + "/login";
    }

    public LoginPage open() {
        this.driver.get(url);
        // TODO: wait for button visibility
        return this;
    }

    public void login(String email, String password) {
        emailField.typeText(email);
        passwordField.typeText(password);
        loginButtonField.click();
    }

    public String getErrorMessage() {
        return loginErrorField.getText();
    }

    public boolean isLoginButtonDisplayed() {
        return loginButtonField.isDisplayed();
    }

    @Override
    public void fillForm(LoginFromData formData) {
        emailField.typeText(formData.email());
        passwordField.typeText(formData.password());
    }

    @Override
    public void submitForm() {
        loginButtonField.click();
    }
}
