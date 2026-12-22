package com.snapdeal.qa.integration.testcases;

//import org.junit.Assert;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.snapdeal.qa.integration.pages.BuyFlow;
import com.snapdeal.qa.integration.pages.COAAutoFillModalPage;
import com.snapdeal.qa.integration.pages.COAAutoFillModalPage.AddDifferentAddress;
import com.snapdeal.qa.integration.pages.COAAutoFillModalPage.EditAddressModal;
import com.snapdeal.qa.integration.pages.CheckOutPage;
import com.snapdeal.qa.integration.pages.ExpressCheckoutFrame;
import com.snapdeal.qa.integration.pages.HomePage;
import com.snapdeal.qa.integration.pages.LoginPage;
import com.snapdeal.qa.integration.pages.NewAddressPage;
import com.snapdeal.qa.integration.pages.PdpPage;
import com.snapdeal.qa.integration.utils.GetTCDetails;
import com.snapdeal.qa.integration.utils.JavaCoreCall;
import com.snapdeal.qa.integration.utils.WaitUtil;

public class CheckoutAddressTestCases extends BaseTest {

	LoginPage obj_Login;
	HomePage hp;
	PdpPage obj_PdpPage;
	NewAddressPage obj_NewAddressPage;
	ExpressCheckoutFrame obj_ExpressCheckoutFrame;
	String temp = null;
	BuyFlow obj_BuyFlow;
	CheckOutPage cp;

	COAAutoFillModalPage obj_COAAutoFillModalPage;
	EditAddressModal obj_EditAddressModal;
	AddDifferentAddress obj_AddDifferentAddress;


	/**
	 * @author kumar.ankush Basically used to pass current test class name in
	 *         Beforemethod of BaseTest or in configuration
	 */
	@BeforeClass
	public void abc() {
		GetTCDetails.setCurrentClassName2(this.getClass().getSimpleName());
	}

	/**
	 * @author kumar.ankush modified by vinay.pawar(10/11/20)
	 * @param o
	 * @throws Exception
	 */
	@Test(enabled = false, description = "Checkout landing page for new user with no saved addresses", priority = 0)
	public void coaNewUserWithNoAddress() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		obj_Login = new LoginPage(myThreaddriver.get(), baseURL + "signin");
		obj_Login.loginUsingEmailAndPassword(myThreaddriver.get(), "init.khurana@snapdeal.com", "Snap@123",false);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		obj_PdpPage = new PdpPage(myThreaddriver.get(), "/osr-traders-original-sweat-slim/647627269638");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		Assert.assertTrue(obj_PdpPage.click_BuyNow(true) instanceof CheckOutPage);

		obj_NewAddressPage = new NewAddressPage(myThreaddriver.get());
		temp = obj_NewAddressPage.getNewAddressText().getText();
		fn_logger_info("Header of new address page via checkout :: " + temp);

		Assert.assertTrue(temp.equalsIgnoreCase("New Address"));
		Assert.assertTrue(obj_NewAddressPage.getBtn_back().isDisplayed());
		Assert.assertTrue(obj_NewAddressPage.getBtn_back().isEnabled());
		fn_logger_info("Verified back button on new adddress page");

		temp = obj_NewAddressPage.getTxtMsg_NoSaveAddress().getText();
		Assert.assertTrue(obj_NewAddressPage.getTxtMsg_NoSaveAddress().isDisplayed());
		fn_logger_info("Info Message on New Address page :: " + temp);

		Assert.assertTrue(obj_NewAddressPage.coutMandatoryField());
		WaitUtil.selAndJSClick(myThreaddriver.get(), obj_NewAddressPage.getBtn_continue(), 4);
		fn_logger_info("Successfully Clicked on SAVE AND CONTINUE button");

		Assert.assertTrue(obj_NewAddressPage.errorAgainstMandatoryField());
		Assert.assertTrue(obj_NewAddressPage.staticButtons());

	}

	/**
	 * @author vikas.kumar10 modified by vinay.pawar(10/11/20)
	 * Updated and signature added by : kumar.ankush | Dated : 08-07-2020
	 * @throws Exception
	 */
	@Test(enabled = false, description = "Validation of new address page through Geolocation API", priority = 0)
		public void coaGeolocationValidation() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		obj_Login = new LoginPage(myThreaddriver.get(), baseURL, true);
		obj_Login.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "9560434732", false);
		
	/*	obj_BuyFlow = new BuyFlow(myThreaddriver.get());
		cp = obj_BuyFlow.commonCheckOutSteps(baseURL, null, null, "buyNow","toys");*/
		
		obj_PdpPage = new PdpPage(myThreaddriver.get(), "/stealodeal-dark-brown-business-luxury/632287014439");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		obj_NewAddressPage = new NewAddressPage(myThreaddriver.get());

		String response = new String();
		for(int i=0;i<1;i++) {
			fn_logger_info("Adding address : " );
			obj_NewAddressPage.changeAddressFlow2(response);
		}

