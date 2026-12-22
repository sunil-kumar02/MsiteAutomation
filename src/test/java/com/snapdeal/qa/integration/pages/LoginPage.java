package com.snapdeal.qa.integration.pages;

import java.util.ArrayList;
import java.util.HashMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;

import com.snapdeal.qa.integration.config.Config;
import com.snapdeal.qa.integration.testcases.BaseTest;
import com.snapdeal.qa.integration.utils.EventHandler;
import com.snapdeal.qa.integration.utils.GetJKeyValueJSON;
import com.snapdeal.qa.integration.utils.TrackNetworkReqResp;
import com.snapdeal.qa.integration.utils.WaitUtil;

import junit.framework.Assert;

public class LoginPage extends BasePage {
	WebDriver driver;

	@FindBy(xpath = "//a[contains(@title,'Snapdeal.com')]")
	private WebElement btn_sdLogo;

	@FindBy(xpath = "//*[@id='googleSignIn']")
	private WebElement btn_socialLoginGmail;

	@FindBy(xpath = "//*[text()='Facebook']")
	private WebElement btn_socialLoginFaceBook;

	@FindBy(id = "otpValueCode")
	private WebElement txt_ipOTP;

	@FindBy(id = "otp-timer")
	private WebElement txt_OTPTime;

	@FindBy(xpath = "//*[text()='Go Back']")
	private WebElement lnk_otpGoBack;

	@FindBy(xpath = "//*[@id='resendOtpCode']")
	private WebElement lnk_resendOTP;

	@FindBy(xpath = "//*[@class='mobile-only-otp']")
	private WebElement txt_MobNumber;

	@FindBy(xpath = "//*[contains(text(),'Login Without password') or contains(text(),'LOGIN WITH SMS CODE')]")
	private WebElement btn_loginWithOutPass;

	@FindBy(css = "section.login-card>div.screen1 input.userInputBox")
	private WebElement userIdField;

	//@FindBy(css = "div#react-login div.pos-relative:nth-child(2)>input.userInputBox")
	@FindBy(xpath = "//*[@class='sd-textfield-wrapper']")
	private WebElement userIdField1;


	@FindBy(css = "div.pos-relative.originalInput > input")
	private WebElement userIdField2;

	@FindBy(css = "input[name='j_password']")
	private WebElement passwordField;

	@FindBy(css = "div#react-login div.pos-relative:nth-child(3)>input.userInputBox")
	private WebElement passwordField1;

	@FindBy(id = "continueBtn")
	private WebElement continueButton;

	@FindBy(xpath = "//*[@class='sd-btn--content-wrapper']")
	private WebElement continueButton1;

	@FindBy(xpath = "//*[contains(text(),'Incorrect verification code')]")
	private WebElement txt_OTPErrorMsg;

	@FindBy(css = ".login-btn-uc") // to support both buyflow login and normal login
	private WebElement clickLoginButton;

	@FindBy(css = "div#react-login div.opera-btn:nth-child(1)")
	private WebElement clickLoginButton1;

	@FindBy(xpath = "//*[text()='Login Without password']")
	private WebElement btn_loginWithOTP;

	@FindBy(id = "passwordShowBtn")
	private WebElement loginUsingPasswordBtn;

	@FindBy(id = "otpBtn")
	private WebElement loginWithOtp;

	@FindBy(css = ".forgot-btn-ur")
	private WebElement forgotPassword;

	@FindBy(css = ".reset-btn-ur")
	private WebElement resetPassword;

	@FindBy(id = "forgotPasswordInput")
	private WebElement enterNewPassword;

	@FindBy(css = "#sformUpgrade input[name='j_mobile']")
	private WebElement enterMobileUpgrade;

	@FindBy(css = "#sformUpgrade input[name='j_password']")
	private WebElement enterPasswordUpgrade;

	@FindBy(css = "#sformUpgrade  input[name='j_name']")
	private WebElement enterName;

	@FindBy(css = ".login-btn-ur")
	private WebElement clickLoginUpgrade;

	@FindBy(id = "loginFromupgradeRecommended")
	private WebElement continueToLoginUpgrade;

