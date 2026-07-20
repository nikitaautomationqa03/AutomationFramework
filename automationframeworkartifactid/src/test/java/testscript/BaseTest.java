package testscript;

import java.io.IOException;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import utility.ScreenShotUtility;

public class BaseTest extends ReusableTestComponent {
	@Test(dataProvider="getExcelData")
	public void tc01(String username , String password) throws IOException 
	{
		
	launchAndLogin(username,password);
	ScreenShotUtility su = new ScreenShotUtility(driver);	
	su.takeScreenShot(driver);
	}

        @DataProvider
		public Object[][] getExcelData() throws IOException 
		{
		String filepath = "C:\\Users\\HP\\OneDrive\\Desktop\\automate\\mycsv.xlsx";
		String sheetname = "mysheet";	
	    return ExcelUtility.readExcelData(filepath, sheetname);
			
} 
       
}