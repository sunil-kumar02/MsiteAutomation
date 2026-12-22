package com.snapdeal.qa.integration.testcases;

import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.snapdeal.qa.integration.pages.LoginPage;
import com.snapdeal.qa.integration.pages.PdpPage;
import com.snapdeal.qa.integration.pages.VernacPage;
import com.snapdeal.qa.integration.utils.GetTCDetails;
import com.snapdeal.qa.integration.utils.JavaCoreCall;

public class VernacTestCases extends BaseTest {

	public static boolean Validate;
	public VernacPage ver;
	PdpPage pdp;
	LoginPage lp;

	/**
	 * @author kumar.ankush Basically used to pass current test class name in
	 *         Beforemethod of BaseTest or in configuration
	 */
	@BeforeClass
	public void abc() {
		GetTCDetails.setCurrentClassName2(this.getClass().getSimpleName());
	}

	/*
	 * @author vikas.kumar10
	 * @updated ashuvendra.patwa@snapdeal.com
	 */
	@Test(enabled = true, priority = 1, description = "Verify Vernac Icon on Homepage with Content of page in English")
	public void grHpVernacIconIsClickableOnHp() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);

		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "8005587158", false);
		//pdp = new PdpPage(myThreaddriver.get(), "/stealodeal-dark-brown-business-luxury/632287014439");
		ver = new VernacPage(myThreaddriver.get());
		
		String lang = ver.Vernac_Icon_To_English();
		fn_logger_info(" Vernac Icon is clickable on Homepage in English " + lang);
		Assert.assertTrue(lang.equalsIgnoreCase("Home"));
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		fn_logger_info(" Vernac Icon is clickable on Homepage in English " + lang);
	}

	/*
	 * @author vikas.kumar10
	 * @updated By: ashuvendra.patwa
	 */
	@Test(enabled = true, priority = 3, description = "Verify Vernac Icon on Homepage with Content of page in Hindi")
	public void grHpVernacIconInHindi() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		lp = new LoginPage(myThreaddriver.get(), baseURL, true);

		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "8005587158", false);
		ver = new VernacPage(myThreaddriver.get());

		String lang = ver.Vernac_Icon_to_Hindi();
		WebElement hindisearch = myThreaddriver.get().findElement(By.xpath("//span[@class='srch js-focus-search pre-placeholder' and text() = 'खोजें']"));
		Assert.assertTrue(hindisearch.isDisplayed());
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		fn_logger_info(
				" Vernac Icon is clickable on Homepage in Hindi Language with element containing Content" + lang);
	}

	/*
	 * @author vikas.kumar10
	 */
	@Test(enabled = false, priority = 2, description = "Verify the vernac Bottom widget helping modal ")
	public void grHpValidateBottomWidgetHelpingmodal() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "8005587158", false);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		VernacPage ver = new VernacPage(myThreaddriver.get());
		ver.Helping_Modal();
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
	}

	/*
	 * @author vikas.kumar10
	 */
	@Test(enabled =false)
	public void grHpBottomWidgetClick() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		VernacPage ver = new VernacPage(myThreaddriver.get());
		myThreaddriver.get().get("https://m.snapdeal.com");
		String lang = ver.Bottom_widget_click_to_English();
		
		
		Assert.assertEquals("Special Offer Products", lang);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		fn_logger_info(" The Content after Bottom widget click is::" + lang);
	}

	/*
	 * @author vikas.kumar10
	 */
	@Test(enabled = false, priority = 4, description = "verify the Vernac icon on PDP")
	public void grPdpValidateVernaconPDP() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);

		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "jain.manish@snapdeal.com", "mj9910065644",false);
		pdp = new PdpPage(myThreaddriver.get(), "/dot9ti9-mobile-stands-pack-of/634295535159");

		VernacPage ver = new VernacPage(myThreaddriver.get());
		Validate = ver.Vernac_on_PDP();
		Assert.assertTrue(Validate, "Vernac is not Visible on PDP");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		fn_logger_info(" The status After Verification of vernac on PDP is::" + Validate);

	}

	/*
	 * @author vikas.kumar10
	 */
	@Test(enabled = true, priority = 5, description = "Verify the vernac on PDP and Language of the page ")
	public void grPdpLanguageValidationOnPdp() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);

		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "8005587158", false);

		pdp = new PdpPage(myThreaddriver.get(), "/stealodeal-dark-brown-business-luxury/632287014439");
		VernacPage ver = new VernacPage(myThreaddriver.get());

		String lang = ver.Page_Language_on_PDP();
		Assert.assertTrue(lang.contains("ूट"));
	}

	/*
	 * @author-vikas.kumar10
	 * @updated By: ashuvendra.patwa
	 */
	@Test(enabled = true, priority = 5, description = "Verify the vernac on PDP and Language of the page ")
	public void grPdpLanguageValidationOnHomepage() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);

		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "8005587158", false);

		VernacPage vernac = new VernacPage(myThreaddriver.get());
		Map<String, List<String>> mapLanguage = vernac.languageValidationHomepage("hi");
		Map<String, List<String>> vernacData = vernac.vernacData("hi");
		List<String> lang = mapLanguage.get("hi");
		List<String> vernacDataFromUI = vernacData.get("hi");
		for (String language : vernacDataFromUI) {
			for (String vernacLang : lang) {
				if (vernacLang.contains(language)) {
					Assert.assertTrue(vernacLang.contains(language));
					fn_logger_info("Vernac Elements on ui " + vernacLang);
				}

			}
		}

	}

	/*
	 * @author-vikas.kumar10
	 */
	@Test(enabled = false, priority = 6, description = "Verify Vernac Icon on Homepage with Content of page in English")
	public void grHpLanguageValidationInMarathiAndPunjabi() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);

		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "8058490604", false);
		ver = new VernacPage(myThreaddriver.get());
		Assert.assertTrue(ver.validationInMarathiAndPunjabi());

	}

	/*
	 * @author-vikas.kumar10
	 * @updated By: ashuvendra.patwa
	 */
	@Test(enabled = true, priority = 7, description = "Verify Vernac Icon on Homepage with Content of page in English")
	public void grHpLanguageValidationInTamilAndTelugu() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);

		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "9818461141", false);
		ver = new VernacPage(myThreaddriver.get());
		Assert.assertTrue(ver.validationInTamilAndTelugu());

	}

}
