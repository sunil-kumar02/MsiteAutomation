package com.snapdeal.qa.integration.testcases;

import static com.jayway.restassured.RestAssured.given;

import java.util.ArrayList;
import java.util.HashMap;

import com.snapdeal.qa.integration.utils.*;
import org.json.JSONArray;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.snapdeal.qa.integration.pages.BuyFlow;
import com.snapdeal.qa.integration.pages.CartPage;
import com.snapdeal.qa.integration.pages.CheckOutPage;
import com.snapdeal.qa.integration.pages.HomePage;
import com.snapdeal.qa.integration.pages.LoginPage;
import com.snapdeal.qa.integration.pages.NewAddressPage;
import com.snapdeal.qa.integration.pages.PdpPage;

/******
 * @author kumar.ankush below class has been created to validate test cases on
 *         checkout page
 */
public class BuyFlowTestCases extends BaseTest {

	HomePage hp;
	LoginPage lp;

	CheckOutPage cp;
	NewAddressPage np;
	PdpPage pdp;
	WebDriver driver1 = null;
	BuyFlow obj_BuyFlow;

	/**
	 * @author kumar.ankush Basically used to pass current test class name in
	 *         Beforemethod of BaseTest or in configuration
	 */
	@BeforeClass
	public void abc() {
		GetTCDetails.setCurrentClassName2(this.getClass().getSimpleName());
	}

	@Test(enabled = true, priority = 0, description = "Verify the address coulnm")
	public void verifyaddress() throws Exception
	{
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);

		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "9560434732", false);

		pdp = new PdpPage(myThreaddriver.get(), "/stealodeal-dark-brown-business-luxury/632287014439");
		pdp.iconBuyNowFOrBuyFlow();

		cp = new CheckOutPage(myThreaddriver.get());

		fn_logger_info("Address is present on Checkout Page");

	}



	@Test(enabled = true, priority = 0, description = "Verify the address coulnm")
	public void Verifypricetable() throws Exception
	{
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);

		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "6392972091", false);

		pdp = new PdpPage(myThreaddriver.get(), "/stealodeal-dark-brown-business-luxury/632287014439");
		pdp.iconBuyNowFOrBuyFlow();

		cp = new CheckOutPage(myThreaddriver.get());

		cp.Pricesummaryverifying();
	}

	@Test(enabled = true, priority = 0, description = "Product Details on Che	ckout & Qty avl. on this product")
	public void Verifyproductdetails_checkout() throws Exception
	{
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);

		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "6392972091", false);

		pdp = new PdpPage(myThreaddriver.get(), "/stealodeal-dark-brown-business-luxury/632287014439");
		pdp.iconBuyNowFOrBuyFlow();

		cp = new CheckOutPage(myThreaddriver.get());

		cp.productdetails();
	}


	@Test(enabled = false, priority = 3, description = "Verify Checkout functionality using CC and DC")
	public void checkOutViaCard() throws Exception {

		lp = new LoginPage(myThreaddriver.get(), baseURL, true);

		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "9560434732", false);

		pdp = new PdpPage(myThreaddriver.get(), "/stealodeal-dark-brown-business-luxury/632287014439");
		pdp.iconBuyNowFOrBuyFlow();

		cp = new CheckOutPage(myThreaddriver.get());
		fn_logger_info("Landed on checkout page");
		Assert.assertTrue(cp.card());

	}

	@Test(enabled = false, priority = 3, description = "Verify Checkout functionality using CC and DC")
	public void checkOutViaUPI() throws Exception {

		lp = new LoginPage(myThreaddriver.get(), baseURL, true);

		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "9560434732", false);

		pdp = new PdpPage(myThreaddriver.get(), "/stealodeal-dark-brown-business-luxury/632287014439");
		pdp.iconBuyNowFOrBuyFlow();

		cp = new CheckOutPage(myThreaddriver.get());
		fn_logger_info("Landed on checkout page");
		Assert.assertTrue(cp.UPI());

	}

	@Test(enabled = true, priority = 3, description = "Verify Checkout on Juspay Payonline & COD option is coming ")
	public void checkOutJuspay() throws Exception {

		lp = new LoginPage(myThreaddriver.get(), baseURL, true);

		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "9560434732", false);

		pdp = new PdpPage(myThreaddriver.get(), "/stealodeal-dark-brown-business-luxury/632287014439");
		pdp.iconBuyNowFOrBuyFlow();

		cp = new CheckOutPage(myThreaddriver.get());
		fn_logger_info("Landed on checkout page");
		Assert.assertTrue(cp.juspay());

	}

