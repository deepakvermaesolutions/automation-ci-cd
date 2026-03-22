package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

public class ExtentTestManager {

    private static final ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    public static synchronized ExtentTest getTest() {
    	// If test not set (rare), create a fallback unnamed test
        if (test.get() == null) {
            ExtentReports ext = ExtentManager.getReporter();
            test.set(ext.createTest("unknown-test"));
        }
        return test.get();
    }

    public static synchronized void startTest(String name) {
        ExtentReports extent = ExtentManager.getReporter();
        test.set(extent.createTest(name));
    }

	

	/*
	 * public static synchronized void endTest() {
	 * ExtentManager.getReporter().flush(); }
	 */

  }
 
