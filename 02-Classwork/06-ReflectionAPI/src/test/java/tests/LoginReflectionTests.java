package tests;

import base.BaseTest;
import components.Header;
import data.LoginFromData;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.LoginPage;
import pages.MyRequestsPage;
import pages.newRequestPage.NewRequestReviewAndSubmitPage;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;

public class LoginReflectionTests extends BaseTest {
    private static final String CITIZEN_EMAIL = "john@example.com";
    private static final String PASSWORD = "password123";

    private LoginPage loginPage;
    private MyRequestsPage myRequestsPage;
    private NewRequestReviewAndSubmitPage newRequestsPage;
    private Header header;

    @BeforeEach
    void openLoginPage() throws InvocationTargetException, NoSuchMethodException, InstantiationException, IllegalAccessException, NoSuchFieldException {
        loginPage = new LoginPage(driver, wait, BASE_URL).open();
        myRequestsPage = createPage(MyRequestsPage.class);
        newRequestsPage = createPage(NewRequestReviewAndSubmitPage.class);

        // Read private fields
        var field = MyRequestsPage.class.getDeclaredField("FIRST_ROW_TITLE");
        field.setAccessible(true);
        var privateFieldValue = field.get(myRequestsPage);
        System.out.println(privateFieldValue);

        header = new Header(driver, wait);
    }


    // Print the name and parameter types of all public methods of
    // MyRequestsPage (getDeclaredMethods(), Modifier.isPublic())
    @Test
    void citizenLogsInSuccessfully() throws NoSuchMethodException, InvocationTargetException, InstantiationException, IllegalAccessException {
        System.out.println("Test code");
        myRequestsPage.takeScreenshot();

//        var loginData = new LoginFromData(CITIZEN_EMAIL, PASSWORD);
//        loginPage.fillForm(loginData);
//        loginPage.submitForm();
//
//        wait.until(ExpectedConditions.urlContains("/dashboard"));
//        Assertions.assertTrue(header.isDisplayed(), "Header is not displayed after login");
//        Assertions.assertEquals("CITIZEN", header.getUserRole(), "Wrong role in the user menu");
//
//        header.logout();
//        Assertions.assertTrue(loginPage.isLoginButtonDisplayed(), "Login page is not shown after logout");
    }

}
