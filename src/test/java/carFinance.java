import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.Collections;
import java.util.List;

public class carFinance extends BaseTest {

    // ─────────────────────────────────────────
    // SCROLL HELPERS
    // ─────────────────────────────────────────

    /** Big scroll: 80% → 20% (~1450px). Use for navigation between sections. */
    public void scrollDownALittleMore() {
        int width  = driver.manage().window().getSize().getWidth();
        int height = driver.manage().window().getSize().getHeight();

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence scroll = new Sequence(finger, 1);
        scroll.addAction(finger.createPointerMove(Duration.ZERO,            PointerInput.Origin.viewport(), width / 2, (int)(height * 0.80)));
        scroll.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        scroll.addAction(finger.createPointerMove(Duration.ofMillis(700),   PointerInput.Origin.viewport(), width / 2, (int)(height * 0.20)));
        scroll.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        driver.perform(Collections.singletonList(scroll));
        try { Thread.sleep(800); } catch (InterruptedException e) { e.printStackTrace(); }
    }

    /** Small scroll: 55% → 35% (~460px). Use to nudge a field into view without overshooting. */
    public void scrollSmall() {
        int width  = driver.manage().window().getSize().getWidth();
        int height = driver.manage().window().getSize().getHeight();

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence scroll = new Sequence(finger, 1);
        scroll.addAction(finger.createPointerMove(Duration.ZERO,            PointerInput.Origin.viewport(), width / 2, (int)(height * 0.55)));
        scroll.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        scroll.addAction(finger.createPointerMove(Duration.ofMillis(500),   PointerInput.Origin.viewport(), width / 2, (int)(height * 0.35)));
        scroll.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        driver.perform(Collections.singletonList(scroll));
        try { Thread.sleep(600); } catch (InterruptedException e) { e.printStackTrace(); }
    }