	@FindBy(id = "loginFromSignup")
	private WebElement signUpToLoginBtn;

	@FindBy(css = ".signUpEditModal")
	private WebElement signupToLoginModal;

	@FindBy(id = "editSignup")
	private WebElement editSignUp;

	@FindBy(id = "editUpgradeRecommended")
	private WebElement editUpgradeRecommended;

	@FindBy(xpath = "//*[@id=\"userInput\"]")
	private WebElement loginUserName;

	@FindBy(xpath = "//*[@placeholder='Phone Number/ Email']")
	private WebElement FORCEloginUserName;

	@FindBy(xpath = "//*[@id=\"continueBtn\"]")
	private WebElement loginContinueButton;

	@FindBy(xpath = "//*[contains(text(),'Next')]")
	private WebElement FORCEloginContinueButton;

	@FindBy(xpath = "//*[@id=\"sform\"]/div[3]/input")
	private WebElement loginPassword;

	@FindBy(xpath = "//*[@placeholder='Password']")
	private WebElement FORCEloginPassword;

	@FindBy(xpath = "//*[contains(text(),'LOGIN WITH PASSWORD')]")
	private WebElement FORCEloginButton;

	@FindBy(xpath = "//*[@id=\"sform\"]/div[5]")
	private WebElement loginButton;

	@FindBy(css = "div.signOutIcon>a.continuebutton>span.rightBlock")
	private WebElement btnSignOut;

	@FindBy(css = "ul#footerContainer")
	private WebElement pageFooter;

	@FindBy(xpath = "//*[@class='sd-input-box']")
	private WebElement userIdFieldNew;

	@FindBy(css = "div.btn-primary")
	private WebElement continueButtonNew;

	@FindBy(css = "input.userInputBox:nth-child(1)")
	private WebElement passwordFieldNew;

	@FindBy(css = "div.btn-primary")
	private WebElement clickLoginButtonNew;

	@FindBy(css = "div.btn.react-cta.ripplelink.opera-btn.btn-primary")
	private WebElement choosePassword;
	String baseURL;

	@FindBy(css = "#headerContainer > div.hdr-top.lfloat.width-100 > a.accntLogIn_h > span")
	private WebElement loginIconHeader;

	@FindBy(xpath = "//div[@class='headerText']")
	private WebElement signupText;

	@FindBy(xpath = "//span[text()='Create account on Snapdeal']")
	private WebElement signupText2;

	@FindBy(xpath = "//input[@class='userInputBox mt-20 no-err  mobile-validate type-number']")
	private WebElement divMobileNo;

	@FindBy(xpath = "//*[@id='react-login']/div/section/div/div/div/div[2]/div[3]/input")
	private WebElement divName;

	@FindBy(xpath = "//div[@class='btn react-cta ripplelink opera-btn btn-primary']")
	private WebElement btnContinue;

	@FindBy(xpath = "//div[@class='btn react-cta ripplelink opera-btn btn-primary btn-secondary']")
	private WebElement btnContinueToSignin;

	@FindBy(xpath="//*[@class='social-button fbLogin']")
	private WebElement fbLoginButtonFromSnapdeal;
	
	@FindBy(xpath="//*[@name='email']")
	private WebElement fbUsername;
	
	@FindBy(xpath="//*[@name='pass']")
	private WebElement fbPassword;
	
	@FindBy(xpath="//*[@name='login']")
	private WebElement fbLoginButton;
	
	@FindBy(xpath="(//*[@type='submit'])[1]")
	private WebElement continueOnSnapdealOnFb;
	
	
	
	///////////////////////////////////////////////// *******************LOCATORS
	///////////////////////////////////////////////// LOC********************//////////////////////////////////////////////////////////////////////
	public LoginPage(WebDriver Driver_ST) throws Exception {
		this.driver = Driver_ST;
		super.Driver_N = driver;
		PageFactory.initElements(new AjaxElementLocatorFactory(driver, 8), this);

		Config config = Config.getInstance();
		baseURL = config.getConfig("baseURL", BaseTest.environment, true);
	}

