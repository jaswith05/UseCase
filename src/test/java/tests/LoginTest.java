package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test
    public void validLoginTest() {

        LoginPage lp = new LoginPage();

        lp.openLogin();

        lp.login("yegax23698@pckage.com", "Test@1234");

        Assert.assertTrue(lp.isLoginSuccess());
    }

    @Test
    public void invalidLoginTest() {

        LoginPage lp = new LoginPage();

        lp.openLogin();

        lp.login("wrong@mail.com", "wrong123");

        Assert.assertTrue(lp.isErrorVisible());
    }
}