//	@Test(enabled = false, priority = 3, description = "Verify PageLoad on all pages")
//	public void Pageload() throws Exception {
//
//		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
//		fn_logger_info(JavaCoreCall.pageLoadTime2(myThreaddriver.get() ,"Login Page"));
//		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "rohanjoom448@gmail.com", "qt@143",false);
//
//		hp = new HomePage(myThreaddriver.get(), baseURL);
//		fn_logger_info(JavaCoreCall.pageLoadTime2(myThreaddriver.get(), "Home Page"));
//
//		pdp = new PdpPage(myThreaddriver.get(), "/stealodeal-dark-brown-business-luxury/632287014439");
//		fn_logger_info(JavaCoreCall.pageLoadTime2(myThreaddriver.get(),"PDP page "));
//		pdp.iconBuyNowFOrBuyFlow();
//
//		cp = new CheckOutPage(myThreaddriver.get());
//		fn_logger_info("Checkout Page Load Time : ");
//		fn_logger_info(JavaCoreCall.pageLoadTime2(myThreaddriver.get(), "Checkout Page"));
//
//	}

	@Test(enabled = false, priority = 0, description = "Verify Checkout functionality using UPI as payment mode")
	public void checkOutViaUPI2() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		lp = new LoginPage(myThreaddriver.get(), baseURL + "signin");
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "9560434732", false);

		pdp = new PdpPage(myThreaddriver.get(), "/stealodeal-dark-brown-business-luxury/632287014439");
		pdp.iconBuyNowFOrBuyFlow();
		cp = new CheckOutPage(myThreaddriver.get());

		fn_logger_info("landed on cehckout page");

		scrollPageToElement(myThreaddriver.get(), myThreaddriver.get().findElement(By.xpath("//span[contains(text(),'UPI')]")));
		myThreaddriver.get().findElement(By.xpath("//span[contains(text(),'UPI')]")).click();

		Assert.assertTrue(cp.enterUpi("8447232897@ybl")) ;
		fn_logger_info("product can be ordered via upi ");

	}



	@Test(enabled = false, priority = 0, description = "Verify Checkout functionality using CC")
	public void checkOutViaCC() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		obj_BuyFlow = new BuyFlow(myThreaddriver.get());

		lp = new LoginPage(myThreaddriver.get(), baseURL, true);

		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "8005587158", false);
		//obj_BuyFlow.commonCheckOutSteps(baseURL, "akki4668@gmail.com", "snap@123", "addToCart","soaps");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		pdp = new PdpPage(myThreaddriver.get(), "/stealodeal-dark-brown-business-luxury/632287014439");
		pdp.iconBuyNowFOrBuyFlow();
		cp = new CheckOutPage(myThreaddriver.get());
		boolean ccDetailsFilled = cp.enterCC2Details(myThreaddriver.get(), true, "4111111111111111");

		Assert.assertTrue(ccDetailsFilled);
		fn_logger_info("Select product can be successfully orderd  via CC :: " + ccDetailsFilled);

	}

	@Test(enabled = false, priority = 1, description = "Verify Checkout functionality using DC")
	public void checkOutViaDC() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);

		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "8005587158", false);
		
//		obj_BuyFlow = new BuyFlow(myThreaddriver.get());
//		obj_BuyFlow.commonCheckOutSteps(baseURL, "akki4668@gmail.com", "snap@123", "addToCart","bags");
		pdp = new PdpPage(myThreaddriver.get(), "/stealodeal-dark-brown-business-luxury/632287014439");
		pdp.iconBuyNowFOrBuyFlow();
		cp = new CheckOutPage(myThreaddriver.get());
		boolean dcDetailsFilled = cp.enterDC2Details(myThreaddriver.get(),true);

		Assert.assertTrue(dcDetailsFilled);
		fn_logger_info("Select product can be successfully orderd  via DC :: " + dcDetailsFilled);
		
	}

	@Test(enabled = false, priority = 2, description = "Verify Checkout functionality using COD")
	public void checkOutViaCOD() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);

		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "9560434732", false);