	public LoginPage(WebDriver driver2, String url) {
		this.driver = driver2;
		super.Driver_N = driver;
		PageFactory.initElements(new AjaxElementLocatorFactory(driver, 8), this);
//		driver.get("https://m.snapdeal.com/");
//		driver.findElement(By.xpath("//*[text()='Profile']")).click();
		driver.get(url);
		try {
			WaitUtil.explicitWaitByVisibilityOfElement(driver, 5, userIdField1);
		} catch (Exception e) {
			try {
				waitForElementToVisible(userIdField);
			} catch (Exception e1) {
				try {
					waitForElementToVisible(userIdField2);
				} catch (Exception e2) {
					fn_logger_fail("User is supposed to be on login page however it does not seem the case as of now");
					e2.printStackTrace();

				}
			}
		}

		Config config = Config.getInstance();
		baseURL = config.getConfig("baseURL");

	}

	public LoginPage(WebDriver driver2, String url, boolean bol) {
		url = url + "signin";
		this.driver = driver2;
		super.Driver_N = driver;
		PageFactory.initElements(new AjaxElementLocatorFactory(driver, 8), this);

		driver.get(url);
		Config config = Config.getInstance();
		baseURL = config.getConfig("baseURL", BaseTest.environment, true);
	}

	public WebElement getLoginUserName() {
		return loginUserName;
	}

	public WebElement getLoginContinueButton() {
		return loginContinueButton;
	}

	public WebElement getLoginPassword() {
		return loginPassword;
	}

	public WebElement getLoginButton() {
		return loginButton;
	}

	public void enterUserID(String userID, boolean isLoginPage) throws Exception {
		if (baseURL.contains("msitepreprod")) {
			enter_Data(getUserIdFieldNew(), userID, isLoginPage);
		} else {
			try {
				enter_Data(userIdField1, userID, isLoginPage);
			} catch (Exception e) {
				try {
					enter_Data(userIdField, userID, isLoginPage);
				} catch (Exception e1) {
					try {
						enter_Data(userIdField2, userID, isLoginPage);
					} catch (Exception e2) {
						fn_logger_info("user input field not found " + userIdField2);
						throw e2;
					}
				}
			}
		}
	}

	public void clickContinue() throws Exception {
		if (baseURL.contains("msitepreprod")) {
			click_Element(continueButtonNew, "continueButton");
		} else {
			try {
				click_Element(getContinueButton1(), "continueButton");
			} catch (Exception e) {
				try {
					click_Element(continueButton, "continueButton");
				} catch (Exception e1) {
					fn_logger_info("continue btn not found");
					throw e1;
				}
			}
		}
	}

	public void enterPassword(String password) throws Exception {
		if (baseURL.contains("msiteapppreprod"))
			enter_Data(getPasswordFieldNew(), password);
		else {

			try {
				enter_Data(passwordField1, password);
			} catch (Exception e) {

				try {
					enter_Data(passwordField, password);
				} catch (Exception e1) {
					fn_logger_info("passwordField not found");
					throw e1;
				}
			}
		}

	}

	public void submitLoginForm() throws Exception {

//		click_Element(clickLoginButtonNew, "clickLoginButton");
		if (baseURL.contains("msiteapppreprod")) {
			click_Element(clickLoginButtonNew, "clickLoginButton");
		} else if (BaseTest.environment.contains("Stage")) {
			WebElement btn_LoginWithOTP = driver
					.findElement(By.xpath("//div[contains(text(),'LOGIN WITHOUT PASSWORD') and @class]"));
			WaitUtil.selAndJSClick(driver, btn_LoginWithOTP, 10);
			Thread.sleep(1000);
			WaitUtil.explicitWaitByVisibilityOfElement(driver, 100,
					driver.findElement(By.xpath("//input[@class='verifyInput']")));
			driver.findElement(By.xpath("//input[@class='verifyInput']")).sendKeys("1234");
		} else {
			try {
				click_Element(clickLoginButton1, "clickLoginButton");
			} catch (Exception e) {
				try {
					click_Element(clickLoginButton, "clickLoginButton");
				} catch (Exception e1) {
					fn_logger_info("login btn not found");
					throw e1;
				}
			}
		}
	}

