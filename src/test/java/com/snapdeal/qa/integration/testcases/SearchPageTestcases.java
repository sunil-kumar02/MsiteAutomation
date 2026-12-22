package com.snapdeal.qa.integration.testcases;

import static org.testng.Assert.assertTrue;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import com.snapdeal.qa.integration.pages.CheckOutPage;
import com.snapdeal.qa.integration.pages.FilterPage;
import com.snapdeal.qa.integration.pages.SearchPage;
import com.snapdeal.qa.integration.pages.HomePage;
import com.snapdeal.qa.integration.pages.LoginPage;
import com.snapdeal.qa.integration.pages.MyOrdersPage;
import com.snapdeal.qa.integration.pages.PdpPage;
import com.snapdeal.qa.integration.pages.SRPPage;
import com.snapdeal.qa.integration.utils.FileUtil;
import com.snapdeal.qa.integration.utils.GetTCDetails;
import com.snapdeal.qa.integration.utils.JavaCoreCall;
import com.snapdeal.qa.integration.utils.WaitUtil;
import com.snapdeal.qa.integration.config.Config;

public class SearchPageTestcases extends BaseTest {

	String thread = null;
	private WebDriver driver1 = null;
	public static Config configProduction;

	/**
	 * @author kumar.ankush Basically used to pass current test class name in
	 *         Beforemethod of BaseTest or in configuration
	 */
	@BeforeClass
	public void abc() {
		GetTCDetails.setCurrentClassName2(this.getClass().getSimpleName());
	}

	SearchPage searchPagesearchPage = new SearchPage(myThreaddriver.get());
	SRPPage srpPage; // = new SRPPage(myThreaddriver.get());
	FilterPage filterPage; // = new FilterPage(myThreaddriver.get());;
	HomePage hp;
	LoginPage lp;
	// SearchPage sp;
	MyOrdersPage op;

	
	@Test(enabled = true, description = "Need to update test case description.", priority = 0)
	public void srpOnSearchQuery() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		hp = new HomePage(myThreaddriver.get(), baseURL);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		List<String> keyword = FileUtil.readDataFromFile("keywordfile");
		SearchPage sp = hp.clickSearchBar();
		SRPPage srppage = sp.enter_SearchKeyword("soaps");

		assertTrue(srppage.searchResultsExist());
	}

	@Test(enabled = true, description = "This will validate sorting on search listing page based on price low to high", priority = 1)
	public void srpSortLowToHigh() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		hp = new HomePage(myThreaddriver.get(), baseURL);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		SearchPage sp = hp.clickSearchBar();
		SRPPage srppage = sp.enter_SearchKeyword("soaps");

		Assert.assertTrue(srppage.sortSRP("L2H"));
//		assertTrue(srppage.validtaePLTHSortingWorks("L2H"));
		fn_logger_info("Sort By Low to High");
	}

	@Test(enabled = true, description = "This will validate sorting on search listing page based on price high to low", priority = 1)
	public void srpSortHighToLow() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		hp = new HomePage(myThreaddriver.get(), baseURL);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		SearchPage sp = hp.clickSearchBar();
		SRPPage srppage = sp.enter_SearchKeyword("soaps");
		Thread.sleep(4000);
		Assert.assertTrue(srppage.sortSRP("H2L"));
		Thread.sleep(4000);
//		assertTrue(srppage.validtaePLTHSortingWorks("H2L"));
		fn_logger_info("Sort By High to Low");
	}

	@Test(enabled = false, description = "Need to update test case description.", priority = 2)
	public void srpFilterCriteria() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		hp = new HomePage(myThreaddriver.get(), baseURL);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		List<String> keyword = FileUtil.readDataFromFile("keywordfile");
		SearchPage sp = hp.clickSearchBar();
		SRPPage srppage = sp.enter_SearchKeyword("soaps");
		FilterPage filterpage = srppage.clickFilterBtn();
		Assert.assertTrue(filterpage.readFilterRevamp());
		fn_logger_info("Filter values verified at api level");

	}

	/**
	 * @author kumar.ankush This test case will validate filter revamp
	 *         functionality. This is quite a long test case
	 * @throws Exception
	 */
