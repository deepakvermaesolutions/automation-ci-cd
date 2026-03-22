package pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utils.WaitUtil;

public class Doccollectionpage {

WebDriver driver;

	
	@FindBy(xpath = "//a[@data-testid='button' and contains(@title,'QuickAction')]")
	WebElement QuickAction;

	@FindBy(xpath = "//a[@data-testid='button' and contains(@title,'Edit')]")
	WebElement Editbtn;
	
	@FindBy(xpath = "//div[contains(@class,'bn-ribbon-title truncate font-12 mh-8 css-0') and normalize-space()='Documents Collection']")
	WebElement DocumentsCollon;
	
	
	@FindBy(name="LE_EMAIL")
	public static WebElement ent_ldemail;

	@FindBy(name="cust_175")
	public static WebElement pic_ldSalesid;


	@FindBy(xpath="(//select[@class='selectbox selectbox--ba'])[1]")
	public static WebElement sel_dobmm;

	@FindBy(xpath="(//select[@class='selectbox selectbox--ba'])[2]")
	public static WebElement sel_dobdd;

	@FindBy(xpath="(//select[@class='selectbox selectbox--ba'])[3]")
	public static WebElement sel_dobyyyy;

	@FindBy(xpath="(//select[@class='selectbox selectbox--ba'])[4]")
	public static WebElement sel_businessExpirymm;

	@FindBy(xpath="(//select[@class='selectbox selectbox--ba'])[5]")
	public static WebElement sel_businessExpirydd;

	@FindBy(xpath="(//select[@class='selectbox selectbox--ba'])[6]")
	public static WebElement sel_businessExpiryYY;


	@FindBy(name="cust_47")
	public static WebElement ent_ldplaceofbirth;

	@FindBy(name="LE_GENDER")
	public static WebElement sel_ldgender;


	@FindBy(xpath="//input[@data-autoid='cust_199_ctrl']")
	public static WebElement ent_ldTotalAssets;

	@FindBy(name="cust_50")
	public static WebElement sel_ldcustomertype;

	@FindBy(name="cust_497")
	public static WebElement ent_Purposeofaccount;
	
	@FindBy(name="cust_2845")
	public static WebElement ent_SBOL;
	@FindBy(name="cust_212")
	public static WebElement ent_ldmaidanname;
	@FindBy(name="cust_920")
	public static WebElement sel_ldCustomerContact;
	@FindBy(name="cust_66")
	public static WebElement sel_ldCivilStaus;
	@FindBy(name="cust_2592")
	public static WebElement sel_ldBusinessSegmentType;
	@FindBy(name="cust_2593")
	public static WebElement pic_ldclientsegment;
	@FindBy(name="cust_162")
	public static WebElement sel_ldSoleOwner;


	@FindBy(name="cust_1960")
	public static WebElement sel_ldrelationshiptype;

	@FindBy(name="cust_898")
	public static WebElement sel_ldOnlyBBNrequired;

	//Employment section

	@FindBy(name="cust_63")
	public static WebElement sel_ldEmployeType;

	@FindBy(css="span[data-autoid='cust_63_ctrl']")
	public static WebElement sel_ldEmployeTypedetail;

	@FindBy(name="cust_2597")
	public static WebElement sel_ldIncomeRange;
	@FindBy(name="cust_1563")
	public static WebElement sel_ldIndustrialClassification;
	@FindBy(name="cust_57")
	public static WebElement sel_ldNatureWork;

	@FindBy(name="cust_2835")
	public static WebElement sel_ldNatureWorkNEW;

	@FindBy(xpath="//input[@data-autoid='cust_2598_ctrl']")
	public static WebElement ent_ldAnnualRevenue;

	@FindBy(name="cust_2836")
	public static WebElement sel_ldNatureWorkNEW_SC;


	@FindBy(name="cust_77")
	public static WebElement sel_ldOccupation;
	@FindBy(name="cust_80")
	public static WebElement sel_ldOtherOccupation;
	@FindBy(name="cust_2353")
	public static WebElement sel_ldForEmployment;


	@FindBy(name="cust_2610")
	public static WebElement sel_ldTinException;


	@FindBy(name="cust_2956")
	public static WebElement sel_PrForEmploymentP;

	@FindBy(name="cust_86")
	public static WebElement ent_ldTin;
	@FindBy(name="cust_48")
	public static WebElement ent_ldemployerName;
	@FindBy(name="cust_1562")
	public static WebElement pic_ldeconomicActivity;

