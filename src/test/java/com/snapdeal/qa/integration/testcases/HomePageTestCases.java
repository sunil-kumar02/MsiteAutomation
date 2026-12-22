package com.snapdeal.qa.integration.testcases;

import com.snapdeal.qa.integration.pages.*;
import com.snapdeal.qa.integration.pages.*;
import org.openqa.selenium.By;
import org.openqa.selenium.support.events.EventFiringWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.Test;
import org.testng.Assert;

import static org.testng.Assert.assertTrue;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.annotations.BeforeClass;
import com.snapdeal.qa.integration.utils.GetTCDetails;
import com.snapdeal.qa.integration.utils.JavaCoreCall;
import com.snapdeal.qa.integration.utils.TrackNetworkReqResp;
import com.snapdeal.qa.integration.utils.WaitUtil;

public class HomePageTestCases extends BaseTest {

	String thread = null;
	HomePage hp;
	PdpPage pdp;
	LoginPage lp;
	RecentlyViewedPage rvp;
	SRPPage srp;
	CheckOutPage cp;

	String recentSearches_json ="[{\"keyword\":\"shoes for men\",\"landingUrl\":\"/search?keyword=shoes for men\",\"category\":\"\",\"imageURL\":\"https://n1h2.sdlcdn.com/imgs/i/t/f/130x152/SS-Outdoor-Camel-Casual-Shoes-SDL272326577-1-f4a89.jpeg\",\"sdExclusive\":false,\"pogIds\":[665812337984,649767466611,664983968006,675903423923,642567893415,657281124689,623298497711,666869598287,678131854206,653126309942]},{\"keyword\":\"leather shoe\",\"landingUrl\":\"/search?keyword=leather shoe\",\"category\":\"\",\"imageURL\":\"https://n1h2.sdlcdn.com/imgs/j/a/3/130x152/Liberty-Slip-On-Genuine-Leather-SDL575410784-1-b9514.jpg\",\"sdExclusive\":false,\"pogIds\":[649767466611,659628435482,658856892010,665812337984,642567893415,676208237624,683498018877,649001126307,658118223445,640441229643]},{\"keyword\":\"hap pant men\",\"landingUrl\":\"/search?keyword=hap pant men\",\"category\":\"\",\"imageURL\":\"https://n1h2.sdlcdn.com/imgs/j/j/n/130x152/Fitz-Green-3-4ths-Single-SDL658367978-1-3a8d8.jpeg\",\"sdExclusive\":false,\"pogIds\":[629214492541,677296600324,626359449190,675696152183,650212434714,670915060076,670915060076,655074362085,682533832695,624186478169]}]";

	WebDriver driver1 = null;

	/**
	 * @author kumar.ankush Basically used to pass current test class name in
	 *         Beforemethod of BaseTest or in configuration
	 */
	@BeforeClass
	public void abc() {
		GetTCDetails.setCurrentClassName2(this.getClass().getSimpleName());
	}

	/**
	 * @author kumar.ankush We are setting the email report subject in below test
	 *         case.. which later need to be move somewhere else SUBJECT FOR
	 *         REGRESSION SUITE
	 * @throws Exception
	 */
	@Test(enabled = true, description = "Testcase will verify home page design.", priority = 0)
	public void hpHomePageDesign() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setReportSubject("Msite Regression Report | Proxy Server : ");
		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		hp = new HomePage(myThreaddriver.get(), baseURL);

		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		GetTCDetails.setsystemDetails(JavaCoreCall.sytemDetails(myThreaddriver.get(), baseURL));

		assertTrue(hp.searchBarExists());
		assertTrue(hp.homePageFeedExists());
	}

	/**
	 * @param
	 * @throws Exception We are setting the email report subject in below test
	 *                   case.. which later need to be move somewhere else SUBJECT
	 *                   FOR P0 - TIP SUITE
	 * @author kumud.01
	 */
	@Test(enabled = true, description = "verify home page tabs", priority = 0)
	public void hpTabs() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setReportSubject("Msite P0 Cases | ");
		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		hp = new HomePage(myThreaddriver.get(), baseURL);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		fn_logger_info("Checking home page tabs");
		Assert.assertTrue(hp.homepageTabs());
	}