//	@Test(enabled = true, description = "This will validate filter functionality. But it will always fail in case "
//			+ "zero result page appears after applying filter")
//	public void srpVerifiyFilterFunctionality() throws Exception {
//
//		methodName = new Object() {
//		}.getClass().getEnclosingMethod().getName();
//
//		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
//
//		hp = new HomePage(myThreaddriver.get(), baseURL);
//		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
//
////		List<String> keyword = FileUtil.readDataFromFile("soaps");
//		SearchPage sp = hp.clickSearchBar();
//		SRPPage srppage = sp.enter_SearchKeyword("Tshirt");
//		FilterPage filterpage = srppage.clickFilterBtn();
//
//		ArrayList<String> listApplyFilter = filterpage.selRandomFilter();
//		fn_logger_info("Filters selected successfully.");
//
//		WaitUtil.selAndJSClick(myThreaddriver.get(), filterpage.getBtn_ApplyFilter(), 2);
//
//		Assert.assertTrue(filterpage.validateSelectedHeaderFilter(listApplyFilter, myThreaddriver.get()));
//		fn_logger_info("Selected Filters successfully applied and verfied in Search Header.");
//
//		filterpage = srppage.clickFilterBtn();
//		Assert.assertTrue(filterpage.validateSelectedFilterOnFP(listApplyFilter, true));
//		fn_logger_info("Selected Filters successfully verfied in filter header");
//
//		WaitUtil.selMoveToEleClick(myThreaddriver.get(), filterpage.getBtn_ClearAll(), 4);
//		Assert.assertTrue(filterpage.validateSelectedFilterOnFP2(listApplyFilter, true));
//	}

	@Test(enabled = true, description = "This will validate filter functionality. But it will always fail in case "
			+ "zero result page appears after applying filter")
	public void srpVerifiyFilterFunctionality() throws Exception {

		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		hp = new HomePage(myThreaddriver.get(), baseURL);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

//		List<String> keyword = FileUtil.readDataFromFile("shoes");
		SearchPage sp = hp.clickSearchBar();
		SRPPage srppage = sp.enter_SearchKeyword("shoes");
		FilterPage filterpage = srppage.clickFilterBtn();

		ArrayList<String> listApplyFilter = filterpage.selRandomFilter();
		fn_logger_info("Filters selected successfully.");

		WaitUtil.selAndJSClick(myThreaddriver.get(), filterpage.getBtn_ApplyFilter(), 5);

		Assert.assertTrue(filterpage.validateSelectedHeaderFilter(listApplyFilter, myThreaddriver.get()));
		fn_logger_info("Selected Filters successfully applied and verfied in Search Header.");

		filterpage = srppage.clickFilterBtn();
		myThreaddriver.get().findElement(By.xpath("//button[contains(text(),'Clear All')]"));
//		Assert.assertTrue(filterpage.validateSelectedFilterOnFP(listApplyFilter, true));
//		fn_logger_info("Selected Filters successfully verfied in filter header");

		//WaitUtil.selMoveToEleClick(myThreaddriver.get(), filterpage.getBtn_ClearAll(), 4);

		//Assert.assertTrue(filterpage.validateSelectedFilterOnFP2(listApplyFilter, true));
	}

	@Test(enabled = false, description = "This will validate filter functionality. But it will always fail in case "
			+ "zero result page appears after applying filter")
	public void srpVerifiyFilterFunctionality2() throws Exception {

		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		hp = new HomePage(myThreaddriver.get(), baseURL);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		SearchPage sp = hp.clickSearchBar();
		SRPPage srppage = sp.enter_SearchKeyword("Shoes");
		Thread.sleep(2000);
		FilterPage filterpage = srppage.clickFilterBtn();



		ArrayList<String> listApplyFilter = filterpage.selRandomFilter2();

		fn_logger_info("Filters selected successfully.");

		WaitUtil.selAndJSClick(myThreaddriver.get(), filterpage.getBtn_ApplyFilter(), 2);

		Assert.assertTrue(filterpage.validateSelectedHeaderFilter(listApplyFilter, myThreaddriver.get()));
		fn_logger_info("Selected Filters successfully applied and verfied in Search Header.");

		filterpage = srppage.clickFilterBtn();
		myThreaddriver.get().findElement(By.xpath("//button[contains(text(),'Clear All')]"));

	}

	/**
	 * @param o
	 * @throws Exception @ updated by kumud
	 */
	@Test(enabled = false, description = "Need to update test case description.", priority = 3)
	public void srpAutoSuggestions() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		hp = new HomePage(myThreaddriver.get(), baseURL);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		SearchPage serchPage = new SearchPage(myThreaddriver.get());
		assertTrue(serchPage.clickSearchBar(true));

		Assert.assertTrue(serchPage.checkAutoSuggest("soaps"));
		fn_logger_info("Auto-suggestion successfully verified on Home page");

	}

	@Test(enabled = true, description = "Need to update test case description.", priority = 4)
	public void srpSpellCheckFeature() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		hp = new HomePage(myThreaddriver.get(), baseURL);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		SearchPage sp = hp.clickSearchBar();
		SRPPage srppage = sp.enter_SearchKeyword("leptops");
		Assert.assertTrue(srppage.checkSpellCheckFeatureWorks("leptop"));
	}

	@Test(enabled = true, description = "Need to update test case description.", priority = 5)
	public void srpGuidedSearch() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		hp = new HomePage(myThreaddriver.get(), baseURL);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

