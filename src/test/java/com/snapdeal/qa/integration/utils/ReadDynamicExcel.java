package com.snapdeal.qa.integration.utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadDynamicExcel {

	
public static Object[][] readExcel(String filePath, int sheetIndex) throws IOException{
		
		File f = new File(filePath);
		InputStream fis = new FileInputStream(f);

		Workbook workbook = new XSSFWorkbook(fis);
	    Sheet sh = workbook.getSheetAt(sheetIndex);

		int lastRow = sh.getLastRowNum();
		int lastCol =sh.getRow(0).getLastCellNum();
		System.out.println("lastRow & lastCol :: "+  lastRow+" & " +lastCol);
		
		Row row ;
		DataFormatter formatter = new DataFormatter();

		Object dataValue ;
		Object[][] dataValueObject = new Object[lastRow][lastCol];

		for(int i = 1 ; i <= lastRow ; i++){
			for (int j = 0; j < lastCol; j++) {
			 dataValue = formatter.formatCellValue(sh.getRow(i).getCell(j));
			 dataValueObject[i-1][j] = dataValue;
	        }
		}
		
		System.out.println("SUCCESSFULLY READ THE DATA FROM EXCEL");
		
		return dataValueObject;
		
	}
	
}