    public void scrollLarge() {
        Dimension size = driver.manage().window().getSize();
        int startX = size.getWidth() / 2;
        int startY = (int)(size.getHeight() * 0.90);
        int endY = (int)(size.getHeight() * 0.10);

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence scroll = new Sequence(finger, 1);
        scroll.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY));
        scroll.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        scroll.addAction(finger.createPointerMove(Duration.ofMillis(1200), PointerInput.Origin.viewport(), startX, endY));
        scroll.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        driver.perform(Collections.singletonList(scroll));
    }

    // ─────────────────────────────────────────
    // KEYBOARD HELPER
    // ─────────────────────────────────────────

    /** Dismiss keyboard safely using BACK key. */
    private void closeKeyboard() {
        try {
            if (driver.isKeyboardShown()) {
                driver.pressKey(new KeyEvent().withKey(AndroidKey.BACK));
                try { Thread.sleep(600); } catch (InterruptedException e) { e.printStackTrace(); }
            }
        } catch (Exception ignored) {}
    }

    // ─────────────────────────────────────────
    // TEST 1 — Navigate to Car Finance
    // ─────────────────────────────────────────

    @Test(priority = 1)
    public void navigateToCarFinance() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        // Tap Motors entry point from Home screen
        wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().resourceId(\"com.dubizzle.horizontal:id/grid_lytCategoryItem\").instance(4)"
                )
        )).click();

        // Scroll down on Motors screen to reveal Car Finance tile
        scrollDownALittleMore();
        try { Thread.sleep(500); } catch (InterruptedException e) { e.printStackTrace(); }

        // Tap Car Finance tile with retry logic
        boolean tapped = false;
        int attempts = 0;
        while (!tapped && attempts < 3) {
            try {
                wait.until(ExpectedConditions.elementToBeClickable(
                        AppiumBy.androidUIAutomator(
                                "new UiSelector().resourceId(\"com.dubizzle.horizontal:id/whats_new_iv\").instance(1)"
                        )
                )).click();
                tapped = true;
            } catch (Exception e) {
                attempts++;
                scrollDownALittleMore();
            }
        }

        // Verify we landed on Car Finance screen
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.androidUIAutomator("new UiSelector().text(\"Finance\")")
        ));
    }

    // ─────────────────────────────────────────
    // TEST 2 — Fill Finance Form
    // ─────────────────────────────────────────

    @Test(priority = 2, dependsOnMethods = "navigateToCarFinance")
    public void fillFinanceForm() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        // ── SCROLL to reach this exact position (all fields visible) ──
        scrollDownALittleMore();
        scrollDownALittleMore();
        try { Thread.sleep(500); } catch (InterruptedException e) { e.printStackTrace(); }
        scrollDownALittleMore();
        try { Thread.sleep(1500); } catch (InterruptedException e) { e.printStackTrace(); }

        // Confirm calculator is visible
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().resourceId(\"com.dubizzle.horizontal:id/rangeSliderCarPrice\")"
                )
        ));
        scrollLarge();
        scrollLarge();
        scrollLarge();
        // ── 1. CAR PRICE ──
        // Use rangeSliderCarPrice xpath to get ONLY the et_maximum inside it
        WebElement carPriceField = wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.xpath(
                        "//android.widget.LinearLayout[@resource-id='com.dubizzle.horizontal:id/rangeSliderCarPrice']//android.widget.EditText[@resource-id='com.dubizzle.horizontal:id/et_maximum']"
                )
        ));
        carPriceField.click();
        try { Thread.sleep(1500); } catch (InterruptedException e) { e.printStackTrace(); }
        driver.findElement(AppiumBy.xpath(
                "//android.widget.LinearLayout[@resource-id='com.dubizzle.horizontal:id/rangeSliderCarPrice']//android.widget.EditText[@resource-id='com.dubizzle.horizontal:id/et_maximum']"
        )).sendKeys("713000");
        scrollDownALittleMore();
        scrollDownALittleMore();
        scrollDownALittleMore();
        closeKeyboard();
        try { Thread.sleep(500); } catch (InterruptedException e) { e.printStackTrace(); }

        // ── 2. DOWN PAYMENT ──
        // et_percentage is unique to Down Payment — no confusion
        WebElement downPaymentField = wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.id("com.dubizzle.horizontal:id/et_percentage")
        ));
        downPaymentField.click();
        try { Thread.sleep(500); } catch (InterruptedException e) { e.printStackTrace(); }
        driver.findElement(AppiumBy.id("com.dubizzle.horizontal:id/et_percentage")).sendKeys("10");
        closeKeyboard();
        try { Thread.sleep(500); } catch (InterruptedException e) { e.printStackTrace(); }

        // ── 3. INTEREST RATE ──
        // Use rangeSliderInterestRate xpath to get ONLY et_maximum inside it
        WebElement interestRateField = wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.xpath(
                        "//android.widget.LinearLayout[@resource-id='com.dubizzle.horizontal:id/rangeSliderInterestRate']//android.widget.EditText[@resource-id='com.dubizzle.horizontal:id/et_maximum']"
                )
        ));
        interestRateField.click();
        try { Thread.sleep(500); } catch (InterruptedException e) { e.printStackTrace(); }
        driver.findElement(AppiumBy.xpath(
                "//android.widget.LinearLayout[@resource-id='com.dubizzle.horizontal:id/rangeSliderInterestRate']//android.widget.EditText[@resource-id='com.dubizzle.horizontal:id/et_maximum']"
        )).sendKeys("5");
        closeKeyboard();
        try { Thread.sleep(500); } catch (InterruptedException e) { e.printStackTrace(); }

        // ── 4. LOAN PERIOD — chip 3 ──
        wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().resourceId(\"com.dubizzle.horizontal:id/multySelectionContainer\").instance(2)"
                )
        )).click();
        try { Thread.sleep(500); } catch (InterruptedException e) { e.printStackTrace(); }

        // ── 5. GET CAR FINANCE ──
        wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.androidUIAutomator("new UiSelector().text(\"Get Car Finance\")")
        )).click();
    }
}