package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class LoginPage extends BasePage {

    WebDriverWait wait;

    By loginLink = By.xpath("//a[@href='/login']");
    By email = By.name("email");
    By password = By.name("password");
    By loginBtn = By.xpath("//button[text()='Login']");

    By errorMsg = By.xpath("//p[contains(text(),'incorrect')]");

    By loggedInText = By.xpath("//a[contains(text(),'Logged in as')]");

    public LoginPage() {
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void openLogin() {

        driver.findElement(loginLink).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(email));
    }

    public void login(String user, String pass) {

        WebElement emailField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(email));

        emailField.clear();
        emailField.sendKeys(user);

        driver.findElement(password).clear();
        driver.findElement(password).sendKeys(pass);

        driver.findElement(loginBtn).click();
    }

    public boolean isLoginSuccess() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(loggedInText))
                .isDisplayed();
    }

    public boolean isErrorVisible() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(errorMsg))
                .isDisplayed();
    }
}