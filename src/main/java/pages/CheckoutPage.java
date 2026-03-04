package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;

public class CheckoutPage extends BasePage {

    By cartButton = By.xpath("//a[@href='/view_cart']");
    By proceedCheckout = By.xpath("//a[contains(text(),'Proceed To Checkout')]");
    By placeOrder = By.xpath("//a[contains(text(),'Place Order')]");

    By name = By.name("name_on_card");
    By card = By.name("card_number");
    By cvc = By.name("cvc");
    By month = By.name("expiry_month");
    By year = By.name("expiry_year");

    By payButton = By.id("submit");
    By successMsg = By.xpath("//p[contains(text(),'Congratulations')]");

    public void checkoutProcess() {

        driver.findElement(cartButton).click();

        driver.findElement(proceedCheckout).click();

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript("window.scrollBy(0,500)");

        driver.findElement(placeOrder).click();

        driver.findElement(name).sendKeys("Test User");
        driver.findElement(card).sendKeys("1234567812345678");
        driver.findElement(cvc).sendKeys("123");
        driver.findElement(month).sendKeys("12");
        driver.findElement(year).sendKeys("2030");

        driver.findElement(payButton).click();
    }

    public boolean isOrderPlaced() {
        return driver.findElement(successMsg).isDisplayed();
    }
}