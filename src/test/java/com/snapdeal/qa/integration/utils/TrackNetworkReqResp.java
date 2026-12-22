package com.snapdeal.qa.integration.utils;

import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;

import org.json.JSONObject;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.logging.LogEntry;
import org.openqa.selenium.logging.LogType;

public class TrackNetworkReqResp {
	
	WebDriver driver;
	
	public TrackNetworkReqResp(WebDriver param_driver)
	{
		this.driver = param_driver;
	}
	
	
	public HashMap<String, String> tracking(String apiToTrack, String keyQueryParam, String requestType) throws InterruptedException
	{
		Thread.sleep(3000);
   		HashMap<String,String> api_ResponseBody = null;
   		
		for (LogEntry entry : driver.manage().logs().get(LogType.PERFORMANCE).getAll()) 
	    {
   			JSONObject jsonObject = new JSONObject(entry.getMessage().toString());
   			
			if(jsonObject.getJSONObject("message").get("method").equals("Network.requestWillBeSent"))
			{
				jsonObject = jsonObject.getJSONObject("message").getJSONObject("params").getJSONObject("request");
				
				String api_URL = (jsonObject.get("url")).toString();
				String temp_api_URL=null;
				
				if(apiToTrack.contains("/service/checkout/review-details/quickBuy")) {
					temp_api_URL = api_URL;
				}
				
				else if(!(apiToTrack.contains("/service/checkout/review-details/quickBuy"))) {
					temp_api_URL = api_URL.substring(api_URL.lastIndexOf("/")+1,api_URL.length());
				}
				
			    	if(temp_api_URL.contains(apiToTrack) && (jsonObject.get("method").equals("POST") || jsonObject.get("method").equals("GET")))
			    	{
			    		
			    		HashMap<String, String> api_header = CommonOperations.convertJSON2Map(jsonObject.getJSONObject("headers"));
			    	
			    		
			    		if(requestType.equalsIgnoreCase("POST"))
			    		{	
			    			try {
			    			api_ResponseBody = CommonOperations.postAPI(api_header , jsonObject.get("postData").toString(), api_URL);
			    			}
			    			catch(Exception E)
			    			{
				    			api_ResponseBody = CommonOperations.postAPI(api_header , "", api_URL);

			    			}
			    			}
			    		else if(requestType.equalsIgnoreCase("GET"))
			    		{
			    			api_ResponseBody = CommonOperations.getAPI(api_header , keyQueryParam, api_URL);
			    		}
			    	}
			  }
		}return api_ResponseBody;
	}
	
	
	
	public HashMap<String, String> tracking2(String apiToTrack, String keyQueryParam, String requestType) throws InterruptedException
	{
		Thread.sleep(4000);
   		HashMap<String,String> api_ResponseBody = null;
   		//return api_ResponseBody;
   		
    	try 
    	{

    		FileWriter writer = new FileWriter("./TestData/MyFile.txt", true);
   		
            for (LogEntry entry : driver.manage().logs().get(LogType.PERFORMANCE).getAll()) {
   			
            	writer.write(">>>>>>>>>>>>>>>> "+entry.getMessage().toString());   // write new line
            	writer.write("\r\n");   // write new line
            	writer.write("\r\n");   // write new line
            	
//            	JSONObject jsonObject = new JSONObject(entry.getMessage().toString());
//            	
//            	if(jsonObject.getJSONObject("message").get("method").equals("Network.requestWillBeSent"))
//            	{
//            		
//            	}
            }
            
            writer.write("Good Bye!");
            writer.close();
            
    	} catch (IOException e) {
    		System.out.println("IN EXCEPTIONS :: ");
    	}
    	return null;
	}
	
	
	/**
	 * @author kumar.ankush
	 * NEED TO MODIFY, CURRENTLY IT WILL ONLY WORK FOR CXE-EVENT 
	 * @param apiToTrack, keyQueryParam, requestType
	 * @return
	 * @throws InterruptedException
	 */
	public String outData(String apiToTrack, String keyQueryParam, String requestType) throws InterruptedException
	{
		Thread.sleep(3000);
   		HashMap<String,String> api_ResponseBody = null;
   		
		for (LogEntry entry : driver.manage().logs().get(LogType.PERFORMANCE).getAll()) 
	    {
   			JSONObject jsonObject = new JSONObject(entry.getMessage().toString());
   			
			if(jsonObject.getJSONObject("message").get("method").equals("Network.requestWillBeSent"))
			{
				jsonObject = jsonObject.getJSONObject("message").getJSONObject("params").getJSONObject("request");
				
				String api_URL = (jsonObject.get("url")).toString();
				String temp_api_URL = api_URL.substring(api_URL.lastIndexOf("/")+1,api_URL.length());
				
			    if(temp_api_URL.contains(apiToTrack) && (jsonObject.get("method").equals("POST") || jsonObject.get("method").equals("GET")))
			    {
			    	HashMap<String, String> api_header = CommonOperations.convertJSON2Map(jsonObject.getJSONObject("headers"));
			    	if(requestType.equalsIgnoreCase("POST"))
			    	{	
//			    		api_header.put("");
			    	}
			    	else if(requestType.equalsIgnoreCase("GET"))
			    	{
			    		if(apiToTrack.equalsIgnoreCase("getWidgetStructure"))
			    		{
//				    		api_header.put("");
			    			return tempMeth(apiToTrack,jsonObject.toString());
			    		}
			    		else 
			    		{
			    			
			    		}
			    		
			    	}
			    }
			  }
		}return null;
	}
	
	
	
	
	/**
	 * @author kumar.ankush
	 */
	public String tempMeth(String apiToTrack, String json) {
		
		JSONObject jsonObject = new JSONObject(json.toString());
		
		if((jsonObject.get("url")).toString().contains("hFeed")) 
		{
			return (jsonObject.get("url")).toString();
		}

		return null;
		
	}
	
	
	

}
