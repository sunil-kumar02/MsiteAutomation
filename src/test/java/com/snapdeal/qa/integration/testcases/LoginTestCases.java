package com.snapdeal.qa.integration.testcases;

import static org.testng.Assert.assertTrue;

import java.util.ArrayList;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.snapdeal.qa.integration.pages.CartPage;
import com.snapdeal.qa.integration.pages.HomePage;
import com.snapdeal.qa.integration.pages.LoginPage;
import com.snapdeal.qa.integration.pages.MyAccountPage;
import com.snapdeal.qa.integration.pages.MyOrdersPage;
import com.snapdeal.qa.integration.pages.MyWishListPage;
import com.snapdeal.qa.integration.pages.PdpPage;
import com.snapdeal.qa.integration.utils.GetTCDetails;
import com.snapdeal.qa.integration.utils.JavaCoreCall;
import com.snapdeal.qa.integration.utils.WaitUtil;

public class LoginTestCases extends BaseTest {

	HomePage hp;
	WebDriver driver1 = null;
	LoginPage login = null;
	MyAccountPage obj_myAccount = null;
	MyOrdersPage obj_MyOrdersPage = null;
	MyWishListPage obj_MyWishListPage = null;

	/**
	 * @author kumar.ankush Basically used to pass current test class name in
	 *         Beforemethod of BaseTest or in configuration
	 */
	@BeforeClass
	public void abc() {
		GetTCDetails.setCurrentClassName2(this.getClass().getSimpleName());
	}

	@Test(enabled = false, description = "Need to update test case description.", priority = 0)
	public void lpcheckLoginLogout() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		myThreaddriver.get().get(baseURL);
		hp = new HomePage(myThreaddriver.get());
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		Object obj = hp.clickMyAccount();

		if (obj instanceof LoginPage && obj!= null) {
			login = (LoginPage) obj;
			MyAccountPage myaccount = login.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "6392972091", false);
			Assert.assertTrue(WaitUtil.urlToChange(myThreaddriver.get(), 4, "myaccount"));
			WaitUtil.sleep(4000);
			try {
				fn_logger_info("No push Occured");
				//	click_Element(hp.btnNoPush, "No Push");
				//Actions builder = new Actions(myThreaddriver.get());
			//	Actions seriesOfActions = builder
			//			.moveToElement(hp.btnNoPush)
			//			.click();
				hp.btnNoPush.click();
			}
			catch (Exception c){
				fn_logger_info("No push not occured::");
			}
WaitUtil.sleep(6000);
			myaccount.doLogout();
			fn_logger_info("logout successfully");
			//HomePage hp = myaccount.doLogout();
			//assertTrue(hp.checkgiLogout());

		}
	}

	/**
	 * @author puneet.kapoor Dated : 30-September-2019
	 * @throws Exception
	 */

	@Test(enabled = true, description = "Validate My Account url redirection", priority = 1)
	public void lpRedirectionMyAccount() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		login = new LoginPage(myThreaddriver.get(), baseURL + "myaccount");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		obj_myAccount = login.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "9560434732", false);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		Assert.assertTrue(obj_myAccount.myAccountPageValidate());
		Assert.assertTrue(myThreaddriver.get().getCurrentUrl().contains("myaccount"));
		fn_logger_info("Successfully landed and verified on My Account Page " + myThreaddriver.get().getCurrentUrl());
	}

	/**
	 * @author kumar.ankush Dated : 30-September-2019
	 * @throws Exception
	 */
	@Test(enabled = false, description = "Validate My Orders url redirrection", priority = 2)
	public void lpRedirectionMyOrders() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		login = new LoginPage(myThreaddriver.get(), baseURL + "myorders");

		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		obj_myAccount = login.loginUsingEmailAndPassword(myThreaddriver.get(), "shreya.kapoor@snapdeal.com", "snap@123",
				false);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		obj_MyOrdersPage = new MyOrdersPage(myThreaddriver.get());

		Assert.assertTrue(myThreaddriver.get().getCurrentUrl().contains("myorders"));
		fn_logger_info("Successfully landed and verified on My Orders Page " + myThreaddriver.get().getCurrentUrl());
	}

	/**
	 * @author kumar.ankush Dated : 30-September-2019
	 * @throws Exception
	 */
	@Test(enabled = false, description = "Validate My WishList url redirrection", priority = 3)
	public void lpRedirectionWishList() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		login = new LoginPage(myThreaddriver.get(), baseURL + "mywishlist");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		obj_myAccount = login.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "9560434732", false);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		obj_MyWishListPage = new MyWishListPage(myThreaddriver.get());

