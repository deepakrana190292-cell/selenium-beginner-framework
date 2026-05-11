package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.StaleElementReferenceException;

import utilities.WaitUtils;

public class LoginPage {

    WebDriver driver;

    WaitUtils wait;

    public LoginPage(WebDriver driver) {

        this.driver = driver;

        wait = new WaitUtils(driver);
    }

    By username = By.name("username");

    By password = By.name("password");

    By loginBtn = By.xpath("//button[@type='submit']");

    public void enterUsername(String user) {

        // retry in case of transient issues
        int attempts = 0;
        while (attempts < 3) {
            try {
                WebElement userField = wait.waitForElementClickable(username);
                userField.clear();
                userField.sendKeys(user);
                return;
            } catch (StaleElementReferenceException | org.openqa.selenium.TimeoutException e) {
                attempts++;
                try { Thread.sleep(250); } catch (InterruptedException ie) { /* ignore */ }
            }
        }
    }

    public void enterPassword(String pass) {

        int attempts = 0;
        while (attempts < 3) {
            try {
                WebElement passField = wait.waitForElementClickable(password);
                passField.clear();
                passField.sendKeys(pass);
                return;
            } catch (StaleElementReferenceException | org.openqa.selenium.TimeoutException e) {
                attempts++;
                try { Thread.sleep(250); } catch (InterruptedException ie) { /* ignore */ }
            }
        }
    }

    public void clickLogin() {

        int attempts = 0;
        while (attempts < 3) {
            try {
                WebElement login = wait.waitForElementClickable(loginBtn);
                login.click();
                return;
            } catch (StaleElementReferenceException | org.openqa.selenium.TimeoutException e) {
                attempts++;
                try { Thread.sleep(300); } catch (InterruptedException ie) { /* ignore */ }
            }
        }
    }
}