	public void login(String username, String password) {

		try {
			enter_Data(getLoginUserName(), username);
			click_Element(getLoginContinueButton(), "loginContinue");
			enter_Data(getLoginPassword(), password);
			click_Element(getLoginButton(), "LoginButton");
		} catch (Exception e) {
			fn_logger_info(e.getMessage());
		}
	}

	public CheckOutPage FORCElogin(String username, String password) {

		try {
			WaitUtil.JSSendKeys(driver, FORCEloginUserName, 3, username);
			fn_logger_info("entered user name : " + username);
			WaitUtil.selAndJSClick(driver, FORCEloginContinueButton, 3);
			fn_logger_info("clicked on continue button");
			WaitUtil.JSSendKeys(driver, FORCEloginPassword, 3, password);
			fn_logger_info("entered password: " + password);
			WaitUtil.selAndJSClick(driver, FORCEloginButton, 3);
			fn_logger_info("clicked on continue button");

			Assert.assertTrue(WaitUtil.urlToChange(driver, 2, "checkout"));
			return new CheckOutPage(driver);

		} catch (Exception e) {
			fn_logger_info(e.getMessage());
		}
		return null;
	}

	/*
	 * @author kumar.ankush
	 * Dated - 10-December-2020
	 */
	public boolean stgLoginViaOTP(WebDriver driver, String userID, String otp) throws InterruptedException {
		
		WebElement ip_userID = driver.findElement(By.cssSelector("input.userInputBox"));
		WaitUtil.JSSendKeys(driver, ip_userID, 4, userID);
		driver.findElement(By.cssSelector(".btn")).click();
		
		Thread.sleep(2000);
		
		WebElement ip_otp  = WaitUtil.explicitWaitByVisibilityOfElement(driver, 10, 
				driver.findElement(By.cssSelector("input.verifyInput")));
		WaitUtil.JSSendKeys(driver, ip_otp, 8, otp);
		Assert.assertTrue(WaitUtil.urlToChange(driver, 8, "c2p"));
		
		return true;
	}
	
	public MyAccountPage loginUsingEmailAndPassword(WebDriver driver, String emailId, String password, boolean bol)
			throws InterruptedException {
		fn_logger_info("Logging using email and password :: " + emailId /*+ " / " + password*/);

		WaitUtil.JSSendKeys(driver, getUserIdFieldNew(), 5, emailId);
		WaitUtil.selAndJSClick(driver, continueButtonNew, 5);
		WaitUtil.JSSendKeys(driver, getPasswordFieldNew(), 5, password);
		WaitUtil.selAndJSClick(driver, clickLoginButtonNew, 5);

		if (bol) {
			TrackNetworkReqResp obj = new TrackNetworkReqResp(driver);
			HashMap<String, String> map = obj.tracking("login_security_check", null, "POST");

			Assert.assertTrue(map.get("RESPONSE CODE").equalsIgnoreCase("200"));
//				ArrayList<String> li = new GetJKeyValueJSON().GetJKeyValueJSON2(map.get("RESPONSE BODY"),"message");
//				Assert.assertTrue(map.get("RESPONSE BOBY").contains("Login is successful"));
			fn_logger_info("Login API Response :: " + map.get("RESPONSE BODY"));
			return new MyAccountPage(driver);
		}

		try {
			WaitUtil.urlToChange(driver, 4, "loginSuccess=success");
			return new MyAccountPage(driver);
		} catch (Exception e) {
			try {
				WaitUtil.urlToChange(driver, 4, "myaccount");
				return new MyAccountPage(driver);
			} catch (Exception e1) {
				try {
					WaitUtil.urlToChange(driver, 4, "mywishlist");
					return new MyAccountPage(driver);
				} catch (Exception e2) {
					try {
						WaitUtil.urlToChange(driver, 4, "myorders");
						return new MyAccountPage(driver);
					} catch (Exception e3) {
						WaitUtil.urlToChange(driver, 4, "");
						return new MyAccountPage(driver);
					}
				}
			}
		}
	}

	public WebElement getPhoneNumberField() {
		return phoneNumberFieldNew;
	}

