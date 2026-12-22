// Created BY kumud 

package com.snapdeal.qa.integration.testcases;

import java.util.HashMap;

import org.junit.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import com.snapdeal.qa.integration.pages.CheckOutPage;
import com.snapdeal.qa.integration.pages.ExpressCheckoutFrame;
import com.snapdeal.qa.integration.pages.HomePage;
import com.snapdeal.qa.integration.pages.LoginPage;
import com.snapdeal.qa.integration.pages.NewAddressPage;
import com.snapdeal.qa.integration.pages.PdpPage;
import com.snapdeal.qa.integration.utils.GetTCDetails;
import com.snapdeal.qa.integration.utils.JavaCoreCall;
import com.snapdeal.qa.integration.utils.WaitUtil;

public class ExpressCheckoutTestCases extends BaseTest {

	PdpPage pdp;
	LoginPage lp;
	CheckOutPage cp;
	HomePage hp;
	ExpressCheckoutFrame obj_ExpressCheckoutFrame;
	NewAddressPage obj_NewAddressPage;

	@BeforeClass
	public void abc() {
		GetTCDetails.setCurrentClassName2(this.getClass().getSimpleName());
	}

	/*
	 * @author kumud.01 Updated by: kumar.ankush | Dated: 13-May-2020 This test
	 * needs to be improved
	 */
	@Test(enabled = false, description = "Validate Express checkout ", priority = 0)
	public void expCheckout() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "8005587158", false);
		pdp = new PdpPage(myThreaddriver.get(), "/kojie-san-skin-lightening-soap/667601199729");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		cp = new CheckOutPage(myThreaddriver.get());
		Assert.assertTrue(cp.verifypincode_api());

		pdp.click_BuyNow(false);

		Assert.assertTrue(cp.verifyExpressCheckoutOnCheckout());
	}

	/*
	 * @author vikas.kumar10 Updated by: kumar.ankush | Dated: 13-May-2020
	 */
	@Test(enabled = false, description = "Validation of Exoress checkout for Fmcg product ", priority = 0)
	public void expCOUPI() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "8005587158", false);

		cp = new CheckOutPage(myThreaddriver.get());
		hp = new HomePage(myThreaddriver.get());
		obj_ExpressCheckoutFrame = new ExpressCheckoutFrame(myThreaddriver.get());

		pdp = hp.clickFeed(5);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		String finalPrice = pdp.getProductDetailsAPI();

		pdp.click_BuyNow(false);

		Assert.assertTrue(cp.verifyExpressCheckoutOnCheckout());
		Assert.assertTrue(obj_ExpressCheckoutFrame.expChangePayMode() instanceof CheckOutPage);
		Assert.assertTrue(cp.payViaUPI());
		Assert.assertTrue(cp.enterUpi("coolpuneet5890@okicici"));
	}

	/**
	 * @author kumar.ankush
	 * @param o
	 * @throws Exception update by vinay.pawar 24/11/2020
	 */
	@Test(enabled = false, description = "Validate Express checkout ", priority = 0)
	public void expChangeAddAddress() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "8005587158", false);

		cp = new CheckOutPage(myThreaddriver.get());
		hp = new HomePage(myThreaddriver.get());
		obj_ExpressCheckoutFrame = new ExpressCheckoutFrame(myThreaddriver.get());

		pdp = hp.clickFeed(2);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		String finalPrice = pdp.getProductDetailsAPI();

		pdp.click_BuyNow(false);
		Assert.assertTrue(cp.verifyExpressCheckoutOnCheckout());

		obj_NewAddressPage = obj_ExpressCheckoutFrame.expChangeAddress();
		obj_NewAddressPage.changeAddressFlow();
		Assert.assertTrue(cp.payViaUPI());
		Assert.assertTrue(cp.enterUpi("coolpuneet5890@okicici"));
	}

	/*
	 * @author vikas.kumar10 Updated by: kumar.ankush | Dated: 13-May-2020
	 */
	@Test(enabled = false, description = "Validate Express checkout ", priority = 0)
	public void expCONetBanking() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "akki4668@gmail.com", "snap@123", false);

		obj_ExpressCheckoutFrame = new ExpressCheckoutFrame(myThreaddriver.get());
		hp = new HomePage(myThreaddriver.get());

		pdp = hp.clickFeed(1);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		String finalPrice = pdp.getProductDetailsAPI();

		pdp.click_BuyNow(false);
		cp = obj_ExpressCheckoutFrame.expChangePayMode();

		Assert.assertTrue(cp.verifyExpressCheckoutOnCheckout());
		Assert.assertTrue(cp.enterNetBanking2Details(myThreaddriver.get()));
	}

	/**
	 * @author kumar.ankush
	 * @param o
	 * @throws Exception This test case need to be improved. Need to apply
	 *                   assertions update by vinay.pawar 24/11/2020
	 */
	@Test(enabled = false, description = "Validate Express checkout details vs Checkout page", priority = 0)
	public void expCOvsBigCO() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "akki4668@gmail.com", "snap@123", false);

		obj_ExpressCheckoutFrame = new ExpressCheckoutFrame(myThreaddriver.get());
		hp = new HomePage(myThreaddriver.get());

		pdp = hp.clickFeed(3);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		String finalPrice = pdp.getProductDetailsAPI();

		pdp.click_BuyNow(false);

		HashMap<String, String> fe_xpressCODetail = obj_ExpressCheckoutFrame.fetchFEExp();
		cp = obj_ExpressCheckoutFrame.expChangePayMode();
		fn_logger_info("successfully landed on Checkout page");
		fn_logger_info("Order Details on xpress co modal :: " + fe_xpressCODetail);

		HashMap<String, String> fe_coPage = cp.feCOPDetailsVsExpCODetails();
		fn_logger_info("Order Details on cop :: " + fe_coPage);

		Assert.assertTrue(fe_xpressCODetail.get("productName").equalsIgnoreCase(fe_coPage.get("productName")));
	}

	/**
	 * @author kumar.ankush
	 * @param o
	 * @throws Exception update by vinay.pawar 24/11/2020
	 */
	@Test(enabled = false, description = "Xpress CO, address list page, save & contnure. Production bug ", priority = 0)
	public void expChangeAddressSaveContinue() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "akki4668@gmail.com", "snap@123", false);

		cp = new CheckOutPage(myThreaddriver.get());
		hp = new HomePage(myThreaddriver.get());
		obj_ExpressCheckoutFrame = new ExpressCheckoutFrame(myThreaddriver.get());

		pdp = hp.clickFeed(2);
		pdp = new PdpPage(myThreaddriver.get(), "/kojie-san-skin-lightening-soap/667601199729");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		String finalPrice = pdp.getProductDetailsAPI();

		pdp.click_BuyNow(false);
		Assert.assertTrue(cp.verifyExpressCheckoutOnCheckout());

		obj_NewAddressPage = obj_ExpressCheckoutFrame.expChangeAddress();

		WaitUtil.selAndJSClick(myThreaddriver.get(), obj_NewAddressPage.getBtn_AddList_Conitnue(), 4);

		Assert.assertTrue(cp.enterNetBanking2Details(myThreaddriver.get()));
	}

}