//		Assert.assertTrue(obj_MyWishListPage.validateWishListData());
		Assert.assertTrue(myThreaddriver.get().getCurrentUrl().contains("mywishlist"));
		fn_logger_info("Successfully landed and verified on My Wish List Page " + myThreaddriver.get().getCurrentUrl());
	}

	/**
	 * @author kumar.ankush Dated : 1-October-2019
	 * @throws Exception
	 */
	@Test(enabled = false, description = "Validate Errors on login page without email or mobile", priority = 3)
	public void lpErrorWithoutAnyDetail() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		login = new LoginPage(myThreaddriver.get(), baseURL + "signin");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		Assert.assertTrue(login.validateStaticContent(false));

		// JSON Object is quoted in double inverted comma's, so declared expected error
		// with double inverted comma's
		String expectedErrorValue = "\"" + "Mobile Number/Email is required to continue" + "\"";
		boolean bol = login.validateErrors("error", false).contains(expectedErrorValue);
		Assert.assertTrue(bol);
		Assert.assertTrue(login.validateStaticContent(false));
	}

	/**
	 * @author kumar.ankush Dated : 1-October-2019
	 * @throws Exception
	 */
	@Test(enabled = false, description = "Validate Errors on login page with invalid email", priority = 3)
	public void lpErrorInvalidEmail() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		login = new LoginPage(myThreaddriver.get(), baseURL + "signin");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		Assert.assertTrue(login.validateStaticContent(false));

		WaitUtil.JSSendKeys(myThreaddriver.get(), login.getUserIdFieldNew(), 10, "testInvalidEmail.Random");

		// JSON Object is quoted in double inverted comma's, so declared expected error
		// with double inverted comma's
		String expectedErrorValue = "\"" + "Your email ID seems incorrect, please re-check" + "\"";
		boolean bol = login.validateErrors("error", false).contains(expectedErrorValue);
		Assert.assertTrue(bol);
		Assert.assertTrue(login.validateStaticContent(false));
	}

	/**
	 * @author kumar.ankush Dated : 1-October-2019
	 * @throws Exception
	 */
	@Test(enabled = true, description = "Validate Errors on login page with invalid mobile", priority = 3)
	public void lpErrorInvalidMobile() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		login = new LoginPage(myThreaddriver.get(), baseURL + "signin");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		Assert.assertTrue(login.validateStaticContent(false));

		WaitUtil.JSSendKeys(myThreaddriver.get(), login.getPhoneNumberField(), 10, "99999");
		//WaitUtil.selAndJSClick(driver, getContinueButton1(), 5);



		// JSON Object is quoted in double inverted comma's, so declared expected error
		// with double inverted comma's
		String expectedErrorValue = "\"" + "There seems to be an error" + "\"";
		boolean bol = login.validateErrors("error", false).contains(expectedErrorValue);
		Assert.assertTrue(bol);
		Assert.assertTrue(login.validateStaticContent(false));
	}

	/**
	 * @author kumar.ankush Dated : 1-October-2019 updated by vinay.pawar on
	 *         24/11/2020
	 * @throws Exception
	 */
	@Test(enabled = false, description = "Validate Errors on login page with invalid password", priority = 3)
	public void lpErrorValidEmailAndInvalidPass() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		login = new LoginPage(myThreaddriver.get(), baseURL + "signin");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		Assert.assertTrue(login.validateStaticContent(false));

		WaitUtil.JSSendKeys(myThreaddriver.get(), login.getUserIdFieldNew(), 5, "web.blast2@gmail.com");
		WaitUtil.selAndJSClick(myThreaddriver.get(), login.getContinueButton1(), 5);
		WaitUtil.JSSendKeys(myThreaddriver.get(), login.getPasswordFieldNew(), 5, "inavalidPassword");

		// JSON Object is quoted in double inverted comma's, so declared expected error
		// with double inverted comma's
