package com.accenture.pageexecution;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.accenture.basepackage.BaseClass;

public class BookingExecution {
	
	@Test(enabled = true, groups = {"Regression", "Smoke"})
	public void validLogin() {
		BaseClass.getUrl("https://www.google.com/");
		Assert.assertTrue(true);

	}
	
//	@BeforeTest(alwaysRun = true)
//	public void beforeTest() {
//		System.out.println("VPN Connection - Open");
//	}
//	
//	@AfterTest(alwaysRun = true)
//	public void afterTest() {
//		System.out.println("VPN Connection - Close");
//	}

	@BeforeMethod
	public void broswerOpen() {
		BaseClass.browserLaunch();
	}

	@Test(enabled = false, groups = {"Regression"})
	public void invalidLogin() {
		BaseClass.getUrl("https://www.google.com/");

	}

	@Test(enabled = false,dependsOnMethods = { "validLogin" }, groups = {"Regression"})
	public void booking() {

		BaseClass.getUrl("https://www.google.com/");

	}

	@AfterMethod
	public void closeBrowser() {
		BaseClass.browserClose();
	}
	
	@Test(enabled=false, groups = {"Regression"})
	public void loginSauce() {
		BaseClass.getUrl("https://www.saucedemo.com/");
		BaseClass.SearchElementById("user-name").sendKeys("standard_user");
		BaseClass.SearchElementById("password").sendKeys("secret_sauce");
		BaseClass.SearchElementById("login-button").click();
		Assert.assertTrue(true);
		
	}
	
	@DataProvider(name = "Users", parallel = false)
	public String[][] genericData() {
		String[][] users = new String[3][2];
		users[0][0] = "standard_user";
		users[0][1] = "secret_sauce";
		
		users[1][0] = "problem_user";
		users[1][1] = "secret_sauce";
		
		users[2][0] = "error_user";
		users[2][1] = "secret_sauce";
		
		return users;
	}
	
	@Test(enabled = false, dataProvider = "Users", groups = {"Regression"})
	public void loginSauce1(String user, String pass) throws InterruptedException {
		BaseClass.getUrl("https://www.saucedemo.com/");
		BaseClass.SearchElementById("user-name").sendKeys(user);
		BaseClass.SearchElementById("password").sendKeys(pass);
		Thread.sleep(2000);
		BaseClass.SearchElementById("login-button").click();
		Assert.assertTrue(true);
	}
	
}
