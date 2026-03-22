package utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;

import base.BaseTest;

import java.io.File;
import java.nio.file.Files;

public class ScreenshotUtil {

    public static String capture(WebDriver driver, String testName, int status) {
    	
    	 if (driver == null) {
             System.err.println("Screenshot failed: driver is null for test -> " + testName);
             return null;
         }
       /* try {
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            String path = "D:/Deepak/Screenshots/" + testName + "_" + System.currentTimeMillis() + ".jpg";
            File dest = new File(path);
            dest.getParentFile().mkdirs();
            Files.copy(src.toPath(), dest.toPath());
            return path;
        }*/
    	 
    	 try {
             File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

             String resultFolder;

             if (status == ITestResult.SUCCESS) {
                 resultFolder = "Passed";
             } else if (status == ITestResult.FAILURE) {
                 resultFolder = "Failed";
             } else {
                 resultFolder = "Skipped";
             } 

             String path = BaseTest.executionFolderPath + "/" + resultFolder + "/"
                     + testName + "_" + System.currentTimeMillis() + ".jpg";

             File dest = new File(path);
             dest.getParentFile().mkdirs();
             Files.copy(src.toPath(), dest.toPath());

             return path;

         }
    	 catch (Exception e) {
            System.out.println("Screenshot failed: " + e.getMessage());
            return null;
        }
    }
}
