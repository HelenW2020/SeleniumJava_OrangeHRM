package com.orangehrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.orangehrm.actiondriver.ActionDriver;
import com.orangehrm.base.BaseClass;

public class LoginPage {
	
	private ActionDriver actionDriver;
	
	//Define locators using By class
	private By usernameField = By.name("username");
	private By passwordField = By.cssSelector("input[type='password']");
	private By loginButton = By.xpath("//button[@type='submit']");
	private By errMessage = By.xpath("//p[text()='Invalid credentials']");
	
	//Initialize the ActionDriver object by passing WebDriver instance
	/*public LoginPage(WebDriver driver) {
		this.actionDriver = new ActionDriver(driver);
		
	}*/
	public LoginPage() {
		this.actionDriver = BaseClass.getActionDriver();
	}
	
	
	public void login(String userName, String passWord) {
		actionDriver.enterText(usernameField, userName);
		actionDriver.enterText(passwordField, passWord);
		actionDriver.click(loginButton);
	}
	
	//Method to check if error message is displayed
	public boolean isErrMessageDisplayed() {
		return actionDriver.isDisplayed(errMessage);
	}
		
	//Method to get the text from error message
	public String getErrMessageText() {
		return actionDriver.getText(errMessage);
	}
			
	//Method to verify if error message is correct or not
	public void verifyErrMessage(String ExpectedError) {
		actionDriver.compareText(errMessage, ExpectedError);
	}
}