	public WebElement getOTPBox1() {
		return getOTPBox1;
	}
	public WebElement getOTPBox2() {
		return getOTPBox2;
	}
	public WebElement getOTPBox3() {
		return getOTPBox3;
	}
	public WebElement getOTPBox4() {
		return getOTPBox4;
	}
	@FindBy(xpath = "//*[@class='mobile-input sd-textfield typography-bodySemiBold typography-color-title']")
	public WebElement phoneNumberFieldNew;



	@FindBy(xpath ="//input[@id='otp-input-1']")
	private WebElement getOTPBox1;

	@FindBy(xpath ="//input[@id='otp-input-2']")
	private WebElement getOTPBox2;

	@FindBy(xpath ="//input[@id='otp-input-3']")
	private WebElement getOTPBox3;
	@FindBy(xpath ="//input[@id='otp-input-4']")
	private WebElement getOTPBox4;

	//@FindBy(xpath = "//*[@class='sd-btn--content-wrapper']")
	//public WebElement continueButton;



	public MyAccountPage loginUsingPhoneNumberAndOTP(WebDriver driver, String phoneNumber, boolean bol)
			throws InterruptedException {
		fn_logger_info("Logging in using phone number :: " + phoneNumber);


		// Input the phone number
		WaitUtil.JSSendKeys(driver, getPhoneNumberField(), 5, phoneNumber);
		//WaitUtil.selAndJSClick(driver, continueButtonNew, 5);

		// Static OTP is "1234"
		String otp = "1234";

		for (int i = 0; i < otp.length(); i++) {
			char digit = otp.charAt(i);
			// Use the index to send keys directly
			switch (i) {
				case 0:
					WaitUtil.JSSendKeys(driver, getOTPBox1(), 5, String.valueOf(digit));
					break;
				case 1:
					WaitUtil.JSSendKeys(driver, getOTPBox2(), 5, String.valueOf(digit));
					break;
				case 2:
					WaitUtil.JSSendKeys(driver, getOTPBox3(), 5, String.valueOf(digit));
					break;
				case 3:
					WaitUtil.JSSendKeys(driver, getOTPBox4(), 5, String.valueOf(digit));
					break;
			}
		}


		// Network request validation remains the same
		if (bol) {
			TrackNetworkReqResp obj = new TrackNetworkReqResp(driver);
			HashMap<String, String> map = obj.tracking("login_security_check", null, "POST");

			Assert.assertTrue(map.get("RESPONSE CODE").equalsIgnoreCase("200"));
			fn_logger_info("Login API Response :: " + map.get("RESPONSE BODY"));
			return new MyAccountPage(driver);
		}

		// URL change verification for login success remains the same
		try {
			WaitUtil.urlToChange(driver, 4, "loginSuccess=success");
			return new MyAccountPage(driver);
		} catch (Exception e) {
			try {
				WaitUtil.urlToChange(driver, 4, "myaccount");
				return new MyAccountPage(driver);
			} catch (Exception e1) {
				try {
					WaitUtil.urlToChange(driver, 4, "mywishlist");
					return new MyAccountPage(driver);
				} catch (Exception e2) {
					try {
						WaitUtil.urlToChange(driver, 4, "myorders");
						return new MyAccountPage(driver);
					} catch (Exception e3) {
						WaitUtil.urlToChange(driver, 4, "");
						return new MyAccountPage(driver);
					}
				}
			}
		}
	}


	public MyAccountPage loginUsingEmailAndPassword(WebDriver driver, String emailId, String password) {
		try {
			fn_logger_info("Logging using email and password");
			enterUserID(emailId, true);
			clickContinue();
			enterPassword(password);
			submitLoginForm();
			waitForElementToVisible(pageFooter);
			fn_logger_info("Login Successfull");
		} catch (Exception e) {
			System.out.println(e.getMessage());
			return null;
		}
		return new MyAccountPage(driver);
	}