/*updated By: Ashuvendra.patwa
*
* */
	@Test(enabled = true, description = "Checking whether scrolling is working fine on home page feed")
	public void hpFeedScrolling() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		hp = new HomePage(myThreaddriver.get(), baseURL);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		int feedProdBeforeScroll = hp.getHomePageFeedCount();
		fn_logger_info("Before scrolling the number of products in home page feed = " + feedProdBeforeScroll);

		int feedProdAfterScroll = hp.LoadFeedOnHomePage(myThreaddriver.get(), feedProdBeforeScroll);
		fn_logger_info("After scrolling the number of products in home page feed = " + feedProdAfterScroll);

		Assert.assertTrue(hp.scrollFeedUntilFinish(feedProdBeforeScroll, feedProdAfterScroll));

	}
	/*updated By: Ashuvendra.patwa
	 *
	 * */
	@Test(enabled = false, description = "This will verfiy presence of duplicate products in homepage feed for all home page tabs.")
	public void hpDuplicaceyOfFeedProducts() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		hp = new HomePage(myThreaddriver.get(), baseURL);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		for (int tabID = 0; tabID < hp.getTab_HomePage().size(); tabID++) {
			WaitUtil.selAndJSClick(myThreaddriver.get(), hp.getTab_HomePage().get(tabID), 50);
			fn_logger_info("Checking feed products for tab :: " + hp.getTab_HomePage().get(tabID).getText());

			scrollPageBottom(myThreaddriver.get());
			int feedProdBeforeScroll = hp.getHomePageFeedCount();
			scrollPageBottom(myThreaddriver.get());
			scrollPageBottom(myThreaddriver.get());
			int feedProdAfterScroll = hp.getHomePageFeedCount();

			hp.scrollFeedUtilEnd(feedProdBeforeScroll, feedProdAfterScroll, myThreaddriver.get());

			HashMap<String, Integer> map = hp.findDuplicateProducts();
			fn_logger_info("POGID's and its number of count for which it appears in the feed." + map);

			for (Map.Entry<String, Integer> entry : map.entrySet()) {
			}
			scrollPageUp(myThreaddriver.get());
		}

	}

	/**
	 * @author kumar.ankush
	 * @throws Exception
	 */
	@Test(enabled = false, description = "Verify recently viewed widget on homepage")
	public void hpRecentlyViewedProducts() throws Exception {

		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		hp = new HomePage(myThreaddriver.get());
		lp = new LoginPage(myThreaddriver.get(), baseURL + "myaccount");
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "8005587158", false);

		WaitUtil.selAndJSClick(myThreaddriver.get(), hp.getFooterHomeSign(), 3);
		Assert.assertTrue(hp.recentlyViewedProductsWidgetExists());
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		ArrayList<String> li_HPRecentProd = hp.getDataRecentViewWid();

		rvp = hp.clickRecentViewAll();
		Assert.assertTrue(rvp instanceof RecentlyViewedPage);

		ArrayList<String> li_RVPRecentProd = rvp.recentProd();

		Assert.assertTrue(li_RVPRecentProd.containsAll(li_HPRecentProd));
		fn_logger_info(
				"verified same source products are available on hp and recently viewed page :: " + li_RVPRecentProd);
	}

	/**
	 * @author puneet.kapoor
	 * @throws Exception
	 */

	@Test(enabled = false, description = "This will verfiy presence of duplicate products in homepage feed for all home page tabs.")
	public void hpVerifyTabsByTabID() throws Exception {

		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		hp = new HomePage(myThreaddriver.get(), baseURL);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		try          {
			Assert.assertTrue(hp.validateTabsWRTtabId(baseURL + "?tabid=2000", "Men"));
		} catch (Throwable error) {
			System.out.println("Men tab does not exist.");         }



		try          {
		Assert.assertTrue(hp.validateTabsWRTtabId(baseURL + "?tabid=3000", "Women"));
		}
		catch (Throwable error) {
			System.out.println("Women tab does not exist.");         }



		try     {
		Assert.assertTrue(hp.validateTabsWRTtabId(baseURL + "?tabid=4000", "Electronics & Mobiles"));
		}
		catch (Throwable error) {
			System.out.println("Electronics & Mobiles tab does not exit.");         }


		try          {
		Assert.assertTrue(hp.validateTabsWRTtabId(baseURL + "?tabid=5000", "Home & Living"));
		}
		catch (Throwable error) {
			System.out.println("Home & Living tab  does not exist.");         }


		try          {
		Assert.assertTrue(hp.validateTabsWRTtabId(baseURL + "?tabid=6000", "Health & Beauty"));
		}
		catch (Throwable error) {
			System.out.println("Health & Beauty tab does not exist");         }


		try          {
		Assert.assertTrue(hp.validateTabsWRTtabId(baseURL + "?tabid=7000", "Baby & Kids"));
		}
		catch (Throwable error) {
			System.out.println("Baby & Kids tab does not exist");         }


		try          {
		Assert.assertTrue(hp.validateTabsWRTtabId(baseURL + "?tabid=8000", "Funky Products"));
		}
		catch (Throwable error) {
			System.out.println("Funky products tab not exist.");         }


		try          {
		Assert.assertTrue(hp.validateTabsWRTtabId(baseURL + "?tabid=12000", "Popular"));
		}
		catch (Throwable error) {
			System.out.println("Popular Tab not Exist");         }
		}

	/**
	 * @author kumar.ankush
	 * @throws Exception WRITING IN PROGRESS
	 */
	@Test(enabled = false, description = "Verify recently viewed widget on homepage")
	public void hpSearchBarContent() throws Exception {

		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		hp = new HomePage(myThreaddriver.get());
		myThreaddriver.get().get(baseURL);

		TrackNetworkReqResp op = new TrackNetworkReqResp(myThreaddriver.get());
		op.tracking2("", null, "");

//    	lp = new LoginPage(myThreaddriver.get(), baseURL+"myaccount");
//		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "akki4668@gmail.com", "snap@123");
//
//		WaitUtil.selAndJSClick(myThreaddriver.get(), hp.getFooterHomeSign(), 3);
//		WaitUtil.selAndJSClick(myThreaddriver.get(), hp.getIcon_SearchLens(), 3);
//
//		WaitUtil.JSSendKeys(myThreaddriver.get(), hp.getTxtSearchBox1(), 3,"sh");

	}

	/**
	 * @param
	 * @throws Exception
	 * @updated by kumud @ on 18-03-2020 This test case validates the vernac icon on
	 *          hom page
	 */
	@Test(enabled = true, description = "This will verify Vernac Pop up Visibility.")
	public void hpVerifyVernacIconOnHP() throws Exception {

		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		hp = new HomePage(myThreaddriver.get(), baseURL);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		hp.validateVernacIconPopup();

	}

	/**
	 * @author kumar.ankush
	 * @param
	 * @throws Exception
	 * @updated by kumud
	 */
	@Test(enabled = false, description = "This will verfiy top categories for all tabs and will also validate feed for all tabs")
	public void hpVerifyTopCategories() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		hp = new HomePage(myThreaddriver.get(), baseURL);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		Assert.assertTrue(hp.valTopCatgryAndDuplicateProdAcrossHPTab());
	}

	/**
	 * @author kumud.01
	 * @created on 09-03-2020 This testcase validate the mid carousel on home page
	 *          ,checks the visibility of mid carousel and validate the products in
	 *          mid carousel
	 */
	@Test(enabled = false, description = "Verify mid carousel on homepage")
	public void hpMidCarousel() throws Exception {

		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		hp = new HomePage(myThreaddriver.get());
		lp = new LoginPage(myThreaddriver.get(), baseURL + "myaccount");
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "web.blast2@gmail.com", "snap@890", false);
		WaitUtil.selAndJSClick(myThreaddriver.get(), hp.getFooterHomeSign(), 3);
		fn_logger_info("Successfully clicks on homepage footer");
		Assert.assertTrue(hp.midCarouselWidgetExists());
	}

	/**
	 * @author puneet.kapoor Updated By: kumar.ankush | Dated : 08-May-2020
	 * @param
	 *  @update by vinay.pawar 24/11/2020
	 * @throws Exception
	 */
	@Test(enabled = false, description = "Verify Quick Buy Functionality on Home Page till check out")
	public void hpValidateQuickBuy() throws Exception {

		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		hp = new HomePage(myThreaddriver.get());
		lp = new LoginPage(myThreaddriver.get(), baseURL + "signin");
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "akki4668@gmail.com", "snap@123", false);
		fn_logger_info("you entered 1:::");
		Assert.assertTrue(hp.clickAndValidateQuickBuy());
		fn_logger_info("you entered 2:::");
		CheckOutPage cp = new CheckOutPage(myThreaddriver.get());
		fn_logger_info("you entered 3:::");
		boolean ccDetailsFilled = cp.enterCC2Details(myThreaddriver.get(), true, "5457545385070827");

		Assert.assertTrue(ccDetailsFilled);
		fn_logger_info("Select product can be successfully orderd  via CC :: " + ccDetailsFilled);

	}

	/**
	 * @param
	 * @throws Exception
	 * @author puneet.kapoor
	 */

	@Test(enabled = true, description = "Validate if growth timer and Home page tabs visible after navigating back from checkout page")
	public void hpValidateHpTabsOnBackNav() throws Exception {

		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		hp = new HomePage(myThreaddriver.get());
		lp = new LoginPage(myThreaddriver.get(), baseURL + "signin");
		myThreaddriver.get().get("https://m.snapdeal.com/signin");
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "9818461141", false);
//		hp.getlnkHomePageFeedProduct().click();
//		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

