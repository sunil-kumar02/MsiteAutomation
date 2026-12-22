package com.snapdeal.qa.integration.dataProvider;

import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Hashtable;

import org.testng.annotations.DataProvider;

import com.snapdeal.qa.integration.testcases.BaseTest;

public class BSDataProvider extends BaseTest {

//	@DataProvider(name = "bsData")
//	public Object[] getData() {
//		if (remoteBSClound) {
//			Object[] o = new Object[] { Arrays.asList(bsConfig) };
//			return o;
//		} else if (!remoteBSClound) {
//			String[] str = { "remoteServer" };
//			Object[] o = new Object[] { Arrays.asList(str) };
//			return o;
//		}
//		System.out.println("EXECUTION HAS BEEN FAILED RETURNING NULL");
//		return null;
//	}

//	
//	
//	  @DataProvider(name="dp") public static Object[][] getData(Method m) {
//	  
//	  String sheetName = m.getName(); System.out.println(sheetName);
//	  
//	  int rowNum = excel1.getRowCount(sheetName); int colNum =
//	  excel1.getColumnCount(sheetName);
//	  
//	  System.out.println(rowNum+"--------"+colNum); Object[][] data = new
//	  Object[rowNum - 1][colNum];
//	  
//	  for (int rows = 2; rows <= rowNum; rows++) {
//	  
//	  for (int cols = 0; cols < colNum; cols++) {
//	  
//	  data[rows - 2][cols] = excel1.getCellData(sheetName, cols, rows);
//	  
//	  }
//	  
//	  }
//	  
//	  return data;
//	  
//	  }
//	 

	@DataProvider(name = "dp")
	public Object[][] getData(Method m) {

		String sheetName = "Data";
		int rows = excel.getRowCount(sheetName);
		String testName = m.getName();
		int testCaseRowNum = 1;

		for (testCaseRowNum = 1; testCaseRowNum <= rows; testCaseRowNum++) {
			String testCaseName = excel.getCellData(sheetName, 0, testCaseRowNum);
			if (testCaseName.equalsIgnoreCase(testName))
				break;
		}

		int dataStartRowNum = testCaseRowNum + 2;
		int testRows = 0;
		while (!excel.getCellData(sheetName, 0, dataStartRowNum + testRows).equals("endOfTestData")) {
			testRows++;
		}
		int colStartColNum = testCaseRowNum + 1;
		int testCols = 0;
		while (!excel.getCellData(sheetName, testCols, colStartColNum).equals("")) {
			testCols++;
		}

		Object[][] data = new Object[testRows][1];
		boolean flag = false;
		int i = 0;
		for (int rNum = dataStartRowNum; rNum < (dataStartRowNum + testRows); rNum++) {
			Hashtable<String, String> table = new Hashtable<String, String>();
			// if(excel.getCellData(sheetName, 0, rNum).equals(System.getProperty("language")))
			if (vernacLanguageSelectionFromJenkins.contains(excel.getCellData(sheetName, 0, rNum))) {
				for (int cNum = 0; cNum < testCols; cNum++) {
					String colName = excel.getCellData(sheetName, cNum, colStartColNum);
					String testData = excel.getCellData(sheetName, cNum, rNum);
					table.put(colName, testData);

				}

				data[i][0] = table;
				i++;
			}
		}
		return data;
	}
}
