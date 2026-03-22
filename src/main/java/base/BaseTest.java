package base;

import java.io.File;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import config.DriverFactory;
import utils.ExtentManager;
import utils.ExtentTestManager;
import utils.ScreenshotUtil;

public class BaseTest {

    protected WebDriver driver;
    public static String executionFolderPath;

    // =========================
    // SUITE LEVEL (ONE TIME)
    // =========================
    @BeforeSuite(alwaysRun = true)
    public void initSuite() {

        String timestamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
        executionFolderPath = "D:/Deepak/Screenshots/" + timestamp;

        new File(executionFolderPath + "/Passed").mkdirs();
        new File(executionFolderPath + "/Failed").mkdirs();
        new File(executionFolderPath + "/Skipped").mkdirs();

        System.out.println("📁 Screenshot Root Folder: " + executionFolderPath);
    }

    // =========================
    // CLASS LEVEL (IMPORTANT FIX)
    // =========================
   
    @BeforeClass(alwaysRun = true)
    
    public void setupClass() {
    	 
        System.out.println("🚀 STARTING TEST CLASS: " + this.getClass().getSimpleName());
        
        DriverFactory.initDriver();
        driver = DriverFactory.getDriver();

        String baseURL = System.getProperty("baseURL");
        if (baseURL != null && !baseURL.trim().isEmpty()) {
            driver.get(baseURL);
        } else {
            System.out.println("⚠️ baseURL not received, opening blank page");
        }
    }

    // =========================
    // METHOD LEVEL (Extent only)
    // =========================
    @BeforeMethod(alwaysRun = true)
    public void startExtent(Method method) {
        ExtentTestManager.startTest(method.getName());
    }

    @AfterMethod(alwaysRun = true)
    public void captureResult(ITestResult result) {

        try {
            String testName = result.getMethod().getMethodName();
            int status = result.getStatus();

            String path = ScreenshotUtil.capture(driver, testName, status);

            if (path != null) {
                if (status == ITestResult.SUCCESS) {
                    ExtentTestManager.getTest()
                            .pass("PASSED")
                            .addScreenCaptureFromPath(path);
                } 
                else if (status == ITestResult.FAILURE) {
                    ExtentTestManager.getTest()
                            .fail(result.getThrowable())
                            .addScreenCaptureFromPath(path);
                } 
                else if (status == ITestResult.SKIP) {
                    ExtentTestManager.getTest()
                            .skip(result.getThrowable())
                            .addScreenCaptureFromPath(path);
                }
            }

        } catch (Exception e) {
            System.err.println("❌ Error in screenshot/extent handling");
            e.printStackTrace();
        }

        System.out.println("STATUS → " + result.getMethod().getMethodName() + " = " + result.getStatus());
    }

    // =========================
    // CLASS LEVEL CLEANUP
    // =========================
    @AfterClass(alwaysRun = true)
    public void tearDownClass() {

        System.out.println("🧹 ENDING TEST CLASS: " + this.getClass().getSimpleName());

        DriverFactory.quitDriver();
    }

    // =========================
    // SUITE END
    // =========================
	
	  @AfterSuite(alwaysRun = true) 
	  
	  public void sendAutomationReport() {
	  
	  try { 
		  
		  ExtentManager.getReporter().flush();
	  
			/*
			 * String reportPath = "D:/Deepak/Execl_File/AutomationReport.html";
			 * EmailUtil.sendReportInEmail(reportPath);
			 */
		  System.out.println("📊 FINAL Extent report flushed successfully");
			/* System.out.println("✅ Automation Report Sent Successfully!"); */
	  
	  } catch
	  (Exception e) {
	  System.err.println("⚠️ Email sending failed but execution will continue");
	  e.printStackTrace(); 
	  
	  } 
	  
	  }
	 

	/*
	 * @AfterTest(alwaysRun = true) public void afterAllTests() {
	 * 
	 * try { ExtentManager.getReporter().flush();
	 * 
	 * System.out.println("📊 Extent report flushed successfully"); } catch
	 * (Exception e) {
	 * 
	 * e.printStackTrace(); } }
	 */
    
	  
    
}
