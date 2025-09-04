package com.orangehrm.test;

import org.testng.annotations.Test;

import com.orangehrm.base.BaseClass;
import com.orangehrm.utilities.ExtentManager;

public class DummyClass extends BaseClass{
	
	@Test
	public void dummyTest() {
		ExtentManager.startTest("Dummy Test.");
		String title = getDriver().getTitle();
		ExtentManager.logStep("Verifying the title.");
		assert title.equals("OrangeHRM"):"Test Filed - Title is Not Matching";
		System.out.println("Title is Matching");
	}

}