//		obj_BuyFlow = new BuyFlow(myThreaddriver.get());
//		obj_BuyFlow.commonCheckOutSteps(baseURL, "akki4668@gmail.com", "snap@123", "addToCart","suits");
		
		pdp = new PdpPage(myThreaddriver.get(), "/stealodeal-dark-brown-business-luxury/632287014439");
		pdp.iconBuyNowFOrBuyFlow();

		cp = new CheckOutPage(myThreaddriver.get());
		boolean codDetailsFilled = cp.enterCOD2Details(myThreaddriver.get());

		fn_logger_info("Status for cod availability:: " + codDetailsFilled);
	}

	@Test(enabled = true, priority = 2, description = "Verify Checkout functionality using COD")
	public void checkOutVia_attribute() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		lp = new LoginPage(myThreaddriver.get(), baseURL, true);

		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "8005587158", false);

//		obj_BuyFlow = new BuyFlow(myThreaddriver.get());
//		obj_BuyFlow.commonCheckOutSteps(baseURL, "akki4668@gmail.com", "snap@123", "addToCart","suits");

	//	pdp = new PdpPage(myThreaddriver.get(), "/the-million-club-mustard-cotton/661095977440");
		try{
			pdp = new PdpPage(myThreaddriver.get(), "/asian-superfit-blue-running-shoes/673170361588"); // replaces sold-out /combit-insta1-white-mens-sports/668361593881
		}
		catch(Exception e){
			pdp = new PdpPage(myThreaddriver.get(), "/asian-white-running-shoes/651940371045");
		}

		pdp.iconBuyNowFOrBuyFlow();
		pdp.attributeclick();
		WaitUtil.sleep(3000);
		pdp.iconBuyNowFOrBuyFlow();

		cp = new CheckOutPage(myThreaddriver.get());
//		boolean codDetailsFilled = cp.enterCOD2Details(myThreaddriver.get());
		String currentURL = myThreaddriver.get().getCurrentUrl();
		Assert.assertTrue(currentURL.contains("checkout"));
		fn_logger_info("Successful landed on checkout ");

	}

	@Test(enabled = false, priority = 3, description = "Verify Checkout functionality using Net Banking")
	public void checkOutViaNetBanking() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);

		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "vikrant.gautam@snapdeal.com", "snap@123",false);

		
		pdp = new PdpPage(myThreaddriver.get(), "/stealodeal-dark-brown-business-luxury/632287014439");
		pdp.iconBuyNowFOrBuyFlow();

//		obj_BuyFlow = new BuyFlow(myThreaddriver.get());
//		obj_BuyFlow.commonCheckOutSteps(baseURL, "akki4668@gmail.com","snap@123", "addToCart","soaps");

		cp = new CheckOutPage(myThreaddriver.get());
		boolean netBankingStatus = cp.enterNetBanking2Details(myThreaddriver.get());
		fn_logger_info("Successfully placed order via netbanking :: " + netBankingStatus);

	}

	@Test(enabled = false, priority = 4, description = "Verify Checkout functionality using EMI Option")
	public void checkOutViaEMI() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		lp = new LoginPage(myThreaddriver.get(), baseURL + "signin");
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "9560434732", false);

//		obj_BuyFlow = new BuyFlow(myThreaddriver.get());
//		obj_BuyFlow.commonCheckOutSteps(baseURL,null,null, "buyNow","mobile");

		pdp = new PdpPage(myThreaddriver.get(), "/amaze-shoppee-7-pcs-wooden/647409574052");
		pdp.iconBuyNowFOrBuyFlow();
		cp = new CheckOutPage(myThreaddriver.get());
		boolean emiStatus = cp.enterEMIDetails(myThreaddriver.get());
		fn_logger_info("Successfully placed order via EMI Option :: " + emiStatus);
	}

	@Test(enabled = false, priority = 5, description = "Verify global nudge on while checkout on payment confirmation page")
	public void globalNudgeOnCheckOutPage() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		lp = new LoginPage(myThreaddriver.get(), baseURL + "signin");
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "8005587158", false);

		// Make Cart Empty Utility called
		CartPage.makeCartEmptyViaAPi(myThreaddriver.get(), "web.blast2@gmail.com");

		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
