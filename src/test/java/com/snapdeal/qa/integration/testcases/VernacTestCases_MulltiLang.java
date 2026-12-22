package com.snapdeal.qa.integration.testcases;

import java.util.Hashtable;
import java.util.List;

import com.snapdeal.qa.integration.utils.FileUtil;

import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import com.snapdeal.qa.integration.dataProvider.BSDataProvider;
import com.snapdeal.qa.integration.pages.HomePage;
import com.snapdeal.qa.integration.pages.LoginPage;
import com.snapdeal.qa.integration.pages.PdpPage;
import com.snapdeal.qa.integration.pages.VernacPage;
import com.snapdeal.qa.integration.utils.JavaCoreCall;

public class VernacTestCases_MulltiLang extends BaseTest {

	public static boolean Validate;
	public static String lang;
	public VernacPage ver;
	HomePage hp;
	PdpPage pdp;
	LoginPage lp;
	public List<WebElement> testString;

	/**
	 * This is a test method. Will delete it post trial
	 * 
	 * @param o
	 * @throws Exception
	 */

	@Test(dataProvider = "dp", dataProviderClass = BSDataProvider.class, enabled = true, priority = 1, description = "Verify Home Page text with multiple languages")
	public void verifyVernacOnHomePage(Hashtable<String, String> data) throws Exception {
		
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "9818461141", false);
		ver = new VernacPage(myThreaddriver.get());

		hp = new HomePage(myThreaddriver.get());
		
		ver.vernacIconForLanguageSelection(data.get("language"));
		fn_logger_info("Language selected as : "+ data.get("language"));

		FileUtil.softAssertWithASCII(FileUtil.asciiCodeConverter(data.get("SearchBox")), FileUtil.asciiCodeConverter(hp.getTxtSearchBox().getAttribute("placeholder")));
		fn_logger_info("Text Verified as : "+ data.get("SearchBox"));
		FileUtil.softAssertWithASCII(FileUtil.asciiCodeConverter(data.get("flashSaleNudge")), FileUtil.asciiCodeConverter(hp.getFlashSaleNudge().getText()));
		fn_logger_info("Text Verified as : "+ data.get("flashSaleNudge"));
		//FileUtil.softAssertWithASCII(FileUtil.asciiCodeConverter(data.get("getMyOrderTitle")), FileUtil.asciiCodeConverter(hp.getMyOrderTitle().getText()));
		
	}
	

//	@Test(dataProvider = "bsData", dataProviderClass = BSDataProvider.class, enabled = false, priority = 1, description = "Verify Vernac Icon on Homepage with Content of page in Hindi")
//	public void verifyMultiLanguageText(@Optional("") Object o) throws Exception {
//		methodName = new Object() {
//		}.getClass().getEnclosingMethod().getName();
//		setupBSCloud(o, methodName);
//		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
//
//		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
//		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
//		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "web.blast2@gmail.com", "aman1234");
//		ver = new VernacPage(myThreaddriver.get());
//
//		ver.vernacIconForLanguageSelection(VernacPage.languageCol);
//
//		PdpPage pdp = new PdpPage(myThreaddriver.get(), "/bhagya-lakshmi-womens-pride-traditional/626378729984");
//
//		String webbEle = ver.itemDetails.getText();
//		String webText = FileUtil.asciiCodeConverter(webbEle);
//		Assert.assertEquals(webText, VernacPage.getData("Sheet1", VernacPage.key));
//	}

}