//		String expectedErrorValue = "\""+"Incorrect username or password"+"\"";
//		String expectedErrorValue = "\""+"We are unable to take request."+"\"";
//		String expectedErrorValue = "We are unable to take request.";
		String expectedErrorValue = "\"" + "Incorrect username or password" + "\"";
		ArrayList<String> actualErrorValue = login.validateErrors("error", false);
		Assert.assertEquals(actualErrorValue.get(0), expectedErrorValue);
		Assert.assertTrue(login.validateStaticContent(false));
	}

	/**
	 * @author kumar.ankush Dated : 1-October-2019
	 * @throws Exception
	 */
	@Test(enabled = false, description = "Validate Errors on login page with valid registered mobile and invalid OTP", priority = 3)
	public void lpErrorValidMobileAndInvalidOTP() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		login = new LoginPage(myThreaddriver.get(), baseURL + "signin");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		Assert.assertTrue(login.validateStaticContent(false));

		WaitUtil.JSSendKeys(myThreaddriver.get(), login.getUserIdFieldNew(), 5, "ENTER A NEW MOBILE NUMBER");
		WaitUtil.selAndJSClick(myThreaddriver.get(), login.getContinueButton1(), 5);
		// WaitUtil.selAndJSClick(myThreaddriver.get(), login.getBtn_loginWithOutPass(),
		// 5);

		Assert.assertTrue(login.getTxt_OTPTime().isDisplayed());
		Assert.assertTrue(login.getLnk_otpGoBack().isDisplayed());
		Assert.assertTrue(login.getLnk_otpGoBack().isEnabled());
		Assert.assertTrue(login.getTxt_MobNumber().isDisplayed());
		Assert.assertTrue(login.getTxt_MobNumber().getText().contains("9999999990"));

		WaitUtil.JSSendKeys(myThreaddriver.get(), login.getTxt_ipOTP(), 5, "0000");

		String expectedErrorValue = "\"" + "Incorrect verification code" + "\"";
		boolean bol = login.validateErrors("error", true).contains(expectedErrorValue);
		Assert.assertTrue(bol);
		Assert.assertTrue(login.validateStaticContent(true));

	}

	/**
	 * @author puneet.kapoor
	 * @throws Exception
	 */

	@Test(enabled = false, description = "Validate Signup for email address", priority = 4)
	public void lpLandingOnSignupPageNewEmail() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		login = new LoginPage(myThreaddriver.get(), baseURL + "signin");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		obj_myAccount = login.signupUsingNewEmail(myThreaddriver.get(), "testuser5890@gmail.com");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		WaitUtil.sleep(5000);
		Assert.assertTrue(login.getSignupPageText().isDisplayed());
		fn_logger_info("Signup page loaded successfully");
		Assert.assertTrue(login.validateStaticContent(false));

	}

	/**
	 * @author puneet.kapoor
	 * @throws Exception
	 */
	@Test(enabled = false, description = "Validate Signup for mobile number", priority = 5)
	public void lpLandingOnSignupPageNewMobile() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		login = new LoginPage(myThreaddriver.get(), baseURL + "signin");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		obj_myAccount = login.signupUsingNewEmail(myThreaddriver.get(), "9415066266");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		WaitUtil.sleep(5000);
		Assert.assertTrue(login.getSignupPageText().isDisplayed());
		fn_logger_info("Signup page loaded successfully");

	}

	/**
	 * @author puneet.kapoor
	 * @throws Exception NOTE - USE SINGLE ATTRIBUTE PRODUCT ONLY
	 */
	@Test(enabled = false, description = "Validate Signup for Bottom Card", priority = 6)
	public void lpSignupBottomCard() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		login = new LoginPage(myThreaddriver.get());
		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		PdpPage pdp = new PdpPage(myThreaddriver.get(), "/stealodeal-dark-brown-business-luxury/632287014439");

		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		WaitUtil.selAndJSClick(myThreaddriver.get(), pdp.getBtn_buyNow(), 5);
        WaitUtil.sleep(3000);
		if (pdp.getPdpBottomCard_Box().isDisplayed()) {

			pdp.buyNowViaBttomCardSignup2("9876543211");
//			WaitUtil.selAndJSClick(myThreaddriver.get(), login.getSignupPageText2(), 5);
//			Assert.assertTrue(login.getSignupPageText2().isDisplayed());
			fn_logger_info("Signup page loaded successfully");
		}
	}

	/**
	 * @author puneet.kapoor
	 * @throws Exception
	 */
	@Test(enabled = false, description = "Validate Signup for Add To Cart", priority = 7)
	public void lpSignupAddToCart() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		PdpPage pdp = new PdpPage(myThreaddriver.get(), "/trends-on-wall-baby-deers/667825354728");
		login = new LoginPage(myThreaddriver.get());
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		pdp.clickAddToCart();
		askDriverRoWait(5000);
		CartPage cartPage = pdp.goToCart(true, "Add To Cart");
		WaitUtil.selAndJSClick(myThreaddriver.get(), cartPage.getSelectPaymentOption(), 5);

		obj_myAccount = login.signupUsingNewEmail(myThreaddriver.get(), "testuser5890@gmail.com");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		Assert.assertTrue(login.getSignupPageText().isDisplayed());
		fn_logger_info("Signup page loaded successfully");

	}

	/**
	 * @author puneet.kapoor
	 * @throws Exception
	 */

	@Test(enabled = false, description = "Validate Signup for email address", priority = 4)
	public void lpVerifySignupNewEmailOldMobile() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		login = new LoginPage(myThreaddriver.get(), baseURL + "signin");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		obj_myAccount = login.signupUsingNewEmail(myThreaddriver.get(), "testuser5890@gmail.com");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		WaitUtil.sleep(3000);
		Assert.assertTrue(login.getSignupPageText2().isDisplayed());
		fn_logger_info("Signup page loaded successfully");
		Assert.assertTrue(login.validateStaticContent(false));

		WaitUtil.selAndJSClick(myThreaddriver.get(), login.getmobileNoDiv(), 5);
		login.getmobileNoDiv().sendKeys("9818461141");
		login.getNameDiv().sendKeys("Puneet");
		login.getBtnContinue().click();

		obj_myAccount = login.signupCompleteAjaxValidation(myThreaddriver.get());
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		fn_logger_info("Api Verified succesfully");

		login.getBtnContinueToSignin().click();
		Assert.assertTrue(login.getSignupPageText().isDisplayed());
		fn_logger_info("Redirected to Signin Page");
	}
	
	
	@Test(enabled = false, description = "Validate facebook signup flow", priority = 5)
	public void lpVerifyFacebookSignup() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		login = new LoginPage(myThreaddriver.get(), baseURL + "signin");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		Assert.assertTrue(login.facebookSignup());
	}

	@Test(enabled = false, description = "Validate new login singup", priority = 6)
	public void verifynewlogin() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
        fn_logger_info("Login via number");
	//	login = new LoginPage(myThreaddriver.get(), "https://msitepreprod.snapdeal.com/" + "signin");
		myThreaddriver.get().navigate().to("https://msiteapppreprod.snapdeal.com/signin");



		WebElement next = myThreaddriver.get().findElement(By.xpath("//*[@class='sd-btn--main-content']"));



		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		WebElement input = myThreaddriver.get().findElement(By.xpath("//*[@class='mobile-input sd-textfield typography-bodySemiBold typography-color-title']"));
		fn_logger_info("Phone no. : 8058490604");
        input.sendKeys("8058490604");

		next.click();
		WaitUtil.sleep(4000);

		WebElement loginwithpassword = myThreaddriver.get().findElement(By.xpath("//*[text()='LOGIN WITH PASSWORD']"));

		loginwithpassword.click();
		WebElement password = myThreaddriver.get().findElement(By.xpath("//*[@class='userInputBox no-err']"));
		fn_logger_info("Password : d1i1n0s7 ");
		password.sendKeys("d1i1n0s7");
		WaitUtil.sleep(4000);
		WebElement log2 = myThreaddriver.get().findElement(By.xpath("//div[@class='btn react-cta ripplelink opera-btn btn-primary']"));

		log2.click();

		fn_logger_info("Log via number is sucessful");
	}
	
	
}