package utils;

import org.testng.ITestListener;
import org.testng.ITestResult;

public class ExtentListener implements ITestListener {

	/*
	 * @Override public void onTestStart(ITestResult result) { // not starting test
	 * here — BaseTest will start }
	 */

    @Override
    public void onTestSuccess(ITestResult result) {
        // only add textual info here - screenshot is handled in BaseTest @AfterMethod
        ExtentTestManager.getTest().pass("Test passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        ExtentTestManager.getTest().fail(result.getThrowable());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ExtentTestManager.getTest().skip(result.getThrowable());
    }

	/*
	 * @Override public void onFinish(ITestContext context) { //
	 * ExtentTestManager.endTest(); }
	 */
}
