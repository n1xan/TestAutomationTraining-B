package utils;

import java.io.IOException;
import java.io.InputStream;
import java.time.Duration;
import java.util.Properties;

public final class TestConfig {
    private static final Properties PROPS = new Properties();

    static {
        try (InputStream in = TestConfig.class.getClassLoader()
                .getResourceAsStream("config.properties")) {
            PROPS.load(in);
        } catch (IOException | NullPointerException e) {
            throw new IllegalStateException("config.properties not found on classpath", e);
        }
    }

    private TestConfig() {}

    public static Duration timeout() {
        // a -Dtimeout.seconds=30 system property overrides the file, e.g. in CI
        String value = System.getProperty("timeout.seconds",
                PROPS.getProperty("timeout.seconds", "10"));
        return Duration.ofSeconds(Long.parseLong(value));
    }

    public static Duration pollingTime() {
        String value = System.getProperty("timeout.poll.ms",
                PROPS.getProperty("timeout.poll.ms", "200"));
        return Duration.ofMillis(Long.parseLong(value));
    }

    public static Boolean isHeadless() {
        String value = System.getProperty("driver.options.isHeadless",
                PROPS.getProperty("driver.options.isHeadless", "false"));
        return Boolean.parseBoolean(value);
    }

    public static String windowSize() {
        String value = System.getProperty("driver.options.windowSize",
                PROPS.getProperty("driver.options.windowSize", "maximize"));
        return value;
    }

    public static String browser() {
        String value = System.getProperty("driver.browser",
                PROPS.getProperty("driver.browser", "chrome"));
        return value;
    }

    public static String baseUrl() {
        return PROPS.getProperty("base.url");
    }
}
