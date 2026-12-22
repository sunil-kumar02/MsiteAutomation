package com.snapdeal.qa.integration.testcases;

import com.snapdeal.qa.integration.pages.*;
import com.snapdeal.qa.integration.pages.*;
import com.snapdeal.qa.integration.utils.GetTCDetails;
import com.snapdeal.qa.integration.utils.JavaCoreCall;
import com.snapdeal.qa.integration.utils.TrackNetworkReqResp;
import com.snapdeal.qa.integration.utils.WaitUtil;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static org.testng.Assert.assertTrue;

import java.util.HashMap;
import java.util.List;

/**
 * Created by anuragchauhan on 9/4/18.
 */
public class CheckoutPageTestCases extends BaseTest {
	HomePage hp;
	LoginPage lp;
	PdpPage pdp;
	CheckOutPage cp;
	MyAccountPage obj_myAccount;
	NewAddressPage nap;
	WebDriver driver1 = null;
	BuyFlow obj_BuyFlow;
	SearchPage srp;
	SRPPage srpPage;

	/**
	 * @author kumar.ankush Basically used to pass current test class name in
	 *         Beforemethod of BaseTest or in configuration
	 */
	@BeforeClass
	public void abc() {
		GetTCDetails.setCurrentClassName2(this.getClass().getSimpleName());
	}

	@Test(description = "Verify checkout page design", priority = 0, enabled = false)
	public void copCheckoutPageDesign()  throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		obj_BuyFlow = new BuyFlow(myThreaddriver.get());
		fn_logger_info("buy flow done....");
		obj_BuyFlow.commonCheckOutSteps2(baseURL, "akki4668@gmail.com", "snap@123", "buyNow","soap");
fn_logger_info("common checkoutsteps done......");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		cp = new CheckOutPage(myThreaddriver.get());

		Assert.assertTrue(cp.checkItemCartDetailsWrapperExists());
		fn_logger_info("clicking done");
		Assert.assertTrue(cp.checkPaymentModeExists());
		//Assert.assertTrue(cp.checkTrustPayExists());
	}

	@Test(description = "Verify the single field address on checkout", priority = 0, enabled = false)
	public void singlefieldaddress()  throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());


		obj_BuyFlow = new BuyFlow(myThreaddriver.get());
		fn_logger_info("buy flow done....");

		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "8058490604", false);
		//myThreaddriver.get().navigate().to("https://msiteapppreprod.snapdeal.com");
		pdp = new PdpPage(myThreaddriver.get(), "/stealodeal-dark-brown-business-luxury/632287014439");
		pdp.iconBuyNowFOrBuyFlow();
		myThreaddriver.get().navigate().to("https://msiteapppreprod.snapdeal.com/checkout/review/quickBuy?catalogId=686471106572&supc=SDL848391926&vendorCode=S8e59d&q=1&redirectUrl=product%2Fstealodeal-dark-brown-business-luxury%2F632287014439&pogId=632287014439");
		//String popuptext=myThreaddriver.get().switchTo().().getText();
		//System.out.println(popuptext);

		//myThreaddriver.get().findElement(By.xpath("//div[@class='pop-up-box-container']"));
		System.out.println("Enter pop box");
		Thread.sleep(5000);
		String s1=myThreaddriver.get().findElement(By.xpath("//div[@class='addr-loc-acc-text typography-heading0 typography-color-title' and text()= 'Allow Location Access']")).getText();
		System.out.println(s1);
		String s2=myThreaddriver.get().findElement(By.xpath("//div[@class='addr-loc-acc-msg typography-bodySemiBold typography-color-body' and text()='Allow Snapdeal to access the location. This will help us deliver to your address']")).getText();
		System.out.println(s2);
		String s3=myThreaddriver.get().findElement(By.xpath("//span[@class='sd-btn--main-content' and text()='Allow']")).getText();    // Allow
		System.out.println(s3);
		String s4=myThreaddriver.get().findElement(By.xpath("//span[@class=' typography-heading2 typography-color-body' and text()='Deny ']")).getText();
		System.out.println(s4);

		cp = new CheckOutPage(myThreaddriver.get());

		cp.singlefieldaddress(s1,s2,s3,s4);



	}

	@Test(description = "Verification of add new address functionality or addition of new address in case of there is no address", priority = 1, enabled = false)
	public void copAddNewAddress() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "prashant.kumar03@snapdeal.com", "snap@123",false);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		hp = new HomePage(myThreaddriver.get());
		pdp = hp.clickFeed(3);

		pdp.attributeSelection();
		Object obj = pdp.click_BuyNow(false);
		Object obj3 = null;

		if (obj instanceof CheckOutPage) {
			cp = (CheckOutPage) obj;
			fn_logger_info("quick checkout page with rendered and user is signed in");

			Object obj2 = cp.checkNewAddressAddNewAddress();
			if (obj2 instanceof CheckOutPage) {
				// np = cp.clickChangeAddress(true);
				obj3 = nap.addNewAddress();
				fn_logger_info("new address has been added");
			} else if (obj2 instanceof NewAddressPage) {
				nap = new NewAddressPage(myThreaddriver.get());
				nap.createNewAddress();
			}

			Assert.assertTrue(obj3 instanceof CheckOutPage || nap instanceof NewAddressPage);
		}
	}

	/**
	 * @author anurag.kumar
	 * Updated By : kumar.ankush
 	 * Dated : 13-July-2020
	 * @throws Exception
	 */
	@Test(description = "Verification of delete address functionality", priority = 2, enabled = false)
	public void copRemoveAddress() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		obj_BuyFlow = new BuyFlow(myThreaddriver.get());
		cp = obj_BuyFlow.commonCheckOutSteps(baseURL, "bilal.paray@snapdeal.com", "Snap@321", "addToCart","cars");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

