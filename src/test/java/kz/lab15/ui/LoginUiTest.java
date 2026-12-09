package kz.lab15.ui;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.Duration;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

@Tag("ui")
class LoginUiTest {

    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeEach
    void setUp() {
        driver = DriverFactory.create();
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.get(DriverFactory.baseUrl() + "/practice-test-login/");
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    private void login(String username, String password) {
        driver.findElement(By.id("username")).sendKeys(username);
        driver.findElement(By.id("password")).sendKeys(password);
        driver.findElement(By.id("submit")).click();
    }

    @Test
    void positiveLoginShowsSuccessPage() {
        login("student", "Password123");
        wait.until(ExpectedConditions.urlContains("logged-in-successfully"));

        String heading = driver.findElement(By.cssSelector("h1.post-title")).getText();
        assertEquals("Logged In Successfully", heading);
        assertTrue(driver.findElement(By.linkText("Log out")).isDisplayed());
    }

    @Test
    void invalidUsernameShowsError() {
        login("incorrectUser", "Password123");
        String error = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("error"))).getText();
        assertEquals("Your username is invalid!", error);
    }

    @Test
    void invalidPasswordShowsError() {
        login("student", "incorrectPassword");
        String error = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("error"))).getText();
        assertEquals("Your password is invalid!", error);
    }
}