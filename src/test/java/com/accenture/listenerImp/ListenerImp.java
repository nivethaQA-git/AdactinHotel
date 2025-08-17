package com.accenture.listenerImp;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ListenerImp implements ITestListener {
	
	public int totalTCs=0;
	public int totalPass=0;
	public int totalFail=0;
	public int totalSkip=0;

	@Override
	public void onTestStart(ITestResult result) {
		System.out.println("Test Start "+result.getName());
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		totalPass++;
		System.out.println("Test Passed "+result.getName());
	}

	@Override
	public void onTestFailure(ITestResult result) {
		totalFail++;
		System.out.println("Test Passed "+result.getName());
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		totalSkip++;
		System.out.println("Test Skipped "+result.getName());
	}

	@Override
	public void onStart(ITestContext context) {
		System.out.println("Test Execution - Starts...");
	}

	@Override
	public void onFinish(ITestContext context) {
		System.out.println("Test Execution - Finishes...");
		System.out.println("No of Test Passed: "+ totalPass);
		System.out.println("No of Test Fail: "+ totalFail);
		System.out.println("No of Test Skip: "+ totalSkip);
	}

}