//		// Make Cart Empty Utility called
//		CartPage.makeCartEmptyViaAPi(myThreaddriver.get(), "prashant.kumar03@snapdeal.com");

		nap = cp.clickChangeAddress();
	
		int addressListBeforeDeletingAddress = 0, addressListAfterDeletingAddress = 0;

		addressListBeforeDeletingAddress = nap.shippingAddressList();
		fn_logger_info("addressListBeforeDeletingAddress " + addressListBeforeDeletingAddress);

		if (addressListBeforeDeletingAddress > 1) {
			if (nap.deleteAddress()) {
				addressListAfterDeletingAddress = addressListBeforeDeletingAddress - 1;
				fn_logger_info("addressListAfterDeletingAddress " + addressListAfterDeletingAddress);
			}
		}
		else {
			fn_logger_info("user only have one shipping address");
			Assert.assertTrue(nap.staticContentAddAddress());
		}

		Assert.assertTrue(addressListAfterDeletingAddress < addressListBeforeDeletingAddress);
	}

	@Test(description = "Verification of you pay amount with review order value", priority = 3, enabled = false)
	public void copYouPayAmountWithReviewOrderValue() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "prashant.kumar03@snapdeal.com", "snap@123", true);

		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		hp = new HomePage(myThreaddriver.get());
		pdp = hp.clickFeed(3);
		if (pdp != null) {
			pdp.attributeSelection();
			Object obj = pdp.click_BuyNow(true);
			try {
				if (obj instanceof CheckOutPage) {
					cp = (CheckOutPage) obj;
					String reviewPrice = cp.getReviewDetailsPrice();

					WaitUtil.selAndJSClick(myThreaddriver.get(), cp.getBtn_confirmAddress(), 20);

					fn_logger_info("review amount is: " + reviewPrice);

					cp.clickCashOnDelivery();
					String payableAmount = cp.getPayableAmount();
					fn_logger_info("payable amount is: " + payableAmount);

					System.out.println(payableAmount + " .<<<<<<<<<<<<<  " + reviewPrice);

					Assert.assertTrue(reviewPrice.equalsIgnoreCase(payableAmount));
				} else {
					fn_logger_info("checkout page not found" + obj);
					assertTrue(false);
				}

			} catch (Exception e) {
				fn_logger_info("Exception Occurred: " + e.getMessage());
				assertTrue(false);
			}
		} else {
			assertTrue(false);
		}

	}

	@Test(description = "checking of NonServicableMessage on checkoutpage with wrong pincode", priority = 4, enabled = false)
	public void copNonServicableAddressMessage() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		obj_BuyFlow = new BuyFlow(myThreaddriver.get());
		obj_BuyFlow.commonCheckOutSteps(baseURL, "prashant.kumar03@snapdeal.com", "snap@123", "addToCart","trucks");

		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		cp = new CheckOutPage(myThreaddriver.get());
		cp.clickChangeDeliveryAddress(true);
		nap = new NewAddressPage(myThreaddriver.get());
		nap.setUseWrongPincode(true);
		nap.addNewAddress();
		assertTrue(cp.checkNonServicableMessage());
	}

	@Test(description = "Verification of add new address functionality or addition of new address in case of there is no address on MyAccount Page", priority = 1, enabled = false)
	public void copNullFieldInAddress() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "8005587158", false);

		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		Thread.sleep(2000);

		myThreaddriver.get().get(GetTCDetails.getbaseURL()+"myaccount");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		obj_myAccount = new MyAccountPage(myThreaddriver.get());
