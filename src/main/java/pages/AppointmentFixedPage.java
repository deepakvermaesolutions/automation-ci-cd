package pages;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utils.WaitUtil;

public class AppointmentFixedPage {
	
	WebDriver driver;

	
	@FindBy(xpath = "//a[@data-testid='button' and contains(@title,'QuickAction')]")
	WebElement QuickAction;

	@FindBy(xpath = "//a[@data-testid='button' and contains(@title,'Edit')]")
	WebElement Editbtn;
	
	@FindBy(xpath = "//div[contains(@class,'bn-ribbon-title truncate font-12 mh-8 css-0') and normalize-space()='Sales Pitch']")
	WebElement Salespitch;
	
	@FindBy(xpath="//*[contains(@placeholder,'MM/DD/YYYY')]")
	
	public static WebElement clk_PreferredDay;

	
	@FindBy(xpath="//input[@mask='11:11 aa']") //added this one to click on time field
	public static WebElement clk_PreferredTime;


	@FindBy(xpath="//label[normalize-space()='Source of Information']/following::select[1]")
	public static WebElement sourceinfo;
	
	@FindBy(xpath="//input[@data-autoid='cust_3223_ctrl']")
	public static WebElement clk_Sourcesubinfo;
	
	@FindBy(xpath="//input[@data-autoid='LE_AMOUNT_ctrl']")
	public static WebElement Potentldepst;
	
	@FindBy(xpath="//a[@data-autoid='FlowNext']")
	public static WebElement clk_Saveandproceed;
	
	
	public AppointmentFixedPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	// --------- Choose Sales Pitch >> Click Quick Action button >> Click Edit button -----------
	public void AppontFxdPage() throws InterruptedException {
		Thread.sleep(5000);
              WaitUtil.waitForClickable(QuickAction).click();
              
              WaitUtil.waitForClickable(Editbtn).click();
              
              WaitUtil.waitForClickable(Salespitch).click();
}
	//----------Fill Prefered date& time,Source of Information & sun information------------
	public void AppontFxdFilldata(String SourcInfo, String SourcsubInfo, String PotentlDepstAmunt) throws InterruptedException 
	{
		DateTimeFormatter dtf = DateTimeFormatter.ofPattern("MM/dd/yyyy");  
		LocalDateTime now = LocalDateTime.now().plusDays(1); 
		System.out.println(dtf.format(now));
        WaitUtil.waitForVisible(clk_PreferredDay).sendKeys(dtf.format(now));
		clk_PreferredDay.sendKeys(Keys.TAB);
		WaitUtil.waitForClickable(clk_PreferredTime).sendKeys("11:50 PM");
		clk_PreferredTime.sendKeys(Keys.TAB);
		WaitUtil.selectByVisibleText(sourceinfo, SourcInfo);
		
		// ================= PICKER FIX START =================
         Thread.sleep(1500);
       
          WaitUtil.waitForClickable(clk_Sourcesubinfo).click();
         clk_Sourcesubinfo.sendKeys(SourcsubInfo);
          Thread.sleep(1500);
		  clk_Sourcesubinfo.sendKeys(Keys.ARROW_DOWN);
          clk_Sourcesubinfo.sendKeys(Keys.ENTER);
          Thread.sleep(1500);
          Potentldepst.sendKeys(PotentlDepstAmunt);
          Thread.sleep(1500);
		  WaitUtil.waitForClickable(clk_Saveandproceed).click();
		  Thread.sleep(5000);
	}

}