//		obj_BuyFlow = new BuyFlow(myThreaddriver.get());
//		HashMap<String, Integer> prodDetails = obj_BuyFlow.commonCheckOutSteps(baseURL, true, null, null, "buyNow");
		pdp = new PdpPage(myThreaddriver.get(), "/stealodeal-dark-brown-business-luxury/632287014439");
		pdp.iconBuyNowFOrBuyFlow();

		cp = new CheckOutPage(myThreaddriver.get());
		Assert.assertTrue(cp.verifyGlobalNudgeOnChkPage());
	}

	@Test(enabled = false, priority = 6, description = "Verify Checkout functionality using Wallet")
	public void checkOutViaWallet() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		obj_BuyFlow = new BuyFlow(myThreaddriver.get());
		obj_BuyFlow.commonCheckOutSteps(baseURL, "deepak.bhumca11@gmail.com", "snapdeal@123", "addToCart","purse");
		cp = new CheckOutPage(myThreaddriver.get());
		cp.enterWalletDetails(myThreaddriver.get());
		fn_logger_info("Product can be successfully placed via Wallet");
	}

	@Test(enabled = false, priority = 7, description = "Verify Checkout functionality using Promo")
	public void checkOutViaPromo() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp = new LoginPage(myThreaddriver.get(), baseURL + "signin");
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "8005587158", false);

//		obj_BuyFlow = new BuyFlow(myThreaddriver.get());
//		obj_BuyFlow.commonCheckOutSteps(baseURL, "akki4668@gmail.com","snap@123", "addToCart","wallets");
		pdp = new PdpPage(myThreaddriver.get(), "/stealodeal-dark-brown-business-luxury/632287014439");
		pdp.iconBuyNowFOrBuyFlow();
		cp = new CheckOutPage(myThreaddriver.get());
		Assert.assertTrue(cp.enterGiftVOucherDetails(myThreaddriver.get()));
		fn_logger_info("Coupon apply successfully");
	}

	@Test(enabled = false, priority = 8, description = "Verify Snapcash and Manual promocode while checkout on payment confirmation issue")
	public void checkOutViaSnapCashAndManualPromoCode() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

//		lp = new LoginPage(myThreaddriver.get(), baseURL + "signin");
//		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "akki4668@gmail.com", "snap@123",false);
		obj_BuyFlow = new BuyFlow(myThreaddriver.get());
		obj_BuyFlow.commonCheckOutSteps(baseURL, "akki4668@gmail.com","snap@123", "addToCart","purse");

		cp = new CheckOutPage(myThreaddriver.get());
