package com.nopcommerce.uitilities;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentListenerClass implements ITestListener {
	
	ExtentSparkReporter htmlReporter;
	ExtentReports reports;
	ExtentTest test;
	
	public void configureReport()
	{
		ReadConfig readConfig = new ReadConfig();
		String timestamp = new SimpleDateFormat("yyyy.mm.dd hh.mm.ss").format(new Date());
		String reportName = "Nop_CommerceTestReport-" + timestamp + ".html";
		htmlReporter = new ExtentSparkReporter(System.getProperty("user.dir") + "//Reports//" + reportName);
		reports = new ExtentReports();
		reports.attachReporter(htmlReporter);
		
		//add system information/environment info to reports
		reports.setSystemInfo("Machine:","testpc1");
		reports.setSystemInfo("OS","Windows11");
		reports.setSystemInfo("browser",readConfig.getBrowser());
		reports.setSystemInfo("UserName:","Saurabh");
		
		//configuration to change look and feel of reports
		htmlReporter.config().setDocumentTitle("Extent Listener Report Demo");
		htmlReporter.config().setReportName("This is my First Report");
		htmlReporter.config().setTheme(Theme.STANDARD);
		
	}
	//Onstart method is called when any test starts.
	public void onStart(ITestContext Result)
	{
		configureReport();
		System.out.println("On Start method invoked....");
	}
	public void onFinish(ITestContext Result)
	{
		System.out.println("On Finsished method invoked......");
		reports.flush();  //(it is mandatory to call flush method to ensure information is written to the started reporter.
	}
	//when testcase get failed this method is called
	public void onTestFailure(ITestResult Result)
	{
		System.out.println("name of test method failed:" + Result.getName());
		test = reports.createTest(Result.getName());
		test.log(Status.FAIL,MarkupHelper.createLabel("Name of the failed test case is:" + Result.getName(),ExtentColor.RED));
		//test add screen shots 
		String screenShotPath = System.getProperty("user.dir") + "\\Screenshots\\" + Result.getName() + ".png";
		File screeShotFile = new File(screenShotPath);
		if(screeShotFile.exists())
		{
			test.fail("Captured Screenshots is below:" + test.addScreenCaptureFromPath(screenShotPath));
		}
		
	}
	//When test case get skipped this method is called
	public void onTestSkipped(ITestResult Result)
	{
		System.out.println("Name of test method skipped:" + Result.getName());
		test = reports.createTest(Result.getName());
		test.log(Status.SKIP,MarkupHelper.createLabel("Name of the skip test case is:" + Result.getName(),ExtentColor.YELLOW));
	}
	public void onTestStart(ITestResult Result)
	{
		System.out.println("Name of the test method stsrted:" + Result.getName());
	}
	//when test case get passed this method is called
	public void onTestSuccess(ITestResult Result)
	{
		System.out.println("Name of the method successfully executed:" + Result.getName());
		test.log(Status.PASS,MarkupHelper.createLabel("Name of the passed test case is:" + Result.getName(),ExtentColor.GREEN));
	}
	public void onTestFailedButWithinSuccessPercentage(ITestResult Result)
	{
		
	}
	

}
