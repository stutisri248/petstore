package api.utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class dataProvider {
	
	@DataProvider(name = "data")
	public String[][] getAllData() throws IOException{
		String xlUtility = "C:\\Users\\Stuti\\Downloads\\Book1.xlsx";
		XLUtility xl = new XLUtility(xlUtility);
		int rownum = xl.getRowCount("Sheet1");
		int colcount = xl.getCellCount("Sheet1", 1);
		String apiData[][] = new String[rownum][colcount];
		for(int i=1; i<=rownum; i++) {
			for(int j=0; j<colcount; j++) {
				apiData[i-1][j] = xl.getcellData("Sheet1",i,j);
			}
		}
		
		return apiData;
		
	}

	@DataProvider(name = "username")
	public String[] getUsername() throws IOException{
		String xlUtility = "C:\\Users\\Stuti\\Downloads\\Book1.xlsx";
		XLUtility xl = new XLUtility(xlUtility);
		int rownum = xl.getRowCount("Sheet1");
		String apiData[] = new String[rownum];
		for(int i=1; i<=rownum; i++) {
			apiData[i-1] = xl.getcellData("Sheet1",i,0);
			}
		
		return apiData;
		
	}

}