//    	WaitUtil.selAndJSClick(myThreaddriver.get(), obj_myAccount.getLnk_myAccount(), 20);
		//WaitUtil.selAndJSClick(myThreaddriver.get(), obj_myAccount.getLnk_myAddress(), 10);
		WaitUtil.selAndJSClick(myThreaddriver.get(), obj_myAccount.Account_Settings(), 10);
		WaitUtil.selAndJSClick(myThreaddriver.get(), obj_myAccount.Change_Address(), 10);


		List<WebElement> savedAddress = obj_myAccount.getSavedAddersses();
		fn_logger_info("Total number of addresses in user account :: " + savedAddress.size());

		for (int i = 0; i < savedAddress.size(); i++) {
			if (i == 0) {
				Assert.assertTrue(obj_myAccount.getTxt_defaultAddress().isDisplayed());
			}

			obj_myAccount.verifyMandatoryAddressField(savedAddress.get(i), i);
		}
		fn_logger_info("Verified mandatry fields in his user Saved address section.");

	}

	/**
	 * @author vikas.kumar10
	 * @param o
	 * @throws Exception Updated and modified by kumar.ankush
	 */
	@Test(enabled = true, priority = 2, description = "Verify the price of the Products Usin GetReviewDetails API ")
	public void copReviewQuantity() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "6392972091", false);

		// Make Cart Empty Utility called
		//CartPage.makeCartEmptyViaAPi(myThreaddriver.get(),  "rohanjoom448@gmail.com");

		pdp = new PdpPage(myThreaddriver.get(), "/sgjet-4-socket-extension-board/658876063239");
		cp = new CheckOutPage(myThreaddriver.get());

		WaitUtil.selAndJSClick(myThreaddriver.get(), pdp.getBtn_buyNow(), 2);
		Assert.assertTrue(cp.changeAddress(true) instanceof CheckOutPage);
		Assert.assertTrue(cp.getMaximumPrice());
	}

	/**
	 * @author kumar.ankush
	 * @param o
	 * @throws Exception
	 */
	@Test(enabled = false, description = "Verify Checkout Get Review Details API vs FE", priority = 0)
	public void copGetReviewDetails() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		lp = new LoginPage(myThreaddriver.get(), baseURL + "signin");
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "8005587158", false);
//		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "deepak.bhumca11@gmail.com", "snap@123",false);
		pdp = new PdpPage(myThreaddriver.get(), "/amaze-shoppee-7-pcs-wooden/647409574052");
		pdp.iconBuyNowFOrBuyFlow();
		obj_BuyFlow = new BuyFlow(myThreaddriver.get());
		cp = obj_BuyFlow.commonCheckOutSteps(baseURL, null, null, "buyNow","dupattas");

		myThreaddriver.get().navigate().refresh();

		// Fetch CO page details from getReviewDetails
		HashMap<String, List<String>> api_coPage = cp.getCOPageDetails("buyNow", "getReviewDetails");
		fn_logger_info("API selected Paymemt mode : " + api_coPage.get("selectedPayMode"));
		fn_logger_info("API order details : " + api_coPage.get("orderDetails"));

		// Fetch CO page details from FE
		HashMap<String, List<String>> fe_coPage = cp.getFECOPageDetails();
		fn_logger_info("FE selected Paymemt mode : " + fe_coPage.get("feSelectedPayMode"));
		fn_logger_info("FE order details : " + fe_coPage.get("orderDetails"));

		Assert.assertTrue(api_coPage.get("selectedPayMode").equals(fe_coPage.get("feSelectedPayMode")));
		Assert.assertTrue(api_coPage.get("orderDetails").equals(fe_coPage.get("orderDetails")));
	}

	/**
	 * @author kumar.ankush
	 * @param o
	 * @throws Exception Need to enhance this test case
	 */
	@Test(enabled = false, description = "Verify Checkout Update Review Details API vs FE", priority = 0)
	public void copUpdateReviewDetails() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		lp = new LoginPage(myThreaddriver.get(), baseURL + "signin");
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "8005587158", false);
		pdp = new PdpPage(myThreaddriver.get(), "/kva-tubeless-tyre-puncture-repair/640786258489");
		pdp.iconBuyNowFOrBuyFlow();
		CheckOutPage cp=new CheckOutPage(myThreaddriver.get());
		Object obj = cp.changeAddress(false);
		Assert.assertTrue(obj instanceof NewAddressPage);
		NewAddressPage nap = (NewAddressPage) obj;

		nap.changeDeliveryAddressFromAddressList(false);

		// Fetch CO page details from getReviewDetails
		try {
		HashMap<String, List<String>> api_coPage = cp.getCOPageDetails("buyNow", "updateReviewDetails"); //
		fn_logger_info("API selected Paymemt mode : " + api_coPage.get("selectedPayMode"));
		fn_logger_info("API order details : " + api_coPage.get("orderDetails"));

		// Fetch CO page details from FE
		HashMap<String, List<String>> fe_coPage = cp.getFECOPageDetails();
		fn_logger_info("FE selected Paymemt mode : " + fe_coPage.get("feSelectedPayMode"));
		fn_logger_info("FE order details : " + fe_coPage.get("orderDetails"));

		Assert.assertTrue(api_coPage.get("selectedPayMode").equals(fe_coPage.get("feSelectedPayMode")));
		Assert.assertTrue(api_coPage.get("orderDetails").equals(fe_coPage.get("orderDetails")));
		}
		catch(Exception E) {}
	}

	/**
	 * @author kumar.ankush
	 * @param o
	 * @throws Exception
	 */
	@Test(enabled = false, description = "Verify Checkout Update Quantity API vs FE", priority = 0)
	public void copUpdateQuantity() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		lp = new LoginPage(myThreaddriver.get(), baseURL + "signin");