	/**
	 * @author kumar.ankush Dated : 01-October-2019
	 * @param eventJSONData
	 * @param eventName
	 * @throws InterruptedException
	 * 
	 */
	public ArrayList<String> validateErrors(String eventName, boolean bol) throws InterruptedException {
		if (!bol) {
			WaitUtil.selAndJSClick(driver, getContinueButton1(), 5);
		}
		fn_logger_info("Clicked on Next button");

		// Below statement will fetch the json or data fired by the event
		// (eventName="error")
		String eventJSONData = (String) new EventHandler(driver).getEventData("eventData", true, eventName);
		fn_logger_info("JSON Fired via event = " + eventName + " :: " + eventJSONData);

		ArrayList<String> errorList = null;

		if (eventJSONData.contains("string") && !(eventJSONData == null)) {
			errorList = new GetJKeyValueJSON().GetJKeyValueJSON2(eventJSONData, "string");
			fn_logger_info("Error Value appeared on UI :: " + errorList);
			return errorList;
		}
		return null;
	}

	public WebElement getSignupPageText() {
		return signupText;
	}

	public WebElement getSignupPageText2() {
		return signupText2;
	}

	public MyAccountPage signupUsingNewEmail(WebDriver driver, String emailId) {
		try {
			fn_logger_info("Signin up using new email :: " + emailId);

			WaitUtil.JSSendKeys(driver, getUserIdFieldNew(), 8, emailId);
			WaitUtil.selAndJSClick(driver, continueButtonNew, 8);
		} catch (Exception e) {
			fn_logger_info(e.getMessage());
			return null;
		}
		return new MyAccountPage(driver);
	}

	public MyAccountPage signupCompleteAjaxValidation(WebDriver driver) throws Exception {
		// fn_logger_info("Logging using email and password :: "+emailId+" /
		// "+password);

		TrackNetworkReqResp obj = new TrackNetworkReqResp(driver);
		HashMap<String, String> map = obj.tracking("signupCompleteAjax", null, "POST");

		Assert.assertTrue(map.get("RESPONSE CODE").equalsIgnoreCase("200"));
		Assert.assertTrue(
				map.get("RESPONSE BODY").contains("A Snapdeal account with this email/mobile number already exists"));

//			ArrayList<String> li = new GetJKeyValueJSON().GetJKeyValueJSON2(map.get("RESPONSE BODY"),"message");
//			Assert.assertTrue(map.get("RESPONSE BOBY").contains("Login is successful"));

		fn_logger_info("Signup API Response :: " + map.get("RESPONSE BODY"));
		return new MyAccountPage(driver);

	}

	public boolean validateStaticContent(boolean tempBol) {
		Assert.assertTrue(btn_sdLogo.isDisplayed());
		Assert.assertTrue(btn_sdLogo.isEnabled());
		fn_logger_info("Verified SnapDeal Logo");

		if (tempBol) {
			Assert.assertTrue(lnk_otpGoBack.isDisplayed());
			Assert.assertTrue(lnk_otpGoBack.isEnabled());
			fn_logger_info("Verified Go Back Link");
			WaitUtil.selMoveToEle(driver, lnk_resendOTP, 31);

			Assert.assertTrue(lnk_resendOTP.isDisplayed());
			Assert.assertTrue(lnk_resendOTP.isEnabled());
			fn_logger_info("Verified Resend OTP Button");
		} else if (!tempBol) {
//			Assert.assertTrue(btn_loginWithOTP.isDisplayed());
//			Assert.assertTrue(btn_loginWithOTP.isEnabled());
//			fn_logger_info("Verified Login via OTP button");

//			Assert.assertTrue(btn_socialLoginGmail.isDisplayed());
//			Assert.assertTrue(btn_socialLoginGmail.isEnabled());
//			fn_logger_info("Verified Social Login via Gmail button");

//			Assert.assertTrue(btn_socialLoginFaceBook.isDisplayed());
//			Assert.assertTrue(btn_socialLoginFaceBook.isEnabled());
//			fn_logger_info("Verified Social Login via FaceBook button");
		}

		return true;
	}

