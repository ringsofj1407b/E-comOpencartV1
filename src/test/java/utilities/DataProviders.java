package utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders {
	
	@DataProvider(name="loginData")
	public String [][] getData() throws IOException {
		
		String path=".\\testData\\LoginData.xlsx";
		
		ExcelUtilities ul=new ExcelUtilities(path);
		
		int totalrows=ul.getRowCount("Sheet1");
		int totalcells=ul.getCellCount("Sheet1", 1);
		
		String logindata[][]=new String[totalrows][totalcells];
		
		for(int i=1; i<=totalrows; i++) {
			
			for(int j=0; j<totalcells; j++) {
				logindata[i-1][j]=ul.getCellData("Sheet1", i, j);
			}
		}
		return logindata;
	}

}
