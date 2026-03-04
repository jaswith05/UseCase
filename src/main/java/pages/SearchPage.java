package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;
import java.util.List;

public class SearchPage extends BasePage {

    WebDriverWait wait;

    By productsButton = By.xpath("//a[@href='/products']");
    By searchBox = By.id("search_product");
    By searchButton = By.id("submit_search");

    By searchedProductsTitle = By.xpath("//h2[contains(text(),'Searched Products')]");

    By productTitles = By.xpath("//div[@class='productinfo text-center']/p");

    public SearchPage() {
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void removeAds() {

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript(
            "document.querySelectorAll('iframe').forEach(e=>e.remove());"
            + "document.querySelectorAll('[class*=ads]').forEach(e=>e.remove());"
            + "document.querySelectorAll('[id*=ads]').forEach(e=>e.remove());"
            + "document.querySelectorAll('[class*=overlay]').forEach(e=>e.remove());"
            + "document.querySelectorAll('[style*=\"position: fixed\"]').forEach(e=>e.remove());"
        );
    }

    public void openProductsPage() {

        driver.findElement(productsButton).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(searchBox));

        removeAds();
    }

    public void searchProduct(String product) {

        removeAds();

        WebElement search = wait.until(
                ExpectedConditions.visibilityOfElementLocated(searchBox));

        search.clear();
        search.sendKeys(product);

        driver.findElement(searchButton).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(searchedProductsTitle));

        removeAds();
    }

    public boolean validateSearchResults(String product) {

        List<WebElement> results =
                wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(productTitles));

        for (WebElement item : results) {

            String name = item.getText().toLowerCase();

            if (name.contains(product.toLowerCase())) {
                return true;
            }
        }

        return false;
    }
}