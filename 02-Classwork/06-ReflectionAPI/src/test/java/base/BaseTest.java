package base;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.TestInfo;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.time.Duration;

public abstract class BaseTest {
    protected static final String BASE_URL = "http://localhost:5173";

    protected WebDriver driver;
    protected WebDriverWait wait;

    @BeforeEach
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
//        options.addArguments("--headless");

        // Wide enough for the desktop header (narrow windows show the mobile drawer instead).
        options.addArguments("--window-size=1400,900");
        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @AfterEach
    void tearDown(TestInfo testInfo) {
        System.out.println("Test has finished: " + testInfo.getTestMethod().get());

        if (driver != null) {
            driver.quit();
        }
    }

    public <T extends BasePage> T createPage(Class<T> type) throws NoSuchMethodException, InvocationTargetException, InstantiationException, IllegalAccessException {

        Constructor<T> constructor = type.getConstructor(WebDriver.class, WebDriverWait.class);
        return constructor.newInstance(driver, wait);
    }

//    protected <T extends BasePage> T createPage(Class<T> pageClass) {
//        try {
//            return pageClass
//                    .getDeclaredConstructor(WebDriver.class, WebDriverWait.class)
//                    .newInstance(driver, wait);
//        } catch (ReflectiveOperationException e) {
//            throw new RuntimeException("Cannot create page " + pageClass.getSimpleName(), e);
//        }
//    }

}
