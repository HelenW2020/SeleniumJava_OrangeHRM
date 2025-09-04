package com.orangehrm.base;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.orangehrm.actiondriver.ActionDriver;
import com.orangehrm.utilities.ExtentManager;

public class BaseClass {

	protected static Properties prop;
	//protected static WebDriver driver;
	//private static ActionDriver actionDriver;
	
	private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
	private static ThreadLocal<ActionDriver> actionDriver = new ThreadLocal<>();
	
	@BeforeSuite
	public void loadConfig() throws IOException {
		prop = new Properties();
		FileInputStream fis = new FileInputStream("src/main/resources/config.properties");
		prop.load(fis);
		//Start the Extent Report
		ExtentManager.getReporter();

	}

	@BeforeMethod
	public synchronized void setup() throws IOException {
		System.out.println("Setting up webdriver for: " + this.getClass().getSimpleName());
		launchBrowser();
		configBrowser();
		staticWait(2);
		
		/* //Initialize the actionDriver only once
		if(actionDriver == null) {
			actionDriver = new ActionDriver(driver);
			System.out.println("ActionDriver instance is created. "+Thread.currentThread().getId());
		}*/
		
		//Initialize ActionDriver for the current thread
		actionDriver.set(new ActionDriver(getDriver()));
		System.out.println("ActionDriver Initialized for Thread: "+Thread.currentThread().getId());
	}

	private synchronized void launchBrowser() {

		String browser = prop.getProperty("browser");
		switch (browser) {
		case "chrome":
			//driver = new ChromeDriver();
			driver.set(new ChromeDriver());  //New changes as per Thread
			ExtentManager.registerDriver(getDriver());
			System.out.println("Chrome driver instance is created.");
			break;

		case "firefox":
			//driver = new FirefoxDriver();
			driver.set(new FirefoxDriver());
			ExtentManager.registerDriver(getDriver());
			System.out.println("Firefox driver instance is created.");
			break;
		case "edge":
			//driver = new EdgeDriver();
			driver.set(new EdgeDriver());
			ExtentManager.registerDriver(getDriver());
			System.out.println("Edge driver instance is created.");
			break;
		default:
			// throw new IllegalArgumentException("Browser nor supported: "+browser);
			System.out.println("Browser invalid!");
			break;

		}
	}

	private void configBrowser() {
		int implicitWait = Integer.parseInt(prop.getProperty("implicitWait"));
		 getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitWait));

		getDriver().manage().window().maximize();
		try {
			getDriver().get(prop.getProperty("url"));
		} catch (Exception e) {
			System.out.println("Failed to Navigate to Url: "+e.getMessage());
		}
	}

	@AfterMethod
	public synchronized void tearDown() {
		if (getDriver() != null)
			try {
				getDriver().quit();
			} catch (Exception e) {
				System.out.println("Unable to quit the driver: "+e.getMessage());
			}
		System.out.println("WebDriver instance is closed.");
		//driver=null;
		//actionDriver=null;
		driver.remove();
		actionDriver.remove();
		ExtentManager.endTest();
	}
	
	//Getter method for prop
	public static Properties getProp() {
		return prop;
	}
	
	/* //Driver getter method
	public WebDriver getDriver() {
		return driver;
	} */
	
	public static WebDriver getDriver() {
		if(driver.get()==null) {
			System.out.println("WebDriver is not initialized.");
			throw new IllegalStateException("WebDriver is not initalized");
		}
		return driver.get();
	}
	//Getter Method for ActionDriver
	public static ActionDriver getActionDriver() {
		if(actionDriver.get()==null) {
			System.out.println("actionDriver is not initialized.");
			throw new IllegalStateException("actionbDriver is not initalized");
		}
		return actionDriver.get();
	}
	
	//Driver setter method
	public void setDriver(ThreadLocal<WebDriver> driver) {
		this.driver = driver;
	}

	public void staticWait(int seconds) {
		LockSupport.parkNanos(TimeUnit.SECONDS.toNanos(seconds));
		
	}
}
