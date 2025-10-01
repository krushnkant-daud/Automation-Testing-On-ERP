package utils;

import org.testng.ITestListener;
import org.testng.ITestListener;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import base.BaseTest;


public class Lisners extends base.BaseTest implements ITestListener {
	
	ExtentReports extent = ExtentManeger.getReportInstance();
	ThreadLocal<ExtentTest> extentTest = new ThreadLocal<>();

	public void onTestStart(ITestResult result) {
		ExtentTest test = extent.createTest(result.getMethod().getMethodName());
		extentTest.set(test);
	}

	public void onTestSuccess(ITestResult result) {
		extentTest.get().log(Status.PASS, "Test passed");
	}

	public void onTestFailure(ITestResult result) {
		extentTest.get().log(Status.FAIL, "Test failed");
		extentTest.get().log(Status.FAIL, result.getThrowable());

		// ✅ Cast test instance to BaseTest to get access to driver and screenshot
		// method
		Object testClass = result.getInstance();
		WebDriver driver = ((BaseTest) testClass).driver;

		if (driver != null) {
			String screenshotPath = ((BaseTest) testClass).captureScreenshot(result.getMethod().getMethodName());
			extentTest.get().addScreenCaptureFromPath(screenshotPath);
		} else {
			extentTest.get().log(Status.WARNING, "⚠ WebDriver is null; screenshot not captured.");
		}
	}

	public void onFinish(ITestContext context) {
		extent.flush();
	}



}
