package freecrm.util;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import com.google.common.io.Files;

import freecrmBase.freecrmBase;

public class utils extends freecrmBase {

	public utils() throws IOException {
		super();
	}
	
	
	public static void takeSnapshots(String name) throws IOException {

		File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		Files.copy(srcFile, new File("C:\\Users\\RaghadAlabdali\\eclipse-workspace\\MyFirstProject\\Snapshots\\"+ name +".png"));
		
	}
	
public static Object[][] getDataFromExcel(String sheetName) throws IOException {
		
		File file = new File("C:\\Users\\RaghadAlabdali\\Desktop\\freecrmtestdata.xlsx");
		FileInputStream fis = new FileInputStream(file);
		
		XSSFWorkbook workbook = new XSSFWorkbook(fis);
		Sheet sheet = workbook.getSheet(sheetName);
		
		int rows = sheet.getLastRowNum();
		int columns = sheet.getRow(0).getLastCellNum();
		
		Object data[][] = new Object[rows][columns];
		
		for(int i=0 ; i<rows ; i++) {
			for (int k = 0 ; k<columns ; k++) {
				data[i][k] = sheet.getRow(i).getCell(k).toString();
			}
		}
		
		return data;	
		
	}


}