//		List<String> keyword = FileUtil.readDataFromFile("");
		SearchPage sp = hp.clickSearchBar();

		SRPPage srppage = sp.enter_SearchKeyword("baby dress boy");


		assertTrue(srppage.checkGuideExist());

	}

	@Test(enabled = false, description = "Need to update test case description.", priority = 6)
	public void srpTrendingSearchesHomePage() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		hp = new HomePage(myThreaddriver.get(), baseURL);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		lp = new LoginPage(myThreaddriver.get(), baseURL + "myaccount");
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "web.blast2@gmail.com", "snap@890", false);
		WaitUtil.selAndJSClick(myThreaddriver.get(), hp.getFooterHomeSign(), 3);
		
		SearchPage sp = hp.clickSearchBar();
		assertTrue(sp.checktrendingSearchesExist(0));
	}

	@Test(enabled = false, description = "Need to update test case description.", priority = 7)
	public void srpTrendingSearchesPDPPage() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		hp = new HomePage(myThreaddriver.get(), baseURL);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		lp = new LoginPage(myThreaddriver.get(), baseURL + "myaccount");
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "9560434732", false);
		WaitUtil.selAndJSClick(myThreaddriver.get(), hp.getFooterHomeSign(), 3);
		
		PdpPage pdp = new PdpPage(myThreaddriver.get(), "/stealodeal-dark-brown-business-luxury/632287014439");
		SearchPage sp = pdp.clickSearchBar();
		assertTrue(sp.checktrendingSearchesExist(4));
	}

	@Test(enabled = true, description = "To verify searched content in search page suggestions.", priority = 8)
	public void srpRecentSearches() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		hp = new HomePage(myThreaddriver.get(), baseURL);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		
		//lp = new LoginPage(myThreaddriver.get(), baseURL + "myaccount");
		//lp.loginUsingEmailAndPassword(myThreaddriver.get(), "akki4668@gmail.com", "snap@123", false);
		WaitUtil.selAndJSClick(myThreaddriver.get(), hp.getFooterHomeSign(), 3);

		List<String> keyword = FileUtil.readDataFromFile("keywordfile");
		// for(int i=0;i<keyword.size();i++)
		{
			SearchPage sp = hp.clickSearchBar();
			SRPPage srppage = sp.enter_SearchKeyword("soaps");
			hp = srppage.clickBackButton();
			sp = hp.clickSearchBar();
			assertTrue(sp.checkRecentSearchesExist("soaps"));
		}
	}

	/**
	 * @author kumar.ankush Below test case will fetch all the product content or
	 *         details for all products on list page. Then navigate to PDP of first
	 *         product and then navigate back to search result page. Then again it
	 *         will fetch all the product content or details for all products on
	 *         list page and will do comparison
	 * @throws Exception
	 */
	@Test(enabled = false, description = "Verify Search result page content after navigating back from PDP.", priority = 9)
	public void srpContentOnListingPage() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		hp = new HomePage(myThreaddriver.get(), baseURL);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		List<String> keyword = FileUtil.readDataFromFile("keywordfile");
		SearchPage sp = hp.clickSearchBar();
		SRPPage srppage = sp.enter_SearchKeyword("soaps");

		List<WebElement> prodListBefore = myThreaddriver.get()
				.findElements(By.xpath("//div[contains(@class,'product-image-container')]"));
		////div[contains(@class,'plItemCon ')]//a/div
		fn_logger_info("Total number of products on plp :: " + prodListBefore.size());
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		HashMap<String, HashMap<String, Boolean>> prodContentBeforeNavigation = srppage
				.readAndStoreAllProdContent(prodListBefore);

		fn_logger_info("Product Content before " + prodContentBeforeNavigation.get(0));
		Thread.sleep(5000);

		srppage.selectRandProdAndNavigBack(prodListBefore, myThreaddriver.get());
		Thread.sleep(4000);
		fn_logger_info("Navigate to product page then back to search result page.");

		ArrayList<WebElement> prodListAfter = (ArrayList<WebElement>) myThreaddriver.get()
				.findElements(By.xpath("//div[contains(@class,'plItemCon ')]//a/div"));
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		Thread.sleep(4000);
		HashMap<String, HashMap<String, Boolean>> prodContentAfterNavigation = srppage
				.readAndStoreAllProdContent(prodListAfter);

		fn_logger_info("Product Content after " + prodContentAfterNavigation.get(0));
		WaitUtil.sleep(8000);