//		Assert.assertTrue(obj_NewAddressPage.geolocationValidation());

	}








	/**
	 * @author vikas.kumar10 modified by vinay.pawar(10/11/20)
	 * @param o
	 * @throws Exception
	 */
//	@Test(enabled = true, description = "Validation of sandeh Error message on Frontend using Update review Details API", priority = 2)
//	public void coaSandehErrorValidation() throws Exception {
//		methodName = new Object() {
//		}.getClass().getEnclosingMethod().getName();
//
//		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
//		obj_Login = new LoginPage(myThreaddriver.get(), baseURL, true);
//		obj_Login.loginUsingEmailAndPassword(myThreaddriver.get(), "akki4668@gmail.com", "snap@123",false);
//	/*
//		obj_BuyFlow = new BuyFlow(myThreaddriver.get());
//		cp = obj_BuyFlow.commonCheckOutSteps(baseURL, null, null, "buyNow","toys");
//		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));*/
//		obj_PdpPage = new PdpPage(myThreaddriver.get(), "/axxitude-leather-tan-casual-regular/680252883087");
//		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
//
//		obj_NewAddressPage = new NewAddressPage(myThreaddriver.get());
//		Assert.assertTrue(obj_NewAddressPage.ChangeaddressFlow(true));
//		fn_logger_info("Sandeh start");
//		Assert.assertTrue(obj_NewAddressPage.sandehErrorValidation2());  // bug
//
//	}

	@Test(enabled = false, description = "Validation of sandeh Error message on Frontend using Update review Details API", priority = 2)
	public void coaSandehErrorValidation() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		obj_Login = new LoginPage(myThreaddriver.get(), baseURL, true);
		obj_Login.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "8005587158", false);

		obj_PdpPage = new PdpPage(myThreaddriver.get(), "/axxitude-leather-tan-casual-regular/680252883087");

		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		WaitUtil.selAndJSClick(myThreaddriver.get(), obj_PdpPage.getBtn_buyNow(), 7);
		obj_NewAddressPage = new NewAddressPage(myThreaddriver.get());


		Assert.assertTrue(obj_NewAddressPage.ChangeaddressFlow2());
		fn_logger_info("Sandeh start");
		Assert.assertTrue(obj_NewAddressPage.sandehErrorValidation4());  // bug
		fn_logger_info("Sandeh Complete");

	}
	

	/**
	 * @author kumar.ankush modified by vinay.pawar(10/11/20)
	 * Dated : 08-July-2020 
	 * NOTE : For this case to execute we should have one saved address
	 * @throws Exception
	 */
	@Test(enabled = false, description = "Validate edit address modal for auto-fill address on CO renovate", priority = 2)
	public void coaAutoFillEditAddress() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		/*obj_Login = new LoginPage(myThreaddriver.get(), baseURL, true);
		obj_Login.loginUsingEmailAndPassword(myThreaddriver.get(), "deepak.bhumca11@gmail.com", "snap@123",false);*/
		
		/*obj_BuyFlow = new BuyFlow(myThreaddriver.get());
		cp = obj_BuyFlow.commonCheckOutSteps(baseURL, null, null, "buyNow","toys");*/
		
		obj_Login = new LoginPage(myThreaddriver.get(), baseURL, true);
		obj_Login.loginUsingEmailAndPassword(myThreaddriver.get(), "vikastest99@gmail.com", "vikas@9910",false);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
	
		//THERE IS A BUG ON COP THAT'S WHY THIS RELOAD IS PLACED.. ONCE THAT BUG IS RESOLVED WE WILL REMOVE THIS RELOAD
	//	myThreaddriver.get().navigate().refresh();
		
		obj_PdpPage = new PdpPage(myThreaddriver.get(), "/pk-retailers-rudraksha-om-trishul/680252883087");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		
		
		
		CheckOutPage cp=new CheckOutPage(myThreaddriver.get());
		
		 cp.getChangeAddress();		
		
		obj_COAAutoFillModalPage = new COAAutoFillModalPage(myThreaddriver.get());
		Assert.assertTrue(obj_COAAutoFillModalPage.blankFieldError());
		fn_logger_info("verified client side errors");
			try {
		Assert.assertTrue(obj_COAAutoFillModalPage.partialAutoFillAddress(true));
		fn_logger_info("successfully verified FE geo location functionality, also verified errors with incomplete address details");
		
		Assert.assertTrue(obj_COAAutoFillModalPage.completeSaveAndContinueFunction());
		fn_logger_info("successfully added all address details");
	
		WaitUtil.selMoveToEleClick(myThreaddriver.get(), obj_COAAutoFillModalPage.getBtn_SaveContinue(),3);
		WaitUtil.selAndJSClick(myThreaddriver.get(), obj_COAAutoFillModalPage.getBtn_SaveContinue(),3);

		//Meaning full Sleep
		Thread.sleep(2000);
		
		Assert.assertTrue(cp.getDeliveryAddress().isDisplayed());
		fn_logger_info("successfully saved added a new address and landed on checkout page");
		fn_logger_info("saved address :: "+cp.getDeliveryAddress().getText());
			}
			catch(Exception E)
			{
				
			}
	}

	
	/**
	 * @author kumar.ankush modified by vinay.pawar(10/11/20)
	 * Dated : 08-July-2020 
	 * NOTE : For this case to execute we should have one saved address
	 * @throws Exception
	 */
	@Test(enabled = false, description = "Validate add different address modal for auto-fill address on CO renovate", priority = 2)
	public void coaAutoFillAddDiffAddress() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		obj_Login = new LoginPage(myThreaddriver.get(), baseURL, true);
		obj_Login.loginUsingEmailAndPassword(myThreaddriver.get(), "vikastest99@gmail.com", "vikas@9910",false);
		
	/*	obj_BuyFlow = new BuyFlow(myThreaddriver.get());
		cp = obj_BuyFlow.commonCheckOutSteps(baseURL, null, null, "buyNow","toys");*/
		
		obj_PdpPage = new PdpPage(myThreaddriver.get(), "/stickerskart-shree-ganesha-pvc-wall/653274256756");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		WaitUtil.selAndJSClick(myThreaddriver.get(), obj_PdpPage.getBtn_buyNow(), 10);
	
		//THERE IS A BUG ON COP THAT'S WHY THIS RELOAD IS PLACED.. ONCE THAT BUG IS RESOLVED WE WILL REMOVE THIS RELOAD
		myThreaddriver.get().navigate().refresh();
		
		CheckOutPage cp=new CheckOutPage(myThreaddriver.get());
		 cp.getChangeAddress();		
		obj_COAAutoFillModalPage = new COAAutoFillModalPage(myThreaddriver.get());
		
		Thread.sleep(5000);
		obj_COAAutoFillModalPage.getCta_AddDiffAddress();
		fn_logger_info("clicked on Add Different Address CTA");

		obj_AddDifferentAddress = obj_COAAutoFillModalPage.verifyAddDiffAddrs();
		
		Assert.assertTrue(obj_COAAutoFillModalPage.blankFieldError());
		fn_logger_info("verified client side errors");
		
		Assert.assertTrue(obj_COAAutoFillModalPage.partialAutoFillAddress(true));
		fn_logger_info("successfully verified FE geo location functionality, also verified errors with incomplete address details");
		
		Assert.assertTrue(obj_COAAutoFillModalPage.completeSaveAndContinueFunction());
		fn_logger_info("successfully added all address details");

