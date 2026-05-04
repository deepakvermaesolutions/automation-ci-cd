package tests;

import base.BaseTest;
import org.testng.annotations.Test;

import pages.AppointmentFixedPage;
import pages.CreateLeadPage;
import pages.DashboardPage;
import pages.Doccollectionpage;
import pages.LoginPage;
import utils.ExcelUtil;
import utils.RandomUtil;
import dataprovider.DataProviderUtil;

public class NTBLeadJourneyTest extends BaseTest {
	// STEP 1 → Login method
	@Test(dataProvider = "LoginData", dataProviderClass = DataProviderUtil.class)
	public void leadTest(String user, String pass) throws InterruptedException {

		LoginPage page = new LoginPage(driver);
		
	   //Login method call
		page.login(user, pass);

		Thread.sleep(3000);
		//Dashboard method call hkhh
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
		
		Object[][] DocumentCllen = ExcelUtil.readExcel("D:/Deepak/Execl_File/LoginData.xlsx", "DocumentCllen");
		String Email = DocumentCllen[0][0].toString();
		String Gender = DocumentCllen[0][4].toString();
		String PlaceOfBirth = RandomUtil.getOrGeneratePlaceOfBirth(DocumentCllen[0][5].toString());
		String CustomerType = DocumentCllen[0][6].toString();
		String CustomerContact = DocumentCllen[0][7].toString();
		String CivilStatus = DocumentCllen[0][8].toString();
		String ClientSegment = DocumentCllen[0][9].toString();
		String BusinessSegment = DocumentCllen[0][10].toString();
		String SalesID = DocumentCllen[0][11].toString();
		String IsSoleOwner = DocumentCllen[0][12].toString();
		String PreferredChannel = DocumentCllen[0][13].toString();
		String ClientConsent = DocumentCllen[0][14].toString();
		String EmploymentType = DocumentCllen[0][15].toString();
		String Sourceoffunds = DocumentCllen[0][16].toString();
		String EmployerName = DocumentCllen[0][17].toString();
		String OccupationPosition = DocumentCllen[0][18].toString();
		String StatedIncomeRange = DocumentCllen[0][19].toString();
		String IndustryClassification = DocumentCllen[0][22].toString();
		String ForEmployment = DocumentCllen[0][31].toString();
		String NatureofWork = DocumentCllen[0][23].toString();
		String FirstIDProof = DocumentCllen[0][24].toString();
		String FirstIDProofNumber =  RandomUtil.getOrGenerateFirstIDProofNumber(DocumentCllen[0][9].toString());
		String MothersMaidenName = DocumentCllen[0][26].toString();
		String Purposeofaccount = DocumentCllen[0][27].toString();
		String SBOL= DocumentCllen[0][28].toString();
		String ZipCode = DocumentCllen[0][29].toString();
		String StreetVillageSubdivisionBarangay = DocumentCllen[0][30].toString();
		String MailingAddress =  DocumentCllen[0][15].toString();
		
		Doccollectionpage DCP = new Doccollectionpage(driver);
		DCP.Doccolctnpage();
		DCP.Doccolctionpage(Email, Gender,PlaceOfBirth, CustomerType, CustomerContact, CivilStatus, SalesID, ClientSegment, BusinessSegment, IsSoleOwner, PreferredChannel, ClientConsent, EmploymentType, Sourceoffunds, EmployerName, OccupationPosition, StatedIncomeRange, IndustryClassification, ForEmployment,NatureofWork, FirstIDProof, FirstIDProofNumber, MothersMaidenName, Purposeofaccount, SBOL, ZipCode, StreetVillageSubdivisionBarangay, MailingAddress);
		
	}
}