	public MyAccountPage signupUsingNewMobile(WebDriver driver, String mobileNo) {
		try {
			fn_logger_info("Signin up using new mobile number :: " + mobileNo);

			WaitUtil.JSSendKeys(driver, getUserIdFieldNew(), 10, mobileNo);
			WaitUtil.selAndJSClick(driver, continueButtonNew, 10);
		} catch (Exception e) {
			fn_logger_info(e.getMessage());
			return null;
		}
		return new MyAccountPage(driver);
	}

	
	public boolean facebookSignup()
	{
		WaitUtil.selAndJSClick(driver, fbLoginButtonFromSnapdeal, 10);
		fn_logger_info("succesfully clicked on fbSignUp Button");
		String fbPage=driver.getCurrentUrl();
		fn_logger_pass("fbPage redirection link--------------------->"+fbPage);
		Assert.assertTrue(fbPage.contains("https://m.facebook.com/"));
		
		fn_logger_info("succesfully redirected to fbPage on clicking on fb button");
		
		WaitUtil.JSSendKeys(driver, fbUsername, 5, "100075388855666");
		WaitUtil.JSSendKeys(driver, fbPassword, 5, "m0j4pkc5hz5");
		//used login ashuvendra@snapdeal.com snap1234
		WaitUtil.selAndJSClick(driver, fbLoginButton, 10);
		
		//WaitUtil.selAndJSClick(driver, continueOnSnapdealOnFb, 10);
		
		//fn_logger_info("sucsessfully clicked on continue on snapdeal on fbPage");
		
	String checkRedirection=driver.getCurrentUrl();
	WaitUtil.sleep(4000);
		Assert.assertTrue(checkRedirection.contains("m.snapdeal.com"));
		
		
		fn_logger_info("sucsessfully logged in to snapdeal homepage from facebook");
		
		return true;
		
		
		}
	
	
	public WebElement getUserIdFieldNew() {
		return userIdFieldNew;
	}

	public void setUserIdFieldNew(WebElement userIdFieldNew) {
		this.userIdFieldNew = userIdFieldNew;
	}

	public WebElement getPasswordFieldNew() {
		return passwordFieldNew;
	}

	public void setPasswordFieldNew(WebElement passwordFieldNew) {
		this.passwordFieldNew = passwordFieldNew;
	}

	public WebElement getContinueButton1() {
		return continueButton1;
	}

	public void setContinueButton1(WebElement continueButton1) {
		this.continueButton1 = continueButton1;
	}

	public WebElement getSdLogo() {
		return btn_sdLogo;
	}

	public void setSdLogo(WebElement sdLogo) {
		this.btn_sdLogo = sdLogo;
	}

	public WebElement getTxt_ipOTP() {
		return txt_ipOTP;
	}

	public void setTxt_ipOTP(WebElement txt_ipOTP) {
		this.txt_ipOTP = txt_ipOTP;
	}

	public WebElement getTxt_OTPTime() {
		return txt_OTPTime;
	}

	public void setTxt_OTPTime(WebElement txt_OTPTime) {
		this.txt_OTPTime = txt_OTPTime;
	}

	public WebElement getLnk_otpGoBack() {
		return lnk_otpGoBack;
	}

	public void setLnk_otpGoBack(WebElement lnk_otpGoBack) {
		this.lnk_otpGoBack = lnk_otpGoBack;
	}

	public WebElement getTxt_MobNumber() {
		return txt_MobNumber;
	}

	public void setTxt_MobNumber(WebElement txt_MobNumber) {
		this.txt_MobNumber = txt_MobNumber;
	}

	public WebElement getBtn_loginWithOutPass() {
		return btn_loginWithOutPass;
	}

	public void setBtn_loginWithOutPass(WebElement btn_loginWithOutPass) {
		this.btn_loginWithOutPass = btn_loginWithOutPass;
	}

	public WebElement getTxt_OTPErrorMsg() {
		return txt_OTPErrorMsg;
	}

	public void setTxt_OTPErrorMsg(WebElement txt_OTPErrorMsg) {
		this.txt_OTPErrorMsg = txt_OTPErrorMsg;
	}

	public WebElement getmobileNoDiv() {
		return divMobileNo;
	}

	public WebElement getNameDiv() {
		return divName;
	}

	public WebElement getBtnContinue() {
		return btnContinue;
	}

	public WebElement getBtnContinueToSignin() {
		return btnContinueToSignin;
	}

}