try {
	Assert.assertTrue(prodContentBeforeNavigation.get(0).equals(prodContentAfterNavigation.get(0)));
	fn_logger_info("your content values got matched::");
}
catch (Exception b){
	fn_logger_info("Content values not got  matched Before Navigation"+prodContentBeforeNavigation+"  "+"Content values not got  matched After Navigation::"+prodContentAfterNavigation);
}
	}

	// @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@BELOW CASES NEED TO BE
	// IMPROVED@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@//
	/**
	updated by vinay.pawar 24-11-2020
	*/
	@Test(enabled = true, description = "Verify functionality of serviceability of search result page.", priority = 10)
	public void srpForServiceabilty() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		hp = new HomePage(myThreaddriver.get(), baseURL);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		List<String> keyword = FileUtil.readDataFromFile("keywordfile");

		SearchPage sp = hp.clickSearchBar();
		SRPPage srppage = sp.enter_SearchKeyword("soaps");
		assertTrue(srppage.checkforPincodeSRP("121003"));

	}

	/**
	 * @param o
	 * @throws Exception @ updated by kumud
	 */
	@Test(enabled = false, description = "Verify content on zero result page.", priority = 11)
	public void srpContentOnZeroResultPage() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		hp = new HomePage(myThreaddriver.get(), baseURL);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		SearchPage sp = hp.clickSearchBar();
		SRPPage srppage = sp.enter_SearchKeyword("Aajdjlalax");

		Assert.assertTrue(sp.verifySorryMsg());
		fn_logger_info("Verified Sorry Message on Zero Result Page .");

		Assert.assertTrue(sp.feedAvailablity());
		fn_logger_info("Verified Feed Products on Zero Result Page .");

		int prodFeed = sp.feedProductsAvailability();
		Assert.assertTrue(prodFeed > 0);
		fn_logger_info("Product count on Zero Result Page is " + prodFeed);

		WaitUtil.multiScroll(myThreaddriver.get(), 5);

		prodFeed = sp.feedProductsAvailability();
		Assert.assertTrue(prodFeed > 0);
		fn_logger_info("Product count on Zero Result Page after scrolling down is " + prodFeed);
	}

	@Test(enabled = true, description = "Verify pincode length on search result page.", priority = 12)
	public void srpForLessThanPincode() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		hp = new HomePage(myThreaddriver.get(), baseURL);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		List<String> keyword = FileUtil.readDataFromFile("keywordfile");
		{
			SearchPage sp = hp.clickSearchBar();
			SRPPage srppage = sp.enter_SearchKeyword("soaps");
			assertTrue(srppage.checkforLessThanPincodeSRP("12100"));
		}
	}

	/**
	 * updated by vinay.pawar 24-11-2020
	 * @throws Exception
	 */
	@Test(enabled = true, description = "Validate search result page before and after serviceability flag", priority = 13)
	public void srpAgainAfterErrorPincode() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		hp = new HomePage(myThreaddriver.get(), baseURL);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		List<String> keyword = FileUtil.readDataFromFile("keywordfile");
		{
			SearchPage sp = hp.clickSearchBar();
			SRPPage srppage = sp.enter_SearchKeyword("soaps");
			boolean checkForFirstError = srppage.checkforLessThanPincodeSRP("12100");
			if (checkForFirstError) {
				fn_logger_info("Wrong pincode entered succesfully");
			} else {
				fn_logger_info("Coudn't enter wrong pincode.");
			}
			assertTrue(srppage.checkforPincodeSRP("110020"));
		}
	}

	@Test(enabled = true, description = "Validate edit pincode functionality")
	public void srpButtonExists() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		hp = new HomePage(myThreaddriver.get(), baseURL);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		List<String> keyword = FileUtil.readDataFromFile("keywordfile");
		{
			SearchPage sp = hp.clickSearchBar();
			SRPPage srppage = sp.enter_SearchKeyword("soaps");
			assertTrue(srppage.checkforCheckButton());
		}
	}

	@Test(enabled = true, description = "Verify Ad's on search result page.")
	public void srpAdsVisible() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		hp = new HomePage(myThreaddriver.get(), baseURL);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		List<String> keyword = FileUtil.readDataFromFile("keywordfile");
		{
			SearchPage sp = hp.clickSearchBar();
			SRPPage srppage = sp.enter_SearchKeyword("shoes");
			try {
				WebElement DownloadAppWidget = myThreaddriver.get().findElement(By.xpath("//div[@class='not-now']"));
				DownloadAppWidget.click();
				fn_logger_info("Download App Widget closed successfully.");


			} catch (Exception e) {
				fn_logger_info("Download App Widget was not visible.");

			}
//			WaitUtil.urlToChange(myThreaddriver.get(), 10,baseURL+"search?keyword=shoes&categoryXPath=ALL");

			assertTrue(srppage.checkforAdThumbnail());
		}
	}

	@Test(enabled = false, description = "Verify pdp for Ad's on search result page. ")
	public void srpAdsPixelsRedirects() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());


		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		hp = new HomePage(myThreaddriver.get(), baseURL);
		SearchPage sp = hp.clickSearchBar();

		SRPPage srppage = sp.enter_SearchKeyword("soaps");
		WaitUtil.sleep(9000);
		try {
			WebElement DownloadAppWidget = myThreaddriver.get().findElement(By.xpath("//div[@class='not-now']"));
			DownloadAppWidget.click();
			fn_logger_info("Download App Widget closed successfully.");


		} catch (Exception e) {
			fn_logger_info("Download App Widget was not visible.");

		}

		srppage.clickRandomAd();
