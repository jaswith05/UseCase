package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;
import pages.LoginPage;
import pages.CartPage;

public class CartTest extends BaseTest {

    @Test
    public void addProductsToCartTest() {

        LoginPage lp = new LoginPage();
        lp.openLogin();
        lp.login("yegax23698@pckage.com", "Test@1234");

        CartPage cp = new CartPage();
        cp.addTwoProductsAndViewCart();

        Assert.assertEquals(cp.getCartCount(), 2);

        System.out.println("Two products added successfully!");
    }
}