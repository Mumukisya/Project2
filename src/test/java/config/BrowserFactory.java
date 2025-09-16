package config;

import com.codeborne.selenide.Configuration;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;

public class BrowserFactory {

    public static void setupBrowser(BrowserType browserType) {

        Configuration.browserSize = System.getProperty("browserSize", "1920x1080");
        Configuration.timeout = Long.parseLong(System.getProperty("timeout", "3000"));
        Configuration.headless = Boolean.parseBoolean(System.getProperty("headless", "false"));

        switch (browserType) {
            case CHROME:
                setupChrome();
                break;
            case FIREFOX:
                setupFirefox();
                break;
            default:
                setupChrome();
        }
    }

    private static void setupChrome() {
        Configuration.browser = "chrome";

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-notifications");
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--disable-popup-blocking");
        options.addArguments("--ignore-certificate-errors");

        if (Configuration.headless) {
            options.addArguments("--headless=new");
        }

        Configuration.browserCapabilities = options;
    }

    private static void setupFirefox() {
        Configuration.browser = "firefox";

        FirefoxOptions options = new FirefoxOptions();
        options.addArguments("--width=1920");
        options.addArguments("--height=1080");

        if (Configuration.headless) {
            options.addArguments("--headless");
        }

        Configuration.browserCapabilities = options;
    }

    public static void closeBrowser() {
        try {
            com.codeborne.selenide.Selenide.closeWebDriver();
        } catch (Exception e) {
            System.out.println("Browser already closed or not initialized");
        }
    }
}