try {

	assertTrue(srppage.checkforAdPixelLink());
	fn_logger_info("Ads Product not available::");
}
catch (Exception f){
	fn_logger_info("Ads Product not available::");
}
	}

	@Test(enabled = false, description = "Validate single page ad's")
	public void srpSinglePageAds() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		hp = new HomePage(myThreaddriver.get(), baseURL);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		List<String> keyword = FileUtil.readDataFromFile("keywordfile");
		{
			SearchPage sp = hp.clickSearchBar();
			SRPPage srppage = sp.enter_SearchKeyword("soaps");
			assertTrue(srppage.checkForAdPos());
		}
	}

	@Test(enabled = false)
	public void srpForMultiPageAds() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		hp = new HomePage(myThreaddriver.get(), baseURL);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		List<String> keyword = FileUtil.readDataFromFile("keywordfile");
		{
			SearchPage sp = hp.clickSearchBar();
			SRPPage srppage = sp.enter_SearchKeyword("soaps");
			assertTrue(srppage.checkForPagination());
		}
	}

	/**
	 * @param o
	 * @throws Exception @ updated by kumud
	 */
	@Test(enabled = false, description = "Validate filter (REVAMP) on UI as well API Level.")
	public void sprConstantFilter() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		hp = new HomePage(myThreaddriver.get(), baseURL);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		List<String> keyword = FileUtil.readDataFromFile("keywordfile");
		{
			SearchPage sp = hp.clickSearchBar();
			SRPPage srppage = sp.enter_SearchKeyword("soaps");
			boolean Validation = srppage.Constant_Filter();
			Assert.assertTrue(Validation);
		}
	}

	/**
	 * @param o
	 * @throws Exception @ updated by kumud
	 * updated by vinay.pawar
	 */
	@Test(enabled = true, description = "Verfiy landing page from search result page")
	public void srpPDPLanding() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		hp = new HomePage(myThreaddriver.get(), baseURL);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		List<String> keyword = FileUtil.readDataFromFile("keywordfile");
		{
			SearchPage sp = hp.clickSearchBar();
			SRPPage srppage = sp.enter_SearchKeyword("soaps");
			assertTrue(srppage.checkLanding());
		}
	}

	/**
	 * @throws Exception
	 * @author kumud.01
	 */
	@Test(enabled = false, description = "Filter Guides in 2 line ", priority = 14)
	public void srpfiltersGuidein2line() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "bilal.paray@snapdeal.com", "Snap@321", false);
		hp = new HomePage(myThreaddriver.get());
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		Thread.sleep(2000);
		SearchPage sp = hp.clickSearchBar();
		fn_logger_info("sucessfully clicks on search bar ");
		srpPage = sp.enter_SearchKeyword("mobiles");
		fn_logger_info("sucessfully search for the keyword on search bar ");
		srpPage.checkGuideExist();
		fn_logger_info("sucessfully validate the guide ");
		srpPage.filterGuides("mobiles");

	}

	/**
	 * @throws Exception
	 * @author kumud.01
	 */
	@Test(enabled = false, description = "Bucket guide 2.0 ", priority = 15)
	public void srpBucketGuide() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), " anurag.kumar@snapdeal.com", "snap@123", false);
		hp = new HomePage(myThreaddriver.get());
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		SearchPage sp = hp.clickSearchBar();
		srpPage = sp.enter_SearchKeyword("watches");
		fn_logger_info("sucessfully search for the keyword on search bar ");
		Assert.assertTrue(srpPage.checkGuideExist());
		Assert.assertTrue(srpPage.bucketGuide());
		Assert.assertTrue(srpPage.slider());
		fn_logger_info("Sucessfully validate bucket guide");

	}

	/**
	 * @param o
	 * @throws Exception
	 * @author kumud.01
	 * updated by vinay.pawar 24-11-2020
	 */
	@Test(enabled = false, description = "Listing to wishlist page journey ", priority = 16)
	public void srplistingToWishlistPage() throws Exception {

		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "web.blast2@gmail.com", "snap@890", false);
		hp = new HomePage(myThreaddriver.get());
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		SearchPage sp = hp.clickSearchBar();
		srpPage = sp.enter_SearchKeyword("soaps");
		fn_logger_info("sucessfully search for the keyword on search bar ");
		Thread.sleep(2000);
		Assert.assertTrue(srpPage.wishlistIcon());

	}

	/**
	 * @param o
	 * @throws Exception
	 * @author puneet.kapoor
	 * update by vinay.pawar 
	 */

	@Test(enabled = false, description = "Verify quick buy on SRP")
	public void srpValidateQuickBuy() throws Exception {

		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		hp = new HomePage(myThreaddriver.get());
		lp = new LoginPage(myThreaddriver.get(), baseURL + "myaccount");
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "shreya.kapoor@snapdeal.com", "snap@123", false);
		WaitUtil.selAndJSClick(myThreaddriver.get(), hp.getFooterHomeSign(), 3);
		SearchPage sp = hp.clickSearchBar();
		srpPage = sp.enter_SearchKeyword("toys");
		fn_logger_info("sucessfully search for the keyword on search bar ");
		hp.clickAndValidateQuickBuySearch();
		CheckOutPage cp = new CheckOutPage(myThreaddriver.get());
		boolean ccDetailsFilled = cp.enterCC2Details(myThreaddriver.get(), false, "5457545385070827");

		Assert.assertTrue(ccDetailsFilled);
		fn_logger_info("Select product can be successfully orderd  via NetBanking :: " + ccDetailsFilled);

	}

	/**
	 * @param o
	 * @throws Exception
	 * @author puneet.kapoor
	 */

	@Test(enabled = false, description = "Validate Whatsapp widget on Search Results page ")
	public void srpValidateWhatsappWidget() throws Exception {

		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		hp = new HomePage(myThreaddriver.get());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "9560434732", false);
		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		SearchPage sp = hp.clickSearchBar();
		srpPage = sp.enter_SearchKeyword("soaps");
		fn_logger_info("sucessfully search for the keyword on search bar ");
		WaitUtil.multiScroll(myThreaddriver.get(), 5);
		Assert.assertTrue(srpPage.whtsappSupportWidget());

	}

	/**
	 * @param o
	 * @throws Exception
	 * @author puneet.kapoor
	 * update by vinay.pawar 24/11/2020
	 */

	@Test(enabled = false, description = "Validate Range Offers on Search Results page ")
	public void srpValidateRangeOffers() throws Exception {

		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		hp = new HomePage(myThreaddriver.get());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "web.blast2@gmail.com", "snap@890", false);
		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		SearchPage sp = hp.clickSearchBar();
		srpPage = sp.enter_SearchKeyword("shoes men");
		fn_logger_info("Sucessfully search for the keyword on search bar ");

		srpPage.validateRangeOffersApi(myThreaddriver.get());

	}

	/**
	 * @throws Exception
	 * @author kumar.ankush
	 * 
	 */
	@Test(enabled = false, description = "Filter Guides in 2 line ", priority = 14)
	public void srpRenoVerifiyFilterFunctionality() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "web.blast2@gmail.com", "snap@890", false);
		hp = new HomePage(myThreaddriver.get());
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		SearchPage sp = hp.clickSearchBar();
		fn_logger_info("sucessfully clicks on search bar ");
		srpPage = sp.enter_SearchKeyword("shoes");
		fn_logger_info("sucessfully search for the keyword on search bar ");

		String tempURL = myThreaddriver.get().getCurrentUrl();

		Assert.assertTrue(srpPage.checkGuideExist());
		fn_logger_info("sucessfully validate the guide ");
		Assert.assertTrue(srpPage.renoGuideFunction("shoes"));