//		Assert.assertTrue(obj_AddDifferentAddress.addressType("YES"));
		
		WaitUtil.selMoveToEleClick(myThreaddriver.get(), obj_COAAutoFillModalPage.getBtn_SaveContinue(),3);
		WaitUtil.selAndJSClick(myThreaddriver.get(), obj_COAAutoFillModalPage.getBtn_SaveContinue(),3);

		//Meaning full Sleep
		Thread.sleep(2000);
		
		WebElement myDeliveryAddress = cp.getDeliveryAddress();
		
		Assert.assertTrue(myDeliveryAddress.isDisplayed());
		fn_logger_info("successfully saved added a new address and landed on checkout page");
		fn_logger_info("saved address :: "+myDeliveryAddress.getText());
		
		Assert.assertTrue(myDeliveryAddress.getText().contains("THIS-IS-DUMMY-TEST-ADDRESS-VIA-SCRIPT"));
		
	}
	
	
	/**
	 * @author kumar.ankush modified by vinay.pawar(10/11/20)
	 * Dated : 08-July-2020 
	 * NOTE : For this case to execute we should have one saved address
	 * @throws Exception
	 */
	@Test(enabled = false, description = "Validate delete address from Auto fill address modal", priority = 22)
	public void coaAutoFillAddrsDeleteAddress() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		obj_Login = new LoginPage(myThreaddriver.get(), baseURL, true);
		obj_Login.loginUsingEmailAndPassword(myThreaddriver.get(), "vikastest99@gmail.com", "vikas@9910",false);
		
	/*	obj_BuyFlow = new BuyFlow(myThreaddriver.get());
		cp = obj_BuyFlow.commonCheckOutSteps(baseURL, null, null, "buyNow","dupatta");*/
		
		obj_PdpPage = new PdpPage(myThreaddriver.get(), "/stickerskart-shree-ganesha-pvc-wall/653274256756");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		WaitUtil.selAndJSClick(myThreaddriver.get(), obj_PdpPage.getBtn_buyNow(), 10);
		//THERE IS A BUG ON COP THAT'S WHY THIS RELOAD IS PLACED.. ONCE THAT BUG IS RESOLVED WE WILL REMOVE THIS RELOAD
		//myThreaddriver.get().navigate().refresh();
		CheckOutPage cp=new CheckOutPage(myThreaddriver.get());
