package com.snapdeal.qa.integration.utils;

import com.snapdeal.qa.integration.pages.BasePage;
import org.openqa.selenium.WebDriver;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class HelperBrokenLinks extends BasePage {
	
	private WebDriver driver; 
	private String urlToLoad;
	public static HashMap<String,HashMap<String,Integer>> 
									brokenLinkCaseDetail = new HashMap<String,HashMap<String,Integer>>();

	public HelperBrokenLinks(WebDriver par_driver, String par_url)
	{
		driver = par_driver;
		urlToLoad = par_url;
	}
	

	/**
	 * Need to move below method from here to some utils.
	 * @parampageName
	 * @return 
	 */
	public boolean 	brokenLinks(String pageURL, String useCaseName)
	{
		driver.get(urlToLoad+pageURL);

		HashMap<String, List<String>>  linksDetailedStatus = VerifyURLRespCode.validateAvailableLinks(driver);
		statusBrokenLinkForCustomTable(linksDetailedStatus,useCaseName);
		try {
			System.out.println("broken links counting done.....");
			Thread.sleep(3000);
		} catch (InterruptedException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		for(String linkType : linksDetailedStatus.keySet())
		{
			try {
				fn_logger_info("Total Number of "+linkType+" :: "+linksDetailedStatus.get(linkType).size());
				if (linkType.equalsIgnoreCase("Broken_Links")) {
					for (String url : linksDetailedStatus.get(linkType)) {
						fn_logger_info(">> " + url);
					}
				}
			}
			catch (NullPointerException e){
				System.out.println("Null "+e);
			}
		}


		
		if(linksDetailedStatus.containsKey("Broken_Links"))
		{
			int temp = linksDetailedStatus.get("Broken_Links").size();
			if(temp!=0)
			{
				return false;
			}
			
		}
		try {
			System.out.println("going for sleep Ashu!!!");
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return true;
	
		
	}

	
	/**
	 * @author kumar.ankush
	 * Below method is created just to put values of page wise link status in Hashmap
	 * @param map
	 * @param useCaseName
	 */
	public void statusBrokenLinkForCustomTable(HashMap<String,List<String>> map , String useCaseName)
	{
		HashMap<String,Integer> temp = new HashMap<String,Integer>();
		
		for(String s : map.keySet())
		{
			temp.put(s, map.get(s).size());
		}
		brokenLinkCaseDetail.put(useCaseName, temp);

	}



	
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
					+ "<th>Total Page Not Found Links</th>" 
					+ "<th>Total Broken Links</th></tr>");
			
			if (brokenLinkCaseDetail.size() > 0) 
			{
				for (String suiteName : brokenLinkCaseDetail.keySet()) 
				{
					HashMap<String,Integer> suite = brokenLinkCaseDetail.get(suiteName);
					
					bw.write("<tr align=left>"
							+ "<td bgcolor=#D6EAF8 align=center><b>" + suiteName + "</b></td>"
							+ "<td align=center>" + suite.get("Available_Links") + "</td>"
							+ "<td align=center>" + suite.get("Valid_Links") + "</td>"
						+ "<td align=center>" + suite.get("Page Not Found Links") + "</td>"   
							+ "<td align=center>" + suite.get("Broken_Links") + "</td>"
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
	
	/*
	 * @author vikas.kumar10
	 */
	public boolean brokenLinksForSession(String useCaseName)
	{

		HashMap<String, List<String>>  linksDetailedStatus = VerifyURLRespCode.validateAvailableLinksForSession(driver);
		
		statusBrokenLinkForCustomTable(linksDetailedStatus,useCaseName);
		
		for(String linkType : linksDetailedStatus.keySet())
		{
			fn_logger_info("Total Number of "+linkType+" :: "+linksDetailedStatus.get(linkType).size());
			
			if(linkType.equalsIgnoreCase("Broken_Links"))
			{
				for(String url : linksDetailedStatus.get(linkType))
				{
					fn_logger_info(">>>>>>>>>>>>>>>>> "+url);
					System.out.println();
				}
			}
		}
		
		
		
		return true;
		
	}
	
	
	
	/*
	 * @author vikas.kumar10
	 * @updated By:- ashuvendra.patwa
	 */
	public void getDataFromNetworkRequest() throws InterruptedException
	{

		Map<String,String>getData=VerifyURLRespCode.tracking(driver);
		Set<String> sortData=getData.keySet();
		for(String networkData:sortData)
		{
			fn_logger_info("URL with Response *******"+networkData+"ResponseStatusCode--->"+getData.get(networkData));
			System.out.println();
		}
		
	}
	
	
	
	

	
}
