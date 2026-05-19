import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.time.Duration;

public class carisnpec extends BaseTest {

    @Test(priority = 1)
    public void taponMotors() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        // Tap Motors entry point from Home screen
        wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().resourceId(\"com.dubizzle.horizontal:id/grid_lytCategoryItem\").instance(4)")))
                .click();

        // Pause for screen to load
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Scroll until the "Inspection" element is in view
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.androidUIAutomator(
                        "new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(new UiSelector().textContains(\"Inspection\"))")));

        // Perform a small extra scroll to ensure the CTA is fully visible
        scrollDown300px();
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Click the element
        wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.androidUIAutomator("new UiSelector().textContains(\"Inspection\")"))).click();
    }

    @Test(priority = 2, dependsOnMethods = "taponMotors")
    public void fillCallbackForm() {
        /*
         * // --- TEMPORARILY COMMENTED OUT TO AVOID DUMMY ENTRIES IN PROD ---
         * 
         * WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
         * 
         * // Temporarily reduce implicit wait to quickly check if element exists
         * without waiting 15 seconds
         * driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));
         * 
         * // Scroll dynamically until the "Full Name" field is found
         * int scrolls = 0;
         * while (driver.findElements(AppiumBy.
         * xpath("//*[contains(@text, 'Full Name') or contains(@content-desc, 'Full Name')]"
         * )).isEmpty() && scrolls < 8) {
         * performScrollAction();
         * scrolls++;
         * }
         * 
         * // Restore implicit wait
         * driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
         * 
         * // Perform a small extra scroll just in case it's partially hidden at the
         * bottom
         * scrollDown300px();
         * try { Thread.sleep(1000); } catch (InterruptedException e) {
         * e.printStackTrace(); }
         * 
         * // Input Name
         * wait.until(ExpectedConditions.elementToBeClickable(
         * AppiumBy.
         * androidUIAutomator("new UiSelector().className(\"android.view.View\").instance(10)"
         * )
         * )).click();
         * 
         * new
         * org.openqa.selenium.interactions.Actions(driver).sendKeys("test").perform();
         * try { Thread.sleep(1000); } catch (InterruptedException e) {
         * e.printStackTrace(); }
         * 
         * // Input Phone Number
         * wait.until(ExpectedConditions.elementToBeClickable(
         * AppiumBy.
         * androidUIAutomator("new UiSelector().className(\"android.view.View\").instance(15)"
         * )
         * )).click();
         * new org.openqa.selenium.interactions.Actions(driver).sendKeys("0501234567").
         * perform();
         * 
         * // Hide keyboard before clicking the Call Me Back button
         * try {
         * if (driver.isKeyboardShown()) {
         * driver.pressKey(new KeyEvent().withKey(AndroidKey.BACK));
         * try { Thread.sleep(600); } catch (InterruptedException e) {
         * e.printStackTrace(); }
         * }
         * } catch (Exception ignored) {}
         * 
         * // Tap "Call me back"
         * wait.until(ExpectedConditions.elementToBeClickable(
         * AppiumBy.
         * androidUIAutomator("new UiSelector().textMatches(\"(?i).*call me back.*\").instance(0)"
         * )
         * )).click();
         */
    }

    @Test(priority = 3, dependsOnMethods = "fillCallbackForm")
    public void tapBookInspection() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        // Scroll repeatedly to simulate reaching the very end of the screen
        for (int i = 0; i < 6; i++) {
            performScrollAction();
        }
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Tap the sticky "Book Inspection" button
        // Using the exact class name locator you suggested
        wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.className("android.widget.Button"))).click();
    }

    @Test(priority = 4, dependsOnMethods = "tapBookInspection")
    public void swipeTopCarousel() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        // Wait a bit for the Car Inspection screen to fully load
        try { Thread.sleep(3000); } catch (InterruptedException e) { e.printStackTrace(); }

        // Find the 1st dot to use as an anchor point
        org.openqa.selenium.WebElement firstDot = wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.androidUIAutomator("new UiSelector().className(\"android.view.View\").instance(18)")));

        // Perform 2 consecutive swipes to go from image 1 -> 2 -> 3
        for (int i = 0; i < 2; i++) {
            // Use our simplified helper method from BaseTest!
            swipeLeftAboveElement(firstDot);
            
            // Wait a moment for the carousel animation to settle before swiping again
            try { Thread.sleep(1000); } catch (InterruptedException e) { e.printStackTrace(); }
        }
    }

    @Test(priority = 5, dependsOnMethods = "swipeTopCarousel")
    public void fillInspectionForm() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        // Scroll down to bring the form fields into view
        performScrollAction();
        try { Thread.sleep(1000); } catch (InterruptedException e) { e.printStackTrace(); }

        // 1. Input Name
        wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.androidUIAutomator("new UiSelector().className(\"android.view.View\").instance(20)")
        )).click();
        new org.openqa.selenium.interactions.Actions(driver).sendKeys("test").perform();
        try { Thread.sleep(1000); } catch (InterruptedException e) { e.printStackTrace(); }

        // 2. Input Phone Number
        wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.androidUIAutomator("new UiSelector().className(\"android.view.View\").instance(26)")
        )).click();
        new org.openqa.selenium.interactions.Actions(driver).sendKeys("0501234567").perform();
        try { Thread.sleep(1000); } catch (InterruptedException e) { e.printStackTrace(); }

        // Hide keyboard before interacting with the next fields
        hideKeyboard();

        // 3. Input Seller Phone Number 
        // We find the "Seller Phone Number" label and tap directly below it. 
        org.openqa.selenium.WebElement sellerLabel = wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.androidUIAutomator("new UiSelector().textContains(\"Seller Phone Number\")")
        ));
        
        // Use our simplified helper method to tap exactly 60% across the screen
        tapRightSideBelowElement(sellerLabel);
        try { Thread.sleep(500); } catch (InterruptedException e) { e.printStackTrace(); }
        
        new org.openqa.selenium.interactions.Actions(driver).sendKeys("0509876543").perform();
        try { Thread.sleep(1000); } catch (InterruptedException e) { e.printStackTrace(); }

        // Hide keyboard again
        hideKeyboard();

        // 4. Check the checkbox
        wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.className("android.widget.CheckBox")
        )).click();
        try { Thread.sleep(1000); } catch (InterruptedException e) { e.printStackTrace(); }

        // 5. Tap on "Book Inspection"
        wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.androidUIAutomator("new UiSelector().text(\"Book Inspection\")")
        )).click();
    }
}
