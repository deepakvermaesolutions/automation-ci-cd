package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utils.WaitUtil;

public class AppontmnFxdRejectpage {

WebDriver driver;
//private String parentWindow;
	
	@FindBy(xpath = "//a[@data-testid='button' and contains(@title,'QuickAction')]")
	WebElement QuickAction;

	@FindBy(xpath = "//a[@data-testid='button' and contains(@title,'Reject')]")
	WebElement Reject_btn;
	
	@FindBy(xpath = "//textarea[@name='cust_1331']")
	WebElement remarks;
	
	@FindBy(xpath = "//a[@data-testid='button' and contains(@title,'Update')]")
	WebElement Update_btn;
	
	@FindBy(xpath = "//button[@data-testid='button' and normalize-space()='Ok']")
	WebElement ok_btn;
	public AppontmnFxdRejectpage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	 
	  
	    	
	// --------- Choose Sales Pitch >> Click Quick Action button >> Click Edit button -----------
	public void AppontmnFxedRejectpage(String Remark) throws InterruptedException {
		 Thread.sleep(4000);
              WaitUtil.waitForClickable(QuickAction).click();
              Thread.sleep(2000);
              WaitUtil.waitForClickable(Reject_btn).click();
             // parentWindow = driver.getWindowHandle();
              WaitUtil.waitForVisible(remarks).sendKeys(Remark);
              Thread.sleep(2000);
              WaitUtil.waitForClickable(Update_btn).click();
              Thread.sleep(2000);
              System.out.println("Clicked on updated button Successfully");
              Thread.sleep(2000);
              WaitUtil.waitForClickable(ok_btn).click();
              System.out.println("Pop up accepted on Lead Reject Scenarios on Appointment fixed stage");
              
}
}
