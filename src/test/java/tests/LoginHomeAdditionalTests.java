package tests;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.HomePage;
import pages.LoginPage;
import utilities.ConfigReader;

public class LoginHomeAdditionalTests extends BaseTest {

    Logger log = LogManager.getLogger(LoginHomeAdditionalTests.class);

    // helper to wait briefly for URL changes
    private boolean waitForUrlContains(String fragment, int attempts, long sleepMs) {
        for (int i = 0; i < attempts; i++) {
            String cur = driver.getCurrentUrl();
            if (cur != null && cur.toLowerCase().contains(fragment.toLowerCase())) {
                return true;
            }
            try { Thread.sleep(sleepMs); } catch (InterruptedException e) { /* ignore */ }
        }
        return false;
    }

    // helper to wait until the Dashboard header element is present and displayed
    private boolean waitForDashboardVisible(int attempts, long sleepMs) {
        org.openqa.selenium.By dashboard = org.openqa.selenium.By.xpath("//h6[contains(text(),'Dashboard')]");
        for (int i = 0; i < attempts; i++) {
            try {
                java.util.List<org.openqa.selenium.WebElement> els = driver.findElements(dashboard);
                if (!els.isEmpty() && els.get(0).isDisplayed()) {
                    return true;
                }
            } catch (Exception e) {
                // ignore and retry
            }
            try { Thread.sleep(sleepMs); } catch (InterruptedException e) { /* ignore */ }
        }
        return false;
    }

    @Test
    public void logoutShouldRedirectToLogin() {
        log.info("logoutShouldRedirectToLogin - start");

        LoginPage login = new LoginPage(driver);
        login.enterUsername(ConfigReader.getProperty("username"));
        login.enterPassword(ConfigReader.getProperty("password"));
        login.clickLogin();

        HomePage home = new HomePage(driver);
        // wait for dashboard with a more forgiving poll to avoid fragile explicit-wait failures
        Assert.assertTrue(waitForDashboardVisible(20, 500), "Dashboard should be visible after login");

        // perform logout
        home.logout();

        // wait briefly for redirect and assert we are back on a login page
        boolean redirected = waitForUrlContains("login", 10, 300);
        Assert.assertTrue(redirected, "Expected to be redirected to a login page after logout");

        log.info("logoutShouldRedirectToLogin - complete");
    }

    @Test
    public void sessionShouldPersistAfterRefresh() {
        log.info("sessionShouldPersistAfterRefresh - start");

        LoginPage login = new LoginPage(driver);
        login.enterUsername(ConfigReader.getProperty("username"));
        login.enterPassword(ConfigReader.getProperty("password"));
        login.clickLogin();

        HomePage home = new HomePage(driver);
        Assert.assertTrue(waitForDashboardVisible(20, 500), "Dashboard should be visible after login");

        // refresh the page and assert dashboard still visible
        driver.navigate().refresh();

        Assert.assertTrue(waitForDashboardVisible(20, 500), "Dashboard should remain visible after refresh");

        log.info("sessionShouldPersistAfterRefresh - complete");
    }

    @Test
    public void blankUsernameWithValidPasswordShouldNotLogin() {
        log.info("blankUsernameWithValidPasswordShouldNotLogin - start");

        LoginPage login = new LoginPage(driver);
        login.enterUsername("");
        login.enterPassword(ConfigReader.getProperty("password"));
        login.clickLogin();

        boolean onLogin = waitForUrlContains("login", 8, 300);
        Assert.assertTrue(onLogin, "With blank username and valid password the app should remain on or return to the login page");

        log.info("blankUsernameWithValidPasswordShouldNotLogin - complete");
    }

    @Test
    public void blankPasswordWithValidUsernameShouldNotLogin() {
        log.info("blankPasswordWithValidUsernameShouldNotLogin - start");

        LoginPage login = new LoginPage(driver);
        login.enterUsername(ConfigReader.getProperty("username"));
        login.enterPassword("");
        login.clickLogin();

        boolean onLogin = waitForUrlContains("login", 8, 300);
        Assert.assertTrue(onLogin, "With blank password and valid username the app should remain on or return to the login page");

        log.info("blankPasswordWithValidUsernameShouldNotLogin - complete");
    }

}
