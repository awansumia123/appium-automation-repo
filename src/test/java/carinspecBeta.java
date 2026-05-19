import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.time.Duration;

public class carinspecBeta extends BaseTestBeta {

    @Test(priority = 1)
    public void taponMotors() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        // Tap Motors entry point from Home screen
        wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.androidUIAutomator(
                        // Use resourceIdMatches to automatically handle both "com.dubizzle.horizontal:id/..." 
                        // and "com.dubizzle.horizontal.beta:id/..." seamlessly!
                        "new UiSelector().resourceIdMatches(\".*:id/grid_lytCategoryItem\").instance(4)")))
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
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        // Temporarily reduce implicit wait to quickly check if element exists without waiting 15 seconds
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));

        // Scroll dynamically until the "Full Name" field is found
        int scrolls = 0;
        while (driver.findElements(AppiumBy.xpath("//*[contains(@text, 'Full Name') or contains(@content-desc, 'Full Name')]")).isEmpty() && scrolls < 8) {
            performScrollAction();
            scrolls++;
        }

        // Restore implicit wait
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

        // Perform a small extra scroll just in case it's partially hidden at the bottom
        scrollDown300px();
        try { Thread.sleep(1000); } catch (InterruptedException e) { e.printStackTrace(); }

        // Input Name
        wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.androidUIAutomator("new UiSelector().className(\"android.view.View\").instance(10)")
        )).click();

        new org.openqa.selenium.interactions.Actions(driver).sendKeys("test").perform();
        try { Thread.sleep(1000); } catch (InterruptedException e) { e.printStackTrace(); }

        // Input Phone Number
        wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.androidUIAutomator("new UiSelector().className(\"android.view.View\").instance(15)")
        )).click();
        new org.openqa.selenium.interactions.Actions(driver).sendKeys("0501234567").perform();

        // Hide keyboard before clicking the Call Me Back button
        try {
            if (driver.isKeyboardShown()) {
                driver.pressKey(new io.appium.java_client.android.nativekey.KeyEvent().withKey(io.appium.java_client.android.nativekey.AndroidKey.BACK));
                try { Thread.sleep(600); } catch (InterruptedException e) { e.printStackTrace(); }
            }
        } catch (Exception ignored) {}

        // Tap "Call me back"
        wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.androidUIAutomator("new UiSelector().textMatches(\"(?i).*call me back.*\").instance(0)")
        )).click();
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

    @Test(priority = 6, dependsOnMethods = "fillInspectionForm")
    public void selectStandardPackage() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        // The user noted the WebView takes a long time to load. We will wait 15 seconds!
        try { Thread.sleep(15000); } catch (InterruptedException e) { e.printStackTrace(); }

        // Temporarily reduce implicit wait so our scroll loop doesn't hang
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));

        // Scroll dynamically until the Standard section comes into view
        int scrolls = 0;
        java.util.List<org.openqa.selenium.WebElement> standardOptions;
        while (true) {
            standardOptions = driver.findElements(AppiumBy.xpath(
                "//*[contains(@text, 'Standard') or contains(@text, 'standard') or contains(@text, 'STANDARD') or contains(@content-desc, 'Standard') or contains(@content-desc, 'standard') or contains(@content-desc, 'STANDARD')]"
            ));
            
            if (!standardOptions.isEmpty() || scrolls >= 8) {
                break;
            }
            performScrollAction();
            scrolls++;
            try { Thread.sleep(1500); } catch (InterruptedException e) { e.printStackTrace(); }
        }

        // Restore the original implicit wait
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

        if (!standardOptions.isEmpty()) {
            standardOptions.get(0).click();
            try { Thread.sleep(1500); } catch (InterruptedException e) { e.printStackTrace(); }
        } else {
            // Dump the page source to the console so we can see what Appium is actually seeing!
            System.out.println("Could not find Standard package! Dumping page source for debugging:");
            System.out.println(driver.getPageSource());
            throw new org.openqa.selenium.TimeoutException("Could not find Standard package option after scrolling!");
        }
    }

    @Test(priority = 7, dependsOnMethods = "selectStandardPackage")
    public void enterEmailAddress() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        // Tiny pause before scrolling
        try { Thread.sleep(2000); } catch (InterruptedException e) { e.printStackTrace(); }

        // Temporarily reduce implicit wait so our scroll loop doesn't hang
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));

        // Scroll dynamically until the email field comes into view
        int scrolls = 0;
        java.util.List<org.openqa.selenium.WebElement> emailLabels;
        while (true) {
            // Find the label or the placeholder for email
            emailLabels = driver.findElements(AppiumBy.xpath(
                "//*[contains(@text, 'email') or contains(@text, 'Email') or contains(@content-desc, 'email') or contains(@content-desc, 'Email')]"
            ));
            
            if (!emailLabels.isEmpty() || scrolls >= 8) {
                break;
            }
            performScrollAction();
            scrolls++;
            try { Thread.sleep(1500); } catch (InterruptedException e) { e.printStackTrace(); }
        }

        // Restore the original implicit wait
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

        if (!emailLabels.isEmpty()) {
            // We use the same Sniper logic as the payment fields!
            // We take the label, tap physically below it to gain focus, then type.
            org.openqa.selenium.WebElement label = emailLabels.get(0);
            
            // Calculate coordinates: 50 pixels right of label start, 60 pixels below label bottom
            int tapX = label.getLocation().getX() + 50;
            int tapY = label.getLocation().getY() + label.getSize().getHeight() + 60;
            
            // Perform physical screen tap
            org.openqa.selenium.interactions.PointerInput finger = new org.openqa.selenium.interactions.PointerInput(org.openqa.selenium.interactions.PointerInput.Kind.TOUCH, "finger");
            org.openqa.selenium.interactions.Sequence tap = new org.openqa.selenium.interactions.Sequence(finger, 1);
            tap.addAction(finger.createPointerMove(Duration.ZERO, org.openqa.selenium.interactions.PointerInput.Origin.viewport(), tapX, tapY));
            tap.addAction(finger.createPointerDown(org.openqa.selenium.interactions.PointerInput.MouseButton.LEFT.asArg()));
            tap.addAction(new org.openqa.selenium.interactions.Pause(finger, Duration.ofMillis(100)));
            tap.addAction(finger.createPointerUp(org.openqa.selenium.interactions.PointerInput.MouseButton.LEFT.asArg()));
            driver.perform(java.util.Collections.singletonList(tap));
            
            try { Thread.sleep(1000); } catch (InterruptedException e) { e.printStackTrace(); }
            
            // Type the email address using raw Actions
            new org.openqa.selenium.interactions.Actions(driver).sendKeys("sumia.awan@dubizzlelabs.com").perform();
            
            // Safely hide the keyboard
            hideKeyboard();
            
        } else {
            throw new org.openqa.selenium.TimeoutException("Could not find the email address field after scrolling the WebView!");
        }
    }

    @Test(priority = 8, dependsOnMethods = "enterEmailAddress")
    public void tapPayButton() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        // Wait a brief moment before scrolling
        try { Thread.sleep(1000); } catch (InterruptedException e) { e.printStackTrace(); }

        // Temporarily reduce implicit wait so our scroll loop doesn't hang
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));

        // Scroll dynamically until the Pay button comes into view
        int scrolls = 0;
        java.util.List<org.openqa.selenium.WebElement> payButtons;
        while (true) {
            // The word "Pay" is risky because it often matches headers like "Payment Details".
            // Since the button is "Pay - AED xxx", we will look for "AED".
            // The Pay button is always the very last element on the page containing "AED"!
            payButtons = driver.findElements(AppiumBy.xpath(
                "//*[contains(@text, 'AED') or contains(@content-desc, 'AED') or contains(@text, 'aed') or contains(@content-desc, 'aed')]"
            ));
            
            if (!payButtons.isEmpty() || scrolls >= 8) {
                break;
            }
            performScrollAction();
            scrolls++;
            try { Thread.sleep(1500); } catch (InterruptedException e) { e.printStackTrace(); }
        }

        // Restore the original implicit wait
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

        if (!payButtons.isEmpty()) {
            // To ensure we get the actual Pay button (and not a "Payment" title), 
            // we grab the very last element on the page that has "Pay"
            org.openqa.selenium.WebElement targetButton = payButtons.get(payButtons.size() - 1);
            
            // Because WebViews sometimes wrap text inside non-clickable spans, 
            // the safest way to click a button is to tap physically on its center coordinates!
            int centerX = targetButton.getLocation().getX() + (targetButton.getSize().getWidth() / 2);
            int centerY = targetButton.getLocation().getY() + (targetButton.getSize().getHeight() / 2);
            
            org.openqa.selenium.interactions.PointerInput finger = new org.openqa.selenium.interactions.PointerInput(org.openqa.selenium.interactions.PointerInput.Kind.TOUCH, "finger");
            org.openqa.selenium.interactions.Sequence tap = new org.openqa.selenium.interactions.Sequence(finger, 1);
            tap.addAction(finger.createPointerMove(Duration.ZERO, org.openqa.selenium.interactions.PointerInput.Origin.viewport(), centerX, centerY));
            tap.addAction(finger.createPointerDown(org.openqa.selenium.interactions.PointerInput.MouseButton.LEFT.asArg()));
            tap.addAction(new org.openqa.selenium.interactions.Pause(finger, Duration.ofMillis(100)));
            tap.addAction(finger.createPointerUp(org.openqa.selenium.interactions.PointerInput.MouseButton.LEFT.asArg()));
            driver.perform(java.util.Collections.singletonList(tap));
            
        } else {
            // Dump the page source to the console so we can see what Appium is actually seeing!
            System.out.println("Could not find Pay button! Dumping page source for debugging:");
            System.out.println(driver.getPageSource());
            throw new org.openqa.selenium.TimeoutException("Could not find the Pay- AED button after scrolling!");
        }
    }

    @Test(priority = 9, dependsOnMethods = "tapPayButton")
    public void fillPaymentCardInfo() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        // Wait for the payment popup bottom sheet to fully load
        try { Thread.sleep(8000); } catch (InterruptedException e) { e.printStackTrace(); }
        
        // We use ultra-reliable coordinate tapping. 
        // We find the exact Labels and tap directly below them! This completely bypasses WebView input restrictions.
        
        // 1. Name on card
        enterPaymentFieldByCoordinate("Name on Card", "test");
        
        // 2. Card number
        enterPaymentFieldByCoordinate("Card Number", "4242 4242 4242 4242");
        
        // 3. Expiry date
        enterPaymentFieldByCoordinate("Expiry Date", "08/29");
        
        // 4. CVV
        enterPaymentFieldByCoordinate("CVV", "100");

        // 5. Tap final Pay button (Look for "Pay - AED")
        java.util.List<org.openqa.selenium.WebElement> payButtons = driver.findElements(AppiumBy.xpath(
                "//*[contains(@text, 'Pay -') or contains(@content-desc, 'Pay -')]"
        ));
        if (!payButtons.isEmpty()) {
            payButtons.get(payButtons.size() - 1).click();
        } else {
            throw new org.openqa.selenium.TimeoutException("Final Pay button not found in the payment popup!");
        }
    }

    // Helper method to physically tap below a label and type using raw W3C Actions
    private void enterPaymentFieldByCoordinate(String labelText, String value) {
        // Find the Label exactly matching the text
        java.util.List<org.openqa.selenium.WebElement> labels = driver.findElements(AppiumBy.xpath(
                "//*[@text='" + labelText + "' or @content-desc='" + labelText + "']"
        ));
        
        if (!labels.isEmpty()) {
            // We take the first one (top-most), which is guaranteed to be the Label and not the placeholder
            org.openqa.selenium.WebElement label = labels.get(0);
            
            // Calculate coordinates: 50 pixels to the right of the label's start, and 60 pixels below its bottom edge
            int tapX = label.getLocation().getX() + 50;
            int tapY = label.getLocation().getY() + label.getSize().getHeight() + 60;
            
            // Perform physical screen tap
            org.openqa.selenium.interactions.PointerInput finger = new org.openqa.selenium.interactions.PointerInput(org.openqa.selenium.interactions.PointerInput.Kind.TOUCH, "finger");
            org.openqa.selenium.interactions.Sequence tap = new org.openqa.selenium.interactions.Sequence(finger, 1);
            tap.addAction(finger.createPointerMove(Duration.ZERO, org.openqa.selenium.interactions.PointerInput.Origin.viewport(), tapX, tapY));
            tap.addAction(finger.createPointerDown(org.openqa.selenium.interactions.PointerInput.MouseButton.LEFT.asArg()));
            tap.addAction(new org.openqa.selenium.interactions.Pause(finger, Duration.ofMillis(100)));
            tap.addAction(finger.createPointerUp(org.openqa.selenium.interactions.PointerInput.MouseButton.LEFT.asArg()));
            driver.perform(java.util.Collections.singletonList(tap));
            
            try { Thread.sleep(500); } catch (InterruptedException e) { e.printStackTrace(); }
            
            // Type the value using raw keyboard actions! This injects straight into whatever has focus.
            new org.openqa.selenium.interactions.Actions(driver).sendKeys(value).perform();
            
            // Hide keyboard so it doesn't block the next fields (like Expiry/CVV which are lower)
            hideKeyboard();
            try { Thread.sleep(1000); } catch (InterruptedException e) { e.printStackTrace(); }
        } else {
            System.out.println("Warning: Payment label not found: " + labelText);
        }
    }
}