try {
		 cp.getChangeAddress();	
}catch(Exception E) {}
		obj_COAAutoFillModalPage = new COAAutoFillModalPage(myThreaddriver.get());
		Assert.assertTrue(obj_COAAutoFillModalPage.savedAddresses());
		try{obj_COAAutoFillModalPage.getChangeAddress();} catch(Exception E) {}
		Object tempObj = obj_COAAutoFillModalPage.editOrDeleteSavedAddrs(true);
		Assert.assertTrue(tempObj instanceof CheckOutPage);
		Assert.assertTrue(cp.getDeliveryAddress().isDisplayed());
		fn_logger_info("successfully landed back to checkout page");

	}

	/**
	 * @author kumar.ankush modified by vinay.pawar(10/11/20)
	 * Dated : 13-July-2020 
	 * NOTE : For this case to execute we should have one saved address
	 * @throws Exception
	 */

	@FindBy(xpath = "//*[@class='pm-heading ']")
	WebElement paymentMethod_header;
	@Test(enabled = false, description = "Validate delete address from Auto fill address modal", priority = 2)
	public void coaAutoFillAddrsEditAddress() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		obj_Login = new LoginPage(myThreaddriver.get(), baseURL, true);
		obj_Login.loginUsingEmailAndPassword(myThreaddriver.get(), "akki4668@gmail.com", "snap@123",false);
		
		obj_PdpPage = new PdpPage(myThreaddriver.get(), "/sky-blue-enterprises-sturdy-steel/647788994619");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		WaitUtil.selAndJSClick(myThreaddriver.get(), obj_PdpPage.getBtn_buyNow(), 5);
	
		//THERE IS A BUG ON COP THAT'S WHY THIS RELOAD IS PLACED.. ONCE THAT BUG IS RESOLVED WE WILL REMOVE THIS RELOAD
		// myThreaddriver.get().navigate().refresh();
		CheckOutPage cp=new CheckOutPage(myThreaddriver.get());
		
		try {
			 cp.getChangeAddress();		
			 }
		catch(Exception E) {}
		
		obj_COAAutoFillModalPage = new COAAutoFillModalPage(myThreaddriver.get());

		
		//obj_COAAutoFillModalPage.getChangeAddress();
		myThreaddriver.get().findElement(By.xpath("//*[text()='Change']")).click();
		Assert.assertTrue(obj_COAAutoFillModalPage.savedAddresses());

		
		Object tempObj = obj_COAAutoFillModalPage.editOrDeleteSavedAddrs(false);
		Assert.assertTrue(tempObj instanceof EditAddressModal);

		try
		{
			WaitUtil.selAndJSClick(myThreaddriver.get(), obj_COAAutoFillModalPage.getBtn_SaveContinue(),5);
		}
		catch(Exception E) {}

		paymentMethod_header.isDisplayed();
		try {
		myThreaddriver.get().findElement(By.xpath("//*[@class='sd-btn sd-btn--primary sd-btn--medium sd-btn--full-width   ']")).click();
		}catch(Exception E) {}
		try{Assert.assertTrue(cp.getDeliveryAddress().isDisplayed());}catch(Exception E) {}
		fn_logger_info("successfully landed back to checkout page");

	}
	
	/**
	 * @author Vinay.Pawar
	 * @param o
	 * @throws Exception
	 */
	@Test(enabled = false, description = "Get a call on Address Page ", priority = 7)
	public void coaGetACall() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		obj_Login = new LoginPage(myThreaddriver.get(), baseURL, true);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		obj_Login.loginUsingEmailAndPassword(myThreaddriver.get(), "puneet.kapoor@snapdeal.com", "snap@123", false);

		cp = new CheckOutPage(myThreaddriver.get());
		hp = new HomePage(myThreaddriver.get());
		obj_ExpressCheckoutFrame = new ExpressCheckoutFrame(myThreaddriver.get());

		// pdp = hp.clickFeed(2);
		obj_PdpPage = new PdpPage(myThreaddriver.get(), "/girls-watches/628042253854");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		obj_PdpPage.click_BuyNow(false);
		Assert.assertTrue(cp.verifyExpressCheckoutOnCheckout());

		obj_NewAddressPage = obj_ExpressCheckoutFrame.expChangeAddress();
		Assert.assertTrue(obj_NewAddressPage.getACallFlow());

	}
	
	/**
	 * @author Vinay.Pawar
	 * @param o
	 * @throws Exception
	 */
	@Test(enabled = false, description = "Call US on Address Page ", priority = 10)
	public void coaCallUS() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		obj_Login = new LoginPage(myThreaddriver.get(), baseURL, true);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		obj_Login.loginUsingEmailAndPassword(myThreaddriver.get(), "puneet.kapoor@snapdeal.com", "snap@123", false);