	@FindBy(xpath="(//select[@class='selectbox selectbox--ba'])[4]")
	public static WebElement sel_ldWorkingSinceMonth;
	@FindBy(xpath="(//select[@class='selectbox selectbox--ba'])[5]")
	public static WebElement sel_ldWorkingSinceYear;
	@FindBy(name="cust_494")
	public static WebElement ent_ldBusinessName;
	@FindBy(name="cust_61")
	public static WebElement sel_ldSourceForEmployment;



	@FindBy(name="cust_467")
	public static WebElement pic_ldIdProof;
	@FindBy(name="cust_90")
	public static WebElement ent_ldIDNo;
	@FindBy(name="cust_2624")
	public static WebElement sel_ldAoCode;

	//Address section
	@FindBy(name="SALUTATION")
	public static WebElement pic_ldCountry;
	@FindBy(xpath="//span[@title='Address']")
	public static WebElement clk_ldAddressTab;


	@FindBy(xpath="//span[@title='Address Details']")
	public static WebElement clk_ldAddressTabNonindi;

	@FindBy(name="LE_ZIP_CODE")
	public static WebElement pic_ldZipCode;
	@FindBy(name="LE_LOCALITY")
	public static WebElement ent_ldStreet;
	@FindBy(name="cust_242")
	public static WebElement sel_ldperaddaspreadd;
	@FindBy(name="cust_1812")
	public static WebElement sel_ldMailingAddress;


	@FindBy(xpath="//*[@id=\\\"newobject\\\"]/div[3]/div/div")
	public static WebElement btn_leadredbutton;

	@FindBy(css="span[class='close-icon']")
	public static WebElement clk_ClosePopup;

	@FindBy(name="cust_1718")
	public static WebElement sel_Ofac;

	@FindBy(xpath="//span[normalize-space()='Perform CRRSC']")
	public static WebElement clk_CRRSCBtn;

	@FindBy(xpath="//span[normalize-space()='Individual Customer/Account Creation']")
	public static WebElement clk_IndiAccntCreateBtn;

	@FindBy(xpath="//span[normalize-space()='Add Secondary Lead']")
	public static WebElement clk_addScndryLeadButton;

	@FindBy(name="cust_2038")
	public static WebElement sel_settlementaccntType;


	@FindBy(name="cust_2739")
	public static WebElement sel_ldUpdatedetailsTrustTreasury;

	@FindBy(xpath="//a[@data-autoid= 'cust_2047_srch']")
	public static WebElement pic_ldSelectSettleAccount;

	@FindBy(xpath="//div[@data-autoid='holdingnumber_0']")
	public static WebElement clk_ldSettleAccount;

	@FindBy(name="cust_1806")
	public static WebElement clk_ldGroupID;

	@FindBy(name="cust_1540")
	public static WebElement clk_ldDosriFlag;
	@FindBy(name="cust_1575")
	public static WebElement clk_ldFatcaFlag;

	//trust/treasury attachment fields added in sales cross

	@FindBy(xpath="(//input[@name=\"qqfile\"])[2]")
	public static WebElement attch_ldCSQWaiver;

	@FindBy(xpath="(//input[@name=\"qqfile\"])[3]")
	public static WebElement attch_ldCHECKLIST;

	@FindBy(xpath="(//input[@name=\"qqfile\"])[4]")
	public static WebElement attch_ldPTA;

	@FindBy(xpath="(//input[@name=\"qqfile\"])[5]")
	public static WebElement attch_ldCRRSC;

	@FindBy(xpath="(//input[@name=\"qqfile\"])[6]")
	public static WebElement attch_ldMTAF;

	@FindBy(xpath="(//input[@name=\"qqfile\"])[7]")
	public static WebElement attch_ldsigned;

	@FindBy(xpath="(//input[@name=\"qqfile\"])[8]")
	public static WebElement attch_ldRDS;

	//Non individual fields
	@FindBy(name="cust_49")
	public static WebElement sel_ldcustomerCategory;

	@FindBy(xpath="//input[@title = 'MM/DD/YYYY']")
	public static WebElement clk_BusinessExpiry;

	@FindBy(name="cust_56")
	public static WebElement sel_ldTypeOfCorp;

	@FindBy(xpath="//a[@data-autoid='cust_1391_srch']")
	public static WebElement sel_ldCorporateDocumentPickerCLK;

	@FindBy(name="cust_928")
	public static WebElement sel_ldEntityType;

	@FindBy(xpath="//label[@class='css-1onpt9u']")
	public static WebElement sel_ldCorporateDocumentPickerCheck;

