package com.orangehrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.orangehrm.actiondriver.ActionDriver;
import com.orangehrm.base.BaseClass;

public class HomePage {
	private ActionDriver actionDriver;
	
	//Define locators using By class
	private By adminTab = By.xpath("//span[text()='Admin']");
	private By UserIDButton = By.className("oxd-userdropdown-name");
	private By logoutButton = By.xpath("//a[text()='Logout']");
	private By orangeHRMlogo = By.xpath("//img[@alt='client brand banner']");
	
	//Initialize the ActionDriver object by passing WebDriver instance
		/*public HomePage(WebDriver driver) {
			this.actionDriver = new ActionDriver(driver);
			
		}*/
		public HomePage() {
		this.actionDriver = BaseClass.getActionDriver();
		
	}
	
		
		public boolean isAdminTabVisible() {
			return actionDriver.isDisplayed(adminTab);
		}
		
		public boolean verifyOrangeHRMlogo() {
			return actionDriver.isDisplayed(orangeHRMlogo);
		}
		
		public void logOut() {
			actionDriver.click(UserIDButton);
			actionDriver.click(logoutButton);
		}
	
}