//
//		obj_BuyFlow = new BuyFlow(myThreaddriver.get());
//		cp = obj_BuyFlow.commonCheckOutSteps(baseURL, null, null, "buyNow","soaps");
//		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		
		obj_PdpPage = new PdpPage(myThreaddriver.get(), "/axxitude-leather-tan-casual-regular/628042253854");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		WaitUtil.selAndJSClick(myThreaddriver.get(), obj_PdpPage.getBtn_buyNow(), 10);
	
		//THERE IS A BUG ON COP THAT'S WHY THIS RELOAD IS PLACED.. ONCE THAT BUG IS RESOLVED WE WILL REMOVE THIS RELOAD
		// myThreaddriver.get().navigate().refresh();
		CheckOutPage cp=new CheckOutPage(myThreaddriver.get());
		
		 cp.getChangeAddress();

		obj_NewAddressPage = new NewAddressPage(myThreaddriver.get());
		Assert.assertTrue(obj_NewAddressPage.callUSFlow());
		WaitUtil.selAndJSClick(myThreaddriver.get(), obj_PdpPage.getBtn_buyNow(), 5);
		try{

		}
		catch (Exception e){}

	}


	@Test(enabled = true, description = "Validation of new address page through Geolocation API", priority = 0)
	public void Addingaddress() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		obj_Login = new LoginPage(myThreaddriver.get(), baseURL, true);
		obj_Login.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "9560434732", false);

		obj_PdpPage = new PdpPage(myThreaddriver.get(), "/stealodeal-dark-brown-business-luxury/632287014439");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		WaitUtil.selAndJSClick(myThreaddriver.get(), obj_PdpPage.getBtn_buyNow(), 7);

		obj_NewAddressPage = new NewAddressPage(myThreaddriver.get());

		String response = new String();
		for(int i=0;i<1;i++) {
			fn_logger_info("No of Attempt : " );
			obj_NewAddressPage.add200address(response);
		}

//		Assert.assertTrue(obj_NewAddressPage.geolocationValidation());

	}



	@Test(enabled = true, description = "validate sandeh error on ui", priority = 0)
	public void sandeh() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		obj_Login = new LoginPage(myThreaddriver.get(), baseURL, true);
		obj_Login.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "8058490604", false);

		obj_PdpPage = new PdpPage(myThreaddriver.get(), "/stealodeal-dark-brown-business-luxury/632287014439");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		WaitUtil.selAndJSClick(myThreaddriver.get(), obj_PdpPage.getBtn_buyNow(), 7);

		obj_NewAddressPage = new NewAddressPage(myThreaddriver.get());

		String response = new String();
		for(int i=0;i<1;i++) {
			fn_logger_info("No of Attempt : " );
			obj_NewAddressPage.sandehvalidation(response);
		}
		//wait.until(ExpectedConditions.urlContains("address")); // or whatever your address URL pattern is







	}



	@Test(enabled = false, description = "Validation of new address page through Geolocation API", priority = 0)
	public void Addingaddress2() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		obj_Login = new LoginPage(myThreaddriver.get(), baseURL, true);
		obj_Login.loginUsingEmailAndPassword(myThreaddriver.get(), "shreya.kapoor@snapdeal.com", "snap@123",false);

		obj_PdpPage = new PdpPage(myThreaddriver.get(), "/stealodeal-dark-brown-business-luxury/632287014439");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		WaitUtil.selAndJSClick(myThreaddriver.get(), obj_PdpPage.getBtn_buyNow(), 7);

		obj_NewAddressPage = new NewAddressPage(myThreaddriver.get());

		String response = new String();
		for(int i=0;i<2;i++) {
			fn_logger_info("No of Attempt : " + i );
			obj_NewAddressPage.add200address(response);
		}