//		GrowthPage gp = new GrowthPage(myThreaddriver.get());
//		pdp = new PdpPage(myThreaddriver.get());
		pdp = new PdpPage(myThreaddriver.get(),"/stealodeal-dark-brown-business-luxury/632287014439");
		//Assert.assertTrue(gp.getGrowthTimerModalBottom().isDisplayed());
		//fn_logger_info("Growth timer sucessfully displayed at the Bottom");

		pdp.click_BuyNow(false);
		CheckOutPage cp = new CheckOutPage(myThreaddriver.get());
//		myThreaddriver.get().navigate().refresh();
		myThreaddriver.get().navigate().back();
		myThreaddriver.get().navigate().back();
		Thread.sleep(2000);
		Assert.assertTrue(hp.getTabs().isDisplayed());
		fn_logger_info("Home Page Tabs sucessfully displayed");
	}

	@Test(enabled = false, description = "Validate if growth timer and Home page tabs visible after navigating back from checkout page")
	public void sample() throws Exception {
		myThreaddriver.get().get("https://m.snapdeal.com/signin");
		myThreaddriver.get().get("https://m.snapdeal.com/");
		myThreaddriver.get().findElement(By.xpath("//*[text()='Profile']")).click();

	}

	/**
	 * @param
	 * @throws Exception
	 * @author puneet.kapoor
	 */

	@Test(enabled = false, description = "Validate search modal functionality")
	public void hpValidateSearchModal() throws Exception {

		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		hp = new HomePage(myThreaddriver.get());
		lp = new LoginPage(myThreaddriver.get(), baseURL + "signin");
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "akki4668@gmail.com", "snap@123", false);
		srp = new SRPPage(myThreaddriver.get());
		pdp = new PdpPage(myThreaddriver.get());
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		hp.clickSearchBar();
		hp.getDivTrendingSearch().click();
		srp.getDivProduct().click();
		pdp.click_BuyNow(false);
		myThreaddriver.get().navigate().back();
		myThreaddriver.get().navigate().back();

		Assert.assertTrue(
				myThreaddriver.get().getCurrentUrl().equalsIgnoreCase("https://m.snapdeal.com/modal/suggestions"));
		Assert.assertTrue(hp.getDivSearchModal().isDisplayed());
		fn_logger_info("Search Modal sucessfully displayed on navigating back");

	}

	/**
	 * @param
	 * @throws Exception
	 * @author puneet.kapoor Updated By : kumar.ankush | Dated : 24-July-2020
	 */
	@Test(enabled = false, description = "Validate search as you type functionality", priority = 13)
	public void hpSearchAsYouType() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		hp = new HomePage(myThreaddriver.get());
		lp = new LoginPage(myThreaddriver.get(), baseURL + "signin");
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "web.blast2@gmail.com", "snap@890", false);
//		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "akki4668@gmail.com", "snap@123",false);

		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		List<WebElement> li_srchAsYouTypeProd = hp.srchAsUType();
		Assert.assertTrue(!li_srchAsYouTypeProd.isEmpty());
		fn_logger_info("Succesfully verified Search as you type widget on auto-suggest modal");

		WaitUtil.selAndJSClick(myThreaddriver.get(), li_srchAsYouTypeProd.get(2), 4);
		Assert.assertTrue(WaitUtil.urlToChange(myThreaddriver.get(), 3, "/product/"));
		fn_logger_info("Succesfully landed on pdp");

		pdp = new PdpPage(myThreaddriver.get());
		Object obj = pdp.click_BuyNow(false);

		Assert.assertTrue(obj instanceof ExpressCheckoutFrame || obj instanceof CheckOutPage);
	}

	/**
	 * @author kumar.ankush Dated : 28-July-2020
	 */
	@Test(enabled = false, description = "Verify mid carousel on homepage")
	public void hpHeroProduct() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		hp = new HomePage(myThreaddriver.get());
		lp = new LoginPage(myThreaddriver.get(), baseURL + "myaccount");
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "web.blast2@gmail.com", "snap@890", false);
		WaitUtil.selAndJSClick(myThreaddriver.get(), hp.getFooterHomeSign(), 3);
		fn_logger_info("Successfully clicks on homepage footer");

		pdp = hp.heroProduct(true);
		Object obj = pdp.click_BuyNow(false);
		Assert.assertTrue(obj instanceof CheckOutPage);
		cp = (CheckOutPage) obj;
		Assert.assertTrue(cp.enterNetBanking2Details(myThreaddriver.get()));

	}

	/**
	 * @author puneet.kapoor Dated : 02-Aug-2020 UpDated by : kumar.ankush | Dated :
	 *         05-Aug-2020
	 */
	@Test(enabled = false, description = "Verify tuple highlights on homepage")
	public void hpVerifyTupleHighlights() throws Exception {

		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		hp = new HomePage(myThreaddriver.get());
		lp = new LoginPage(myThreaddriver.get(), baseURL + "signin");
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "web.blast2@gmail.com", "snap@890", false);
		Assert.assertTrue(hp.verifyHighLtTuple(5));
	}

	/**
	 * @param
	 * @throws Exception
	 * @author vinay.pawar
	 */

	@Test(enabled = false, description = "Validate refresh and scroll more nudge functionality", priority = 14)
	public void hpRefreshAndScrollMoreNudge() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		hp = new HomePage(myThreaddriver.get());
		lp = new LoginPage(myThreaddriver.get(), baseURL + "signin");
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "web.blast2@gmail.com", "snap@890");

		hp = new HomePage(myThreaddriver.get(), baseURL);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		hp.validateRefreshAndScrollMoreNudge();
		fn_logger_info("Verified Refresh/Scroll More nudge on home page successfully");

		hp = new HomePage(myThreaddriver.get(), baseURL + "?tabid=2000");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		hp.validateRefreshAndScrollMoreNudge();
		fn_logger_info("Verified Refresh/Scroll More nudge on home page Tab successfully");

	}

	/**
	 * @param
	 * @throws Exception
	 * @author vinay.pawar
	 */

	@Test(enabled = false, description = "Validate refresh and scroll more nudge click functionality", priority = 15)
	public void hpScrollMoreNudgeClick() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		hp = new HomePage(myThreaddriver.get());
		lp = new LoginPage(myThreaddriver.get(), baseURL + "signin");
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "web.blast2@gmail.com", "snap@890");

		hp = new HomePage(myThreaddriver.get(), baseURL);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		int feedProdBeforeScroll = hp.getHomePageFeedCount();
		fn_logger_info("Before scrolling the number of products in home page feed = " + feedProdBeforeScroll);

		int feedProdAfterScroll = hp.clickScrollNudge(myThreaddriver.get(), feedProdBeforeScroll);
		fn_logger_info("After scrolling the number of products in home page feed = " + feedProdAfterScroll);

		fn_logger_info("Verified and Clicked Scroll More nudge on home page successfully");

