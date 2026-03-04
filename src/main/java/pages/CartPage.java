package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class CartPage extends BasePage {

    By productsLink = By.xpath("//a[@href='/products']");
    By product1 = By.cssSelector("a[data-product-id='1']");
    By product2 = By.cssSelector("a[data-product-id='2']");
    By continueShopping = By.xpath("//button[contains(text(),'Continue Shopping')]");
    By viewCart = By.xpath("//u[contains(text(),'View Cart')]");
    By cartRows = By.xpath("//tbody/tr");

    public void addTwoProductsAndViewCart() {

        driver.findElement(productsLink).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // remove ads
        removeAds();

        JavascriptExecutor js = (JavascriptExecutor) driver;

        // ---------- Product 1 ----------
        WebElement p1 = wait.until(
                ExpectedConditions.elementToBeClickable(product1));

        js.executeScript("arguments[0].scrollIntoView(true);", p1);
        js.executeScript("arguments[0].click();", p1);

        // Continue shopping
        WebElement continueBtn = wait.until(
                ExpectedConditions.visibilityOfElementLocated(continueShopping));

        js.executeScript("arguments[0].click();", continueBtn);

        // ---------- Product 2 ----------
        WebElement p2 = wait.until(
                ExpectedConditions.elementToBeClickable(product2));

        js.executeScript("arguments[0].scrollIntoView(true);", p2);
        js.executeScript("arguments[0].click();", p2);

        // View cart
        WebElement cart = wait.until(
                ExpectedConditions.visibilityOfElementLocated(viewCart));

        js.executeScript("arguments[0].click();", cart);
    }

    public int getCartCount() {
        return driver.findElements(cartRows).size();
    }
}