package base;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class basetest {

    public AndroidDriver driver;


    @BeforeMethod
    public void setup() throws MalformedURLException, InterruptedException {

        UiAutomator2Options options = new UiAutomator2Options();
        options.setPlatformName("Android");
        options.setPlatformVersion("16");
        options.setDeviceName("Realme 14 Pro Plus");
        options.setUdid("a69bb0b7");
        options.setAutomationName("UiAutomator2");
        options.setAppPackage("com.sl.lumino.Staging");
        options.setAppActivity("com.sl.lumino.MainActivity");
        options.setNoReset(true);


         driver = new AndroidDriver(
                new URL("http://127.0.0.1:4723"), options);

        driver.terminateApp("com.sl.lumino.Staging");
        driver.activateApp("com.sl.lumino.Staging");
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(
                ExpectedConditions.presenceOfElementLocated(
                        AppiumBy.xpath("//android.widget.Button[@content-desc=\"Sign in\"]")));

    }

    @AfterMethod
    public void testDown() throws InterruptedException {
        driver.quit();

    }
}