//		hp = new HomePage(myThreaddriver.get(), baseURL + "?tabid=2000");
//		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		Thread.sleep(2000);

		int feedProdBeforeScroll1 = hp.getHomePageFeedCount();
		fn_logger_info("Before scrolling the number of products in home page feed = " + feedProdBeforeScroll1);

		int feedProdAfterScroll1 = hp.clickScrollNudge(myThreaddriver.get(), feedProdBeforeScroll1);
		fn_logger_info("After scrolling the number of products in home page feed = " + feedProdAfterScroll1);

		fn_logger_info("Verified Scroll More nudge click on home page Tab successfully");

	}

	/*
	 * @author kumar.ankush
	 *
	 */
	@Test(enabled = false, description = "Validate recent search on HP under for you tab", priority = 16)
	public void hpRecentSearchForYouTab() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL + "signin");
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "web.blast2@gmail.com", "snap@890", false);

		WaitUtil.setLocalStorage("recentSearches",recentSearches_json, myThreaddriver.get());
		fn_logger_info("successfully stored recent searches data in local Storage");

		myThreaddriver.get().navigate().refresh();

		hp = new HomePage(myThreaddriver.get());
		WaitUtil.selAndJSClick(myThreaddriver.get(), hp.getTab_forYou(), 4);

		ArrayList<WebElement> before_hashset_pog = hp.forURecentSrch();
		Assert.assertFalse(before_hashset_pog.isEmpty());

		WaitUtil.selAndJSClick(myThreaddriver.get(), before_hashset_pog.get(before_hashset_pog.size()-1), 5);
		Assert.assertTrue(WaitUtil.urlToChange(myThreaddriver.get(), 5, "/product/"));
		fn_logger_info("successfully navigated to the pdp for recent search pog");

		pdp = new PdpPage(myThreaddriver.get());

