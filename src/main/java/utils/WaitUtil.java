package utils;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import config.DriverFactory;

public class WaitUtil {

    private static final long WAIT = 12;
    WebDriver driver;
    public static WebElement waitForVisible(WebElement element) {
        return new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(WAIT))
                .until(ExpectedConditions.visibilityOf(element));
    }

    public static WebElement waitForClickable(WebElement element) {
        return new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(WAIT))
                .until(ExpectedConditions.elementToBeClickable(element));
    }
    
    public static void jsClick(WebDriver driver, WebElement element) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", element);
        js.executeScript("arguments[0].click();", element);
    }

    public static void selectByVisibleText(WebElement element, String value) {
        Select select = new Select(element);
        select.selectByVisibleText(value);
    }
  
}

