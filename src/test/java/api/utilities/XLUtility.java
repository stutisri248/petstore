package api.utilities;

import java.io.*;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class XLUtility {
	
	public FileInputStream fi;
	public FileOutputStream fo;
	public XSSFWorkbook workbook;
	public XSSFCell cell;
	public XSSFRow row;
	public XSSFCellStyle cellstyle;
	public XSSFSheet sheet;
	String path;

	public XLUtility(String path) {
		this.path = path;
		
	}
	public int getRowCount(String sheetName) throws IOException {
		fi = new FileInputStream(path);
		workbook = new XSSFWorkbook(fi);
		sheet = workbook.getSheet(sheetName);
		int row = sheet.getLastRowNum();
		workbook.close();
		fi.close();
		return row;
	}
	public int getCellCount(String sheetName,int rownum) throws IOException {
		fi = new FileInputStream(path);
		workbook = new XSSFWorkbook(fi);
		sheet = workbook.getSheet(sheetName);
		row = sheet.getRow(rownum);
		int cellcount = row.getLastCellNum();
		workbook.close();
		fi.close();
		return cellcount;
	}
	public String getcellData(String sheetName, int rownum, int colnum) throws IOException {
		// TODO Auto-generated method stub
		fi = new FileInputStream(path);
		workbook = new XSSFWorkbook(fi);
		sheet = workbook.getSheet(sheetName);
		row = sheet.getRow(rownum);
		cell = row.getCell(colnum);
		String data;
		DataFormatter df = new DataFormatter();
		try {
			data = df.formatCellValue(cell);
		} catch (Exception e) {
			data ="";
		}
	return data;
	}
}
