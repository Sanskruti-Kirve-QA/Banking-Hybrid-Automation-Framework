package com.banking.qa.listeners;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.banking.qa.base.BaseTest;
import com.banking.qa.utils.ExtentManager;

public class TestListener implements ITestListener
{
	private static ExtentReports extent=ExtentManager.getInstance();
	private static ThreadLocal<ExtentTest> test= new ThreadLocal<>();
	
	@Override
	public void onTestStart(ITestResult result)
	{
		ExtentTest extentTest=extent.createTest(result.getMethod().getMethodName());
		test.set(extentTest);
	}
	
	@Override
	public void onTestSuccess(ITestResult result)
	{
		test.get().log(Status.PASS,"Test Passed Successfully");
	}
	
	@Override
	public void onTestFailure(ITestResult result)
	{
		test.get().log(Status.FAIL, "Test Failed:"+result.getThrowable());
		
		Object testInstance=result.getInstance();
			if(testInstance instanceof BaseTest)
			{
				WebDriver driver=((BaseTest)testInstance).getDriver();
			
				if(driver!=null)
				{
					String screenShotPath=BaseTest.captureScreenshot(driver, result.getMethod().getMethodName());
					test.get().addScreenCaptureFromPath(screenShotPath);
				}
			}		
	}
	
	@Override
	public void onTestSkipped(ITestResult result)
	{
		test.get().log(Status.SKIP, "Test Skipped");
	}
	@Override
	public void onFinish(ITestContext context)
	{
		extent.flush(); //Writes all results into reports/AutomationReport.html
	}
}

