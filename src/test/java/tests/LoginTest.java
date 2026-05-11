package tests;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.HomePage;
import pages.LoginPage;
import utilities.ConfigReader;

public class LoginTest extends BaseTest {
	
	 Logger log = LogManager.getLogger(LoginTest.class);

	
	@Test
	public void validLoginTest() {
		
		log.info("Test Started");

		LoginPage login =  new LoginPage(driver);
		
//		login.enterUsername("Admin");
//		login.enterPassword("admin123");
		login.enterUsername(ConfigReader.getProperty("username"));
		login.enterPassword(ConfigReader.getProperty("password"));
		login.clickLogin();
		
		log.info("Clicking Login");
		log.info("Current URL After Login: " + driver.getCurrentUrl());
		
		log.info("Dashboard Verified");
		
		HomePage home = new HomePage(driver);
		
		Assert.assertTrue(home.isDashboardDisplayed());
	}

	@Test
	public void invalidLoginTest() {

		log.info("Invalid Login Test Started");

		LoginPage login = new LoginPage(driver);

		login.enterUsername("invalidUser");
		login.enterPassword("invalidPass");
		login.clickLogin();

		log.info("Clicked Login with invalid creds");

		// After invalid login, URL should still contain auth/login
		String current = driver.getCurrentUrl();
		log.info("Current URL After Invalid Login: " + current);
		Assert.assertTrue(current.contains("auth/login") || current.contains("login"));
	}

	@Test
	public void blankCredentialsTest() {

		log.info("Blank Credentials Test Started");

		LoginPage login = new LoginPage(driver);

		login.enterUsername("");
		login.enterPassword("");
		login.clickLogin();

		log.info("Clicked Login with blank creds");

		String current = driver.getCurrentUrl();
		log.info("Current URL After Blank Login: " + current);
		Assert.assertTrue(current.contains("auth/login") || current.contains("login"));
	}
	

}
