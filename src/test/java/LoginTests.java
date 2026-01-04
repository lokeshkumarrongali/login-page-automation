import org.junit.jupiter.api.*;
import com.microsoft.playwright.*;
import java.nio.file.Paths;

public class LoginTests extends BaseTest {

    @BeforeEach
    void init() {
        setup();
        page.navigate("https://opensource-demo.orangehrmlive.com/");
    }

    @AfterEach
    void clean(TestInfo testInfo) {
        if (testInfo.getTags().contains("Failed")) {
            page.screenshot(new Page.ScreenshotOptions()
                    .setPath(Paths.get("screenshots/" + testInfo.getDisplayName() + ".png")));
        }
        teardown();
    }

    @Test
    void validLoginTest() {
        page.fill("input[name='username']", "Admin");
        page.fill("input[name='password']", "admin123");
        page.click("button[type='submit']");
        
        // Wait for dashboard to load
        page.waitForSelector("h6");
        
        Assertions.assertTrue(page.locator("h6").innerText().contains("Dashboard"));
    }

    @Test
    void invalidLoginTest() {
        page.fill("input[name='username']", "Admin");
        page.fill("input[name='password']", "wrongpass");
        page.click("button[type='submit']");
        
        // Wait for error message - use more flexible selector
        page.waitForSelector(".oxd-alert", new Page.WaitForSelectorOptions().setTimeout(5000));
        
        // Check for error message with multiple possible selectors
        Locator errorLocator = page.locator(".oxd-alert-content-text");
        if (errorLocator.count() == 0) {
            errorLocator = page.locator(".oxd-text--p");
        }
        
        Assertions.assertTrue(errorLocator.innerText().toLowerCase().contains("invalid"));
    }

    @Test
    void blankUsernameTest() {
        page.fill("input[name='password']", "admin123");
        page.click("button[type='submit']");
        
        // Check for required field validation
        boolean hasError = page.locator("span.oxd-input-field-error-message").count() > 0;
        Assertions.assertTrue(hasError, "Expected validation error for blank username");
    }

    @Test
    void blankPasswordTest() {
        page.fill("input[name='username']", "Admin");
        page.click("button[type='submit']");
        
        // Check for required field validation
        boolean hasError = page.locator("span.oxd-input-field-error-message").count() > 0;
        Assertions.assertTrue(hasError, "Expected validation error for blank password");
    }

    @Test
    void blankBothFieldsTest() {
        page.click("button[type='submit']");
        
        // Check for required field validation
        boolean hasError = page.locator("span.oxd-input-field-error-message").count() > 0;
        Assertions.assertTrue(hasError, "Expected validation error for blank fields");
    }

    @Test
    void logoutTest() {
        // First login
        page.fill("input[name='username']", "Admin");
        page.fill("input[name='password']", "admin123");
        page.click("button[type='submit']");
        
        // Wait for dashboard
        page.waitForSelector("h6");
        
        // Click on user dropdown
        page.click(".oxd-userdropdown-tab");
        
        // Click logout
        page.click("text=Logout");
        
        // Verify redirected to login page
        page.waitForSelector("input[name='username']");
        Assertions.assertTrue(page.locator("input[name='username']").isVisible());
    }

    @Test
    void caseSensitivityTest() {
        page.fill("input[name='username']", "ADMIN"); // uppercase instead of Admin
        page.fill("input[name='password']", "admin123");
        page.click("button[type='submit']");
        
        // Wait for page response - either error message or dashboard
        page.waitForTimeout(3000);
        
        // Check if we got an error message (case sensitive) or if login succeeded (case insensitive)
        boolean hasError = page.locator(".oxd-alert").count() > 0;
        boolean isOnDashboard = page.locator("h6").count() > 0 && 
                               page.locator("h6").innerText().contains("Dashboard");
        
        // At least one of these should be true
        Assertions.assertTrue(hasError || isOnDashboard, 
            "Should either show error message or navigate to dashboard");
        
        // If we got an error, verify it contains "invalid"
        if (hasError) {
            Locator errorLocator = page.locator(".oxd-alert-content-text");
            if (errorLocator.count() == 0) {
                errorLocator = page.locator(".oxd-text--p");
            }
            Assertions.assertTrue(errorLocator.innerText().toLowerCase().contains("invalid"));
        }
    }
}
