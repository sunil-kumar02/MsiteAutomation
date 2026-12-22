package com.snapdeal.qa.integration.testcases.api;

import static com.jayway.restassured.RestAssured.given;
import static org.testng.Assert.assertTrue;

import java.util.HashMap;

import org.testng.annotations.Test;

import com.jayway.restassured.response.Response;

public class HomePageApiTestcases {

	String success = "success";
	String SUCCESS = "SUCCESS";

	@Test(priority = 1)
	public void checkHomePageWidgetStructure() throws Exception {

		String baseURI = "https://mobileapi.snapdeal.com/service/get/personalization/v3/getWidgetStructure";

		HashMap<String, String> requestHeader = new HashMap<String, String>();
		HashMap<String, String> queryParameters = new HashMap<String, String>();

		requestHeader.put("clientID", "WAP");
		requestHeader.put("os", "android");
		requestHeader.put("v", "6.1.2");
		requestHeader.put("u", "153933959848013169");

		queryParameters.put("pageName", "tabbedHome");
		queryParameters.put("responseProtocol", "PROTOCOL_JSON");
		queryParameters.put("requestProtocol", "PROTOCOL_JSON");
		queryParameters.put("emailId", "web.blast2%40gmail.com");
		queryParameters.put("cookieId", "153933959848013169");

		Response response = given().headers(requestHeader).queryParams(queryParameters).get(baseURI);
		String responseText = response.asString();
		System.out.println("responseText:" + responseText);

		if (responseText.contains(SUCCESS) || (responseText.contains(success)))
			assertTrue(true);
		else
			assertTrue(false);
	}
}
