package com.snapdeal.qa.integration.testcases;

import static org.testng.Assert.assertTrue;

import com.snapdeal.qa.integration.pages.*;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;

import com.snapdeal.qa.integration.pages.*;
import com.snapdeal.qa.integration.utils.GetTCDetails;
import com.snapdeal.qa.integration.utils.JavaCoreCall;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.lang.reflect.GenericArrayType;

public class WorkFlowTestCases extends BaseTest {

	HomePage hp;
	PdpPage pdp;
	LoginPage lp;
	CheckOutPage cp;
	NewAddressPage np;
	boolean shouldWeEditAddress=false;
	WebDriver driver1 = null;
	
	/**
	 * @author kumar.ankush
	 * Basically used to pass current test class name in Beforemethod  of BaseTest or in configuration
	 */
	@BeforeClass
	public void abc() {
		GetTCDetails.setCurrentClassName2(this.getClass().getSimpleName());
	}

	@Test(enabled = false, description = "Need to update test case description.", priority=0)
	public void editAlreadySavedAddressBuyflow() throws Exception {
		methodName = new Object() {}.getClass().getEnclosingMethod().getName();		
    	
		GetTCDetails.setMethodName(methodName,this.getClass().getSimpleName());

		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "8005587158", false);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		hp = new HomePage(myThreaddriver.get());
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		shouldWeEditAddress=true;
		pdp = hp.clickFeed(3);
		pdp.attributeSelection();
		Assert.assertTrue(pdp.BuyFlow(true));
	}
	
	@Test(enabled = false, description = "Need to update test case description.", priority=1)
	public void homePageFeedBuyFlow() throws Exception {
		methodName = new Object() {}.getClass().getEnclosingMethod().getName();		
    	
		GetTCDetails.setMethodName(methodName,this.getClass().getSimpleName());
		
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "8005587158", false);
		
		hp = new HomePage(myThreaddriver.get());
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		
		pdp =hp.clickFeed(2);
		pdp.attributeSelection();
		pdp.setShouldOrderBePlaced(true);
		assertTrue(pdp.checkHomePageFeedBuyFlow(true));
	}

	@Test(enabled = true,description = "Verifying My order page is opening or not",priority = 1)
	public void myorderpage() throws InterruptedException {
		methodName = new Object() {}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName,this.getClass().getSimpleName());

		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "9560434732", false);

		cp = new CheckOutPage(myThreaddriver.get());
		cp.myorderpage();
	}

	@Test(enabled = true, description = "Verifying Suborder Page",priority = 2)
	public void suborderpage() throws InterruptedException {
		methodName = new Object() {}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName,this.getClass().getSimpleName());

		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "9560434732", false);

		hp = new HomePage(myThreaddriver.get());

		cp = new CheckOutPage(myThreaddriver.get());
		cp.suborderpage();
	}
	
}