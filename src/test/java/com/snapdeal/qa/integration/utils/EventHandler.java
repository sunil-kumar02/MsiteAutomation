package com.snapdeal.qa.integration.utils;

import java.util.ArrayList;
import java.util.HashMap;

import org.json.JSONArray;
import org.json.JSONObject;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.logging.LogEntry;
import org.openqa.selenium.logging.LogType;

public class EventHandler {
	
	private static WebDriver driver = null;
	
	public EventHandler(WebDriver driver) {
		this.driver=driver;
	}
	
	
	
	public Object getEventData(String key,boolean requestType,String eventName) throws InterruptedException 
	{
		Thread.sleep(2000);

		for (LogEntry entry : driver.manage().logs().get(LogType.PERFORMANCE).getAll()) 
	    {
   			JSONObject jsonObject = new JSONObject(entry.getMessage().toString());
			if(jsonObject.getJSONObject("message").get("method").equals("Network.requestWillBeSent"))
			{
				jsonObject = jsonObject.getJSONObject("message").getJSONObject("params").getJSONObject("request");
				
				String api_URL = (jsonObject.get("url")).toString();
				String temp_api_URL = api_URL.substring(api_URL.lastIndexOf("/")+1,api_URL.length());
						
			    if(temp_api_URL.equals(key) && (jsonObject.get("method").equals("POST")) )
			    {
			    	String tempStr = jsonObject.get("postData").toString();
			    	
					if(tempStr.contains("\"eventName\":\""+eventName+"\""))
					{
						return 	jsonObject.get("postData");	
					}
			    }
			 }
	    }return null;

	}




}