package com.snapdeal.qa.integration.testcases;

import java.io.IOException;
import java.util.HashMap;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.snapdeal.qa.integration.pages.BuyFlow;
import com.snapdeal.qa.integration.pages.CheckOutPage;
import com.snapdeal.qa.integration.pages.HomePage;
import com.snapdeal.qa.integration.pages.LoginPage;
import com.snapdeal.qa.integration.pages.NewAddressPage;
import com.snapdeal.qa.integration.utils.GetTCDetails;
import com.snapdeal.qa.integration.utils.ReadDynamicExcel;
import com.snapdeal.qa.integration.utils.WaitUtil;

public class ForcePlaceOrder extends BaseTest{
	
	HomePage hp;
    LoginPage lp ;
    
    String coURL = "https://msitepreprod.snapdeal.com/checkout/review/quickBuy?";
    String catalogId = null;
    String supc = null;
    String vendorCode = null;
    String finalUrl = null;
    String tempOrderID=null;
    
    
    CheckOutPage cp;
    NewAddressPage np;
    WebDriver driver1 = null;
    BuyFlow obj_BuyFlow ; 
   
    HashMap<String,String> mapOrderID = new HashMap<String,String>();
    
   
    @Test(dataProvider="multi",enabled=true, priority=2, description="Verify Checkout functionality using COD",invocationCount=1)
   	public void FORCEcheckOutViaCOD(String catalogId, String vendorCode , String supc) throws Exception{

		finalUrl = coURL+"catalogId="+ catalogId+"&supc="+supc+"&vendorCode="+vendorCode
					+"&q=1&redirectUrl=product%2Fmorphe-eye-shadow-pressed-powder%2F675754233863";
		
		methodName = new Object() {}.getClass().getEnclosingMethod().getName();
   		GetTCDetails.setMethodName(methodName,this.getClass().getSimpleName());
   	
   		myThreaddriver.get().get(finalUrl);
   		fn_logger_info("Redirrecting to :: "+ finalUrl);

   		Assert.assertTrue(WaitUtil.urlToChange(myThreaddriver.get(), 2, "signin"));
   		
   		lp = new LoginPage(myThreaddriver.get());
   		cp = lp.FORCElogin("deepak.bhumca11@gmail.com","snap@123");
   		Assert.assertTrue(cp.FORCECOD(myThreaddriver.get()));
   		
   		tempOrderID = cp.FORCEgetOrderID();
   		
   		mapOrderID.put(supc,tempOrderID);
   	}
	
	
	
	@DataProvider(name="multi",parallel=true)
	public Object[][] getData() throws IOException{
		return ReadDynamicExcel.readExcel(".//TestData/Data2.xlsx",0);
	} 
	
	@AfterClass
	public void showOrderID() {
		System.out.println("mapOrderID :::::::::::::::::::::::::::: "+mapOrderID);
	}
	
	
	

	
	
	
	
}
