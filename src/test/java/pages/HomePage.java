package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utilities.ConfigReader;
import utilities.WaitUtils;

public class HomePage {

    WebDriver driver;

    WaitUtils wait;

    public HomePage(WebDriver driver) {

        this.driver = driver;

        wait = new WaitUtils(driver);
    }

    By dashboardHeader =
            By.xpath("//h6[contains(text(),'Dashboard')]");

    public boolean isDashboardDisplayed() {
        // Try multiple locators to be resilient against minor DOM/text changes
        By[] candidates = new By[] {
                By.xpath("//h6[contains(normalize-space(.),'Dashboard') ]"),
                By.xpath("//h1[contains(normalize-space(.),'Dashboard') ]"),
                By.xpath("//span[contains(normalize-space(.),'Dashboard') ]")
        };

        for (By locator : candidates) {
            try {
                if (wait.waitForElementVisible(locator).isDisplayed()) {
                    return true;
                }
            } catch (Exception e) {
                // ignore and try next locator
            }
        }

        // Fallback: check URL for dashboard path
        try {
            String current = driver.getCurrentUrl();
            if (current != null && (current.contains("/dashboard") || current.toLowerCase().contains("dashboard"))) {
                return true;
            }
        } catch (Exception e) {
            // ignore
        }

        return false;
    }

    // Perform a simple logout by navigating to the logout endpoint
    public void logout() {
        try {
            String loginUrl = ConfigReader.getProperty("url");
            java.net.URL u = new java.net.URL(loginUrl);
            String base = u.getProtocol() + "://" + u.getHost();
            String logoutUrl = base + "/web/index.php/auth/logout";
            driver.get(logoutUrl);
        } catch (Exception e) {
            // fallback: do nothing
            e.printStackTrace();
        }
    }
}