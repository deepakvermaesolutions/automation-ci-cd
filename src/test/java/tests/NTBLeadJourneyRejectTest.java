package tests;

import org.testng.annotations.Test;

import base.BaseTest;
import dataprovider.DataProviderUtil;
import pages.AppointmentFixedPage;
import pages.CreateLeadPage;
import pages.DashboardPage;
import pages.AppontmnFxdRejectpage;
import pages.LoginPage;
import utils.ExcelUtil;
import utils.RandomUtil;

public class NTBLeadJourneyRejectTest extends BaseTest{
	static {
	    System.out.println("🔥 NTBLeadJourney_Reject CLASS LOADED");
	}
	// STEP 1 → Login method
	@Test(dataProvider = "LoginData", dataProviderClass = DataProviderUtil.class)
	public void leadTest_Reject(String user, String pass) throws InterruptedException {

		LoginPage page = new LoginPage(driver);
		
		page.login(user, pass);

			Thread.sleep(3000);
		//Dashboard method call
		
		DashboardPage dp = new DashboardPage(driver);
		dp.gotoLeads(); 
		Thread.sleep(3000);

		// STEP 2 → LEAD Short FORM FILL (Read Lead Data (Separate Sheet)
		
		Object[][] leadData = ExcelUtil.readExcel("D:/Deepak/Execl_File/LoginData.xlsx", "Basicdetails");
		
		String fName       = RandomUtil.getOrGenerateFirstName(leadData[0][0].toString());
        String mName       = RandomUtil.getOrGenerateMiddleName(leadData[0][1].toString());
        String lName       = RandomUtil.getOrGenerateLastName(leadData[0][2].toString());
        String mobile      = RandomUtil.getOrGenerateMobile(leadData[0][3].toString());
		String pitch = leadData[0][4].toString();
		String interested = leadData[0][5].toString();
		String rating = leadData[0][6].toString();
		String leadsource = leadData[0][7].toString();
		String productcate = leadData[0][8].toString();
		String prodct = leadData[0][9].toString();
		
		// STEP 3 → Fill form
		CreateLeadPage clp = new CreateLeadPage(driver);
		clp.fillLeadForm(fName, mName, lName, mobile, pitch, interested, rating, leadsource, productcate, prodct);
		Object[][] Appntmentfxd = ExcelUtil.readExcel("D:/Deepak/Execl_File/LoginData.xlsx", "AppointmentFixed");
		String sourceinfo = Appntmentfxd[0][0].toString();
		String Sourcesubinfo = Appntmentfxd[0][1].toString();
		String PotentlDepstAmunt = (Appntmentfxd[0][2].toString());
		AppointmentFixedPage AFP = new AppointmentFixedPage(driver);
		AFP.AppontFxdPage();
		AFP.AppontFxdFilldata(sourceinfo, Sourcesubinfo, PotentlDepstAmunt);
		Thread.sleep(2000);
		// STEP 4 → Reject Lead at Appointment fixed stage
		String Remark = "Lead is rejected at Appointment fixed stage";
		AppontmnFxdRejectpage Rjct = new AppontmnFxdRejectpage(driver);
		Rjct.AppontmnFxedRejectpage(Remark);
		Thread.sleep(2000);
		
	
}
}