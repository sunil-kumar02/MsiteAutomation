package com.snapdeal.qa.integration.utils;


import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.testng.ITestResult;
import org.testng.TestListenerAdapter;
import org.testng.collections.Lists;

public class ListenerForFailedTestcases extends TestListenerAdapter 

{
	 List<ITestResult> failedTests= Collections.synchronizedList(Lists.<ITestResult>newArrayList());
	@Override
	  public void onTestFailure(ITestResult tr) {
		failedTests.add(tr);
	  }
	

}
