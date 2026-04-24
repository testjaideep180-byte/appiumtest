package tests;

import base.basetest;
import org.testng.annotations.Test;
import pages.LoginPage;

public class loginTest extends basetest {

    @Test(priority=1)
    public void testSplashScreen() throws InterruptedException {

        LoginPage login = new LoginPage(driver);
       login.provinceSelection();
    }

    @Test(priority=2)
    public void testLogin(){

        LoginPage login = new LoginPage(driver);
        login.loginFlow("testjstage13@yopmail.com", "Dots@123");
    }

}