//		WaitUtil.selAndJSClick(myThreaddriver.get(), pdp.getBtn_PDPBack(), 4);
		pdp.getBtn_PDPBack().click();

		ArrayList<WebElement> hashset_pog = hp.forURecentSrch();
		Assert.assertFalse(hashset_pog.isEmpty());

	}

	/*
	 * @author puneet.kapoor
	 *
	 */
	@Test(enabled = false, description = "Validate horizontal carousel widget on hp", priority = 17)
	public void hpVerifyHorizontalCarouselWidget() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL + "signin");
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "web.blast2@gmail.com", "snap@890", false);

		hp = new HomePage(myThreaddriver.get());
		Assert.assertTrue(hp.validateHpCaraousel());


	}

	/*
	 * @author vinay.pawar
	 *
	 */
	@Test(enabled = true, description = "Validate recent view widgets on homepage", priority = 18)
	public void hpVerifyRecentlyViewedWidget() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL + "signin");
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "9560434732", false);

		hp = new HomePage(myThreaddriver.get());
		WebElement Recentview = myThreaddriver.get().findElement(By.xpath("//*[@class='section-heading pad-10 mt-10']"));
		Assert.assertTrue(Recentview.isDisplayed());
		fn_logger_info("Recent View Widget is coming on prod...");