	@FindBy(name="cust_526")
	public static WebElement pic_ldZipCodeNonIndi;
	@FindBy(name="cust_527")
	public static WebElement ent_ldStreetNonIndi;

	@FindBy(xpath="//span[normalize-space()='Perform CRRSC - Non Ind']")
	public static WebElement clk_CRRSCBtnNonIndi;

	@FindBy(name="cust_1516")
	public static WebElement sel_ldperaddaspreaddNonIndi;


	//Payroll fields
	@FindBy(name="cust_2194")
	public static WebElement pic_PrCustomerType;

	@FindBy(name="cust_2620")
	public static WebElement pic_PrClientSegment;

	@FindBy(name="cust_2197")
	public static WebElement pic_PrSalesID;

	@FindBy(name="AP_TERRITORYNAME")
	public static WebElement pic_PrBranch;

	@FindBy(name="cust_2199")
	public static WebElement sel_PrEmploymentType;

	@FindBy(name="cust_2201")
	public static WebElement sel_PrSourceOfFund;

	@FindBy(name="cust_2009")
	public static WebElement sel_PrAccountSCTag;

	@FindBy(name="AP_PRODUCT")
	public static WebElement pic_PrProduct;

	@FindBy(name="cust_2204")
	public static WebElement pic_PrATMFee;

	@FindBy(name="cust_2004")
	public static WebElement pic_PrCardType;

	@FindBy(name="cust_2005")
	public static WebElement pic_PrPlastic;

	@FindBy(name="cust_2202")
	public static WebElement pic_PrCheckbookType;


	@FindBy(xpath="//span[normalize-space()='Save']")
	public static WebElement btn_clickSave;

	@FindBy(name="qqfile")
	public static WebElement ent_PrAttachFile;


	@FindBy(name="cust_65")
	public static WebElement clk_ldNationality;

	@FindBy(name="cust_172")
	public static WebElement pic_ldCitizenship;


	@FindBy(name="cust_75")
	public static WebElement sel_ldResidency;

	@FindBy(name="cust_2425")
	public static WebElement sel_ldClientConsent;

	@FindBy(name="LE_PREFERRED")
	public static WebElement sel_ldpreferredChannel;

	@FindBy(xpath="//a[contains(@data-autoid,'cust_2959_1')]")
	public static WebElement btn_PhoneCall_NO;

	@FindBy(xpath="//a[contains(@data-autoid,'cust_2960_1')]")
	public static WebElement btn_SMS_NO;

	@FindBy(xpath="//a[contains(@data-autoid,'cust_2962_1')]")
	public static WebElement btn_Viber_NO;

	@FindBy(xpath="//a[contains(@data-autoid,'cust_2961_1')]")
	public static WebElement btn_Email_NO;

	
	public Doccollectionpage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	// --------- Choose Sales Pitch >> Click Quick Action button >> Click Edit button -----------
	public void  Doccolctnpage() throws InterruptedException {
		Thread.sleep(4000);
              WaitUtil.waitForClickable(QuickAction).click();
              Thread.sleep(4000);
              WaitUtil.waitForClickable(Editbtn).click();
              Thread.sleep(4000);
              WaitUtil.waitForClickable(DocumentsCollon).click();
              Thread.sleep(4000);
}
	

