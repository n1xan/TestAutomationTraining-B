package base;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import utils.TestConfig;
import utils.Waits;

public abstract class BaseTest {
    protected static final String BASE_URL = "http://localhost:5173";

    protected WebDriver driver;
    protected Waits wait;

    @BeforeEach
    public void setUp() {

        driver = createDriverFromConfig();

        wait = new Waits(driver);
        if (TestConfig.windowSize().equals("maximize")) {
            driver.manage().window().maximize();
        }
    }

    private WebDriver createDriverFromConfig() {
        if (TestConfig.browser().equals("chrome")) {
            ChromeOptions options = new ChromeOptions();
            if (TestConfig.isHeadless()) {
                options.addArguments("--headless");
            }
            if (!TestConfig.windowSize().equals("maximize") && TestConfig.windowSize().contains(",")) {
                options.addArguments("--window-size=" + TestConfig.windowSize());
            }
            return new ChromeDriver(options);
        } else if (TestConfig.browser().equals("firefox")) {
            FirefoxOptions options = new FirefoxOptions();
            if (TestConfig.isHeadless()) {
                options.addArguments("--headless");
            }
            if (!TestConfig.windowSize().equals("maximize") && TestConfig.windowSize().contains(",")) {
                options.addArguments("--window-size=" + TestConfig.windowSize());
            }
            return new FirefoxDriver(options);
        } else if (TestConfig.browser().equals("edge")) {
            EdgeOptions options = new EdgeOptions();
            if (TestConfig.isHeadless()) {
                options.addArguments("--headless");
            }
            if (!TestConfig.windowSize().equals("maximize") && TestConfig.windowSize().contains(",")) {
                options.addArguments("--window-size=" + TestConfig.windowSize());
            }
            return new EdgeDriver(options);
        }
        throw new RuntimeException("Invalid Driver Option selected in config");
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
