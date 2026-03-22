package dataprovider;

import org.testng.annotations.DataProvider;

import utils.ExcelUtil;

public class DataProviderUtil {

    @DataProvider(name="LoginData", parallel = false)
    public Object[][] getLoginData() {
    	
        return ExcelUtil.readExcel("D:/Deepak/Execl_File/LoginData.xlsx", "Login");
        
    }
	
}