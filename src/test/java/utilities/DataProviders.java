package utilities;
import java.io.IOException;

import org.testng.annotations.DataProvider;

import org.testng.annotations.Test;

public class DataProviders {
	
	
	 @DataProvider(name = "loginData")
	public String [][]logindata() throws Exception{
		
		String path=".\\testData\\book3.xlsx";
		excelUtils ex=new excelUtils(path);
		int rows=ex.getNoOfRows("Sheet2");
		int cols=ex.getNoOfCols("Sheet2", 1);
		String loginData[][]=new String[rows][cols]; 
		
		
		for(int r=1;r<=rows;r++) {
			for(int j=0;j<cols;j++) {
				loginData[r-1][j]=ex.Read("Sheet2", r, j);
			}
		}
		return loginData;
		
	}

}