//		Assert.assertTrue(obj_NewAddressPage.geolocationValidation());

	}

	@Test(enabled = false, description = "Validation of new address page through Geolocation API", priority = 0)
	public void Addingaddress3() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		obj_Login = new LoginPage(myThreaddriver.get(), baseURL, true);
		obj_Login.loginUsingEmailAndPassword(myThreaddriver.get(), "akki4668@gmail.com", "snap@123",false);

		obj_PdpPage = new PdpPage(myThreaddriver.get(), "/stealodeal-dark-brown-business-luxury/632287014439");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		WaitUtil.selAndJSClick(myThreaddriver.get(), obj_PdpPage.getBtn_buyNow(), 7);

		obj_NewAddressPage = new NewAddressPage(myThreaddriver.get());

		String response = new String();
		for(int i=0;i<2;i++) {
			fn_logger_info("No of Attempt : " + i );
			obj_NewAddressPage.add200address(response);
		}

//		Assert.assertTrue(obj_NewAddressPage.geolocationValidation());

	}
	@Test(enabled = false, description = "Validation of new address page through Geolocation API", priority = 0)
	public void Addingaddress4() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		obj_Login = new LoginPage(myThreaddriver.get(), baseURL, true);
		obj_Login.loginUsingEmailAndPassword(myThreaddriver.get(), "devender.antil@snapdeal.com", "snap@123",false);

		obj_PdpPage = new PdpPage(myThreaddriver.get(), "/stealodeal-dark-brown-business-luxury/632287014439");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		WaitUtil.selAndJSClick(myThreaddriver.get(), obj_PdpPage.getBtn_buyNow(), 7);

		obj_NewAddressPage = new NewAddressPage(myThreaddriver.get());

		String response = new String();
		for(int i=0;i<2;i++) {
			fn_logger_info("No of Attempt : " + i );
			obj_NewAddressPage.add200address(response);
		}

//		Assert.assertTrue(obj_NewAddressPage.geolocationValidation());

	}

	@Test(enabled = false, description = "Validation of new address page through Geolocation API", priority = 0)
	public void Addingaddress5() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		obj_Login = new LoginPage(myThreaddriver.get(), baseURL, true);
		obj_Login.loginUsingEmailAndPassword(myThreaddriver.get(), "vijay.goyal@snapdeal.com", "snap@1234",false);

		obj_PdpPage = new PdpPage(myThreaddriver.get(), "/stealodeal-dark-brown-business-luxury/632287014439");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		WaitUtil.selAndJSClick(myThreaddriver.get(), obj_PdpPage.getBtn_buyNow(), 7);

		obj_NewAddressPage = new NewAddressPage(myThreaddriver.get());

		String response = new String();
		for(int i=0;i<2;i++) {
			fn_logger_info("No of Attempt : " + i );
			Thread.sleep(2000);
			obj_NewAddressPage.add200address(response);
		}

//		Assert.assertTrue(obj_NewAddressPage.geolocationValidation());

	}

	@Test(enabled = false, description = "Validation of new address page through Geolocation API", priority = 0)
	public void Addingaddress6() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		obj_Login = new LoginPage(myThreaddriver.get(), baseURL, true);
		obj_Login.loginUsingEmailAndPassword(myThreaddriver.get(), "abhishek.verma05@snapdeal.com", "snap@123",false);

		obj_PdpPage = new PdpPage(myThreaddriver.get(), "/stealodeal-dark-brown-business-luxury/632287014439");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		WaitUtil.selAndJSClick(myThreaddriver.get(), obj_PdpPage.getBtn_buyNow(), 7);

		obj_NewAddressPage = new NewAddressPage(myThreaddriver.get());

		String response = new String();
		for(int i=0;i<2;i++) {
			fn_logger_info("No of Attempt : " + i );
			obj_NewAddressPage.add200address(response);
		}

//		Assert.assertTrue(obj_NewAddressPage.geolocationValidation());

	}

	@Test(enabled = false, description = "Validation of new address page through Geolocation API", priority = 0)
	public void Addingaddress7() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		obj_Login = new LoginPage(myThreaddriver.get(), baseURL, true);
		obj_Login.loginUsingEmailAndPassword(myThreaddriver.get(), "govinderyadav21@gmail.com", "operation007",false);

		obj_PdpPage = new PdpPage(myThreaddriver.get(), "/stealodeal-dark-brown-business-luxury/632287014439");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		WaitUtil.selAndJSClick(myThreaddriver.get(), obj_PdpPage.getBtn_buyNow(), 7);

		obj_NewAddressPage = new NewAddressPage(myThreaddriver.get());

		String response = new String();
		for(int i=0;i<2;i++) {
			fn_logger_info("No of Attempt : " + i );
			obj_NewAddressPage.add200address(response);
		}

