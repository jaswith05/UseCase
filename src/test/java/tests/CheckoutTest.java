package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import pages.CartPage;
import pages.CheckoutPage;

public class CheckoutTest extends BaseTest {

    @Test
    public void completeCheckoutTest() {

        LoginPage lp = new LoginPage();
        lp.openLogin();
        lp.login("yegax23698@pckage.com", "Test@1234");

        CartPage cp = new CartPage();
        cp.addTwoProductsAndViewCart();

        CheckoutPage ch = new CheckoutPage();
        ch.checkoutProcess();

        Assert.assertTrue(ch.isOrderPlaced());
    }
}