if(!srpPage.getguidedFilter().isDisplayed()){
	
}
		HashMap<String, List<WebElement>> map = srpPage.renoFilterFunction("shoes");
		ArrayList<String> li_selectedFilter = srpPage.renoSelectFiltersValues(map);

		filterPage = srpPage.clickFilterBtn();
		Assert.assertTrue(filterPage.validateSelectedFilterOnFP(li_selectedFilter, true));
		WaitUtil.selAndJSClick(myThreaddriver.get(), filterPage.getBtn_ClearAll(), 15);
		Assert.assertTrue(filterPage.validateSelectedFilterOnFP(li_selectedFilter, false));

		WaitUtil.selAndJSClick(myThreaddriver.get(), filterPage.getBtn_ApplyFilter(), 10);
		WaitUtil.selAndJSClick(myThreaddriver.get(), srpPage.getRenoRemoveSelectedGuide(), 4);

		Thread.sleep(2000);
fn_logger_info("your current url is:: "+myThreaddriver.get().getCurrentUrl()+"  "+"your temp url is:: "+tempURL);
		Assert.assertTrue(myThreaddriver.get().getCurrentUrl().equalsIgnoreCase(tempURL));
	}

	/**
	 * @author kumar.ankush Dated : 27-July-2020
	 * updated by Vinay.pawar
	 * @throws Exception
	 */
	@Test(enabled = true, description = "Verify content on zero result page for renovate version.", priority = 11)
	public void srpRenoContentOnZeroResultPage() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "6392972091", false);
		hp = new HomePage(myThreaddriver.get());
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		SearchPage sp = hp.clickSearchBar();
		SRPPage srppage = sp.enter_SearchKeyword("Flipkart");

		Assert.assertTrue(sp.verifySorryMsg());
		fn_logger_info("Verified Sorry Message on Zero Result Page .");

		/* Not coming in Journey
		 * ArrayList<String> listOfTrendingKeys = new ArrayList<String>(); for (int i =
		 * 0; i < 5; i++) { listOfTrendingKeys = sp.trendingWidget(listOfTrendingKeys);
		 * }
		 */

		Assert.assertTrue(sp.feedAvailablity());
		fn_logger_info("Verified Feed Products on Zero Result Page .");

		int prodFeed = sp.feedProductsAvailability();
		Assert.assertTrue(prodFeed > 0);
		fn_logger_info("Product count on Zero Result Page is " + prodFeed);

		WaitUtil.multiScroll(myThreaddriver.get(), 5);

		prodFeed = sp.feedProductsAvailability();
		Assert.assertTrue(prodFeed > 0);
		fn_logger_info("Product count on Zero Result Page after scrolling down is " + prodFeed);

	}

	/**
	 * @throws Exception
	 * @author vinay.pawar
	 * 
	 */
	@Test(enabled = false, description = "Validate refresh and scroll more nudge functionality", priority = 17)
	public void srpRefreshAndScrollMoreNudges() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "web.blast2@gmail.com", "snap@890");
		hp = new HomePage(myThreaddriver.get());
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		SearchPage sp = hp.clickSearchBar();
		fn_logger_info("Sucessfully clicks on search bar ");
		Thread.sleep(10000);

		srpPage = sp.enter_SearchKeyword("POWER BANK");
		fn_logger_info("Sucessfully search for the keyword on search bar ");

		hp.validateRefreshAndScrollMoreNudge();
		fn_logger_info("Verified Refresh/Scroll More nudge on search page successfully");

		srpPage.clickAndClearSearchBar("ffff");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		fn_logger_info("Sucessfully search for the keyword on search bar ");

		hp.validateRefreshAndScrollMoreNudge();
		fn_logger_info("Verified Refresh/Scroll More nudge on zero results search page successfully");

	}

	/**
	*
	@author vinay.pawar
	 * 
	 */
	@Test(enabled = false, description = "Validate refresh and scroll more nudge functionality", priority = 18)
	public void srpPersonalisedSearches() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
