package com.orangehrm.actiondriver;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.orangehrm.base.BaseClass;
import com.orangehrm.utilities.ExtentManager;

public class ActionDriver {
	private WebDriver driver;
	private WebDriverWait wait;
	
	public ActionDriver(WebDriver driver) {
		this.driver = driver;
		int explicitwait = Integer.parseInt(BaseClass.getProp().getProperty("explicitwait"));
		this.wait = new WebDriverWait(driver,Duration.ofSeconds(explicitwait));
		System.out.println("WebDriver instance is created.");
	}
	
	//Method to click an element
	public void click(By by) {
		try {
			waitForElementToBeClickable(by);
			driver.findElement(by).click();
			ExtentManager.logStep("clicked an element");
		} catch (Exception e) {
			System.out.println("Unable to click element: "+e.getMessage());
			ExtentManager.logFailure(BaseClass.getDriver(), "Unable to click an element","_unable to click");
		}
	}
	
	//Method to input text into an input field
	public void enterText(By by, String value) {
		try {
			waitForElementToBeVisible(by);
			WebElement element = driver.findElement(by);
			element.clear();
			element.sendKeys(value);
		} catch (Exception e) {
			System.out.print("unable to enter the value: "+e.getMessage());
		}
	}
	
	//Method to get text from input field
	public String getText(By by) {
		try {
			waitForElementToBeVisible(by);
			return driver.findElement(by).getText();
		} catch (Exception e) {
			System.out.println("Unable to get the text: "+e.getMessage());
			return "";
		}
	}
	
	public boolean compareText(By by, String expectedText) {
		try {
			waitForElementToBeVisible(by);
			String actualText=driver.findElement(by).getText();
			if (expectedText.equals(actualText)) {
				System.out.print("Text are Matching: "+actualText+" equals "+expectedText);
				ExtentManager.logStepWithScreenshot(BaseClass.getDriver(), "Compare Text", "Text verified sccessfully."+actualText+"equals "+expectedText);
				return true;
			}
			else {
				System.out.print("Text are not Matching: "+actualText+" not equals "+expectedText);
				ExtentManager.logFailure(BaseClass.getDriver(), "Compare Text", "Text comparison failed. "+actualText+"not equals "+expectedText);
				return false;
			}
		} catch (Exception e) {
			System.out.println("Unable to compare texts: "+e.getMessage());
		}
		return false;
	}
	
	//Method to check if an element is displayed
	public boolean isDisplayed(By by) {
		try {
			waitForElementToBeVisible(by);
			ExtentManager.logStep("Element is displayed.");
			ExtentManager.logStepWithScreenshot(BaseClass.getDriver(), "Element is displayed", "_displayed");
			return driver.findElement(by).isDisplayed();
		} catch (Exception e) {
			System.out.println("Element is not diaplayed: "+e.getMessage());
			ExtentManager.logFailure(BaseClass.getDriver(), "Element is not displayed", null);
			return false;
		}
			
	}
	
	//wait for page to load
	public void waitForPageLoad(int timeoutInSec) {
		try {
			wait.withTimeout(Duration.ofSeconds(timeoutInSec)).until(WebDriver -> ((JavascriptExecutor)WebDriver))
			.executeScript("return document.readyState").equals("complete");
			System.out.println("Page loaded successfully.");
		} catch (Exception e) {
			System.out.println("Page didn't load within: "+timeoutInSec+" seconds. Exception: "+e.getMessage());
		}
		
	}
	
	//Scroll to an element
	public void scrollToElement(By by) {
		try {
			JavascriptExecutor js = (JavascriptExecutor)driver;
			WebElement element = driver.findElement(by);
			js.executeScript("arguments[0].scrollIntoView(true);", element);
		} catch (Exception e) {
			System.out.println("Unable to locate element: "+e.getMessage());
		}
	}
	
	//Wait for element to be clickable
	private void waitForElementToBeClickable(By by) {
		try {
			wait.until(ExpectedConditions.elementToBeClickable(by));
		} catch (Exception e) {
			System.out.println("element is not clickable: "+e.getMessage());
		}
		
	}
	
	//Wait for element to be visible
		private void waitForElementToBeVisible(By by) {
			try {
				wait.until(ExpectedConditions.visibilityOfElementLocated(by));
			} catch (Exception e) {
				System.out.println("element is not visible: "+e.getMessage());
			}
			
		}

}