//		Assert.assertTrue(obj_NewAddressPage.geolocationValidation());

	}

	@Test(enabled = false, description = "Validation of new address page through Geolocation API", priority = 0)
	public void Addingaddress8() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		obj_Login = new LoginPage(myThreaddriver.get(), baseURL, true);
		obj_Login.loginUsingEmailAndPassword(myThreaddriver.get(), "ashish.saini.cn@snapdeal.com", "snap@123",false);

		obj_PdpPage = new PdpPage(myThreaddriver.get(), "/stealodeal-dark-brown-business-luxury/632287014439");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		WaitUtil.selAndJSClick(myThreaddriver.get(), obj_PdpPage.getBtn_buyNow(), 7);

		obj_NewAddressPage = new NewAddressPage(myThreaddriver.get());

		String response = new String();
		for(int i=0;i<2;i++) {
			fn_logger_info("No of Attempt : " + i );
			obj_NewAddressPage.add200address(response);
		}

//		Assert.assertTrue(obj_NewAddressPage.geolocationValidation());

	}

	@Test(enabled = false, description = "Validation of new address page through Geolocation API", priority = 0)
	public void Addingaddress9() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		obj_Login = new LoginPage(myThreaddriver.get(), baseURL, true);
		obj_Login.loginUsingEmailAndPassword(myThreaddriver.get(), "piyush.garg01.cn@snapdeal.com", "Snap@123",false);

		obj_PdpPage = new PdpPage(myThreaddriver.get(), "/stealodeal-dark-brown-business-luxury/632287014439");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		WaitUtil.selAndJSClick(myThreaddriver.get(), obj_PdpPage.getBtn_buyNow(), 7);

		obj_NewAddressPage = new NewAddressPage(myThreaddriver.get());

		String response = new String();
		for(int i=0;i<2;i++) {
			fn_logger_info("No of Attempt : " + i );
			obj_NewAddressPage.add200address(response);
		}

//		Assert.assertTrue(obj_NewAddressPage.geolocationValidation());

	}

	@Test(enabled = false, description = "Validation of new address page through Geolocation API", priority = 0)
	public void Addingaddress10() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		obj_Login = new LoginPage(myThreaddriver.get(), baseURL, true);
		obj_Login.loginUsingEmailAndPassword(myThreaddriver.get(), "web.blast2@gmail.com", "snap@890",false);

		obj_PdpPage = new PdpPage(myThreaddriver.get(), "/stealodeal-dark-brown-business-luxury/632287014439");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		WaitUtil.selAndJSClick(myThreaddriver.get(), obj_PdpPage.getBtn_buyNow(), 7);

		obj_NewAddressPage = new NewAddressPage(myThreaddriver.get());

		String response = new String();
		for(int i=0;i<2;i++) {
			fn_logger_info("No of Attempt : " + i );
			obj_NewAddressPage.add200address(response);
		}

//		Assert.assertTrue(obj_NewAddressPage.geolocationValidation());

	}

	@Test(enabled = false, description = "Validation of new address page through Geolocation API", priority = 0)
	public void Addingaddress11() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		obj_Login = new LoginPage(myThreaddriver.get(), baseURL, true);
		obj_Login.loginUsingEmailAndPassword(myThreaddriver.get(), "bhoopendra.joshi@snapdeal.com", "Test@1234",false);

		obj_PdpPage = new PdpPage(myThreaddriver.get(), "/stealodeal-dark-brown-business-luxury/632287014439");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		WaitUtil.selAndJSClick(myThreaddriver.get(), obj_PdpPage.getBtn_buyNow(), 7);

		obj_NewAddressPage = new NewAddressPage(myThreaddriver.get());

		String response = new String();
		for(int i=0;i<2;i++) {
			fn_logger_info("No of Attempt : " + i );
			Thread.sleep(2000);
			obj_NewAddressPage.add200address(response);
		}

//		Assert.assertTrue(obj_NewAddressPage.geolocationValidation());

	}

	@Test(enabled = false, description = "Validation of new address page through Geolocation API", priority = 0)
	public void Addingaddress12() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		obj_Login = new LoginPage(myThreaddriver.get(), baseURL, true);
		obj_Login.loginUsingEmailAndPassword(myThreaddriver.get(), "abhishek.kumar18@snapdeal.com", "abhisinha",false);

		obj_PdpPage = new PdpPage(myThreaddriver.get(), "/stealodeal-dark-brown-business-luxury/632287014439");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		WaitUtil.selAndJSClick(myThreaddriver.get(), obj_PdpPage.getBtn_buyNow(), 7);

		obj_NewAddressPage = new NewAddressPage(myThreaddriver.get());

		String response = new String();
		for(int i=0;i<2;i++) {
			fn_logger_info("No of Attempt : " + i );
			obj_NewAddressPage.add200address(response);
		}

