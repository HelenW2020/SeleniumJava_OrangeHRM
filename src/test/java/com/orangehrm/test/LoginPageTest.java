package com.orangehrm.test;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.orangehrm.base.BaseClass;
import com.orangehrm.pages.HomePage;
import com.orangehrm.pages.LoginPage;
import com.orangehrm.utilities.ExtentManager;

public class LoginPageTest extends BaseClass {
	
	private LoginPage loginPage;
	private HomePage homePage;
	
	@BeforeMethod
	public void setupPages() {
		loginPage = new LoginPage();
		homePage = new HomePage();
	}
	
	@Test
	public void verifyValidLoginTest() {
		ExtentManager.startTest("Valid Login Test.");
		System.out.println("Running test method 1 on thread: "+ Thread.currentThread().getId());
		ExtentManager.logStep("Navigating to Login page entering username and password");
		loginPage.login("admin","admin123");
		ExtentManager.logStep("Verifying admin tab is visible or not.");
		Assert.assertTrue(homePage.isAdminTabVisible(),"Admin page should be visible after successful login");
		
		staticWait(2);
		homePage.logOut();
		ExtentManager.logStep("Log out successfully.");
	}

}
