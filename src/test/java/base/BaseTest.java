package base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import io.github.bonigarcia.wdm.WebDriverManager;
import utilities.ConfigReader;

public class BaseTest {
    
	// ThreadLocal to support parallel execution
	private static ThreadLocal<WebDriver> tlDriver = new ThreadLocal<>();

	// instance field for backward compatibility in tests
	protected WebDriver driver;

	public static WebDriver getDriver() {
		return tlDriver.get();
	}

	@BeforeMethod
	public void setup() {

		WebDriverManager.chromedriver().setup();

		ChromeOptions options = new ChromeOptions();
		options.setAcceptInsecureCerts(true);
		options.addArguments("--ignore-certificate-errors");
		options.addArguments("--allow-running-insecure-content");

		// Support headless mode via system property or config (use -Dheadless=true or config.properties headless=true)
		try {
			String headlessProp = System.getProperty("headless");
			if (headlessProp == null) {
				headlessProp = utilities.ConfigReader.getProperty("headless");
			}
			if (headlessProp != null && headlessProp.equalsIgnoreCase("true")) {
				// Use new headless mode for modern Chrome
				options.addArguments("--headless=new");
				options.addArguments("--disable-gpu");
			}
		} catch (Exception e) {
			// ignore and continue with non-headless
		}

		WebDriver localDriver = new ChromeDriver(options);

		localDriver.manage().window().maximize();

		// set both ThreadLocal and instance field
		tlDriver.set(localDriver);
		this.driver = localDriver;

		// navigate to application
		localDriver.get(ConfigReader.getProperty("url"));
	}

	@AfterMethod
	public void tearDown() {

		WebDriver d = tlDriver.get();
		if (d != null) {
			d.quit();
		}
		tlDriver.remove();
	}
    
}
