package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import utils.waits;

public class LoginPage extends waits {

    private AndroidDriver driver;

    // Locators (UNCHANGED)
    private By back = AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.ImageView\").instance(0)");
    private By province = AppiumBy.xpath("//android.widget.ImageView");
    private By Newprovince = AppiumBy.xpath("//android.view.View[@content-desc=\"Manitoba\"]");
    private By next = AppiumBy.xpath("//android.widget.Button[@content-desc=\"Next\"]");
    private By signIn = AppiumBy.xpath("//android.widget.Button[@content-desc=\"Sign in\"]");
    private By signInWithEmail = AppiumBy.xpath("//android.widget.ImageView[@content-desc=\"Sign in with Email\"]");
    private By textField = AppiumBy.xpath("//android.widget.EditText");
    private By countinueBtn = AppiumBy.xpath("//android.widget.Button[@content-desc=\"Continue\"]");
    private By signInBtn = AppiumBy.xpath("//android.widget.Button[@content-desc=\"Sign in\"]");
    private By consentCheckbox = AppiumBy.xpath("//android.view.View[@content-desc=\"I’ve read and agreed to the consent.\"]");
    private By agreeBtn = AppiumBy.xpath("//android.widget.Button[@content-desc=\"Agree\"]");

    public LoginPage(AndroidDriver driver) {
        super(driver);
        this.driver = driver;
    }

    // 🔹 Generic reusable methods
    private void click(By locator) {
        waitForClickability(locator).click();
    }

    private void type(By locator, String text) {
        WebElement el = waitForClickability(locator);
        el.clear();
        el.sendKeys(text);
    }

    // 🔹 Page Actions
    public void clickBack() {
        click(back);
    }

    public void clickProvince() {
        click(province);
    }

    public void selectNewProvince() {
        click(Newprovince);
    }

    public void clickNext() {
        click(next);
    }

    public void clickSignIn() {
        click(signIn);
    }

    public void clickSignInWithEmail() {
        click(signInWithEmail);
    }

    public void enterEmail(String email) {
        type(textField, email);
    }

    public void clickContinue() {
        click(countinueBtn);
    }

    public void enterPassword(String password) {
        type(textField, password);
    }

    public void clickSignInButton() {
        click(signInBtn);
    }

    public void clickConsentCheckbox() {
        click(consentCheckbox);
    }

    public void clickAgree() {
        click(agreeBtn);
    }

    // 🔹 Business Flow (Very Useful 🚀)
    public void loginFlow(String email, String password) {
        clickSignIn();
        clickSignInWithEmail();
        enterEmail(email);
        clickContinue();
        enterPassword(password);
        clickSignInButton();
        clickConsentCheckbox();
        clickAgree();

    }
    public void provinceSelection(){
        click(back);
        click(province);
        click(Newprovince);
        click(next);
    }
}