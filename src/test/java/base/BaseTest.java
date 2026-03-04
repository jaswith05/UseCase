package base;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import drivers.DriverFactory;
import drivers.DriverManager;

import org.openqa.selenium.JavascriptExecutor;

public class BaseTest {

    @BeforeMethod
    public void setup() {

        DriverFactory.initDriver();

        DriverManager.getDriver().manage().deleteAllCookies();

        removeAds();
    }

    public void removeAds() {

        JavascriptExecutor js = (JavascriptExecutor) DriverManager.getDriver();

        js.executeScript(
            "document.querySelectorAll('iframe').forEach(e=>e.remove());"
          + "document.querySelectorAll('[class*=ads]').forEach(e=>e.remove());"
          + "document.querySelectorAll('[id*=ads]').forEach(e=>e.remove());"
          + "document.querySelectorAll('[class*=overlay]').forEach(e=>e.remove());"
          + "document.querySelectorAll('[style*=\"position: fixed\"]').forEach(e=>e.remove());"
        );
    }

    @AfterMethod
    public void tearDown() {

        DriverFactory.quitDriver();
    }
}