//		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "init.khurana@snapdeal.com","Snap@123",false);
//		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "akki4668@gmail.com", "snap@123",false);
//		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "web.blast2@gmail.com", "snap@890",false);
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "8005587158", false);

		obj_BuyFlow = new BuyFlow(myThreaddriver.get());
		cp = obj_BuyFlow.commonCheckOutSteps(baseURL, null, null, "buyNow","toys");

		boolean quantityUpdate = cp.changeQuantity("Increase");

		if (quantityUpdate) {
			// Fetch CO page details from getReviewDetails
			HashMap<String, List<String>> api_coPage = cp.getCOPageDetails("buyNow", "updateQuantity");
			fn_logger_info("API selected Paymemt mode : " + api_coPage.get("selectedPayMode"));
			fn_logger_info("API order details : " + api_coPage.get("orderDetails"));

			// Fetch CO page details from FE
			HashMap<String, List<String>> fe_coPage = cp.getFECOPageDetails();
			fn_logger_info("FE selected Paymemt mode : " + fe_coPage.get("feSelectedPayMode"));
			fn_logger_info("FE order details : " + fe_coPage.get("orderDetails"));

			Assert.assertTrue(api_coPage.get("selectedPayMode").equals(fe_coPage.get("feSelectedPayMode")));
			Assert.assertTrue(api_coPage.get("orderDetails").equals(fe_coPage.get("orderDetails")));
		}
	}

	/**
	 * @param o
	 * @throws Exception
	 * @author kumud.01
	 */
	@Test(enabled = false, description = "Validate Whatsapp widget on co ")
	public void coWhtsappWidget() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
