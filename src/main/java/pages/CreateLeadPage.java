package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.WaitUtil;

public class CreateLeadPage {

	WebDriver driver;

	// ---- Input Fields ----
	@FindBy(xpath = "//input[@placeholder='First Name']")
	WebElement firstName;

	@FindBy(xpath = "//input[@placeholder='Middle Name']")
	WebElement middleName;

	@FindBy(xpath = "//input[@placeholder='Last Name']")
	WebElement lastName;

	@FindBy(xpath = "//input[@name='LE_MOBILE']")
	WebElement mobile;

	// ---- Dropdowns ----
	@FindBy(xpath = "//label[contains(text(),'Pitch Multiple Products')]/following::select[1]")
	WebElement pitchMultipleProducts;

	@FindBy(xpath = "//label[contains(text(),'Interested in')]/following::select[1]")
	WebElement interestedIn;

	@FindBy(xpath = "//label[contains(text(),'Lead Rating')]/following::select[1]")
	WebElement leadRating;

	// ---- Next Button ----
	@FindBy(xpath = "//a[@data-autoid='FlowNext']")
	WebElement nextBtn;

	@FindBy(xpath = "//label[contains(text(),'Lead Source')]/following::select[1]")
	WebElement leadsource;
	@FindBy(xpath = "//label[contains(text(),'Product Category')]/following::select[1]")
	WebElement productcat;
	@FindBy(xpath = "//select[@name='LE_PRODUCT']")
	WebElement product;

	public CreateLeadPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	// --------- FILL FORM METHOD -----------
	public void fillLeadForm(String fName, String mName, String lName, String mob,
			String pitch, String interested, String rating,String leadsour,String productcate, String prodct) throws InterruptedException {

		WaitUtil.waitForVisible(firstName).sendKeys(fName);
		middleName.sendKeys(mName);
		lastName.sendKeys(lName);
		mobile.sendKeys(mob);

		WaitUtil.selectByVisibleText(pitchMultipleProducts, pitch);
		WaitUtil.selectByVisibleText(interestedIn, interested);
		WaitUtil.selectByVisibleText(leadRating, rating);

		WaitUtil.waitForClickable(nextBtn).click();
		Thread.sleep(6000);
		WaitUtil.selectByVisibleText(leadsource, leadsour);
		Thread.sleep(3000);
		WaitUtil.selectByVisibleText(productcat, productcate);
		Thread.sleep(2000);
		WaitUtil.selectByVisibleText(product, prodct);
		Thread.sleep(2000);
		WaitUtil.waitForClickable(nextBtn).click();
		Thread.sleep(5000);
		System.out.println("Lead Created Succesfully");

	}

}