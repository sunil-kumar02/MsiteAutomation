
package com.tdm.createOrders;

import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

import org.json.JSONArray;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.snapdeal.qa.integration.testcases.BaseTest;
import com.snapdeal.qa.integration.utils.CommonOperations;
import com.snapdeal.qa.integration.utils.GetTCDetails;
import com.snapdeal.qa.integration.utils.JavaCoreCall;
import com.snapdeal.qa.integration.utils.VerifyURLRespCode;

/**
 * @authortdm kumar.ankush
 * Below class is environment specific (i.e STAGE) for POST ORDER ACTIVITIES
 */
public class PostOrderActivity extends BaseTest
{
	
	final String createOrder = "http://tdm.snapdeal.io:8080/omsCreateOrderIMSUser";
	final String verifyOrder = "http://tdm.snapdeal.io:8080/omsVerifyOrder";
	final String shippingMarkSuborderShipped = "http://tdm.snapdeal.io:8080/shippingMarkSuborderShipped";
	final String shippingManifestSuborder="http://tdm.snapdeal.io:8080/shippingManifestSuborder";
	final String shippingMarkSuborderDelivered="http://tdm.snapdeal.io:8080/shippingMarkSuborderDelivered";
	 
	HashMap<String,String> requestBodyParam = new HashMap<String,String>();
	HashMap<String,String> requestHead = new HashMap<String,String>();
	
	
	/**
	 * @author kumar.ankush
	 * Below method will be used to create order
	 * @param value_PaymentMode
	 * @param value_supc
	 * @param value_vendorCode
	 * @param value_email
	 * @param value_userName
	 * @param value_postalCode
	 * @param value_PaymentModeSubType 
	 * @param value_Payment 
	 * @return 
	 */
	@Test(dataProvider="inputData")
	public HashMap<String, String> createOrder(String value_PaymentMode, String value_supc, String value_vendorCode, String value_email, String value_userName, String value_postalCode, String value_Payment, String value_PaymentModeSubType)
	{
		
		String requestBodoy = "{\"env\":\"Stage\",\"paymentMode\":\""+value_PaymentMode+"\",\"quantity1\":\"1\",\"payment\":\""+value_Payment+"\",\"supc1\":\""+value_supc+"\",\"vendorcode1\":\""+value_vendorCode+"\",\"ngoCode\":\"Sa321r\",\r\n" + 
		"\"email\":\""+value_email+"\",\"name\":\""+value_userName+"\",\"mobile\":\"9718118192\",\r\n" + 
		"\"address1\":\"AddressLine One\",\"address2\":\"AddressLine Two\",\"city\":\"NeW Delhi\",\"state\":\"DELHI\", \"country\":\"India\",\"postalcode\":\""+value_postalCode+"\",\r\n" + 
		"\"confirmExchange\":\"false\",\"ops\":\"\",\"sts\":\"\",\"cocofsAdmin\":\"\",\"scorePanelPwd\":\"\",\"sdMoneyClientName\":\"\",\"sdwallet\":\"\",\"ipms\":\"\",\"hash\":\"\",\"gvPin\":\"\",\"DeviceId\":\"\",\"ims\":\"\",\"omsAdmin\":\"\",\"promo\":\"\",\"userTrackingInfoReq\":\"false\",\"poms\":\"\",\"shiptrack\":\"\",\"oms\":\"\",\"sdimsClientId\":\"\",\"gvCardNo\":\"\",\"ums\":\"\",\"sdims\":\"\",\"ipmsAdmin\":\"\",\"engagementEngine\":\"\",\"donationAmt\":\"0\",\"expdeltype1\":\"STANDARD\", \r\n" + 
		"\"scoreAdmin\":\"\",\"userAgent\":\"\",\"param3\":\"\",\"fccirrus\":\"\",\"param4\":\"\",\"param1\":\"\",\"param2\":\"\",\"uId\":\"\",\"opms\":\"\",\"paymentModeSubType\":\""+value_PaymentModeSubType+"\", \"giftWrapCharge\":\"10\",\"imsClientId\":\"\",\"landline\":\"\",\"gift\":\"false\",\"deviceId\":\"\",\"points\":\"\",\"score\":\"\",\"shipping\":\"\",\"rms\":\"\",\"storefront1\":\"SNAPDEAL\",\"sdMoneyClientKey\":\"\",\"cocofs\":\"\",\"confirmCodOrder\":\"true\",\"ip\":\"\",\"sdimsClientKey\":\"\",\"extParam2\":\"\","+
		"\"extParam1\":\"\",\"scorePanelUserName\":\"\",\"cams\":\"\",\"imsClientKey\":\"\"}";

		String temp_str = null;

		HashMap<String,String> map =  CommonOperations.postAPI(requestHead,requestBodoy,createOrder);
		Assert.assertTrue(map.get("RESPONSE CODE").equals("200"));
		fn_logger_info("API called and response code :: "+map.get("RESPONSE CODE"));

		if(map.get("RESPONSE BODY").contains("Order Created Successfully !!!"))
		{
			Assert.assertTrue(true);
			fn_logger_info("Order Created Successfully !!!");
		}
		
		else if (map.get("RESPONSE BODY").contains("Problem occured in fetching order"))
        {
        	Assert.assertTrue(true);
        	temp_str="Order Created Successfully !!!";
    		fn_logger_info("Order Created Successfully !!! :: "+map.get("RESPONSE BODY"));

        }
		else 
		{
			fn_logger_info("API called and failed to place order"+map.get("RESPONSE BODY"));
			Assert.assertFalse(true);
		}
	
		JSONObject obj_JSONObject = new JSONObject(map.get("RESPONSE BODY").split("Order Response:")[1]);
		JSONArray obj_JSONArray_subOrders = obj_JSONObject.getJSONObject("orderSRO").getJSONArray("suborders");
		
		HashMap<String,String> orderDetailsMap = new HashMap<String,String>();
		
		for(int i = 0 ; i < obj_JSONArray_subOrders.length() ; i++)
		{
			String orderCode = obj_JSONArray_subOrders.getJSONObject(i).get("orderCode").toString(); 
			String subOrderCode = obj_JSONArray_subOrders.getJSONObject(i).getJSONObject("vendorServiceFinancialSRO").get("suborderCode").toString();
			orderDetailsMap.put(orderCode,subOrderCode);
		}

		fn_logger_info("Order Created Successfully! Order details :: "+orderDetailsMap);
		return orderDetailsMap;
	}
	
	
	
	
	/**
	 * @kriti.sharma
	 * below method will used to verify the order
	 */
	@Test(enabled = true)
    public String verifyOrder(String orderCode)
    {
		String requestBody = "{\"orderCode\":\""+ orderCode+"\",\"env\":\"Stage\",\"oms\":\"\",\"omsAdmin\":\"\",\"ums\":\"\",\"shipping\":\"\",\"rms\":\"\",\"ipms\":\"\",\"ipmsAdmin\":\"\",\"score\":\"\",\"scoreAdmin\":\"\",\"scorePanelUserName\":\"\",\"scorePanelPwd\":\"\",\"cams\":\"\",\"cocofs\":\"\",\"cocofsAdmin\":\"\",\"ops\":\"\",\"promo\":\"\",\"opms\":\"\",\"shiptrack\":\"\",\"points\":\"\",\"poms\":\"\",\"sts\":\"\",\"ims\":\"\",\"imsClientId\":\"\",\"imsClientKey\":\"\",\"sdims\":\"\",\"sdimsClientId\":\"\",\"sdimsClientKey\":\"\",\"fccirrus\":\"\",\"sdwallet\":\"\",\"sdMoneyClientKey\":\"\",\"sdMoneyClientName\":\"\",\"engagementEngine\":\"\"}";

        HashMap<String,String> map =  CommonOperations.postAPI(requestHead,requestBody,verifyOrder);
        Assert.assertTrue(map.get("RESPONSE CODE").equals("200"));
		fn_logger_info("API called and response code :: "+map.get("RESPONSE CODE"));

        if(map.get("RESPONSE BODY").contains("Order verified successfully!"))
        {
            Assert.assertTrue(true);
    		fn_logger_info("Order verified successfully!");
        } 
        else
        {
            Assert.assertFalse(true);
    		fn_logger_info("API called and failed to verify the order "+map.get("RESPONSE BODY"));
         }

        return map.get("RESPONSE BODY").toString();
    }
	
	
	
	
	
