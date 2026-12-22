package com.snapdeal.qa.integration.utils;

import java.util.HashMap;

import com.snapdeal.qa.integration.testcases.BaseTest;
import com.snapdeal.qa.integration.testcases.CartTestCases;



public class GetTCDetails {
	
	 static String setMethodName2;
	 static String setClassName2;
	 static String baseURL2;
	 static String reportSubject;
	 static String reportRecipientList;
	 static String apiToMock;
	 static String mockedResponse;
	 
	 
	 private static Class<?> CurrentClassName;
	 private static String CurrentClassName2;
	 
	 static HashMap<String , String> systemDetails;
	 public static HashMap<String,HashMap<String,Integer>> testSuiteResult = new HashMap<String,HashMap<String,Integer>>();
	 public static HashMap<String,Integer> classLevelResult ;	//= new HashMap<String,Integer>();
	 
	 
	 public static void setReportRecipientList(String reportRecipientList2)
	 {
		 reportRecipientList=reportRecipientList2;
	 }
	 
	 public static String getReportRecipientList()
	 {
		 return reportRecipientList;
	 }
	 
	 
	 
	public static void setMethodName(String methodName, String className)
	{
		
		setMethodName2=methodName;
		setClassName2=className;
	}
	
	public static String getMethodName()
	{
		return setMethodName2;
	}
	
	public static String getClassName()
	{
		return setClassName2;
	}
	
	public static String getReportSubject()
	{
		return reportSubject;
	}
	
	
	
	public static void setbaseURL(String str)
	{
		baseURL2=str;
	}
	
	public static String getbaseURL()
	{
		
		return baseURL2;
	}

	
	
	public static void setsystemDetails(HashMap<String,String> map)
	{
		systemDetails=map;
	}
	
	public static void setReportSubject(String str)
	{
		if (BaseTest.remoteBSClound) {		
		reportSubject=str+" | BS |";
		}
		else {
			reportSubject=str;
		}
	}
	
	public static HashMap<String,String> getsystemDetails()
	{
		return systemDetails;
	}

	/**
	 * @author kumar.ankush
	 * @param : it will be the state of testcase (i.e either FAIL or PASS)
	 * Below logic will store all pass and failed cases in map where key in the map will be against class name
	 * and against each class name it will again hold map where in map it futher hold number of failed and passed cases.
	 */
	public void updateCaseStateInMap(String caseState)
	{
		if(testSuiteResult.containsKey(GetTCDetails.getClassName()))
		{
			HashMap<String,Integer> tempMap = testSuiteResult.get(GetTCDetails.getClassName());
			
			if(tempMap.containsKey(caseState))
			{
				tempMap.put(caseState, tempMap.get(caseState)+1);
			}
			else
			{
				tempMap.put(caseState,1);
			}
			
			testSuiteResult.put(GetTCDetails.getClassName(),tempMap);
			
		}else
		{
			classLevelResult = new HashMap<String,Integer>();
			classLevelResult.put(caseState,1);
			testSuiteResult.put(GetTCDetails.getClassName(), classLevelResult);
		}
	}


	/**
	 * @author kumar.ankush
	 * Used to hold current test class name
	 * @return
	 */
//Object o = Class.forName(className).newInstance(); 

	public static Class<?> getCurrentClassName() {
		return CurrentClassName;
	}

	public static void setCurrentClassName(Class<?> class1) {
		CurrentClassName = class1;
	}
	
	
	public static String getCurrentClassName2() {
		return CurrentClassName2;
	}

	public static void setCurrentClassName2(String class1) {
		CurrentClassName2 = class1;
	}

	public static String getMockedResponse() {
		return mockedResponse;
	}

	public static void setMockedResponse(String mockedResponse) {
		GetTCDetails.mockedResponse = mockedResponse;
	}

	public static String getApiToMock() {
		return apiToMock;
	}

	public static void setApiToMock(String apiToMock) {
		GetTCDetails.apiToMock = apiToMock;
	}
	
	
	
	
	
}