//		hp.validateRecentlyViewedWidget();
		Thread.sleep(2000);
		WebElement tuppleinRecentView = myThreaddriver.get().findElement(By.xpath("//*[@class='grid-wrap pd-10 ripplelink']"));
		Assert.assertTrue(tuppleinRecentView.isDisplayed());
	    fn_logger_info("Product are coming  on Recentview Widget");

	}

	/*
	 * @author vinay.pawar
	 * date:  04/02/2021
	 */
	@Test(enabled = false, description = "Validate new UI tab", priority = 19)
	public void hpVerifyNewUITab() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL + "signin");
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "shreya.kapoor@snapdeal.com", "snap@123", false);

		hp = new HomePage(myThreaddriver.get());

		hp.validateNewUITabs();

	}


	/*
	 * @author puneet.kapoor
	 */
	@Test(enabled = false, description = "Validate new hp tab with redirection", priority = 20)
	public void hpVerifyHpTabsEnhancementRedirection() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL + "signin");
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "anantpal1708@gmail.com", "Snap@123", false);

		hp = new HomePage(myThreaddriver.get());

		hp.validateHpTabEnhancementRedirection();

	}



	/*
	 * @author puneet.kapoor
	 */
	@Test(enabled = false, description = "Validate new Hp tabs without redirection", priority = 21)
	public void hpVerifyHpTabsEnhancementNoRedirection() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL + "signin");
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "akki4668@gmail.com", "snap@123", false);

		hp = new HomePage(myThreaddriver.get());

		hp.validateHpTabEnhancementNoRedirection();

	}


	@Test(enabled = false, description = "Verify ads on Homepage and pdp", priority = 22)
	public void Verify_affinity() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();


		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL + "signin");
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "akki4668@gmail.com", "snap@123", false);
		hp = new HomePage(myThreaddriver.get());
		//hp.scroll_find_icon();
		fn_logger_info("Verifying ads on Homepage");
		myThreaddriver.get().navigate().to("http://m.snapdeal.com");
		Assert.assertTrue(hp.scroll_find_icon());
		fn_logger_info("Check ads on HomePage");