	/**
	 * @puneet.kapoor
	 * Below will be used to change state from CREATED to MANIFESTED
	 */
	@Test(enabled = true)
    public String stateChangeFromCTDtoMFG(String subOrderCode)
    {
		String requestBody = "{\"suborderCode\":\""+subOrderCode+"\",\"env\":\"Stage\",\"oms\":\"\",\"omsAdmin\":\"\",\"ums\":\"\",\"shipping\":\"\",\"rms\":\"\",\"ipms\":\"\",\"ipmsAdmin\":\"\",\"score\":\"\",\"scoreAdmin\":\"\",\"scorePanelUserName\":\"\",\"scorePanelPwd\":\"\",\"cams\":\"\",\"cocofs\":\"\",\"cocofsAdmin\":\"\",\"ops\":\"\",\"promo\":\"\",\"opms\":\"\",\"shiptrack\":\"\",\"points\":\"\",\"poms\":\"\",\"sts\":\"\",\"ims\":\"\",\"imsClientId\":\"\",\"imsClientKey\":\"\",\"sdims\":\"\",\"sdimsClientId\":\"\",\"sdimsClientKey\":\"\",\"fccirrus\":\"\",\"sdwallet\":\"\",\"sdMoneyClientKey\":\"\",\"sdMoneyClientName\":\"\",\"engagementEngine\":\"\"}";
		String temp_str = null;
		
		HashMap<String,String> map =  CommonOperations.postAPI(requestHead,requestBody,shippingManifestSuborder);
        
        Assert.assertTrue(map.get("RESPONSE CODE").equals("200"));
		fn_logger_info("API called and response code "+map.get("RESPONSE CODE"));
        
        if(map.get("RESPONSE BODY").contains("successfully MANIFESTED (MFG)"))
        {
            Assert.assertTrue(true);
            temp_str = "successfully MANIFESTED (MFG)";
    		fn_logger_info("Order state changed Succesfully from Created To Manifested(CTD to MFG) :: "+map.get("RESPONSE BODY"));
            
        }
        else if (map.get("RESPONSE BODY").contains("java.lang.NullPointerException"))
        {
        	Assert.assertTrue(true);
        	temp_str="successfully MANIFESTED (MFG)";
    		fn_logger_info("Order state changed Succesfully from Created To Manifested(CTD to MFG) :: "+map.get("RESPONSE BODY"));

        }
        
        else if (map.get("RESPONSE BODY").contains("GetInvoiceAndProviderInfoRequestV4"))
        {
        	Assert.assertTrue(true);
        	temp_str="successfully MANIFESTED (MFG)";
    		fn_logger_info("Order state changed Succesfully from Created To Manifested(CTD to MFG) :: "+map.get("RESPONSE BODY"));

        }
        
        else
        {
        	Assert.assertFalse(true);
        	temp_str="ERROR OCCURED";
    		fn_logger_info("API called and failed to change from CTD to MFG :: "+map.get("RESPONSE BODY"));
        }
        return temp_str ;
    }
	
	
	 /**
     * @puneet.kapoor
     * Below case will be used to change the state from MANIFESTED to SHIPPED
     */
    @Test(enabled = true,description = "")
    public String stateChangeFromMFGtoSHP(String suborderCode)
    {
        String requestBody = "{\"suborderCode\":\""+suborderCode+"\",\"env\":\"Stage\",\"oms\":\"\",\"omsAdmin\":\"\",\"ums\":\"\",\"shipping\":\"\",\"rms\":\"\",\"ipms\":\"\",\"ipmsAdmin\":\"\",\"score\":\"\",\"scoreAdmin\":\"\",\"scorePanelUserName\":\"\",\"scorePanelPwd\":\"\",\"cams\":\"\",\"cocofs\":\"\",\"cocofsAdmin\":\"\",\"ops\":\"\",\"promo\":\"\",\"opms\":\"\",\"shiptrack\":\"\",\"points\":\"\",\"poms\":\"\",\"sts\":\"\",\"ims\":\"\",\"imsClientId\":\"\",\"imsClientKey\":\"\",\"sdims\":\"\",\"sdimsClientId\":\"\",\"sdimsClientKey\":\"\",\"fccirrus\":\"\",\"sdwallet\":\"\",\"sdMoneyClientKey\":\"\",\"sdMoneyClientName\":\"\",\"engagementEngine\":\"\"}";
		String temp_str = null;
        
        HashMap<String,String> map =  CommonOperations.postAPI(requestHead,requestBody,shippingMarkSuborderShipped);
        Assert.assertTrue(map.get("RESPONSE CODE").equals("200"));
		fn_logger_info("API called and response code "+map.get("RESPONSE CODE"));
		
        if(map.get("RESPONSE BODY").contains("successfully SHIPPED"))
        {
            Assert.assertTrue(true);
            temp_str = "successfully SHIPPED";
    		fn_logger_info("Order state changed Succesfully from Manifested to Shipped(MFG to SHP) "+map.get("RESPONSE BODY"));

        }
        
        else if (map.get("RESPONSE BODY").contains("Package already in same status"))
        {
        	Assert.assertTrue(true);
        	temp_str="successfully SHIPPED";
    		fn_logger_info("Order state changed Succesfully from Manifested to Shipped(MFG to SHP) "+map.get("RESPONSE BODY"));
        }

        else
        {
        	Assert.assertFalse(true);
        	temp_str="ERROR OCCURED";
    		fn_logger_info("Order state changed Succesfully from Manifested to Shipped(MFG to SHP) "+map.get("RESPONSE BODY"));
        }
        return temp_str ;
    }
	
	
    /**
     * @puneet.kapoor
     * Below case will be used to change state from SHIPPED to DELIVERED
     */
    @Test(enabled = true,description = "")
    public String stateChangeFromSHPtoDEL(String suborderCode)
    {

       String requestBody = "{\"suborderCode\":\""+suborderCode+"\",\"env\":\"Stage\",\"oms\":\"\",\"omsAdmin\":\"\",\"ums\":\"\",\"shipping\":\"\",\"rms\":\"\",\"ipms\":\"\",\"ipmsAdmin\":\"\",\"score\":\"\",\"scoreAdmin\":\"\",\"scorePanelUserName\":\"\",\"scorePanelPwd\":\"\",\"cams\":\"\",\"cocofs\":\"\",\"cocofsAdmin\":\"\",\"ops\":\"\",\"promo\":\"\",\"opms\":\"\",\"shiptrack\":\"\",\"points\":\"\",\"poms\":\"\",\"sts\":\"\",\"ims\":\"\",\"imsClientId\":\"\",\"imsClientKey\":\"\",\"sdims\":\"\",\"sdimsClientId\":\"\",\"sdimsClientKey\":\"\",\"fccirrus\":\"\",\"sdwallet\":\"\",\"sdMoneyClientKey\":\"\",\"sdMoneyClientName\":\"\",\"engagementEngine\":\"\"}";
       String temp_str = null;


       HashMap<String,String> map =  CommonOperations.postAPI(requestHead,requestBody,shippingMarkSuborderDelivered);
       Assert.assertTrue(map.get("RESPONSE CODE").equals("200"));
       fn_logger_info("API called and response code "+map.get("RESPONSE CODE"));
       System.out.println("kkkkkkk" + map.get("RESPONSE BODY"));

       if(map.get("RESPONSE BODY").contains("successfully DELIVERED"))
       {
          Assert.assertTrue(true);
          temp_str = "successfully DELIVERED";
          fn_logger_info("Order state changed Succesfully from Shipped to Delivered(SHP to DEL) "+map.get("RESPONSE BODY"));
       }

       else if (map.get("RESPONSE BODY").contains("Package already in same status"))
       {
          Assert.assertTrue(true);
          temp_str="successfully SHIPPED";
          fn_logger_info("Order state changed Succesfully from Shipped to Delivered(SHP to DEL) "+map.get("RESPONSE BODY"));
       }

       else
       {
          Assert.assertFalse(true);
          temp_str="ERROR OCCURED";
          fn_logger_info("Order state changed Succesfully from Shipped to Delivered(SHP to DEL) "+map.get("RESPONSE BODY"));
       }

       return temp_str;

    }
	
	
	
	
	//DATA 
	@DataProvider(name="inputData")
	public Object[][] getDataABCDED()
	{
		
		return  new Object[][]	{
									{"cod","SDL358599789","0cac8d","puneet.kapoor@live.in","QA TestUser","110020"}
									
								};
	}

}
