package listeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import utilities.LogCollectorAppender;

import base.BaseTest;
import utilities.ExtentManager;
import utilities.ScreenshotUtil;
import java.io.IOException;

public class TestListener implements ITestListener {
    
    // Single ExtentReports instance shared across tests
    ExtentReports extent = ExtentManager.getReportObject();

    // Use ThreadLocal to make ExtentTest thread-safe for parallel execution
    private static ThreadLocal<ExtentTest> extentTest = new ThreadLocal<>();
	
	@Override
	public void onTestStart(ITestResult result) {
        ExtentTest test = extent.createTest(result.getMethod().getMethodName());
        extentTest.set(test);
        // start collecting logs for this test/thread
        LogCollectorAppender.startCollecting();
	}
	
	@Override
    public void onTestSuccess(ITestResult result) {
        ExtentTest test = extentTest.get();
        if (test != null) {
            test.pass("Test Passed");
            // attach collected logs
            try {
                java.util.List<String> logs = LogCollectorAppender.stopAndGetLogs();
                for (String l : logs) {
                    test.info(l);
                }
            } catch (Exception e) {
                // ignore logging attach errors
            }
        }
    }

    @Override
    public void onTestFailure(ITestResult result) {

        ExtentTest test = extentTest.get();
        if (test != null) {
            test.fail(result.getThrowable());

            try {
                String screenshotPath = ScreenshotUtil.captureScreenshot(
                        BaseTest.getDriver(),
                        result.getMethod().getMethodName());

                if (screenshotPath != null) {
                    test.addScreenCaptureFromPath(screenshotPath);
                }
                // attach collected logs
                try {
                    java.util.List<String> logs = LogCollectorAppender.stopAndGetLogs();
                    for (String l : logs) {
                        test.info(l);
                    }
                } catch (Exception e) {
                    // ignore
                }
            } catch (Exception e) {
                // If adding screenshot or attaching to report fails, log stack trace but don't fail the listener
                e.printStackTrace();
            }
        }
    }

    @Override
    public void onFinish(ITestContext context) {

        extent.flush();
    }
}
