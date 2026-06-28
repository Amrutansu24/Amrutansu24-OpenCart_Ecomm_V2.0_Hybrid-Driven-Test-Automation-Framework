package utilities;

import java.io.IOException;
import org.testng.annotations.DataProvider;

public class DataProviders {

	//DataProvider 1
	
		@DataProvider(name="LoginData")
		public String [][] getData() throws IOException
		{
			String path=".\\testData\\Opencart_LoginData.xlsx";//Taking Excel file from testData Folder
			
			ExcelUtility xlutil=new ExcelUtility(path);   //Creating an object for ExcelUtility
			
			int totalrows=xlutil.getRowCount("Sheet1");	  // Here we have total rows and total columns that we have captured from Excel sheet.
			int totalcols=xlutil.getCellCount("Sheet1",1);
					
			String logindata[][]=new String[totalrows][totalcols];//created for two dimension array which can store the data user and password with the same size as we have in Excel Sheet.
				// Here, i = 1 we have taken because 0th row is the Header Part of the Excel Sheet.
			for(int i=1;i<=totalrows;i++)  //1   // Here we read the data from Excel and storing in two dimensional array.
			{									// This for loop will read all the data from Excel Sheet and put that in below Two Dimensional Array.
				for(int j=0;j<totalcols;j++)  //0    i is rows j is col
				{
					logindata[i-1][j]= xlutil.getCellData("Sheet1",i, j);  //1,0   // This is the two dimensional array where we are storing the login data. 
				}
			}
		return logindata;//returning two dimension array
					
		}
		
		//DataProvider 2   ( Suppose tomorrow new Data Driven Test Cases is added, it also required another type of DataProvider method. That we can add so on.)
		
		//DataProvider 3
		
		//DataProvider 4
}
