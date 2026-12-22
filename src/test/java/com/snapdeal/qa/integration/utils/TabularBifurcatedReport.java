package com.snapdeal.qa.integration.utils;

import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import com.snapdeal.qa.integration.testcases.BaseTest;

public class TabularBifurcatedReport {

	private static String colour="";


	public static void main(String[] args) {
		
		callMeRoughMethod();
		
	}
	
	/**
	 * BELOW IS ROUGHLY CREATED METHOD
	 */
	public static void callMeRoughMethod() 
	{
		HashMap<String , HashMap<String, Integer>> mapFinal = new HashMap<String,HashMap<String,Integer>>();
		
		HashMap<String,Integer> tempmap1 = new HashMap<String,Integer>();
		tempmap1.put("PASS", 4);
		tempmap1.put("FAIL", 6);
		
		HashMap<String,Integer> tempmap2 = new HashMap<String,Integer>();
		tempmap2.put("PASS", 9);
		tempmap2.put("FAIL", 4);
		
		HashMap<String,Integer> tempmap3 = new HashMap<String,Integer>();
		tempmap3.put("PASS", 10);
		tempmap3.put("FAIL", 1);
		
		HashMap<String,Integer> tempmap4 = new HashMap<String,Integer>();
		tempmap4.put("PASS", 17);
		tempmap4.put("FAIL", 17);
		
		mapFinal.put("ABCDEFGHIJKLAOEN",tempmap1);
		mapFinal.put("ABCDEFGHIJZAOWNEFJFVKBCHJNLKNADXHVBJHBEN",tempmap2);
		mapFinal.put("KADVHDBSKJNDNSDNSYVDEDBEYVCUYVCSIHKLM",tempmap3);
		mapFinal.put("EFG",tempmap4);
		
		createCustomReportTable(mapFinal);
	}
	