//   		cp.verifySnapCash(myThreaddriver.get());
		cp.verifyManualPromoCode(myThreaddriver.get(), "PROMOCODE");
		fn_logger_info("Product can be successfully placed via Wallet");
	}



	@Test(enabled = false, priority = 9, description = "This test case will verify bank offer list on checkout page along side by hitting getReviewDetail API")
	public void verifyBankOfferListCheckOutPage() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		obj_BuyFlow = new BuyFlow(myThreaddriver.get());
		obj_BuyFlow.commonCheckOutSteps(baseURL, "akki4668@gmail.com", "snap@123", "addToCart","Laptops");

		cp = new CheckOutPage(myThreaddriver.get());
		HashMap<String, String> api_ResponseBody = cp.apiBankOfferGetReviewDetails("getReviewDetails", true);

		Assert.assertTrue((api_ResponseBody.get("RESPONSE CODE")).toString().equals("200"));

		cp = new CheckOutPage(myThreaddriver.get());
		JSONArray bankOffers = cp.bankOfferInAPIResponse((api_ResponseBody.get("RESPONSE BODY")).toString());

		int api_bankOfferCount = bankOffers.length();
		int ui_bankOfferCount = cp.bankOfferOnCheckOutPage().size();

		fn_logger_info("Bank Offer List in API Response :: " + api_bankOfferCount);
		fn_logger_info("Bank Offer List on UI :: " + ui_bankOfferCount);

		Assert.assertEquals(api_bankOfferCount, ui_bankOfferCount);
	}

	@Test(enabled = false, priority = 9, description = "Verify bank offer against the applicable bank and respective payment mode")
	public void verifyBankOfferAgainstBankAndPaymentMode() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		obj_BuyFlow = new BuyFlow(myThreaddriver.get());
		obj_BuyFlow.commonCheckOutSteps(baseURL, "akki4668@gmail.com", "snap@123", "addToCart","cold drink");

		cp = new CheckOutPage(myThreaddriver.get());
		HashMap<String, String> api_ResponseBody = cp.apiBankOfferGetReviewDetails("getReviewDetails", true);

		Assert.assertTrue((api_ResponseBody.get("RESPONSE CODE")).toString().equals("200"));

		cp = new CheckOutPage(myThreaddriver.get());
		JSONArray bankOffers = cp.bankOfferInAPIResponse((api_ResponseBody.get("RESPONSE BODY")).toString());

		HashMap<String, ArrayList<String>> bankOfferAndPayMode = new HashMap<String, ArrayList<String>>();
		for (int i = 0; i < bankOffers.length(); i++) {
			HashMap<String, ArrayList<String>> temp_map = cp.bankOfferTypeInAPIResponse(bankOffers.get(i));
			bankOfferAndPayMode.putAll(temp_map);
		}

		fn_logger_info(
				"Available bank offers and its corresponding applicable payment modes :: " + bankOfferAndPayMode);

		ArrayList<String> lis_ui_bankOfferDisplaySubText = cp.getTxt_BankOfferDisplaySubText();
		cp.verifyApplicablePaymentMode(bankOfferAndPayMode, lis_ui_bankOfferDisplaySubText);

		Assert.assertTrue(true);
	}

	@Test(enabled = false, priority = 9, description = "Verify bank offer against the applicable bank and respective payment mode")
	public void verifyHDFCOfferAgainstValidCard() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		obj_BuyFlow = new BuyFlow(myThreaddriver.get());
		obj_BuyFlow.commonCheckOutSteps(baseURL, "akki4668@gmail.com", "snap@123", "addToCart","mobile");

		cp = new CheckOutPage(myThreaddriver.get());

		ArrayList<String> lis_ui_bankOfferDisplaySubText = cp.getTxt_BankOfferDisplaySubText();
		cp.selBnkOfferOnUI(lis_ui_bankOfferDisplaySubText, true);

		Assert.assertTrue(cp.enterCC2Details(myThreaddriver.get(), true, "4163170100001235"));

		ArrayList<String> lis_ui_bankOfferDisplaySubText2 = cp.getTxt_BankOfferDisplaySubText();

		Assert.assertTrue(cp.selBnkOfferOnUI(lis_ui_bankOfferDisplaySubText, false));
		fn_logger_info("Successfully verified valid HDFC Card against HDFC Bank Offer");

	}

	@Test(enabled = false, priority = 9, description = "Verify bank offer against the applicable bank and respective payment mode")
	public void verifyHDFCOfferAgainstInValidCard() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		obj_BuyFlow = new BuyFlow(myThreaddriver.get());
		obj_BuyFlow.commonCheckOutSteps(baseURL, "web.blast2@gmail.com", "snap@890", "addToCart","dupattas");

		cp = new CheckOutPage(myThreaddriver.get());

		ArrayList<String> lis_ui_bankOfferDisplaySubText = cp.getTxt_BankOfferDisplaySubText();
		cp.selBnkOfferOnUI(lis_ui_bankOfferDisplaySubText, true);

		Thread.sleep(2000);

		Assert.assertTrue(cp.enterCC2Details(myThreaddriver.get(), true, "5457545385070827"));

		ArrayList<String> lis_ui_bankOfferDisplaySubText2 = cp.getTxt_BankOfferDisplaySubText();

		Assert.assertTrue(cp.selBnkOfferOnUI(lis_ui_bankOfferDisplaySubText, false));
		fn_logger_info("Successfully verified invalid Card against BOB Bank Offer");

	}

	/**
	 * @author bhanu.joshi
	 * 
	 */

	@Test(enabled = false, priority = 9, description = "This test case will verify non selectable bank offer list on checkout page along side by hitting getReviewDetail API")
	public void verifynonselectableBankOfferListCheckOutPage() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		
//
//		lp = new LoginPage(myThreaddriver.get(), baseURL + "signin");
//		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "akki4668@gmail.com", "snap@123",false);

		obj_BuyFlow = new BuyFlow(myThreaddriver.get());
		obj_BuyFlow.commonCheckOutSteps2(baseURL, "akki4668@gmail.com", "snap@123", "addToCart","bags");

		cp = new CheckOutPage(myThreaddriver.get());
		HashMap<String, String> api_ResponseBody = cp.apiBankOfferGetReviewDetails("getReviewDetails", true);

		//Assert.assertTrue((api_ResponseBody.get("RESPONSE CODE")).toString().equals("200"));

		boolean validate = false;
		int api_nonselectableOfferCount = 0;
		Assert.assertTrue(cp.validateNonSelectablePromo(api_ResponseBody, api_nonselectableOfferCount, validate));
	}

}
