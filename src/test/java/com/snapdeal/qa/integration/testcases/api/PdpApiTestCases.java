package com.snapdeal.qa.integration.testcases.api;

import static com.jayway.restassured.RestAssured.given;
import static org.testng.Assert.assertNotNull;
import static org.testng.Assert.assertTrue;

import java.util.*;

import org.apache.http.util.EntityUtils;
import org.json.JSONArray;
import org.json.JSONObject;
import org.junit.Assert;
import org.testng.annotations.Test;

import com.jayway.restassured.response.Response;

public class PdpApiTestCases {

    String xc = "eyJwcyI6eyJzcF9pbmNsIjoidHJ1ZSJ9fQ==";
    String successMessage = "NBA responded successfully";

	@Test(priority = 0, enabled = false)
	public void checkPdpWidgetStructure() throws Exception {

        String[] pogId = { "638817747512", "219723", "640453311783", "642963211719", "631370987206", "685085489266",
                "624188194321", "639512079712", "651369899147", "632141793837" };
        double rand = Math.random();
        int randPogIdIndex = (int) (pogId.length * rand);

        String baseURI = "https://mobileapi.snapdeal.com/service/get/personalization/v2/getWidgetStructure";

        HashMap<String, String> requestHeader = new HashMap<String, String>();
        HashMap<String, String> queryParameters = new HashMap<String, String>();

        requestHeader.put("clientID", "WAP");
        requestHeader.put("os", "android");
        requestHeader.put("v", "6.1.2");
        requestHeader.put("emailId", "web.blast2@gmail.com");
        requestHeader.put("u", "153933959848013169");

        queryParameters.put("pogId", pogId[randPogIdIndex]);
        queryParameters.put("pageName", "tabbedHome");
        queryParameters.put("responseProtocol", "PROTOCOL_JSON");
        queryParameters.put("requestProtocol", "PROTOCOL_JSON");
        queryParameters.put("cookieId", "153933959848013169");

        Response response = given().headers(requestHeader).queryParams(queryParameters).get(baseURI);
        String responseText = response.asString();
        System.out.println("responseText:" + responseText);

        if (responseText.contains(successMessage))
            assertTrue(true);
        else
            assertTrue(false);
    }
    @Test(enabled = true)
    public void getDataFromProductDetails() {
        Response response = null;
        String[] pogId = { "638817747512", "640453311783", "642963211719", "631370987206",
                "624188194321", "651369899147", "632141793837","650764748641","645096471181","640147769787"};
        HashMap<String, String> globalNudgeDTO = new HashMap<String, String>();
        //HashMap<String, String> global = new HashMap<String, String>();
        HashMap<String, String> socialNudgeDTOV2 = new HashMap<String, String>();
        String productDetails = "https://mobileapi.snapdeal.com/service/get/product/getProductDetails";
        for (String pogs: pogId) {
            try {
                String osVersion="", os="", clientID = "WAP";
                response = given().when()
                        .headers("Content-Type", "application/json", "Host", "mobileapi.snapdeal.com", "os", os,
                                "v", osVersion, "email", "bhanu.joshi@snapdeal.com", "xc",
                                "bnVsbA==", "xg", "bnVsbHx8MTU0MjM2Njg3MDYwOA==", "deviceID",
                                "E6902A2F-4FFA-4AF3-96C7-CE153939B14C", "clientID", clientID)
                        .queryParams("productId", pogs, "supc","",
                                "sellerCode", "", "pincode",
                                "110020").get(productDetails);

                if (response.jsonPath().get("successful").toString().equals("true") && response.getStatusCode() == 200) {
                    globalNudgeDTO = response.jsonPath().get("globalNudgeDTO");
                    socialNudgeDTOV2 = response.jsonPath().get("socialNudgeDTOV2");
                }
                for (Map.Entry<String,String> globalnudges : globalNudgeDTO.entrySet()) {
                    System.out.println(globalnudges.getKey());
                    assertNotNull(globalnudges.getKey());
                    assertNotNull(globalnudges.getValue());
                }
                for (Map.Entry<String,String> socialnudges : socialNudgeDTOV2.entrySet()) {
                    System.out.println(socialnudges.getKey());
                    assertNotNull(socialnudges.getKey());
                    assertNotNull(socialnudges.getValue());
                }
            } catch (Exception e) {
                e.printStackTrace();
                Assert.fail("Nudges aren't displayed");

            }
        }

    }

	
	@Test(priority=1 , enabled=false)
	public HashMap<String,Object> getProductDetails(Object pogId)
	{
		String baseURI = "https://m.snapdeal.com/service/get/product/getProductDetails";

		HashMap<String, String> requestHeader = new HashMap<String, String>();
		HashMap<String, String> queryParameters = new HashMap<String, String>();

		requestHeader.put("responseProtocol", "PROTOCOL_JSON");
		requestHeader.put("requestProtocol", "PROTOCOL_JSON");
		requestHeader.put("apiKey", "snapdeal");

		queryParameters.put("productId", pogId.toString());

		Response response = given().headers(requestHeader).queryParams(queryParameters).get(baseURI);
		
		JSONObject responseBodyJSON = new JSONObject(response.asString());
	
		HashMap<String,Object> pdp_ProductData =  new HashMap<String,Object>();
		
		pdp_ProductData.put("Catalog ID :",responseBodyJSON.getJSONObject("productDetailsSRO").get("catalogId"));
		pdp_ProductData.put("Vendor Code :",responseBodyJSON.getJSONObject("productDetailsSRO").get("vendorCode"));
		pdp_ProductData.put("Vendor Display Name :",responseBodyJSON.getJSONObject("productDetailsSRO").get("vendorDisplayName"));
		pdp_ProductData.put("Default SUPC :",responseBodyJSON.getJSONObject("productDetailsSRO").get("defaultSupc"));
		pdp_ProductData.put("Selling Price :",responseBodyJSON.getJSONObject("productDetailsSRO").get("sellingPrice"));
		pdp_ProductData.put("POG ID :",responseBodyJSON.getJSONObject("productDetailsSRO").get("basePogId"));
		pdp_ProductData.put("Title :",responseBodyJSON.getJSONObject("productDetailsSRO").get("pname"));
		
		return pdp_ProductData;
		
	}
	
