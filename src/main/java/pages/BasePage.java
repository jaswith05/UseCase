package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.JavascriptExecutor;
import drivers.DriverManager;

public class BasePage {

    protected WebDriver driver;
    

    public BasePage() {
        this.driver = DriverManager.getDriver();
    }

    // Remove advertisement iframes
    public void removeAds() {

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript(
            "var ads = document.querySelectorAll('iframe');" +
            "for(var i=0;i<ads.length;i++){ads[i].remove();}"
        );
    }
}