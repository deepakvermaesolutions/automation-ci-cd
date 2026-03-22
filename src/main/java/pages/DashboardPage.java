package pages;

import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.WaitUtil;

public class DashboardPage {

    WebDriver driver;
    private String parentWindow;
    @FindBy(name = "icon-sales")
    WebElement leadMenu;

    @FindBy(css = "div[title='Leads']")
    WebElement leadsOption;

    @FindBy(xpath = "//*[text()='Action']")
    WebElement actionBtn;
    
    @FindBy(xpath = "//span[text()='Sales Journey']")
    WebElement salesJourney;


    @FindBy(xpath = "(//a[@id='1'])[2]")
    WebElement ntbIndividual;
    
    @FindBy(xpath = "//a[@data-autoid='FlowNext']")
    WebElement Clicknxt;
    
    public DashboardPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
    
    
    private void switchToNewWindow() {
        String parentWindow = driver.getWindowHandle();
        Set<String> allWindows = driver.getWindowHandles();

        for (String win : allWindows) {
            if (!win.equals(parentWindow)) {
                driver.switchTo().window(win);
                System.out.println("Switched to New Window: " + win);
                break;
            }
        }
    }
    
    public void gotoLeads() throws InterruptedException {
    	parentWindow = driver.getWindowHandle();
        WaitUtil.waitForClickable(leadMenu).click();
        WaitUtil.waitForClickable(leadsOption).click();
        Thread.sleep(2000);
        WaitUtil.waitForClickable(actionBtn).click();
        Thread.sleep(3000);
        WaitUtil.jsClick(driver, salesJourney);
        Thread.sleep(2000);
     // clicked on Sales Journey
        switchToNewWindow();
       
        WaitUtil.waitForClickable(ntbIndividual).click();
       
        driver.switchTo().window(parentWindow);
        
        WaitUtil.waitForClickable(Clicknxt).click();
        
    }
}
