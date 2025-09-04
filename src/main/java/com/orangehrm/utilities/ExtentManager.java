package com.orangehrm.utilities;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;


public class ExtentManager {
	private static ExtentReports extent;
	private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();
	private static HashMap<Long,WebDriver> driverMap = new HashMap<>();
	 
	public synchronized static ExtentReports getReporter() {
		if(extent==null) {
			String reportPath = System.getProperty("usr.dir")+"/src/test/resources/ExtentReport/ExtentReport.html";
			ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);
			spark.config().setReportName("Automation Test Report");
			spark.config().setDocumentTitle("OrangeHRM Report");
			spark.config().setTheme(Theme.DARK);
			
			extent = new ExtentReports();
			extent.attachReporter(spark);
			extent.setSystemInfo("Operating System",System.getProperty("os.name"));
			extent.setSystemInfo("Java version",System.getProperty("os.name"));
			extent.setSystemInfo("User Name",System.getProperty("user.name"));
		}
		return extent;
	}
	
	//Start the test
	public synchronized static ExtentTest startTest(String TestName) {
		ExtentTest extentTest=getReporter().createTest(TestName);
		test.set(extentTest);
		return extentTest;
	}
	//End a test
	public synchronized static void endTest() {
		getReporter().flush();
	}
	
	//Get Current Thread's test
	public synchronized static ExtentTest getTest() {
		return test.get();
	}
	
	public static String getTestName() {
		ExtentTest currentTest = getTest();
		if(currentTest!=null) {
			return currentTest.getModel().getName();
		}
		else {
			return "There's no test active for surrent thread.";
		}
	}
	
	//Log a step
	public static void logStep(String logMessage) {
		getTest().info(logMessage);
	}
	//Log a step with screenshot
	public static void logStepWithScreenshot(WebDriver driver, String logMessage, String screenShotMessage) {
		getTest().pass(logMessage);
		attachScreenshot(driver,screenShotMessage);
	}
	//Log a failure
	public static void logFailure(WebDriver driver, String logMessage, String screenShotMessage) {
		getTest().fail(logMessage);
		attachScreenshot(driver,screenShotMessage);
	}
	public static void logSkip(String logMessage) {
		getTest().skip(logMessage);
	}
	//Take a screenshot with date and time in the file
	public synchronized static String takeScreenshot(WebDriver driver, String screenshotName) {
		TakesScreenshot ts = (TakesScreenshot)driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		String timeStamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
		//Saving screenshot to a file
		String destPath = System.getProperty("user.dir")+"/src/test/resources/screenshots/screenshots.html";
		File finalPath = new File(destPath);
		try {
			FileUtils.copyFile(src, finalPath);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		//Convert screenshot to BAse64 for embedding in the report
		String base64Format="";
		return base64Format;
	}
	
	//Convert screenshot to base64 format
	public static String convertToBase64(File screnshotFile) {
		String base64Format="";
		byte[] fileContent = null;
		try {
			fileContent = FileUtils.readFileToByteArray(screnshotFile);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return base64Format=Base64.getEncoder().encodeToString(fileContent);
		
	}
	
	public synchronized static void attachScreenshot(WebDriver driver, String message) {
		try {
			String screenShotBase64 = takeScreenshot(driver,getTestName());
			getTest().info(message, com.aventstack.extentreports.MediaEntityBuilder.createScreenCaptureFromBase64String(screenShotBase64).build());
		} catch (Exception e) {
			getTest().fail("Failed to attached screehshot "+message);
			e.printStackTrace();
		}
		
	}
	
	public static void registerDriver(WebDriver driver) {
		driverMap.put(Thread.currentThread().getId(), driver);
	}
	
}