//		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "web.blast2@gmail.com", "snap@890",false);
//		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "anurag.kumar@snapdeal.com", "snap@123",false);
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "8005587158", false);

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		hp = new HomePage(myThreaddriver.get());
		cp = new CheckOutPage(myThreaddriver.get());
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		SearchPage sp = hp.clickSearchBar();
		srpPage = sp.enter_SearchKeyword("hand sanitizer");
		fn_logger_info("sucessfully search for the keyword on search bar ");
		WaitUtil.selAndJSClick(myThreaddriver.get(), hp.getLi_quickBuyTuple().get(0), 3);
		Assert.assertTrue(cp.coWhtsappSupportWidget());

	}
	
	/**
	 * @author vikas.kumar10
	 * updated by @author kumar.ankush | Dated : 15-10-2020
	 * @param o
	 * @throws Exception
	 */
	@Test(enabled = false, description = "Validation of E gift card Digital products on co ")
	public void coDigitalProducts() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "8005587158", false);
		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		hp = new HomePage(myThreaddriver.get());
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		SearchPage sp = hp.clickSearchBar();
		srpPage = sp.enter_SearchKeyword("gift card");
		fn_logger_info("sucessfully search for the keyword on search bar ");
		pdp = new PdpPage(myThreaddriver.get());
		WaitUtil.selAndJSClick(myThreaddriver.get(), hp.getGiftCardTuple().get(1), 3);
		
		Object obj = pdp.buyNowOnMiniPdpForDigitalProudct();
		Assert.assertTrue(obj instanceof CheckOutPage);
		
		cp = (CheckOutPage) obj;
		Assert.assertTrue(cp.coDigitilProductsValidation());
	}
	
	
	
	/**
	 * @author kumar.ankush
	 * Dated : 06-July-2020
	 * @throws Exception
	 */
	@Test(description = "Verify checkout page design", priority = 0, enabled = false)
	public void copCODConfirmPopUp() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		obj_BuyFlow = new BuyFlow(myThreaddriver.get());
		
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "ravinder.goyal1@gmail.com", "snap@123",false);
		
		cp = obj_BuyFlow.commonCheckOutSteps(baseURL, null, null, "buyNow","scissor");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		fn_ScrollElement(myThreaddriver.get(), cp.getCodSelectPayMod());
		
		WaitUtil.selMoveToEleClick(myThreaddriver.get(), cp.getCodSelectPayMod(), 5);
		
		//Meaningfull SLEEP
		Thread.sleep(3000);
		
		WaitUtil.selAndJSClick(myThreaddriver.get(), cp.getBtn_finallyPay(),5);
		Assert.assertTrue(cp.codPopUp());
		fn_logger_info("successfully verified cod pop-up content");
		
		WaitUtil.explicitWaitByVisibilityOfElement(myThreaddriver.get(), 4, cp.getBtn_codConfirmPopUp_PayOnline()).click();
		fn_logger_info("clicked on pay now cta");
		
		Assert.assertTrue(cp.enterCC2Details(myThreaddriver.get(), false, "5457545385070827"));
	}
	
	/**
	 * @author puneet.kapoor
	 * Dated : 19-July-2020
	 * @throws Exception
	 */
	
	@Test(description = "Verify Call to place functionality on checkout page", priority = 0, enabled = false)
	public void copCallToPlace() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		obj_BuyFlow = new BuyFlow(myThreaddriver.get());
		
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "8005587158", false);
		
		myThreaddriver.get().navigate().to("https://m.snapdeal.com/checkout/review/quickBuy?catalogId=653220969167&supc=SDL577306640&vendorCode=S49a1d&q=1&redirectUrl=product%2Faxxitude-leather-tan-casual-regular%2F633172203917");
		fn_logger_info("Navigated to checkout page");

		cp = new CheckOutPage(myThreaddriver.get());
		//cp.getBtnContinue().click();
		fn_ScrollElement(myThreaddriver.get(), cp.getCTPBar());
		Assert.assertTrue(cp.getCTPBar().isDisplayed());
		fn_logger_info("Call to place bar displayed");

		cp.getCTPBar().click();
		fn_logger_info("Clicked on Call to place bar");

		TrackNetworkReqResp obj = new TrackNetworkReqResp(myThreaddriver.get());
		
	}
	
	/**
	 * @author vinay.pawar
	 * @throws Exception
	 */
	
	@Test(description = "Verify scroll to view payment functionality on checkout page", priority = 0, enabled = false)
	public void copScrollToViewPayment() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		obj_BuyFlow = new BuyFlow(myThreaddriver.get());
		
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "8005587158", false);
		
		myThreaddriver.get().navigate().to("https://m.snapdeal.com/checkout/review/quickBuy?catalogId=653220969167&supc=SDL577306640&vendorCode=S49a1d&q=1&redirectUrl=product%2Faxxitude-leather-tan-casual-regular%2F633172203917");
		fn_logger_info("Navigated to checkout page");

		cp = new CheckOutPage(myThreaddriver.get());
		WaitUtil.scrollToBottom(myThreaddriver.get());

		cp.ScrollToViewPayment();
	
	}
	
	
	
	@Test(description = "Verify scroll to view payment functionality on checkout page", priority = 0, enabled = false)
	public void copScrollToViewPaymentImprovement() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		obj_BuyFlow = new BuyFlow(myThreaddriver.get());

		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "8005587158", false);

		myThreaddriver.get().navigate().to("https://m.snapdeal.com/checkout/review/quickBuy?catalogId=653220969167&supc=SDL577306640&vendorCode=S49a1d&q=1&redirectUrl=product%2Faxxitude-leather-tan-casual-regular%2F633172203917");
		fn_logger_info("Navigated to checkout page");

		cp = new CheckOutPage(myThreaddriver.get());
		//WaitUtil.scrollToBottom(myThreaddriver.get());

		cp.ScrollToViewPaymenImprovement();

	}


	@Test(description = "Verify donation journey is available or not", priority = 0, enabled = false)
	public void verifydonation() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		obj_BuyFlow = new BuyFlow(myThreaddriver.get());

		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "8005587158", false);

