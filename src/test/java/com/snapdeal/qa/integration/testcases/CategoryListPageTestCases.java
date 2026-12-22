package com.snapdeal.qa.integration.testcases;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.junit.Assert;
import org.openqa.selenium.WebElement;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.snapdeal.qa.integration.pages.FilterPage;
import com.snapdeal.qa.integration.pages.HomePage;
import com.snapdeal.qa.integration.pages.LoginPage;
import com.snapdeal.qa.integration.utils.GetTCDetails;
import com.snapdeal.qa.integration.utils.JavaCoreCall;
import com.snapdeal.qa.integration.utils.WaitUtil;

public class CategoryListPageTestCases  extends BaseTest {
	
	FilterPage objFilterPage; 
	HomePage objHomePage;
	LoginPage objLoginPage;

	
	/**
	 * @author kumar.ankush Basically used to pass current test class name in
	 *         Beforemethod of BaseTest or in configuration
	 */
	@BeforeClass
	public void abc() {
		GetTCDetails.setCurrentClassName2(this.getClass().getSimpleName());
	}

	
	/**
	 * @author kumar.ankush
	 * @throws Exception
	 */
	@Test(enabled = true, description = "Verify Category Xpath Tree Structure from HP footer ", priority = 14)
	public void clpRenoVerifiyFilterFunctionality() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		objLoginPage = new LoginPage(myThreaddriver.get(), baseURL, true);
		objLoginPage.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "8005587158", false);
		objHomePage = new HomePage(myThreaddriver.get());
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		Assert.assertTrue(objHomePage.getHpFooter().isEnabled());
		fn_logger_info("Checking Category Navigation Footer");

		WaitUtil.selAndJSClick(myThreaddriver.get(), objHomePage.getHpFooter(), 4);
		Assert.assertTrue(objHomePage.getCategoriesTab().isDisplayed());
//		objHomePage.selectivetestcategory().click();
//		objHomePage.selectivetestcategory2().click();


		List<WebElement> li_mainCategory = objHomePage.expandMainCategory();
		Assert.assertFalse(li_mainCategory.isEmpty());
		
		HashMap<String,ArrayList<WebElement>> map_subCategory = objHomePage.expandSubCategory(li_mainCategory);
		Assert.assertFalse(map_subCategory.isEmpty());

		Assert.assertTrue(objHomePage.subSubCategory(map_subCategory));
	fn_logger_info("successfully verified categpory xpath tree from hp footer");
	}
	
}