	public void Doccolctionpage(String Email, String Gender,String PlaceOfBirth,String CustomerType,String CustomerContact,
			String CivilStatus,String SalesID,String ClientSegment,String BusinessSegment,String IsSoleOwner,String PreferredChannel,
			String ClientConsent,String EmploymentType,String Sourceoffunds,String EmployerName,String OccupationPosition,String StatedIncomeRange,
			String IndustryClassification,String ForEmployment,String NatureofWork,String FirstIDProof,String FirstIDProofNumber,String MothersMaidenName,String Purposeofaccount,
			String SBOL,String ZipCode,String StreetVillageSubdivisionBarangay,String MailingAddress) throws InterruptedException 
	{
	Thread.sleep(3000);
		WaitUtil.waitForClickable(ent_ldemail).sendKeys(Email);
		Thread.sleep(1500);
		/*
		 * JavascriptExecutor js = (JavascriptExecutor) driver;
		 * js.executeScript("window.scrollBy(0,500);"); // 500 pixels down
		 * Thread.sleep(3000);
		 */
		WaitUtil.jsClick(driver, sel_ldgender);
		
		WaitUtil.selectByVisibleText(sel_ldgender, Gender);
		
		WaitUtil.waitForClickable(ent_ldplaceofbirth).sendKeys(PlaceOfBirth);
		
		WaitUtil.selectByVisibleText(sel_ldcustomertype, CustomerType);
		
		WaitUtil.selectByVisibleText(sel_ldCustomerContact, CustomerContact);
		
		WaitUtil.selectByVisibleText(sel_ldCivilStaus, CivilStatus);
		
		WaitUtil.waitForClickable(pic_ldclientsegment).sendKeys(ClientSegment);
        Thread.sleep(1500);
        pic_ldclientsegment.sendKeys(Keys.ARROW_DOWN);
        pic_ldclientsegment.sendKeys(Keys.ENTER);
        
		 WaitUtil.waitForClickable(pic_ldSalesid).click();
		 pic_ldSalesid.sendKeys(SalesID);
        
          pic_ldSalesid.sendKeys(Keys.ARROW_DOWN);
          pic_ldSalesid.sendKeys(Keys.ENTER);
          
          WaitUtil.selectByVisibleText(sel_ldSoleOwner, IsSoleOwner);
          WaitUtil.selectByVisibleText(sel_ldpreferredChannel, PreferredChannel);
          
          WaitUtil.selectByVisibleText(sel_ldClientConsent, ClientConsent);
          
          WaitUtil.jsClick(driver, sel_ldEmployeType);
          WaitUtil.selectByVisibleText(sel_ldEmployeType, EmploymentType);
          Thread.sleep(3000);
			/*
			 * WaitUtil.selectByVisibleText(sel_PrSourceOfFund, Sourceoffunds);
			 * Thread.sleep(1500);
			 */
          //WaitUtil.jsClick(driver, ent_ldemployerName);
          WaitUtil.waitForClickable(ent_ldemployerName).click();
          ent_ldemployerName.sendKeys(EmployerName);
          Thread.sleep(3000);
          WaitUtil.selectByVisibleText(sel_ldOccupation, OccupationPosition);
          Thread.sleep(3000);
          WaitUtil.selectByVisibleText(sel_ldIncomeRange, StatedIncomeRange);
          Thread.sleep(3000);
          WaitUtil.waitForClickable(sel_ldIndustrialClassification).click();
          Thread.sleep(3000);
          sel_ldIndustrialClassification.sendKeys(IndustryClassification);
          
          sel_ldIndustrialClassification.sendKeys(Keys.ARROW_DOWN);
          sel_ldIndustrialClassification.sendKeys(Keys.ENTER);
          Thread.sleep(3000);
          WaitUtil.selectByVisibleText(sel_ldForEmployment, ForEmployment);
          Thread.sleep(3000);
          WaitUtil.selectByVisibleText(sel_ldNatureWork, NatureofWork);
          Thread.sleep(3000);
          
          WaitUtil.jsClick(driver, pic_ldIdProof);
          WaitUtil.waitForClickable(pic_ldIdProof).click();
          pic_ldIdProof.sendKeys(FirstIDProof);
          pic_ldIdProof.sendKeys(Keys.ARROW_DOWN);
          pic_ldIdProof.sendKeys(Keys.ENTER);
          Thread.sleep(3000);
          WaitUtil.waitForClickable(ent_ldIDNo).click();
          ent_ldIDNo.sendKeys(FirstIDProofNumber);
          WaitUtil.jsClick(driver, ent_ldmaidanname);
          WaitUtil.waitForClickable(ent_ldmaidanname).sendKeys(MothersMaidenName);
          Thread.sleep(3000);
          WaitUtil.selectByVisibleText(ent_Purposeofaccount, Purposeofaccount);
          WaitUtil.selectByVisibleText(ent_SBOL, SBOL);
          JavascriptExecutor js = (JavascriptExecutor) driver;
 		  js.executeScript("window.scrollBy(0,-600);"); // 500 pixels down
 		  Thread.sleep(2000);
          WaitUtil.waitForClickable(clk_ldAddressTab).click();
          
          WaitUtil.waitForClickable(pic_ldZipCode).click();
          Thread.sleep(3000);
          pic_ldZipCode.sendKeys(ZipCode);
          pic_ldZipCode.sendKeys(Keys.ARROW_DOWN);
          pic_ldZipCode.sendKeys(Keys.ENTER);
          
          WaitUtil.waitForClickable(ent_ldStreet).click();
          Thread.sleep(3000);
          ent_ldStreet.sendKeys(StreetVillageSubdivisionBarangay);
          
          WaitUtil.waitForClickable(sel_ldMailingAddress).click();
          Thread.sleep(3000);
          sel_ldMailingAddress.sendKeys(MailingAddress);
         
	}
	
	
}