//		myThreaddriver.get().navigate().to("https://m.snapdeal.com/checkout/review/quickBuy?catalogId=653220969167&supc=SDL577306640&vendorCode=S49a1d&q=1&redirectUrl=product%2Faxxitude-leather-tan-casual-regular%2F633172203917");
//		fn_logger_info("Navigated to checkout page");

		pdp = new PdpPage(myThreaddriver.get(),"/stealodeal-dark-brown-business-luxury/632287014439");
		fn_logger_info("Landed on pdp page");

		myThreaddriver.get().findElement(By.xpath("//span[@class='secondry-text' and text()='Buy Now']")).isDisplayed();
		fn_logger_info("Buy Now btn is visible");
		myThreaddriver.get().findElement(By.xpath("//span[@class='secondry-text' and text()='Buy Now']")).click();
		cp = new CheckOutPage(myThreaddriver.get());
		WaitUtil.sleep(4000);
		//WaitUtil.scrollToBottom(myThreaddriver.get());
		Assert.assertTrue(cp.donation());

	}

	@Test(description = "Verify donation journey is available or not", priority = 0, enabled = false)
	public void verifycallplaceorder() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		obj_BuyFlow = new BuyFlow(myThreaddriver.get());

		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "9654182524", "ROhan@1234",false);

		pdp = new PdpPage(myThreaddriver.get(),"/stealodeal-dark-brown-business-luxury/632287014439");
		fn_logger_info("Landed on pdp page");

		myThreaddriver.get().findElement(By.xpath("//span[@class='secondry-text' and text()='Buy Now']")).isDisplayed();
		fn_logger_info("Buy Now btn is visible");
		myThreaddriver.get().findElement(By.xpath("//span[@class='secondry-text' and text()='Buy Now']")).click();
		cp = new CheckOutPage(myThreaddriver.get());

		//WaitUtil.sleep(4000);
		//WaitUtil.scrollToBottom(myThreaddriver.get());
		Assert.assertTrue(cp.callplaceorder());

	}

	@Test(enabled = true, description = "Quantity change on checkout page")
	public void Quanitychange() throws Exception {

		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		obj_BuyFlow = new BuyFlow(myThreaddriver.get());

		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "6392972091", false);

		pdp = new PdpPage(myThreaddriver.get(),"/stealodeal-dark-brown-business-luxury/632287014439");
		fn_logger_info("Landed on pdp page");
		cp =  new CheckOutPage(myThreaddriver.get());
//     Thread.sleep(2000);
		WaitUtil.selAndJSClick(myThreaddriver.get(), pdp.getBtn_buyNow(), 1);
		cp.qtychange("2");

	}
	@Test(enabled = true, description = "Promise Delivery Date")
	public void promisedeliverydate() throws Exception {

		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		obj_BuyFlow = new BuyFlow(myThreaddriver.get());

		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "8058490604", false);

		pdp = new PdpPage(myThreaddriver.get(),"/stealodeal-dark-brown-business-luxury/632287014439");
		fn_logger_info("Landed on pdp page");
		cp =  new CheckOutPage(myThreaddriver.get());
//     Thread.sleep(2000);
		WaitUtil.selAndJSClick(myThreaddriver.get(), pdp.getBtn_buyNow(), 1);

		cp.deliverydate();

	}

	@Test(enabled = true, description = "Price Summary Table on checkout")
	public void priceSummaryTable() throws Exception {

		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		obj_BuyFlow = new BuyFlow(myThreaddriver.get());

		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "9560434732", false);

		pdp = new PdpPage(myThreaddriver.get(), "/stealodeal-dark-brown-business-luxury/632287014439");
		fn_logger_info("Landed on pdp page");
		cp = new CheckOutPage(myThreaddriver.get());
		WaitUtil.selAndJSClick(myThreaddriver.get(), pdp.getBtn_buyNow(), 2);

		cp.setPricesummary();

	}




}