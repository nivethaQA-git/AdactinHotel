package com.accenture.pageexecution;

import org.testng.Assert;
import org.testng.annotations.AfterGroups;
import org.testng.annotations.BeforeGroups;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.accenture.basepackage.BaseClass;
import com.accenture.listenerImp.MyRetry;

public class OrderExecution {
	
	@Test(groups = {"Regression", "Smoke", "Payment"}, retryAnalyzer = MyRetry.class)
	public void printMsg() {
		System.out.println("Hello");
		Assert.assertTrue(true);
	}
	
	@Parameters({"browser"})
	@Test(groups = {"Regression", "Smoke", "Payment"})
	public void parameterTest(String browser) throws InterruptedException {
		System.out.println(browser);
		BaseClass.browserLaunch(browser);
		BaseClass.getUrl("https://adactinhotelapp.com/index.php");
		Thread.sleep(2000);
		BaseClass.browserClose();
	}
	
	
	@BeforeGroups("Smoke")
	public void beforeGroup() {
		System.out.println("Smoke Group Edge execution");
	}
	
	@AfterGroups("Smoke")
	public void afterGroup() {
		System.out.println("Smoke Group Complete");
	}

}