//		Assert.assertTrue(obj_NewAddressPage.geolocationValidation());

	}

	@Test(enabled = false, description = "Validation of new address page through Geolocation API", priority = 0)
	public void Addingaddress13() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		obj_Login = new LoginPage(myThreaddriver.get(), baseURL, true);
		obj_Login.loginUsingEmailAndPassword(myThreaddriver.get(), "vikrant.gautam@snapdeal.com", "snap@123",false);

		obj_PdpPage = new PdpPage(myThreaddriver.get(), "/stealodeal-dark-brown-business-luxury/632287014439");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		WaitUtil.selAndJSClick(myThreaddriver.get(), obj_PdpPage.getBtn_buyNow(), 7);

		obj_NewAddressPage = new NewAddressPage(myThreaddriver.get());

		String response = new String();
		for(int i=0;i<2;i++) {
			fn_logger_info("No of Attempt : " + i );
			obj_NewAddressPage.add200address(response);
		}

//		Assert.assertTrue(obj_NewAddressPage.geolocationValidation());

	}

	@Test(enabled = false, description = "Validation of new address page through Geolocation API", priority = 0)
	public void Addingaddress14() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		obj_Login = new LoginPage(myThreaddriver.get(), baseURL, true);
		obj_Login.loginUsingEmailAndPassword(myThreaddriver.get(), "khyati22.goyal@gmail.com", "qwerty",false);

		obj_PdpPage = new PdpPage(myThreaddriver.get(), "/stealodeal-dark-brown-business-luxury/632287014439");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		WaitUtil.selAndJSClick(myThreaddriver.get(), obj_PdpPage.getBtn_buyNow(), 7);

		obj_NewAddressPage = new NewAddressPage(myThreaddriver.get());

		String response = new String();
		for(int i=0;i<2;i++) {
			fn_logger_info("No of Attempt : " + i );
			obj_NewAddressPage.add200address(response);
		}

//		Assert.assertTrue(obj_NewAddressPage.geolocationValidation());

	}

	@Test(enabled = false, description = "Validation of new address page through Geolocation API", priority = 0)
	public void Addingaddress15() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		obj_Login = new LoginPage(myThreaddriver.get(), baseURL, true);
		obj_Login.loginUsingEmailAndPassword(myThreaddriver.get(), "prashant.01.in@snapdeal.com", "prashant",false);

		obj_PdpPage = new PdpPage(myThreaddriver.get(), "/stealodeal-dark-brown-business-luxury/632287014439");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		WaitUtil.selAndJSClick(myThreaddriver.get(), obj_PdpPage.getBtn_buyNow(), 7);

		obj_NewAddressPage = new NewAddressPage(myThreaddriver.get());

		String response = new String();
		for(int i=0;i<2;i++) {
			fn_logger_info("No of Attempt : " + i );
			obj_NewAddressPage.add200address(response);
		}

//		Assert.assertTrue(obj_NewAddressPage.geolocationValidation());

	}

	@Test(enabled = false, description = "Validation of new address page through Geolocation API", priority = 0)
	public void Addingaddress16() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		obj_Login = new LoginPage(myThreaddriver.get(), baseURL, true);
		obj_Login.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "9560434732", false);

		obj_PdpPage = new PdpPage(myThreaddriver.get(), "/stealodeal-dark-brown-business-luxury/632287014439");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		WaitUtil.selAndJSClick(myThreaddriver.get(), obj_PdpPage.getBtn_buyNow(), 7);

		obj_NewAddressPage = new NewAddressPage(myThreaddriver.get());

		String response = new String();
		for(int i=0;i<2;i++) {
			fn_logger_info("No of Attempt : " + i );
			obj_NewAddressPage.add200address(response);
		}

//		Assert.assertTrue(obj_NewAddressPage.geolocationValidation());

	}



	@Test(enabled = true, description = "Validation of edit address ", priority = 0)
	public void Edit_Address() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		obj_Login = new LoginPage(myThreaddriver.get(), baseURL, true);
		obj_Login.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "9560434732", false);

		obj_PdpPage = new PdpPage(myThreaddriver.get(), "/stealodeal-dark-brown-business-luxury/632287014439");

		WaitUtil.selAndJSClick(myThreaddriver.get(), obj_PdpPage.getBtn_buyNow(), 3);

		obj_NewAddressPage = new NewAddressPage(myThreaddriver.get());

		obj_NewAddressPage.editaddress();






//		Assert.assertTrue(obj_NewAddressPage.geolocationValidation());

	}






}
