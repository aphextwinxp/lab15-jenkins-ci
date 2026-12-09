package kz.lab15.ui;

import java.net.URI;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

public final class DriverFactory {

    private DriverFactory() {
    }

    public static WebDriver create() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments(
                "--headless=new",
                "--no-sandbox",
                "--disable-dev-shm-usage",
                "--disable-gpu",
                "--window-size=1920,1080");

        String grid = System.getenv("SELENIUM_GRID_URL");
        if (grid != null && !grid.isBlank()) {
            try {
                return new RemoteWebDriver(URI.create(grid).toURL(), options);
            } catch (Exception e) {
                throw new IllegalStateException("Cannot connect to Selenium Grid: " + grid, e);
            }
        }
        return new ChromeDriver(options);
    }

    public static String baseUrl() {
        String value = System.getenv("BASE_URL");
        return (value == null || value.isBlank()) ? "https://practicetestautomation.com" : value;
    }
}