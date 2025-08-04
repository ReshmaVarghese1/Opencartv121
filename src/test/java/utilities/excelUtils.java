package utilities;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class excelUtils {
	public  FileInputStream fc;
	public  FileOutputStream fo;
	public  XSSFWorkbook wb;
	public  XSSFSheet xs;
	public  int row;
	public  int col;
	String path;
	
	public excelUtils(String path) {
		this.path=path;
	}
	
	public  int  getNoOfRows(String sheetName) throws IOException {
		 fc=new FileInputStream(path);
		 wb=new XSSFWorkbook(fc);
		 xs=wb.getSheet(sheetName);
		 row=xs.getLastRowNum();
		
		wb.close();
		fc.close();
		
		return row;
		
	}
	public  int  getNoOfCols(String sheetName,int rowNo) throws IOException {
		 fc=new FileInputStream(path);
		 wb=new XSSFWorkbook(fc);
		 xs=wb.getSheet(sheetName);
		
		int col=xs.getRow(rowNo).getLastCellNum();
		wb.close();
		fc.close();
		
		return col;
		
	}
	
	public    String Read(String sheetName,int rowNo,int cellNo) throws IOException {
		 fc=new FileInputStream(path);
		 wb=new XSSFWorkbook(fc);
		 xs=wb.getSheet(sheetName);
		 row=xs.getLastRowNum();
		 col=xs.getRow(rowNo).getLastCellNum();
		
		String val;
		try {
				 val=xs.getRow(rowNo).getCell(cellNo).toString();
		}
		catch(Exception e) {
			val=" ";
		}
		
		wb.close();
		fc.close();
		return val;
	}
	
	public    void write(String sheetName,int rowNo,int cellNo, String data) throws IOException {
		 fc=new FileInputStream(path);
		 
		 fo=new FileOutputStream(path);
		 wb=new XSSFWorkbook(fc);
		 xs=wb.getSheet(sheetName);
		
		
		xs.getRow(rowNo).createCell(cellNo).setCellValue(data);
		wb.write(fo);
		wb.close();
		fc.close();
		fo.close();
		
	}
	
}