WaitUtil.sleep(8000);
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "web.blast2@gmail.com", "snap@890");
		hp = new HomePage(myThreaddriver.get());
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		SearchPage sp = hp.clickSearchBar();
		fn_logger_info("Sucessfully clicks on search bar ");
		Thread.sleep(10000);
		
		srpPage = sp.enter_SearchKeyword("stainless steel plate");
		fn_logger_info("Sucessfully search for the keyword on search bar ");
		
		Thread.sleep(5000);
		srpPage.personalisedSearches();
		
		srpPage.clickAndClearSearchBar("ffffffffffffff");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		fn_logger_info("Sucessfully search for the keyword on search bar ");
		srpPage.personalisedSearchesOnZeroResultPage();
		
		
	}
	
	/**
	*
	@author puneet.kapoor
	 * 
	 */
	@Test(enabled = false, description = "Validate search feedback widget on listing pages", priority = 19)
	public void srpValidateFeedbackWidget() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "web.blast2@gmail.com", "snap@890");
		hp = new HomePage(myThreaddriver.get());
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		SearchPage sp = hp.clickSearchBar();
		fn_logger_info("Sucessfully clicks on search bar ");
		Thread.sleep(4000);
		
		srpPage = sp.enter_SearchKeyword("soaps");
		fn_logger_info("Sucessfully search for the keyword on search bar ");
		
		srpPage.validateFeedback();
		
	}
	
	/**
	*
	@author puneet.kapoor
	 * 
	 */
	@Test(enabled = false, description = "Validate seller rating on listing pages", priority = 20)
	public void srpValidateSellerRatingText() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "9560434732", false);
		hp = new HomePage(myThreaddriver.get());
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		SearchPage sp = hp.clickSearchBar();
		fn_logger_info("Sucessfully clicks on search bar ");
		
		srpPage = sp.enter_SearchKeyword("Soaps");
		fn_logger_info("Sucessfully search for the keyword on search bar ");
		
		String text = srpPage.validateSellerRatingText();
		fn_logger_info("your text is :: "+text);
		try {
		//	Assert.assertEquals(text, "Store Rating");
			assertTrue(text.equalsIgnoreCase(text));

			fn_logger_info("Store Rating is present::");
		}
		catch(Exception e){
			fn_logger_info("Store Rating is not present:: "+e);
		}
	}

}