//		fn_logger_info("Verifying ads on PDP");
//		myThreaddriver.get().navigate().to("https://m.snapdeal.com/product/stealodeal-dark-brown-business-luxury/632287014439");
//		Assert.assertTrue(hp.scroll_find_icon());
//		fn_logger_info("Check ads on PDP");

		fn_logger_info("Verifying ads on CLP");
		myThreaddriver.get().navigate().to("https://m.snapdeal.com/products/men-apparel-tshirts?sort=plrty");
		Assert.assertTrue(hp.scroll_find_icon());
		fn_logger_info("Check ads on CLP");

		fn_logger_info("Verifying ads on PLP");
		myThreaddriver.get().navigate().to("https://m.snapdeal.com/search?keyword=shoes%20for%20men");
		Assert.assertTrue(hp.scroll_find_icon());
		fn_logger_info("Check ads on PLP");
	}

	@Test(enabled = true, description = "Verify Snapdeal Credits on My Account", priority = 23)
	public void Verify_snapdealCredits() throws InterruptedException {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();


		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL + "signin");
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "8058490604", false);
		hp = new HomePage(myThreaddriver.get());
		Assert.assertTrue(hp.snapdealcredit());
	}

	@Test(enabled = false, description = "Verify Address adding and deletingt", priority = 23)
	public void AddingAddress() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();


		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL + "signin");
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "9560434732", false);
		//pdp = new PdpPage(myThreaddriver.get(), "/digiway-multi-plug/664593561693");
		myThreaddriver.get().navigate().to("https://m.snapdeal.com/checkout/review/quickBuy?catalogId=686204702170&supc=SDL915052844&vendorCode=S9b7c5&q=1&redirectUrl=product%2Fdigiway-multi-plug%2F664593561693&pogId=664593561693");
		fn_logger_info("Landed on Checkout");
		fn_logger_info("CLicking on Change address");
		Thread.sleep(3000);
		myThreaddriver.get().findElement(By.xpath("//*[@class='change-address-link']")).click();
		fn_logger_info("Adding a address");
		myThreaddriver.get().findElement(By.xpath("//*[@class='addBtnDiv']")).click();
		fn_logger_info("landed on address Page");
		Thread.sleep(2000);
		myThreaddriver.get().findElement(By.xpath("//*[@class='house-number sd-textfield typography-bodySemiBold typography-color-title sd-textArea']")).sendKeys("House no. 5 snapdeal office 123");
		fn_logger_info("Clicking on Save & Continue");
		Thread.sleep(2000);
		myThreaddriver.get().findElement(By.xpath("//body[1]/div[3]/div[1]/div[1]/div[3]/div[1]/div[1]/form[1]/div[1]/div[4]/div[1]/button[2]"));
		Thread.sleep(2000);

	}
	@Test(enabled = true, description = "Validation of sandeh Error message on Frontend using Update review Details API", priority = 24)
	public void Validatesandeh() throws Exception {

		lp = new LoginPage(myThreaddriver.get(), baseURL + "signin");
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "9560434732", false);


		pdp = new PdpPage(myThreaddriver.get(), "/soyen-7-socket-extension-cord/666394646975");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		hp = new HomePage(myThreaddriver.get());
		fn_logger_info("Sandeh start");
		Assert.assertTrue(hp.validatesandeh());

		fn_logger_info("Sandeh Complete");
	}

	@Test(enabled = false, description = "Check SnapCash availability ", priority = 25)
	public void Snapcash() throws Exception {
		lp = new LoginPage(myThreaddriver.get(), baseURL + "signin");
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "8058490604", false);
		hp = new HomePage(myThreaddriver.get());
		hp.Snapcash();

	}
	@Test(enabled = true, description = "Opening wishlist through homepage", priority = 26)
	public void Wishlist() throws Exception {
		lp = new LoginPage(myThreaddriver.get(), baseURL + "signin");
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "8058490604", false);
		hp = new HomePage(myThreaddriver.get());
		hp.wishlist();

	}
	@Test(enabled = true, description = "Check category is working well through Home", priority = 27)
	public void home_category() throws InterruptedException {
		lp = new LoginPage(myThreaddriver.get(), baseURL + "signin");
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "8058490604", false);
		hp = new HomePage(myThreaddriver.get());
		hp.home_category();
	}
	@Test(enabled = true, description = "Check profile is working well through Home", priority = 28)
	public void home_Profile() throws InterruptedException{
		lp = new LoginPage(myThreaddriver.get(), baseURL + "signin");
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "8058490604", false);
		hp = new HomePage(myThreaddriver.get());
		hp.homeProfile();
	}
	@Test(enabled = true, description = "Check Cart is working fine through Home", priority = 29)
	public void home_Cart() throws InterruptedException{
		lp = new LoginPage(myThreaddriver.get(), baseURL + "signin");
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "8058490604", false);
		hp = new HomePage(myThreaddriver.get());
		hp.homeCart();
	}
	@Test(enabled = true, description = "Checking bottombar  ", priority = 30)
	public void home_page_bottombar() throws InterruptedException{
		lp = new LoginPage(myThreaddriver.get(), baseURL + "signin");
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "8058490604", false);
		hp = new HomePage(myThreaddriver.get());
		hp.home_page();
	}
}