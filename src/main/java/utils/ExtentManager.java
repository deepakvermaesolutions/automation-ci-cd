package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

    private static ExtentReports extent;

    // Final report path - publicly accessible by UI
    private static final String REPORT_PATH =
            "D:/Deepak/Execl_File/AutomationReport.html";

    public static ExtentReports getReporter() {

        if (extent == null) {

            ExtentSparkReporter reporter = new ExtentSparkReporter(REPORT_PATH);

            extent = new ExtentReports();
            extent.attachReporter(reporter);
        }

        return extent;
    }
}
