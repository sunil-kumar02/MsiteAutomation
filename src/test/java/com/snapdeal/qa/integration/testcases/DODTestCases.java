package com.snapdeal.qa.integration.testcases;

import static org.testng.Assert.assertTrue;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.snapdeal.qa.integration.pages.DODPage;
import com.snapdeal.qa.integration.utils.GetTCDetails;
import com.snapdeal.qa.integration.utils.JavaCoreCall;

public class DODTestCases extends BaseTest {

	DODPage dealOfTheDay;
	WebDriver driver1 = null;

	// TEST CASES ARE COMMENTED BECAUSE DEAL OF DAY (DOD) HAS BEEN REMOVED FROM
	// MSITE AND WEBSITE

	/**
	 * @author kumar.ankush Basically used to pass current test class name in
	 *         Beforemethod of BaseTest or in configuration
	 */
	@BeforeClass
	public void abc() {
		GetTCDetails.setCurrentClassName2(this.getClass().getSimpleName());
	}

	@Test(enabled = false, priority = 0, description = "Need to put test case description here.")
	public void checkDODPageDesign() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		myThreaddriver.get().get(baseURL + "offers/deal-of-the-day");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		dealOfTheDay = new DODPage(myThreaddriver.get());
		assertTrue(dealOfTheDay.checkMainHeaderBanner());
		assertTrue(dealOfTheDay.checkSuperDealsHeader());
		assertTrue(dealOfTheDay.checkDealsOfTheDayHeader());
	}

	@Test(enabled = false, priority = 1, description = "Need to put test case description here.")
	public void checkDealsOfTheDayAndSuperDealsContent() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		myThreaddriver.get().get(baseURL + "offers/deal-of-the-day");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		dealOfTheDay = new DODPage(myThreaddriver.get());
		assertTrue(dealOfTheDay.superDealsExist());
		myThreaddriver.get().get(baseURL + "offers/deal-of-the-day");
		assertTrue(dealOfTheDay.normalDealsExist());
	}

}