	/**
	 * @author kumar.ankush
	 * Below method is used to create custom table for report mail body.
	 * Table will be consists of class name and its respective number of failed and passed cases.
	 * @param suiteWiseResult
	 */
	public static void createCustomReportTable(HashMap<String, HashMap<String, Integer>> suiteWiseResult) 
	{
		int totalTests = 0;
		int totalPass = 0;
		int totalFails = 0;
		int passpercentage=0;
		int failpercentage=0;
		List<String> list= BaseTest.failedTestCases;

		try 
		{
			File file = new File("./Report/suiteResultTable.html");
			FileWriter f = new FileWriter(file, false);
			BufferedWriter bw = new BufferedWriter(f);

			bw.write("<html>");
			bw.write("<h4 align=left>SUMMARISED TEST REPORT </h4>");
			bw.write("<body>");



			bw.write("<table border=1 CELLPADDING=2 CELLSPACING=1 align=left>"
					+ "<tr bgcolor=#D6EAF8 ><th align=center>Test Class Name</th>"
					+ "<th>Total</th>"
					+ "<th>Passed</th>"
					+ "<th>Failures</th>"
					+ "<th>Pass % </th>"
					+ "<th>Fail % </th>"
					+ "</tr>");

			if (suiteWiseResult.size() > 0) 
			{
				for (String suiteName : suiteWiseResult.keySet()) 
				{
					HashMap<String,Integer> suite = suiteWiseResult.get(suiteName);
					
					if(suite.containsKey("PASS"))
					{
						totalPass  = totalPass + suite.get("PASS");
					}
					
					if(suite.containsKey("FAIL"))
					{
						totalFails = totalFails + suite.get("FAIL");
					}
				
					totalTests = totalPass + totalFails;
					
					int tempPass,tempFail,temptotal;
					
					if(!(suite.get("PASS")==null))
					{
						tempPass = suite.get("PASS");
					}else 
					{
						tempPass = 0;
					}
					
					if(!(suite.get("FAIL")==null))
					{
						tempFail = suite.get("FAIL");
					}
					else
					{
						tempFail = 0;
					}

					temptotal = tempPass+tempFail;

					passpercentage=new CommonOperations().calculatePercent(tempPass,tempFail);
					System.out.println("Pass Percentage :: " +passpercentage);
					
					failpercentage=totalFails;
					System.out.println("Fail Percentage :: " +failpercentage);
					
					BaseTest.setpasspercentage(passpercentage);
					BaseTest.setpasspercentage(failpercentage);



					colour=setColor(passpercentage);
					
					bw.write("<tr align=left>"
							+ "<td bgcolor=#D6EAF8 align=center><b>" + suiteName + "</b></td>"
							+ "<td bgcolor='"+colour+"' align=center>" + temptotal + "</td>"
							+ "<td bgcolor='"+colour+"' align=center>" + tempPass + "</td>"
							+ "<td bgcolor='"+colour+"' align=center>" + tempFail + "</td>"
							+ "<td bgcolor='"+colour+"'align=center>" + new CommonOperations().calculatePercent(tempPass,tempFail) + "</td>"
							+ "<td bgcolor='"+colour+"'align=center>" + new CommonOperations().calculatePercent(tempFail,tempPass) + "</td>"
							+ "</tr>");
				}
				
				bw.write("<tr bgcolor=#D6EAF8 align=center><td>"
						+ "<b align=center> Total </d></td>"
						+ "<td align=center>" + totalTests + "</td>"
						+ "<td align=center>" + totalPass + "</td>"
						+ "<td align=center>" + totalFails +"</td>"
						+ "<td align=center>" + new CommonOperations().calculatePercent(totalPass,totalFails)+ "%" +"</td>"
						+ "<td align=center>" + new CommonOperations().calculatePercent(totalFails,totalPass)+ "%" +"</td></tr>");

				bw.write("</TABLE>");
			}

			bw.write("<br>");
			bw.write("<br>");
			bw.write("<br>");
			bw.write("<br>");
			bw.write("<br>");
			bw.write("<br>");
			bw.write("<br>");
			bw.write("<br>");
			bw.write("<br>");

			bw.write("<br>");bw.write("<br>");bw.write("<br>");bw.write("<br>");bw.write("<br>");
			bw.write("<br>");bw.write("<br>");bw.write("<br>");bw.write("<br>");bw.write("<br>");bw.write("<br>");bw.write("<br>");bw.write("<br>");bw.write("<br>");


			bw.write("</table>");
			bw.write("<h4 align=left>Failed TESTCASE REPORT </h4>");
			bw.write("<body>");
			bw.write("<table border=1 CELLPADDING=2 CELLSPACING=1 align=left>"
					+ "<tr bgcolor=#D6EAF8 ><th align=center>S.No</th>"
					+ "<th align=center>Failed Test Case Name</th>"
					+ "</tr>");

			int i=1;
			for (String failedTestCase : list) {
				bw.write("<tr bgcolor=#fb9189 align=left>"
						+ "<td align=center>" + i++ + "</td>"
						+ "<td align=center>" + failedTestCase + "</td>"
						+ "</tr>");
			}
			bw.write("</table>");
			bw.write("</body>");
			bw.write("</html>");

			bw.close();
			f.close();
			
			System.out.println("SUCCESSFULLY CREATED REPORT IN TABULAR FORMAT.");

		} catch (Exception e) {
			System.out.println("EXCEPTION OCCRUED :: "+e);
			e.printStackTrace();
		}
	}
	
	
	//Below Custom table is specically designed for the Broken Links
	public void createTableForBrokenLinks(HashMap<String,HashMap<String,Integer>> brokenLinkCaseDetail)
	{
		try 
		{
			File file = new File("./Report/suiteBrokenLinkStatusTable.html");
			FileWriter f = new FileWriter(file, false);
			BufferedWriter bw = new BufferedWriter(f);

			bw.write("<html>");
			bw.write("<h4 align=left> Page-Wise Link Status</h4>");
			bw.write("<body>");

			bw.write("<table border=1 CELLPADDING=2 CELLSPACING=1 align=left>"
					+ "<tr bgcolor=#D6EAF8 ><th align=center>Page Name</th>"
					+ "<th>Total Available Links</th>"
					+ "<th>Total Valid Links</th>"
					+ "<th>Total Broken Links</th>"
					+ "<th>Page_Not_Found_Links</th>"
					+ "<th>Others</th></tr>");
			
			if (brokenLinkCaseDetail.size() > 0) 
			{
				for (String suiteName : brokenLinkCaseDetail.keySet()) 
				{
					HashMap<String,Integer> suite = brokenLinkCaseDetail.get(suiteName);
					
					bw.write("<tr align=left>"
							+ "<td bgcolor=#D6EAF8 align=center><b>" + suiteName + "</b></td>"
							+ "<td align=center>" + suite.get("Available_Links") + "</td>"
							+ "<td align=center>" + suite.get("Valid_Links") + "</td>"
							+ "<td align=center>" + suite.get("Broken_Links") + "</td>"
							+ "<td align=center>" + suite.get("Page_Not_Found_Links") + "</td>"
							+ "<td align=center>" + suite.get("Others") + "</td>"
							+ "</tr>");
				}
				
				bw.write("</TABLE>");
			}

			bw.write("</body>");
			bw.write("</html>");
			bw.close();
			f.close();
			
			System.out.println("SUCCESSFULLY CREATED REPORT IN TABULAR FORMAT SPECIFIED TO BROKEN LINKS.");

		} catch (Exception e) 
		{
			System.out.println("EXCEPTION OCCRUED :: "+e);
			e.printStackTrace();
		}
	}

	public static String setColor(int percentage){

        if(percentage==100){
        	colour ="#00fa2e";
		}
		else if(percentage <100 && percentage >60){
			colour ="#ffff36";
		}
		else{
			colour="#fa0000";
		}
		return colour;
	}
	public static void urlResponseData(List<String[]> list) throws IOException {
		File file = new File("./Report/UrlResponse.html");
		FileWriter f = new FileWriter(file, false);
		BufferedWriter bw = new BufferedWriter(f);

		bw.write("<html>");
		bw.write("<h4 align=left>Failed URL With Response Code</h4>");
		bw.write("<body>");

		bw.write("<table border=1 CELLPADDING=2 CELLSPACING=1 align=left>"
				+ "<tr bgcolor=#D6EAF8 ><th align=center>URL</th>"
				+ "<th>Response</th"+"<th></th></tr>");
		for (String[] values : list) {
			try {


				bw.write("<tr align=left>"
						+ "<td  align=center>" + values[0] + "</td><td align=center>" + values[1]+ "</td></tr>"
						+ "</tr>");

				System.out.println("SUCCESSFULLY CREATED URL Response Report!!!!");
			} catch (IOException e) {
				e.printStackTrace();
			}
		}bw.write("</TABLE>");
		bw.write("</body>");
		bw.write("</html>");
		bw.close();
		f.close();
			}
		}