	@Test(priority = 2, enabled=true)
	public void getSearchResult()
	{
		String baseURI = "https://m.snapdeal.com/service/get/search/v3/getSearchResults";

		HashMap<String, String> requestHeader = new HashMap<String, String>();
		HashMap<String, String> queryParameters = new HashMap<String, String>();

		requestHeader.put("clientID", "WAP");
		requestHeader.put("h2", "true");
		//requestHeader.put("u", "155793187152082451");

		queryParameters.put("responseProtocol", "PROTOCOL_JSON");
		queryParameters.put("requestProtocol", "PROTOCOL_JSON");
		queryParameters.put("apiKey","snapdeal");
		queryParameters.put("keyword", "shoes");
		
		queryParameters.put("categoryXPath", "ALL");
		queryParameters.put("start", "0");
		queryParameters.put("number","12");
		queryParameters.put("sortBy", "rlvncy");
		
		queryParameters.put("sdId", "155802036095963919");
		
		queryParameters.put("pagetype", "slp");
		queryParameters.put("response_type","search_ad");
		queryParameters.put("fetchGuides", "true");
		
		queryParameters.put("slotId", "sd-cr-search-0-12");
		queryParameters.put("slotName", "24");
		queryParameters.put("siteId","102");
		queryParameters.put("websiteId", "2");
		
		queryParameters.put("publisherId", "1");
		queryParameters.put("serveAds", "true");
		queryParameters.put("showSimilarAds","false");
		
		Response pdp_response = given().headers(requestHeader).queryParams(queryParameters).get(baseURI);
		
		JSONObject responseBodyJSON = null;
		JSONArray responseBodyArray = null;
		
		responseBodyJSON = new JSONObject(pdp_response.asString());
		responseBodyArray = responseBodyJSON.getJSONObject("searchResultDTOMobile").getJSONArray("catalogSearchDTOMobile");
		
		//Below Map will store and hold product details as an object
		HashMap<String, Object> srchPage_mapProductDetails = new HashMap<String, Object>();
		for(int i = 0 ; i < responseBodyArray.length() ; i++)
		{
			srchPage_mapProductDetails.put("product"+i,responseBodyArray.getJSONObject(i));
		}
		
		//****************************************************************************************//
		//Below Map will store and hold product details which required to map on PDP
		HashMap<String , HashMap<String,Object>> srchPage_ProductData = new HashMap<String , HashMap<String,Object>>();
		
		HashMap<String,Object> srchPage_data2Map ;
		
		//srchPage_mapProductDetails.size() 
		for(int i = 0 ; i < srchPage_mapProductDetails.size() ; i++)
		{
			srchPage_data2Map = new HashMap<String,Object>();
			
			JSONObject prodDetails = new JSONObject((srchPage_mapProductDetails.get("product"+i)).toString());	
			
			srchPage_data2Map.put("Title :", prodDetails.get("title"));
			srchPage_data2Map.put("Vendor Display Name :", prodDetails.getJSONObject("vendorDTO").get("vendorDisplayName"));
			srchPage_data2Map.put("Vendor Code :", prodDetails.getJSONObject("vendorDTO").get("vendorCode"));
			srchPage_data2Map.put("Selling Price :", prodDetails.getJSONObject("vendorDTO").get("sellingPrice"));
			srchPage_data2Map.put("POG ID :", prodDetails.get("id"));
			srchPage_data2Map.put("Default SUPC :", prodDetails.get("defaultSupc"));
			srchPage_data2Map.put("Catalog ID :", prodDetails.get("catalogId"));
			
			HashMap<String,Object> pdp_ProductData = getProductDetails(prodDetails.get("id"));
			
			//Below we need to add or implement logger as well
			if(pdp_ProductData.equals(srchPage_data2Map))
			{
				Assert.assertTrue(true);
//				fn_logger_info("PRODUCT DETAILS ON SRP :: "+srchPage_data2Map);
//				fn_logger_info("PRODUCT DETAILS ON PDP :: "+pdp_ProductData);
			}
			else if (!pdp_ProductData.equals(srchPage_data2Map))
			{
				System.out.println("PPD ::: "+pdp_ProductData+"\n"+"SRP ::: "+srchPage_data2Map);
				Assert.assertTrue(false);
//				fn_logger_info("PRODUCT DETAILS ON SRP :: "+srchPage_data2Map);
//				fn_logger_info("PRODUCT DETAILS ON PDP :: "+pdp_ProductData);

			}
//			srchPage_ProductData.put("Product"+i, srchPage_data2Map);
		}
		
	}
	
	
}
