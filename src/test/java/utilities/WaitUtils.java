package utilities;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitUtils {
	
	WebDriver driver;
  WebDriverWait wait;
  int timeoutSeconds = 15; // default explicit wait
	
	public WaitUtils(WebDriver driver) {
		
		this.driver = driver;
		
    // read timeout from config if available
    try {
      String t = utilities.ConfigReader.getProperty("explicit.wait");
      if (t != null) {
        timeoutSeconds = Integer.parseInt(t);
      }
    } catch (Exception e) {
      // ignore and use default
    }
    wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds)); 
	}
	
	// Wait for element visibility
    public WebElement waitForElementVisible(By locator) {

        return wait.until(
                ExpectedConditions
                .visibilityOfElementLocated(locator));
    }
    
    // Wait for element clickable
    public WebElement waitForElementClickable(By locator) {

        return wait.until(
                ExpectedConditions
                .elementToBeClickable(locator));
    }
    
 // Wait for title contains
    public boolean waitForTitleContains(String title) {

        return wait.until(
                ExpectedConditions
                .titleContains(title));
    }

}
