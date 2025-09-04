package com.orangehrm.test;

import java.io.File;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DemoScreenshot {

	public static void main(String[] args) throws InterruptedException {
		
		ChromeOptions options = new ChromeOptions();
		options.setAcceptInsecureCerts(true);
		options.setExperimentalOption("excludeSwitches", new String[] {"enable-automation"});
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver(options);
        driver.get("https://demo.nopcommerce.com");
        //driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().window().maximize();
        Thread.sleep(2000);
       /* //1) Take screenshot full page
        File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

        // Save to desired location
        //FileUtils.copyFile(screenshot, new File("screenshot.png"));
        File target =new File(System.getProperty("user.dir")+"\\fullpage.png");
        screenshot.renameTo(target);*/

        // Capture screenshot of a specific section
        WebElement featuredProd = driver.findElement(By.xpath("//div[@class=\"product-grid home-page-product-grid\"]"));
        File screenshot = featuredProd.getScreenshotAs(OutputType.FILE);
        File target =new File(System.getProperty("user.dir")+"\\featuredProd.png");
        screenshot.renameTo(target);
        //driver.quit();
	}

}
