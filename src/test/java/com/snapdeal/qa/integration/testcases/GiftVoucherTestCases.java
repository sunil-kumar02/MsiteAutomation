package com.snapdeal.qa.integration.testcases;

import static org.testng.Assert.assertTrue;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.snapdeal.qa.integration.pages.HomePage;
import com.snapdeal.qa.integration.pages.LoginPage;
import com.snapdeal.qa.integration.pages.MyAccountPage;
import com.snapdeal.qa.integration.pages.PdpPage;
import com.snapdeal.qa.integration.utils.GetTCDetails;
import com.snapdeal.qa.integration.utils.JavaCoreCall;

public class GiftVoucherTestCases extends BaseTest{

	PdpPage pdp;
	HomePage hp;
	WebDriver driver;
	WebDriver driver1 = null;

	
	/**
	 * @author kumar.ankush
	 * Basically used to pass current test class name in Beforemethod  of BaseTest or in configuration
	 */
	@BeforeClass
	public void abc() {
		GetTCDetails.setCurrentClassName2(this.getClass().getSimpleName());
	}
	
	@Test(dataProvider="recipientData")
	public void testGiftVocucher(String name,String email) throws Exception
	{
		 hp = new HomePage(myThreaddriver.get(),baseURL);
		methodName = new Object() {}.getClass().getEnclosingMethod().getName();
		
		GetTCDetails.setMethodName(methodName,this.getClass().getSimpleName());
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		
		pdp =new PdpPage(myThreaddriver.get());
		
		pdp.popupClose();
		pdp.checkScratchCardWindow();
		
		LoginPage login = null;
		Object obj = hp.clickMyAccount();
		
		if (obj instanceof LoginPage && obj != null) 
		{
			login = (LoginPage) obj;
			MyAccountPage myaccount = login.loginUsingEmailAndPassword(myThreaddriver.get(), "web.blast2@gmail.com", "snap@890",false);
		}
		
		myThreaddriver.get().navigate().to(baseURL+"product"+"/google-egift-card-500/624060408416");
		pdp.clickbuyNow();		
		
	    pdp.valRecipientDetails(name,email);
   
	}
	
	@DataProvider(name="recipientData")
	public Object[][] passData()
	{
		Object  data[][]=new Object[4][2];
		
		data[0][0]="";
		data[0][1]="devesh.sharma.com";
		
		data[1][0]="Devesh Sharma";
		data[1][1]="devesh.snapdeal.com";
		
		data[2][0]="";
		data[2][1]="devesh.sharma01.in@snapdeal.com";
		
		data[3][0]="devesh sharma";
		data[3][1]="deveshsharma@gmail.com";
				
		return data;
	
	}	
	}
	
