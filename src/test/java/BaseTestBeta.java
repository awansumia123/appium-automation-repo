import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.time.Duration;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.testng.annotations.BeforeTest;

import java.util.Collections;

public class BaseTestBeta {

    public  AndroidDriver driver;
    public   AppiumDriverLocalService service;

    @BeforeTest
    public void ConfigureAppium() throws URISyntaxException, MalformedURLException {
        service = new AppiumServiceBuilder().withAppiumJS(new File("C:/Users/Sumia Awan/AppData/Roaming/npm/node_modules/appium/build/lib/main.js"))
                .withIPAddress("127.0.0.1").usingPort(4723).build();
        service.start();



        UiAutomator2Options options = new UiAutomator2Options();

        options.setDeviceName("OnePlus 10 Pro 5G");
        options.setUdid("666c1f50");
        options.setPlatformName("Android");
        options.setPlatformVersion("15");
        options.setAppPackage("com.dubizzle.horizontal.beta");
        options.setAppActivity("com.dubizzle.horizontal.activities.routing.RoutingActivity");
        // This tells Appium to wait for BOTH the router and the main screen
        options.setCapability("appWaitActivity", "com.dubizzle.horizontal.activities.routing.RoutingActivity,com.dubizzle.horizontal.activities.MainActivity");
        // options.setAppActivity("com.dubizzle.horizontal.activities.MainActivity");
        options.setAppWaitActivity("*");
        options.setAutomationName("UiAutomator2"); // Required for Appium 2.x
        // Uninstall + reinstall app before session = fresh install every run
        // 1. Disable the uninstallation process
        // 2. Enable data clearing (Fast Reset)
         // This keeps the app installed but clears the login, cache, and history
         // so the 'Get Started' screen appears every time.
        options.setFullReset(false);
        options.setNoReset(true);   // <-- changed
        options.setCapability("autoGrantPermissions", true);



        driver = new AndroidDriver(new URI("http://127.0.0.1:4723").toURL(), options);

        // Alternative to WebDriverWait: implicit wait – every findElement() waits up to this duration
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
    }
    public void performScrollAction() {
        // 1. Get the screen size of your OnePlus device
        Dimension size = driver.manage().window().getSize();

        // 2. Define coordinates (Center of screen horizontally)
        int startX = size.getWidth() / 2;

        // Start swipe at 70% of the screen height (bottom area)
        int startY = (int) (size.getHeight() * 0.7);

        // End swipe at 30% of the screen height (top area)
        int endY = (int) (size.getHeight() * 0.3);

        // 3. Create a PointerInput of type 'TOUCH' named 'finger'
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");

        // 4. Create a Sequence of actions
        Sequence scroll = new Sequence(finger, 1);

        // Move finger to start position
        scroll.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY));

        // Finger goes down on the screen
        scroll.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));

        // Move finger to end position (taking 600ms for a smooth swipe)
        scroll.addAction(finger.createPointerMove(Duration.ofMillis(600), PointerInput.Origin.viewport(), startX, endY));

        // Finger lifts up
        scroll.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        // 5. Tell the driver to perform the sequence
        driver.perform(Collections.singletonList(scroll));
    }

    public void scrollUp() {
        Dimension size = driver.manage().window().getSize();

        int startX = size.getWidth() / 2;

        // Start swipe at 30% (top area) and move DOWN to 70% (bottom area) = scrolls UP
        int startY = (int) (size.getHeight() * 0.3);
        int endY = (int) (size.getHeight() * 0.7);

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence scroll = new Sequence(finger, 1);

        scroll.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY));
        scroll.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        scroll.addAction(finger.createPointerMove(Duration.ofMillis(600), PointerInput.Origin.viewport(), startX, endY));
        scroll.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Collections.singletonList(scroll));
    }
    public void scrollToRevealButton() {
        Dimension size = driver.manage().window().getSize();
        int startX = size.getWidth() / 2;

        // Finger starts at 75% height (lower area of screen)
        // Finger ends at 25% height (upper area of screen)
        // = Swipes UP = page scrolls UP = sticky bottom button stays visible
        int startY = (int) (size.getHeight() * 0.75);
        int endY   = (int) (size.getHeight() * 0.25);

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence scroll = new Sequence(finger, 1);

        scroll.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY));
        scroll.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        scroll.addAction(finger.createPointerMove(Duration.ofMillis(800), PointerInput.Origin.viewport(), startX, endY));
        scroll.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Collections.singletonList(scroll));
    }
    public void performLongScrollAction() {
        Dimension size = driver.manage().window().getSize();
        int startX = size.getWidth() / 2;
        int startY = (int) (size.getHeight() * 0.85); // Start lower
        int endY = (int) (size.getHeight() * 0.15);   // End higher

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence scroll = new Sequence(finger, 1);

        scroll.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY));
        scroll.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        scroll.addAction(finger.createPointerMove(Duration.ofMillis(800), PointerInput.Origin.viewport(), startX, endY));
        scroll.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Collections.singletonList(scroll));
    }
    public void scrollDown300px() {
        Dimension size = driver.manage().window().getSize();
        int startX = size.getWidth() / 2;
        int startY = 1200;  // Fixed pixel position
        int endY = 900;     // Scroll up by 300px

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence scroll = new Sequence(finger, 1);

        scroll.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY));
        scroll.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        scroll.addAction(finger.createPointerMove(Duration.ofMillis(600), PointerInput.Origin.viewport(), startX, endY));
        scroll.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Collections.singletonList(scroll));
    }
    /**
     * Swipes left directly above a given element (useful for carousels where the dots are below the images).
     */
    public void swipeLeftAboveElement(org.openqa.selenium.WebElement anchorElement) {
        Dimension size = driver.manage().window().getSize();
        
        // Define Y coordinate to be ~200px above the anchor element
        int anchorY = anchorElement.getLocation().getY();
        int swipeY = Math.max(100, anchorY - 200);

        // Start from right (80%) and drag to left (20%)
        int startX = (int) (size.getWidth() * 0.80);
        int endX = (int) (size.getWidth() * 0.20);

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1);
        
        swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, swipeY));
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        swipe.addAction(new org.openqa.selenium.interactions.Pause(finger, Duration.ofMillis(100)));
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(500), PointerInput.Origin.viewport(), endX, swipeY));
        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        
        driver.perform(Collections.singletonList(swipe));
    }

    /**
     * Taps the right side of the screen directly below a given label element.
     * Useful for hitting input fields that have dropdowns on the left side.
     */
    public void tapRightSideBelowElement(org.openqa.selenium.WebElement labelElement) {
        Dimension size = driver.manage().window().getSize();
        
        // Tap 60% across the screen to hit the input field, avoiding any country codes on the left
        int tapX = (int) (size.getWidth() * 0.60); 
        int tapY = labelElement.getLocation().getY() + labelElement.getSize().getHeight() + 80; // 80 pixels below text
        
        PointerInput tapFinger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence tap = new Sequence(tapFinger, 1);
        tap.addAction(tapFinger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), tapX, tapY));
        tap.addAction(tapFinger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        tap.addAction(new org.openqa.selenium.interactions.Pause(tapFinger, Duration.ofMillis(100)));
        tap.addAction(tapFinger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        
        driver.perform(Collections.singletonList(tap));
    }

    /**
     * Safely hides the Android keyboard if it is currently shown.
     */
    public void hideKeyboard() {
        try {
            if (driver.isKeyboardShown()) {
                driver.pressKey(new io.appium.java_client.android.nativekey.KeyEvent()
                        .withKey(io.appium.java_client.android.nativekey.AndroidKey.BACK));
                Thread.sleep(600);
            }
        } catch (Exception ignored) {}
    }

    @AfterTest 
    public void teardown() {

        if (driver != null) {
            driver.quit();
        }
        if (service != null) {
            service.stop();
        }


    }


}