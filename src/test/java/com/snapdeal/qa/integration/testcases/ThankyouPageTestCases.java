package com.snapdeal.qa.integration.testcases;

import static org.testng.Assert.assertTrue;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Optional;
import org.testng.annotations.Test;

import com.snapdeal.qa.integration.pages.HomePage;
import com.snapdeal.qa.integration.pages.LoginPage;
import com.snapdeal.qa.integration.pages.MyAccountPage;
import com.snapdeal.qa.integration.pages.MyOrdersPage;
import com.snapdeal.qa.integration.pages.MyWishListPage;
import com.snapdeal.qa.integration.pages.ThankyouPage;
import com.snapdeal.qa.integration.utils.GetTCDetails;
import com.snapdeal.qa.integration.utils.JavaCoreCall;

public class ThankyouPageTestCases extends BaseTest {

	HomePage hp;
	WebDriver driver1 = null;
	LoginPage login = null;
	ThankyouPage obj_ty=null;
	MyAccountPage obj_myAccount = null;
	MyOrdersPage obj_MyOrdersPage = null;
	MyWishListPage obj_MyWishListPage = null;
	ThankyouPage ty;

	/**
	 * @author kumar.ankush Basically used to pass current test class name in
	 *         Beforemethod of BaseTest or in configuration
	 */
	@BeforeClass
	public void abc() {
		GetTCDetails.setCurrentClassName2(this.getClass().getSimpleName());
	}

	/**
	 * @author puneet.kapoor
	 */

	@Test(enabled = true, description = "Validate Order Details and Trust Pay widget on Thank you page")

	public void tyValidateTrustpay(@Optional("") Object o) throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		login = new LoginPage(myThreaddriver.get(), baseURL + "signin");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		obj_myAccount = login.loginUsingEmailAndPassword(myThreaddriver.get(), "",
				"snap@123",false);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		myThreaddriver.get().navigate().to(
				"https://m.snapdeal.com/purchaseMobileComplete?order=35280390917&amount=310&code=ff40993ebe692b800db2bdc99db8203f&amf=310");
		fn_logger_info("Thank you page opened successfully");

		ThankyouPage ty = new ThankyouPage(myThreaddriver.get());
		
//		obj_ty = ty.validatePurchaseComplete(myThreaddriver.get());
//		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
//		fn_logger_info("Api Verified succesfully");
		
		Assert.assertTrue(ty.getDivTyOrderDetails().isDisplayed());
		fn_logger_info("Order Details loaded successfully on Thank You Page");

		Assert.assertTrue(ty.getDivTyOrderTrustpay().isDisplayed());
		fn_logger_info("TrustPay Widget loaded successfully on Thank You Page");
		
		Assert.assertTrue(ty.getdivTimeline().isDisplayed());
		fn_logger_info("Timeline Widget loaded successfully on Thank You Page");
		
		Assert.assertTrue(ty.getdivAmount().isDisplayed());
		fn_logger_info("Amount Div loaded successfully on Thank You Page");
	
		Assert.assertTrue(ty.getbtnMyOrders().isDisplayed());
		fn_logger_info("My Orders Button loaded successfully on Thank You Page");
		
		Assert.assertTrue(ty.getaddressTuple().isDisplayed());
		fn_logger_info("Address Tuple loaded successfully on Thank You Page");
		
		Assert.assertTrue(ty.getinfoTuple().isDisplayed());
		fn_logger_info("Info Tuple loaded successfully on Thank You Page");
		
		Assert.assertTrue(ty.getbtnOrderDetails().isDisplayed());
		fn_logger_info("Order Details Button loaded successfully on Thank You Page");
		
		Assert.assertTrue(ty.getdivFooter().isDisplayed());
		fn_logger_info("Footer loaded successfully on Thank You Page");
		
		Assert.assertTrue(ty.getdivTyFeed().isDisplayed());
		fn_logger_info("Thank you page feed loaded successfully on Thank You Page");
		
		


		
		
		
		
		
	}
}
