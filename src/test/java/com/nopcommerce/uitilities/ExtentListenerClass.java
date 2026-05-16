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

    public void configureReport() {

        ReadConfig readConfig = new ReadConfig();

        String timestamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());

        String reportName = "Nop_CommerceTestReport-" + timestamp + ".html";

        htmlReporter = new ExtentSparkReporter(
                System.getProperty("user.dir") + "//Reports//" + reportName);

        reports = new ExtentReports();
        reports.attachReporter(htmlReporter);

        // System Information
        reports.setSystemInfo("Machine", "testpc1");
        reports.setSystemInfo("OS", "Windows11");
        reports.setSystemInfo("Browser", readConfig.getBrowser());
        reports.setSystemInfo("UserName", "Saurabh");

        // Report Configuration
        htmlReporter.config().setDocumentTitle("Extent Listener Report Demo");
        htmlReporter.config().setReportName("This is my First Report");
        htmlReporter.config().setTheme(Theme.STANDARD);
    }

    // Before Suite Starts
    public void onStart(ITestContext context) {

        configureReport();

        System.out.println("OnStart method invoked....");
    }

    // After Suite Finish
    public void onFinish(ITestContext context) {

        System.out.println("OnFinished method invoked......");

        reports.flush();
    }

    // Test Start
    public void onTestStart(ITestResult result) {

        System.out.println("Name of the test method started: " + result.getName());

        test = reports.createTest(result.getName());
    }

    // Test Pass
    public void onTestSuccess(ITestResult result) {

        System.out.println("Name of the method successfully executed: " + result.getName());

        test.log(Status.PASS,MarkupHelper.createLabel("Name of the passed test case is: " + result.getName(),ExtentColor.GREEN));
    }

    // Test Failure
    public void onTestFailure(ITestResult result) {

        System.out.println("Name of test method failed: " + result.getName());

        test.log(Status.FAIL,MarkupHelper.createLabel("Name of the failed test case is: " + result.getName(),ExtentColor.RED));

        // Add Screenshot
        String screenShotPath = System.getProperty("user.dir") + "//Screenshots//"+ result.getName() + ".png";
        File screenShotFile = new File(screenShotPath);

        if (screenShotFile.exists()) {

            test.fail("Captured Screenshot is below:" + test.addScreenCaptureFromPath(screenShotPath));
        }
    }

    // Test Skipped
    public void onTestSkipped(ITestResult result) {

        System.out.println("Name of test method skipped: " + result.getName());

        test.log(Status.SKIP,MarkupHelper.createLabel("Name of the skipped test case is: " + result.getName(),ExtentColor.YELLOW));
    }

    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {

    }
}