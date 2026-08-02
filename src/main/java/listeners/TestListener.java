package listeners;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import base.BaseTest;

import org.testng.ITestListener;
import org.testng.ITestResult;

import utilities.DriverFactory;
import utilities.ExtentManager;
import utilities.Log;
import utilities.ScreenshotUtility;

public class TestListener implements ITestListener {

	private static final Logger logger = Log.logger(TestListener.class);

	private static ExtentReports extent = ExtentManager.getExtentReport();

	private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

	@Override
	public void onTestStart(ITestResult result) {
		// System.out.println(" Testing STARTED : " + result.getName() + " : " +
		// result.getMethod().getDescription());
		logger.info(" Testing STARTED : " + result.getName() + " : " + result.getMethod().getDescription());

		ExtentTest extentTest = extent.createTest(result.getName());
		test.set(extentTest);

	}

	@Override
	public void onTestSuccess(ITestResult result) {
		//System.out.println("Listener Driver : " + DriverFactory.getExistingDriver());
		logger.info("Listener Driver : " + DriverFactory.getExistingDriver());
		test.get().pass("Test Passed");
		String screenshotPath = ScreenshotUtility.captureScreenshot(DriverFactory.getExistingDriver(), result.getName());

		test.get().pass("Test Passed");

		try {

			test.get().addScreenCaptureFromPath(screenshotPath);

		}

		catch (Exception e) {

			e.printStackTrace();

		}

	}

	@Override
	public void onTestFailure(ITestResult result) {

		 logger.error("FAILED : " + result.getName());

		    // THIS prints the original exception
		    result.getThrowable().printStackTrace();

		    WebDriver driver = DriverFactory.getExistingDriver();

		    if(driver != null) {

		        String screenshot =
		                ScreenshotUtility.captureScreenshot(driver, result.getName());

		        try {
		            test.get().addScreenCaptureFromPath(screenshot);
		        }
		        catch(Exception e) {
		            e.printStackTrace();
		        }
		    }

		    test.get().fail(result.getThrowable());
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		test.get().skip("Test Skipped");
		logger.warn("FAILED : " + result.getName());
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		ScreenshotUtility.captureScreenshot(DriverFactory.getExistingDriver(), result.getName());

	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		ScreenshotUtility.captureScreenshot(DriverFactory.getExistingDriver(), result.getName());

	}

	@Override
	public void onStart(ITestContext context) {
		//System.out.println("========== Test Suite Started ==========");
		logger.info("========== Test Suite Started ==========");
	}

	@Override
	public void onFinish(ITestContext context) {
		//System.out.println("========== Test Suite Finished ==========");
		logger.info("========== Test Suite Finished ==========");
		extent.flush();
	}

}
