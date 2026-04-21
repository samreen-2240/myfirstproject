package Utilities;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.ITestContext;

import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.*;

import TestBase.BaseTest;

public class ExtentReportManager implements ITestListener {

    ExtentReports extent;
    ExtentTest test;
    String repName;

    public void onStart(ITestContext context) {

        String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
        repName = "Test-Report-" + timeStamp + ".html";

        ExtentSparkReporter spark = new ExtentSparkReporter(".\\reports\\" + repName);
        spark.config().setReportName("Automation Report");

        extent = new ExtentReports();
        extent.attachReporter(spark);
    }

    public void onTestFailure(ITestResult result) {

        test = extent.createTest(result.getName());

        Object testClass = result.getInstance();
        WebDriver driver = ((BaseTest) testClass).driver;

        try {
            String imgPath = ((BaseTest) testClass).captureScreen(driver, result.getName());
            test.addScreenCaptureFromPath(imgPath);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void onFinish(ITestContext context) {

        extent.flush();

        String path = System.getProperty("user.dir") + "\\reports\\" + repName;
        File file = new File(path);

        try {
            Desktop.getDesktop().browse(file.toURI());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}