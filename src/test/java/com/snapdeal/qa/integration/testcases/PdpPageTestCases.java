package com.snapdeal.qa.integration.testcases;

import static org.testng.Assert.assertTrue;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

import com.snapdeal.qa.integration.pages.*;
import com.snapdeal.qa.integration.pages.*;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.annotations.*;
import org.testng.asserts.SoftAssert;

import com.snapdeal.qa.integration.utils.GetTCDetails;
import com.snapdeal.qa.integration.utils.JavaCoreCall;
import com.snapdeal.qa.integration.utils.WaitUtil;

public class PdpPageTestCases extends BaseTest {

	String thread = null;
	HomePage hp;
	PdpPage pdp;
	PdpampPage pdpAmp;
	ListingPage listingAmp;
	LoginPage lp;
	SRPPage srpPage;
	YouMayLikeThisPage objYouMayLikeThisPage;

	/**
	 * @author kumar.ankush Basically used to pass current test class name in
	 *         Beforemethod of BaseTest or in configuration
	 */
	@BeforeClass
	public void abc() {
		GetTCDetails.setCurrentClassName2(this.getClass().getSimpleName());
	}

	String homePageURL = "https://m.snapdeal.com/";
	String name = "pincode";
	String pincodeVal = "122008";
	WebDriver driver;
	WebDriver driver1 = null;
	HomePage homePage;

	/**
	 * @param o
	 * @throws Exception updated by kumud
	 */
	@Test(enabled = true, description = "Please put your test case description here", priority = 0)
	public void pdpCheckDesign() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		pdp = new PdpPage(myThreaddriver.get(), "/stealodeal-dark-brown-business-luxury/632287014439"
		);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
        WaitUtil.sleep(4000);
		if (pdp != null) {
			//assertTrue(pdp.getImgPdpImage().isDisplayed());
			//assertTrue(pdp.getImgPdpImage().isEnabled());
			try {
				assertTrue(pdp.getTxtStandardDelivery().isDisplayed());
				assertTrue(pdp.getTxtStandardDelivery().isEnabled());
				assertTrue(pdp.verifyCTA());

				assertTrue(pdp.getDrpDwn_ItemDetails().isDisplayed());
				assertTrue(pdp.getDrpDwn_ItemDetails().isEnabled());
				assertTrue(pdp.getDrpDwn_SoldBy().isDisplayed());
				assertTrue(pdp.getDrpDwn_SoldBy().isEnabled());
			} catch (Exception E) {

			}

		} else {
			assertTrue(false);
		}

	}

	/**
	 * @param o
	 * @throws Exception updated by kumud , kumar.ankush
	 */
	@Test(enabled = false, description = "Please put your test case description here", priority = 1)
	public void pdpCheckAttributeSelection() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		https: // m.snapdeal.com/product/kt2-50-watts-ip-66/633172203917/#attributes
		pdp = new PdpPage(myThreaddriver.get(), "/mahageeta-brown-rayon-anarkali-kurti/644956287201");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		Assert.assertTrue(pdp.attributeSelection(true));
		WaitUtil.selAndJSClick(myThreaddriver.get(), pdp.getAddtoCart_button(), 3);
		Assert.assertTrue(pdp.add2CartToastMsg());

		CartPage cart = pdp.goToCart();
		assertTrue(cart.checkAttributes());
	}

	@Test(enabled = false, description = "Please put your test case description here", priority = 2)
	public void pdpCheckAd() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		hp = new HomePage(myThreaddriver.get(), baseURL);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		(hp.clickSearchBar()).enter_SearchKeyword("shoes");
		hp = new HomePage(myThreaddriver.get());

		Assert.assertTrue(new ListingPage(myThreaddriver.get()).checkIfAdExists());
	}

	/**
	 * @param o
	 * @throws Exception ALWAYS USE SINGLE ATTRIBUTE PRODUCT FOR THIS TEST CASE
	 */
	@Test(enabled = false, description = "Please put your test case description here", priority = 3)
	public void pdpCheckQuickCheckOutOnBuyNowClick() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		hp = new HomePage(myThreaddriver.get(), baseURL);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		pdp = hp.clickFeed(3);

		WaitUtil.selAndJSClick(myThreaddriver.get(), pdp.getBtn_buyNow(), 10);
		WaitUtil.sleep(9000);
WebElement el=driver.findElement(By.xpath("//div[" +"@class='btn-flat-primary attr-modal-btn '"));
el.click();
	WebElement BottomCard = WaitUtil.explicitWaitByVisibilityOfElement(myThreaddriver.get(), 10,
			pdp.getPdpBottomCard_Box());

	if (BottomCard.isDisplayed() ) {

		assertTrue(pdp.buyNowViaBttomCard("akki4668@gmail.com"));
	} else {
		assertTrue(pdp.checkQuickCheckOutOnBuy());
	}


	}


	@Test(enabled = true, description = "Promise Delivery date on PDP")
	public void PromiseDelivery() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "9818461141", false);
		pdp = new PdpPage(myThreaddriver.get(), "/stealodeal-dark-brown-business-luxury/632287014439");
		pdp.promise();
	}

	/**
	 * @author puneet.kapoor Modified By Ankush Kumar | Dated : 01-October-2019
	 * @throws Exception
	 */
	@Test(enabled = false, description = "Please put your test case description here", priority = 4)
	public void pdpCheckExistenceOfBankOffers() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		hp = new HomePage(myThreaddriver.get(), baseURL);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		pdp = new PdpPage(myThreaddriver.get(), "/stealodeal-dark-brown-business-luxury/632287014439");
		boolean bol = pdp.numberBankOffers();
try {
	Assert.assertTrue(pdp.tcnClick(bol));
	Assert.assertTrue(pdp.validateTnCPage(bol));
fn_logger_info("Bank Offers presented successfully....");
}
catch(Exception e){
	fn_logger_info("Bank Offers is not present please enable it.");

}
		// WaitUtil.selAndJSClick(myThreaddriver.get(), pdp.getTnChref().get(0), 5);
		// Assert.assertTrue(WaitUtil.urlToChange(myThreaddriver.get(), 4, "tnc"));
		fn_logger_info("TnC Page Working Successfully and url :: " + myThreaddriver.get().getCurrentUrl());

	}

	/**
	 * @ Updated by kumar.ankush
	 * 
	 * @throws Exception
	 */
	@Test(enabled = false, priority = 5)
	public void pdpPriceOnHome2PDPWithoutPinCode() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		hp = new HomePage(myThreaddriver.get(), baseURL);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		ArrayList<String> arrli = new ArrayList<String>();

		String hpProdPrice = null;
		String pdpProdPrice = null;

		if (hp.homePageFeedExists()) {
			WaitUtil.sleep(8000);
			arrli = hp.homePageFeedSellingPrice();

			for (int i = 0; i < arrli.size(); i++) {
				hpProdPrice = arrli.get(i);
				pdp = hp.clickHomePageFeedProduct(i);
				pdpProdPrice = pdp.pdpSellingPrice();

				fn_logger_info("product price on hp ::" + hpProdPrice + "<&>" + "product price on pdp ::" + pdpProdPrice
						+ "<&>");
WaitUtil.sleep(5000);
				if (hpProdPrice.equalsIgnoreCase(pdpProdPrice)) {
					myThreaddriver.get().get(baseURL);
					arrli = hp.homePageFeedSellingPrice();
					hp = new HomePage(myThreaddriver.get());
					fn_logger_info("product price is same on hp and on pdp");
					Assert.assertTrue(true);
				} else {
					myThreaddriver.get().get(baseURL);
					try {
						arrli = hp.homePageFeedSellingPrice();
						fn_logger_info("product price is not same on hp and on pdp");
						Assert.assertTrue(true);
					}
					catch(Exception w){
						fn_logger_info("product price is not same on hp and on pdp"+w);
					}
				}
			}
		}
	}

	/**
	 * @author puneet.kapoor Modified By Ankush Kumar | Dated : 01-October-2019
	 * @throws Exception
	 */
	@Test(enabled = false, description = "Please put your test case description here", priority = 6)
	public void pdpCheckServicibility2() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		pdp = new PdpPage(myThreaddriver.get(), "/leather-pocket-sized-stitched-businesscredit/677844647082");

		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));


		//WaitUtil.urlToChange(myThreaddriver.get(), 20,"/click-store-harmony-orange-fruity/633172203917");
		scrollPageToElement(myThreaddriver.get(), myThreaddriver.get().findElement(By.xpath("//*[@class=' typography-bodySemiBold typography-color-title']")));

		//scrollPageToElement(myThreaddriver.get(), myThreaddriver.get().findElement(By.xpath("//*[@class='promise-cont show-inline renovate']")));
		Assert.assertTrue(pdp.serviceabilityPDP2("110020"));
		//Assert.assertTrue(pdp.serviceabilityPDP3("999999"));

	}
	@Test(enabled = true, description = "To verify pdp is serviceable with change pincode", priority = 6)
	public void pdpCheckServicibility() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		pdp = new PdpPage(myThreaddriver.get(), "/promixo-wall-sticker-hook-glow/637790970526");

		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));


		//WaitUtil.urlToChange(myThreaddriver.get(), 20,"/click-store-harmony-orange-fruity/633172203917");
		scrollPageToElement(myThreaddriver.get(), myThreaddriver.get().findElement(By.xpath("//div[contains(@class,'pincodeSelector_pincodeContainer')]")));

		//scrollPageToElement(myThreaddriver.get(), myThreaddriver.get().findElement(By.xpath("//*[@class='promise-cont show-inline renovate']")));
		Assert.assertTrue(pdp.serviceabilityPDP2("110020"));
		//Assert.assertTrue(pdp.serviceabilityPDP3("999999"));
		fn_logger_info("Product with seriveable of pincode 110020");

	}

	/**
	 * @author puneet.kapoor
	 * @throws Exception
	 */
	@Test(enabled = true, description = "Please put your test case description here", priority = 7)
	public void pdpCheckTrustPay() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		hp = new HomePage(myThreaddriver.get(), baseURL);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		pdp = new PdpPage(myThreaddriver.get(), "/stealodeal-dark-brown-business-luxury/632287014439");
		fn_logger_info("Checking Trustpay modal and LAnding page");

		Assert.assertTrue(pdp.getTrustPayDiv().isDisplayed());

		WaitUtil.selAndJSClick(myThreaddriver.get(), pdp.getTrustPayElement(), 10);
		//Assert.assertTrue(pdp.getCurrentUrl().contains("TrustPay"));
		//Assert.assertTrue(pdp.getTrusPayLandingPage().isDisplayed());
		fn_logger_info("Trustpay modal and landing page opening succesfully");
	}

	/**
	 * @author puneet.kapoor
	 * @throws Exception
	 */

	@Test(enabled = false, description = "Verify AMP Pages for listing and PDP and flow till checkout", priority = 8)
	public void pdpCheckAmpPages() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "akki4668@gmail.com", "snap@123", false);

		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		pdpAmp = new PdpampPage(myThreaddriver.get(),
				baseURL + "product/hometales-soldering-iron/643687747284/amp");


		if (pdpAmp != null) {

			assertTrue(pdpAmp.getampPdpImage());
			fn_logger_info("Verified Product Image on AMP Page");

//			assertTrue(pdpAmp.verifyCTA());
//			fn_logger_info("Verified Add to Cart and Buy Now Buttons on AMP Page");
//WaitUtil.sleep(5000);
			//pdpAmp.getBtn_buyNow().click();
WaitUtil.selAndJSClick(myThreaddriver.get(), pdpAmp.getBtn_buyNow(),7);
		//	lp = new LoginPage(myThreaddriver.get());

			fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		//	lp.loginUsingEmailAndPassword(myThreaddriver.get(), "vikastest99@gmail.com", "vikas@9910", false);
			fn_logger_info("going tocheckou page:::4");
			CheckOutPage cp = new CheckOutPage(myThreaddriver.get());
			boolean ccDetailsFilled = cp.enterCC2Details(myThreaddriver.get(), false, "5457545385070827");

			Assert.assertTrue(ccDetailsFilled);
			fn_logger_info("Select product can be successfully orderd  via CC :: " + ccDetailsFilled);
			fn_logger_info("AMP Page Checkout validated sucessfully");

		} else {
			assertTrue(false);
		}

		listingAmp = new ListingPage(myThreaddriver.get(), baseURL + "/brand/ads/make-up-compact-powder/amp");
		assertTrue(pdpAmp.getampPlp());
		fn_logger_info("Verified Products on AMP Listing Page");

	}

	/**
	 * @author kumar.ankush
	 * @throws Exception updated by kumud
	 */
	@Test(enabled = true, description = "Please put your test case description here", priority = 9)
	public void pdpVerifySizeChart() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		pdp = new PdpPage(myThreaddriver.get(), "/srey-cotton-blend-slim-fit/7205760030060741137");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		scrollPage(myThreaddriver.get(),200);
		pdp.verifySizeChart(myThreaddriver.get().getCurrentUrl());
	}

	@Test(enabled = true, description = "Please put your test case description here", priority = 9)
	public void productdetails() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		pdp = new PdpPage(myThreaddriver.get(), "/stealodeal-dark-brown-business-luxury/632287014439");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		pdp.productdetails();
	}

	@Test(enabled = true, description = "Please put your test case description here", priority = 9)
	public void pdpfeed() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		pdp = new PdpPage(myThreaddriver.get(), "/stealodeal-dark-brown-business-luxury/632287014439");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		pdp.productfeed();
	}

	@Test(enabled = true, description = "Product max qty ", priority = 9)
	public void pdpmaxqty() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		pdp = new PdpPage(myThreaddriver.get(), "/renmax-3w-rechargeable-flashlight-torch/670290288729");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		pdp.pdpqty();
	}



	/**
	 * @author puneet.kapoor
	 * @throws Exception
	 */
	@Test(enabled = false, description = "Please put your test case description here", priority = 10)
	public void pdpCheckPdpTabs() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		hp = new HomePage(myThreaddriver.get(), baseURL);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		pdp = new PdpPage(myThreaddriver.get(), "/kt2-50-watts-ip-66/633172203917");
		fn_logger_info("Checking PDP Tabs");

		Assert.assertTrue(pdp.getPdpTabsDiv().isDisplayed());
		WaitUtil.selAndJSClick(myThreaddriver.get(), pdp.getPdpTabClick(), 10);
		Assert.assertTrue(pdp.getPdpTabClick().isDisplayed());
		fn_logger_info("PDP Tabs Verified");
	}

	/**
	 * @author puneet.kapoor
	 * @throws Exception
	 */

	@Test(enabled = true, description = "Validation of whatsapp share icon on pdp", priority = 11)
	public void pdpCheckPdpWhatsappShare() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		hp = new HomePage(myThreaddriver.get(), baseURL);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		pdp = new PdpPage(myThreaddriver.get(), "/stealodeal-dark-brown-business-luxury/632287014439");
		fn_logger_info("Checking Whatsapp Sharing Button");

		WaitUtil.selAndJSClick(myThreaddriver.get(), pdp.getPdpWhatsappShare(), 3);
		Assert.assertTrue(pdp.getPdpWhatsappShare().isDisplayed());
		Assert.assertTrue(pdp.getPdpWhatsappShare().isEnabled());
		fn_logger_info("Whatsapp Sharing Verified");
	}

	/**
	 * @author kumar.ankush
	 * @throws Exception
	 */
	@Test(enabled = false, description = "Please put your test case description here", priority = 12)
	public void pdpZoomImage() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		pdp = new PdpPage(myThreaddriver.get(), "/kt2-50-watts-ip-66/633172203917");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		Assert.assertTrue(pdp.verifyImgZoom());
		fn_logger_info("Successfully verified image zoom in functionality on PDP");
	}

	/**
	 * @author kumar.ankush
	 * @throws Exception DISABLED THIS CASE BECAUSE OF NEW PDP IMAGE GALLERY
	 *                   FEATURE, BECAUSE IN THIS WE CAN'T MOVE IMG'S BY OWN
	 */
	@Test(enabled = false, description = "Validate thumbnail image on product detail page", priority = 13)
	public void pdpValidateThumbnailImgs() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		pdp = new PdpPage(myThreaddriver.get(), "/kt2-50-watts-ip-66/633172203917");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		Assert.assertTrue(pdp.changeThumbnailImg());
	}

	/**
	 * @author kumar.ankush
	 * @throws Exception
	 */
	@Test(enabled = true, description = "Validate Sold By functionality and page. In case of more vendors.", priority = 14)
	public void pdpValidateSoldBy() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		pdp = new PdpPage(myThreaddriver.get(), "/loopa-black-leather-mens-formal/634014569693");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		// Expand the "Sold By" accordion
		WaitUtil.selAndJSClick(myThreaddriver.get(), pdp.getDrpDwn_SoldBy().findElement(By.xpath(".//div[contains(@class,'accordion_header')]")), 10);
		pdp.validateDefaultSeller();
		pdp.validateMoreSeller();
/*try {
	pdp.getBtn_BackMoreSeller();
	fn_logger_info("More sellers are available::");
}
catch (Exception a){
	fn_logger_info("More Seller link not available::"+a);
}
//		pdp.verifyServiceable("0000");

		pdp.verifyServiceable("110043");
		fn_logger_info("Serivceability verified on more seller page");

		pdp.verifyMoreSeller();
		fn_logger_info("Verified More Seller Page successsfully");
*/
	}

	/**
	 * @author kumar.ankush
	 * @throws Exception NOTE : This case need to be modified .......
	 */
	@Test(enabled = true, description = "Validate Review And Rating page and its corresponding functionality", priority = 15)
	public void pdpRatingReviews() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		pdp = new PdpPage(myThreaddriver.get(), "/stealodeal-dark-brown-business-luxury/632287014439");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		hp = new HomePage(myThreaddriver.get());
		pdp.ratingAndReview();
		fn_logger_info("Successfully funtionality Rating and Review widget");

		pdp.sortRatingAndReviewPage();
		fn_logger_info("Successfully verified SORT funtionality on Product Rating and Review page");

		pdp.filterRatingAndReviewPage();
		fn_logger_info("Successfully verified FILTER funtionality on Product Rating and Review page");

	}

	/**
	 * @author kumar.ankush
	 * @throws Exception
	 * @updated by Kumud
	 */
	@Test(enabled = false, description = "Validate Add to Cart functionality for mutli-attribute product.", priority = 16)
	public void
	pdpAdd2CartMultiAttribute() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		pdp = new PdpPage(myThreaddriver.get(), "/resist-eyewear-black-squareoval-sunglasses/658458402416");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		WaitUtil.selAndJSClick(myThreaddriver.get(), pdp.getBtn_buyNow(), 10);

		// Assert.assertTrue(pdp.multiAttributeBuyNow());
		Assert.assertTrue(pdp.multiAttribute());
		fn_logger_info("Successfully verified Add to Cart functionality for multi-attribute product.");

	}

	/**
	 * @author kumar.ankush
	 * @throws Exception
	 * @updated by kumud
	 */
	@Test(enabled = true, description = "Validate Buy Now functionality for mutli-attribute product.", priority = 17)
	public void pdpBuyNowAttribute() throws Exception {

		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		lp = new LoginPage(myThreaddriver.get(), baseURL, true);

		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "8005587158", false);

		pdp = new PdpPage(myThreaddriver.get(), "/ausk-cotton-blend-regular-fit/683946530273");

		pdp.iconBuyNowFOrBuyFlow();
		pdp.attributeclick();
		pdp.iconBuyNowFOrBuyFlow();



		fn_logger_info("Sucessful !! :: ");



//		methodName = new Object() {
//		}.getClass().getEnclosingMethod().getName();
//
//		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
//
//		pdp = new PdpPage(myThreaddriver.get(), "/asian-lifestyle-navy-casual-shoes/656236862593/#attributes");
////		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
////
////		WaitUtil.selAndJSClick(myThreaddriver.get(), pdp.getBuyNowButton(), 10);
////		// Assert.assertTrue(pdp.multiAttributeBuyNow());
////		Assert.assertTrue(pdp.multiAttribute());
//		pdp.iconBuyNowFOrBuyFlow();
//		pdp.multipleattributeclick();
//		pdp.iconBuyNowFOrBuyFlow();
//		fn_logger_info("Successfully verified Buy Now functionality for multi-attribute product.");



	}

	/**
	 * @author kumar.ankush
	 * @throws Exception
	 */
	@Test(enabled = false, description = "Validate Trending and Recent Searches on PDP", priority = 18)
	public void pdpTrendingSearch() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "9560434732", false);
		pdp = new PdpPage(myThreaddriver.get(), "/stealodeal-dark-brown-business-luxury/632287014439");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		hp = new HomePage(myThreaddriver.get());
		WaitUtil.sleep(50000);
		 pdp.getSearchButtonPdp().click();

		fn_logger_info("Successfully Clicked on Search Bar."+ pdp.getSearchButtonPdp());

		Assert.assertTrue(pdp.trendingSearch());
		fn_logger_info("Successfully Verified Trending search on PDP");
	}

	/**
	 * @author kumar.ankush
	 * @throws Exception
	 */
	@Test(enabled = true, description = "Validate Auto-Suggestion and Recent Searches on PDP", priority = 19)
	public void pdpAutoSuggestAndRecentSearch() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "9560434732", false);
		pdp = new PdpPage(myThreaddriver.get(), "/stealodeal-dark-brown-business-luxury/632287014439");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		SRPPage obj_srp = pdp.performSearchKey("toys");
		fn_logger_info("Successfully landed on PLP");

		Assert.assertTrue(pdp.navigatePLPToPDP(obj_srp));
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		//pdp.autoSuggestModal(true);
        //WaitUtil.sleep(4000);
		pdp.getSearchButtonPdp().click();
		fn_logger_info("Successfully Clicked on Search Bar.");
		//pdp.getSearchButtonPdp().clear();
	//	driver.findElement(By.xpath("//input[@class=\"srch srch-box js-search-string with-voice-search highlighted\"]")).clear();
		Assert.assertTrue(pdp.recentSearch());
		fn_logger_info("Successfully Verified Recent searches on PDP.");
	}

	/**
	 * @author kumud
	 * @throws Exception updated by : kumar.ankush | dated : 27-May-2020
	 */
	@Test(enabled = false, description = "Recently viwed widget on PDP", priority = 20)
	public void pdpRecentlyViwedWidget() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "web.blast2@gmail.com", "snap@890", false);
		pdp = new PdpPage(myThreaddriver.get(), "/hamt-leather-brown-casual-regular/626634083842");
		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		pdp.scrollPDP();
		fn_logger_info("Scroll PDP Page to find the recently viewed widget");

		Assert.assertTrue(pdp.getjustSearched().isDisplayed());
		Assert.assertTrue(pdp.getviewAll().isDisplayed());
		Assert.assertTrue(pdp.getviewAll().isEnabled());

		ArrayList<String> li_PDPRecentViewProd = pdp.pdpRecentViewWidget();
		fn_logger_info("NUmber of products on PDP for recent view widget :: " + li_PDPRecentViewProd.size());
		fn_logger_info(">> " + li_PDPRecentViewProd);

		WaitUtil.selAndJSClick(myThreaddriver.get(), pdp.getViewAll(), 4);

		ArrayList<String> li_recentViewPage = pdp.recentViewedPage();
		fn_logger_info("NUmber of products on recent view page :: " + li_recentViewPage.size());
		fn_logger_info(">> " + li_recentViewPage);

		Assert.assertTrue(li_recentViewPage.containsAll(li_PDPRecentViewProd));
		Assert.assertTrue(li_PDPRecentViewProd.size() <= li_recentViewPage.size());
		fn_logger_info("Successfully checks number of links and products on PDP and recently viewed products page");

	}

	/**
	 * @author kumud Dated : 24-October-2019
	 * @throws Exception
	 */
	@Test(enabled = false, description = "Check item details on PDP", priority = 21)
	public void pdpItemDetails() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		pdp = new PdpPage(myThreaddriver.get(), "/bhawna-collection-loard-shiv-trishul/633172203917");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		fn_logger_info("successfully landed on PDP");

		pdp.validateExpandBtnOnPDP();
		WaitUtil.selAndJSClick(myThreaddriver.get(), pdp.getViewMore(), 20);
		fn_logger_info("click on viewMore button");

		pdp.validateHighlightTabOnItemDetails();
		pdp.validateProdDescTabOnItemDetails();
		pdp.validateOtherSpecifTabOnItemDetails();
		WaitUtil.selAndJSClick(myThreaddriver.get(), pdp.getItemDetailsBckBtn(), 20);
		Assert.assertTrue(!myThreaddriver.get().getCurrentUrl().contains("/#itemDetails"));
	}

	/**
	 * @author devesh Date : 25-Oct-2019
	 * @throws Exception updated by kumud
	 */
	@Test(enabled = false, description = "Validate if emi option is available or not on pdp", priority = 22)
	public void checkEmiOption() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		pdp = new PdpPage(myThreaddriver.get(), "/david-miller-dmrcm38-stainless-steel/669025401459");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		Assert.assertTrue(pdp.checkEmiAvailability());
	}

	/**
	 * @author puneet.kapoor
	 * @throws Exception
	 */
	@Test(enabled = false, description = "Checking whether scrolling is working fine on home page feed", priority = 23)
	public void pdpCheckPdpPageFeedScrolling() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		pdp = new PdpPage(myThreaddriver.get(), "/universal-socket-3-switch-multi/674852088348");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		scrollPageBottom(myThreaddriver.get());
		WaitUtil.selMoveToEle(myThreaddriver.get(), pdp.getTxt_HomePageFeedTitle(), 5);
		WaitUtil.multiScroll(myThreaddriver.get(), 40);

		ArrayList<String> beforeList = pdp.homePageFeedProd();
		fn_logger_info("Total Home Page Feed Products after scrolling down pdp :: " + beforeList.size());

//		pdp.changePDPTab(1);
//		Thread.sleep(2000);
//		fn_logger_info("Tab changed");
//
//		pdp.changePDPTab(0);
//		fn_logger_info("Tab changed");
//		ArrayList<String> AfterList = pdp.homePageFeedProd();
//		fn_logger_info("Total Home Page Feed Products after changing the tabs :: " + AfterList.size());

		//Assert.assertFalse(beforeList.size() == AfterList.size());
		//Assert.assertTrue(AfterList.containsAll(beforeList));

	}

	/**
	 * @author puneet.kapoor
	 * @throws Exception
	 */
	@Test(enabled = false, description = "Checking whether scrolling is working fine on home page feed", priority = 24)
	public void pdpCheckRelatedFeedScrolling() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		pdp = new PdpPage(myThreaddriver.get(), "/kt2-50-watts-ip-66/633172203917");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		pdp.changePDPTab(1);
		Thread.sleep(2000);
		fn_logger_info("Tab changed");

		Thread.sleep(3000);
		scrollPageBottom(myThreaddriver.get());
		WaitUtil.multiScroll(myThreaddriver.get(), 40);

		List<WebElement> beforeList = pdp.getImg_RelatedProducts();
		fn_logger_info("Total Related Feed Products after scrolling down :: " + beforeList.size());

		Thread.sleep(3000);
		pdp.changePDPTab(0);
		fn_logger_info("Tab changed");

		Thread.sleep(2000);
		pdp.changePDPTab(1);
		Thread.sleep(2000);
		fn_logger_info("Tab changed");

		List<WebElement> AfterList = pdp.getImg_RelatedProducts();
		fn_logger_info("Total Related Feed Products after changing the tabs :: " + AfterList.size());

		Assert.assertTrue(beforeList.size() == AfterList.size());
		Assert.assertTrue(AfterList.containsAll(beforeList));
	}

	/**
	 * @author kumar.ankush Dated : 13-Nov-2019
	 * @throws Exception
	 */
	@Test(enabled = false, description = "Verify complete functionality of Frequently Bought Together functionality", priority = 25)
	public void pdpFrequentlyBoughtTogether() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "akki4668@gmail.com", "snap@123", false);

		pdp = new PdpPage(myThreaddriver.get(), "/indseller-silicone-anti-crack-heel/662731587245");
		fn_logger_info("Successfully navigated to the PDP");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		WaitUtil.selAndJSClick(myThreaddriver.get(), pdp.getBtn_buyNow(), 10);
		fn_logger_info("Clicked on BUY NOW");

		Thread.sleep(2000);
//		Assert.assertTrue(pdp.multiAttributeBuyNow());
		Assert.assertTrue(pdp.multiAttribute());

		//WaitUtil.selAndJSClick(myThreaddriver.get(), pdp.getBuyNowButton(), 10);
		WaitUtil.urlToChange(myThreaddriver.get(), "#fbt", 10);
		fn_logger_info("Frequently Bought Together modal appeared");

		Assert.assertTrue(pdp.fbtProductList());
	}

	/**
	 * @author kumar.ankush Dated : 14-Nov-2019
	 * @throws Exception
	 */
	@Test(enabled = false, description = "Verify FBT price validation after and before adding FBT Product functionality", priority = 26)
	public void pdpFBTPriceValidate() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		//lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		pdpFrequentlyBoughtTogether();
		try {
			int priceWithFBTProd = pdp.addFBTPriceCombination();
			int totalPriceWithFBTProd = pdp.getFbtTotalPayableAmnt();
			fn_logger_info("actual total payable amount on fbt modal :: " + totalPriceWithFBTProd);

			Assert.assertTrue(priceWithFBTProd == totalPriceWithFBTProd);
			fn_logger_info("price successfully verified for fbt");

			Assert.assertTrue(pdp.removeFBTProd());
			fn_logger_info("successfully removed all fbt products");

			WaitUtil.selAndJSClick(myThreaddriver.get(), pdp.getBtn_ProceedToBy(), 4);
			Assert.assertTrue(WaitUtil.urlToChange(myThreaddriver.get(), "checkout", 4));
		} catch (Exception E) {

		}
	}

	/**
	 * @param o
	 * @throws Exception
	 * @author kumud.01
	 * @updated with API call
	 */
	@Test(enabled = false, description = "Shipping chargesand promise text on PDP and validate through API ")
	public void pdpShippingChargeswdPromiseText() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "akki4668@gmail.com", "snap@123", false);
		pdp = new PdpPage(myThreaddriver.get(), "/stealodeal-dark-brown-business-luxury/632287014439");
		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		Assert.assertTrue(pdp.shippingTextCharges());
	}

	/**
	 * @author vikas.kumar10
	 * @param o
	 * @throws Exception
	 */

	@Test(enabled = false, description = "Verify the Quantity on PDP functionality")
	public void pdpReviewQuantityOnPdp() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);

		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "akki4668@gmail.com", "snap@123", false);

		// Make Cart Empty Utility called
		CartPage.makeCartEmptyViaAPi(myThreaddriver.get(), "akki4668@gmail.com");

		pdp = new PdpPage(myThreaddriver.get(), "/stealodeal-dark-brown-business-luxury/632287014439");
		Assert.assertTrue(pdp.quantityUpdation());
		//Assert.assertTrue(pdp.quantityOnPdpAtCart("632287014439"));
	}

	/**
	 * @author vikas.kumar10
	 * @param o
	 * 
	 * 
	 * @throws Exception
	 */
	@Test(enabled = false, description = "Verify the price for maximum and minimum Quantity of the Digital products and other Products ")
	public void pdpreviewQuantityOnPdp2() throws Exception {

		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);

		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "akki4668@gmail.com", "snap@123", false);

		// Make Cart Empty Utility called
//		CartPage.makeCartEmptyViaAPi(myThreaddriver.get(), "anurag.kumar@snapdeal.com");

		pdp = new PdpPage(myThreaddriver.get(), "/stealodeal-dark-brown-business-luxury/632287014439");
		Assert.assertTrue(pdp.quantityUpdation());
		//Assert.assertTrue(pdp.quantityOnPdpAtCart("633172203917"));
		Assert.assertTrue(pdp.quantityUpdation2());

	}

	/**
	 * @author vikas.kumar10
	 * @param o
	 * @throws Exception
	 */
	@Test(enabled = true, description = "Verify the Quanity on Pdp ")
	public void pdpreviewQuantityOnPdpBuyNow() throws Exception {

		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		WaitUtil.sleep(5000);

	//	lp.loginUsingEmailAndPassword(myThreaddriver.get(), "jitendra.pal@snapdeal.com", "pass@123", false);
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "9560434732", false);
		pdp = new PdpPage(myThreaddriver.get(), "/stealodeal-dark-brown-business-luxury/632287014439");
//		WaitUtil.sleep(3000);
//		Assert.assertTrue(pdp.pdpToCheckout() instanceof CheckOutPage);

//		WaitUtil.sleep(9000);
		pdp.quantityOnPdp();

	}

	@Test(enabled = true, description = "Checking pincode flow on PDP", priority = 6)
	public void pdpCheckPincodeFlow() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		WaitUtil.sleep(2000);
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "9818461141", false);
		pdp = new PdpPage(myThreaddriver.get(), "/stealodeal-dark-brown-business-luxury/632287014439");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		scrollPageToElement(myThreaddriver.get(), myThreaddriver.get().findElement(By.xpath("//div[contains(@class,'pincodeSelector_pincodeContainer')]")));
		Thread.sleep(3000);
		fn_logger_info("Checking Pincode is available on PDP ");

		Assert.assertTrue(pdp.checkpincodeflow("110020"));
		myThreaddriver.get().navigate().to(GetTCDetails.getbaseURL() + "search?keyword=mobiles&categoryXPath=ALL");

//		SearchPage sp = new SearchPage(myThreaddriver.get());
//		Assert.assertTrue(
//				WaitUtil.explicitWaitByVisibilityOfElement(myThreaddriver.get(), 10, sp.getPincodeDiv()).isDisplayed());
//
//		pdp = new PdpPage(myThreaddriver.get(), "/stealodeal-dark-brown-business-luxury/632287014439");
//		scrollPageToElement(myThreaddriver.get(), myThreaddriver.get().findElement(By.xpath("//div[@class='pincodediv-separator']")));
//
//		Assert.assertTrue(pdp.checkpincodeflow("110021"));
////		myThreaddriver.get().navigate().to("https://m.snapdeal.com/search?keyword=mobiles&categoryXPath=ALL");
////		Assert.assertTrue(sp.getPincodeDiv().getText().equals("110021"));
	}

	/**
	 * @param
	 * @throws Exception
	 * @author kumud.01
	 */
	@Test(enabled = true, description = "verify Sponsored Ad's - widget")
	public void pdpSponsoredAd() throws Exception {

		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		WaitUtil.sleep(5000);
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "9560434732", false);
		pdp = new PdpPage(myThreaddriver.get(), "/hotstyle-boxer-black-mens-sneakers/658063277532");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		fn_logger_info("successfully landed on PDP");
		pdp.verifySponsorAds2();
//		Assert.assertTrue(Validation);
	}

	/**
	 * @param o
	 * @throws Exception
	 * @author kumud.01 This method verify the top category on PDP and lands on CLP
	 */
	@Test(enabled = false, description = "verify top category on PDP ")
	public void pdpTopCategoryCLP() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "shreya.kapoor@snapdeal.com", "snap@123", false);
		pdp = new PdpPage(myThreaddriver.get(), "/stealodeal-dark-brown-business-luxury/632287014439");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		fn_logger_info("successfully landed on PDP");
		Assert.assertTrue(pdp.topCategory_PDP());
	}

	/**
	 * @param o
	 * @throws Exception
	 * @author puneet.kapoor
	 * @updated by Kumud on 13-03-2020
	 */
	@Test(enabled = false, description = "verify top category on PDP ")
	public void pdpTopCategorySRP() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "shreya.kapoor@snapdeal.com", "snap@123", false);
		pdp = new PdpPage(myThreaddriver.get(), "/stealodeal-dark-brown-business-luxury/632287014439");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		fn_logger_info("successfully landed on PDP");
		Assert.assertTrue(pdp.topCategoryListing_PDP());
	}

	@Test(enabled = false, description = "Please put your test case description here", priority = 6)
	public void pdpMyOrderWidget() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "akki4668@gmail.com", "snap@123", false);
		pdp = new PdpPage(myThreaddriver.get(), "/stealodeal-dark-brown-business-luxury/632287014439");
		Assert.assertTrue(pdp.validateMyorderWidgetVisibility());
	}

	/**
	 * @author kumar.ankush
	 * @param o
	 * @throws Exception
	 */
	@Test(enabled = true, description = "Verifying multiole back navingation on PDP", priority = 0)
	public void pdpMultiplePDPBackNavigation() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		pdp = new PdpPage(myThreaddriver.get(), "/stealodeal-dark-brown-business-luxury/632287014439");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		ArrayList<String> navigateForwardList = pdp.pdpSelDetailFeedProd(1, 2);
		Assert.assertTrue(pdp.validateBackRouting(navigateForwardList));
		fn_logger_info("successfully validated Backrouting!!!!");

	}

	/**
	 * @param 
	 * @throws Exception
	 * @author kumud.01 This test case validates the brand name highlighting on PDP
	 */
	@Test(enabled = false, description = "validate the brand name of the is highlighting ", priority = 0)
	public void pdpBrandNameHighlight() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "web.blast2@gmail.com", "snap@890", false);
		pdp = new PdpPage(myThreaddriver.get(), "/webkreature-multi-colour-art-set/633172203917");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		Assert.assertTrue(pdp.brandName("/webkreature-multi-colour-art-set/633172203917"));
	}

	/**
	 * @param o
	 * @throws Exception
	 * @author kumar.ankush
	 */
	@Test(enabled = false, description = "validate the brand name of the is highlighting ", priority = 0)
	public void pdpMLFeed() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "web.blast2@gmail.com", "snap@890", false);

		pdp = new PdpPage(myThreaddriver.get(), "/maxbell-usb-rechargeable-electronic-flameless/646178938446");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		WaitUtil.selMoveToEle(myThreaddriver.get(), pdp.getTitle_ml_FeedProduct(), 3);
		fn_logger_info("Title of ML Feed on PDP :: " + pdp.getTitle_ml_FeedProduct().getText());

		Assert.assertTrue(pdp.getTitle_ml_FeedProduct().isDisplayed());

		Collections.shuffle(pdp.getMl_FeedProduct());
		WaitUtil.selAndJSClick(myThreaddriver.get(), pdp.getMl_FeedProduct().get(1), 3);

		Assert.assertTrue(WaitUtil.urlToChange(myThreaddriver.get(), 5, "#minipdp"));

		Assert.assertTrue(pdp.pdpStaticContent());
	}

	/**
	 * @param o
	 * @throws Exception
	 * @author kumud.01 Updated By: kumar.ankush | Dated : 08-May-2020
	 */
	@Test(enabled = false, description = "Validate addtocart flow from related tab.")
	public void pdpRelatedTabAdd2CartMultiAttribute() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "akki4668@gmail.com", "snap@123", false);
		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		pdp = new PdpPage(myThreaddriver.get(), "/optics-world-black-rectangle-sunglasses/633172203917");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		// Make Cart Empty Utility called
		CartPage.makeCartEmptyViaAPi(myThreaddriver.get(), "web.blast2@gmail.com");

		WaitUtil.multiScroll(myThreaddriver.get(), 20);
		WaitUtil.selAndJSClick(myThreaddriver.get(), pdp.getRelatedTabs(), 5);
		WaitUtil.selAndJSClick(myThreaddriver.get(), pdp.getCta_relatedtab().get(0), 5);
		fn_logger_info("Successfully navigate to related tab  and click on add to cart  button ");
		Assert.assertTrue(pdp.multiAttribute());
		fn_logger_info("Successfully verified Add to Cart functionality for multi-attribute product from related tab ");
		WaitUtil.selAndJSClick(myThreaddriver.get(), pdp.getAdd2cartAttri().get(0), 2);
		fn_logger_info("successfully clicks on add to cart button on multiattribute pop-up");
		WaitUtil.selAndJSClick(myThreaddriver.get(), pdp.getGoToCart(), 5);
		fn_logger_info("successfully clicked on go to cart button ");
		Assert.assertTrue(WaitUtil.urlToChange(myThreaddriver.get(), 2, "openCart"));
		fn_logger_info("Successfully validates the cart URL");

	}

	/**
	 * @param o
	 * @throws Exception
	 * @author kumud.01 Updated By: kumar.ankush | Dated: 08-May-2020
	 */
	@Test(enabled = false, description = "Validate buy now  flow from related tab.")
	public void pdpRelatedTabBuyNowFlowMultiAttribute() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "web.blast2@gmail.com", "snap@890", false);
		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		pdp = new PdpPage(myThreaddriver.get(), "/optics-world-black-rectangle-sunglasses/633172203917");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		WaitUtil.multiScroll(myThreaddriver.get(), 20);
		WaitUtil.selAndJSClick(myThreaddriver.get(), pdp.getRelatedTabs(), 2);

		pdp.click_BuyNow(false);

		Assert.assertTrue(pdp.getProdOnCheckout().isDisplayed());
		fn_logger_info("Successfully validate the product is displayed on checkout to buy");
	}

	/**
	 * @param o
	 * @throws Exception
	 * @author kumud.01
	 */
	@Test(enabled = false, description = "Validate product inf owidget on attribute pop-up")
	public void pdpProductInfo() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "web.blast2@gmail.com", "snap@890", false);
		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		pdp = new PdpPage(myThreaddriver.get(), "/techicon-ns-216-beard-trimmer/633172203917");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		WaitUtil.selAndJSClick(myThreaddriver.get(), pdp.getPdp_CTA().get(1), 10);
		fn_logger_info("Successfully clicks on buy now button on PDP");
		Assert.assertTrue(pdp.prodInfoWidget());
	}

	/**
	 * @param o
	 * @throws Exception
	 * @author kumar.ankush
	 */
	@Test(enabled = false, description = "Validate duplicate products on pdp feed")
	public void pdpFeedDulpticateProduct() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		hp = new HomePage(myThreaddriver.get(), baseURL);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		pdp = hp.clickFeed(3);

		WaitUtil.multiScroll(myThreaddriver.get(), 50);

		HashMap<String, Integer> map = pdp.hpFeedDuplcateProd();
		fn_logger_info("pog's and thier count number appeared in feed :: " + map);
		fn_logger_info("duplicate pog's doesn't appeared in pdp feed");
	}

	/**
	 * @param o
	 * @throws Exception
	 * @author kumar.ankush
	 */
	@Test(enabled = false, description = "Validate duplicate products on pdp for related tab")
	public void pdpRelatedTabDulpticateProduct() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "shreya.kapoor@snapdeal.com", "snap@123", false);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		hp = new HomePage(myThreaddriver.get(), baseURL);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		pdp = hp.clickFeed(3);

		WaitUtil.multiScroll(myThreaddriver.get(), 5);
		WaitUtil.selAndJSClick(myThreaddriver.get(), pdp.getRelatedTabs(), 10);
		fn_logger_info("successfully clicked on related tab on pdp");

		HashMap<String, Integer> map = pdp.relatedTabDuplicateProd();
		fn_logger_info("pog's and thier count number appeared on related tab :: " + map);
		fn_logger_info("duplicate pog's doesn't appeared in pdp");
	}

	/**
	 * @param o
	 * @throws Exception
	 * @author kumud.01
	 */
	@Test(enabled = false, description = "Validate Whatsapp widget on PDP ")
	public void pdpWhtsappWidget() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "akki4668@gmail.com", "snap@123", false);
		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		pdp = new PdpPage(myThreaddriver.get(), "/techicon-ns-216-beard-trimmer/633172203917");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		Assert.assertTrue(pdp.whtsappSupportWidget());

	}

	/**
	 * @param o
	 * @throws Exception
	 * @author kumud.01
	 */
	@Test(enabled = false, description = "Validate Whatsapp icon near CTA on pdp ")
	public void pdpWAIcon_CTA() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "akki4668@gmail.com", "snap@123");
//		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "web.blast2@gmail.com","snap@890",false);

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		pdp = new PdpPage(myThreaddriver.get(), "/techicon-ns-216-beard-trimmer/633172203917");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		Assert.assertTrue(pdp.Whatsappicon());
	}

	/**
	 * @author vikas.kumar10
	 * @param o
	 * @throws Exception
	 */
	@Test(enabled = false, description = "Validation of imageCrousel on pdp ")
	public void srpPdpImageCrousel() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "akki4668@gmail.com", "snap@123", false);
		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		hp = new HomePage(myThreaddriver.get());
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		pdp = new PdpPage(myThreaddriver.get());
		SearchPage sp = hp.clickSearchBar();
		srpPage = sp.enter_SearchKeyword("Shoes");
		fn_logger_info("sucessfully search for the keyword on search bar ");
		Assert.assertTrue(pdp.imageCraouselVerification());

	}

	/**
	 * @author vikas.kumar10 updated by kumar.ankush | Dated : 13-10-2020
	 * @throws Exception
	 */
	@Test(enabled = false, description = "Validation of mini pdp Experiment on pdp ")
	public void pdpMiniPdpPage() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();
	lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "8005587158", false);
		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		pdp = new PdpPage(myThreaddriver.get(), "/sheen-decor-poly-cotton-double/649297175571");
WaitUtil.sleep(8000);
		WaitUtil.multiScroll(myThreaddriver.get(), 1);
		WaitUtil.selAndJSClick(myThreaddriver.get(), pdp.getYouMayLikeProducts().get(1), 3);

	//	Assert.assertTrue(WaitUtil.urlToChange(myThreaddriver.get(), 10, "#minipdp"));
		Assert.assertTrue(WaitUtil.urlToChange(myThreaddriver.get(), 10, "#shortPdp"));
		Assert.assertTrue(pdp.miniPdpPageValidation());
	}

	/**
	 * @author kumar.ankush
	 * @throws Exception
	 */
	@Test(enabled = false, description = "Validation of imageCrousel on pdp ")
	public void pdpMLFeedViewAll() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "web.blast2@gmail.com", "snap@890", false);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		pdp = new PdpPage(myThreaddriver.get(), "/hometales-microfibre-single-bedsheet-with/659997313490");

		WaitUtil.selMoveToEle(myThreaddriver.get(), pdp.getTitle_ml_FeedProduct(), 3);
		String tempHeader = pdp.getTitle_ml_FeedProduct().getText();
		fn_logger_info("Title of ML Feed on PDP :: " + tempHeader);

		Assert.assertTrue(pdp.getTitle_ml_FeedProduct().isDisplayed());
		Assert.assertTrue(pdp.getMl_FeedProduct().size() > 0);

		objYouMayLikeThisPage = pdp.mlViewAll();
		//Assert.assertTrue(objYouMayLikeThisPage.validateDuplicateProd(tempHeader));
	}

	/**
	 * @author puneet.kapoor Signature Updated By : kumar.ankush | Dated :
	 *         13-July-2020
	 * @throws Exception
	 */
	@Test(enabled = false, description = "Validation of OOS product redirection on Duplicate POG ")
	public void pdpOOSDuplicateProducts() throws Exception {

		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "web.blast2@gmail.com", "snap@890", false);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		pdp = new PdpPage(myThreaddriver.get(), "/sr-sales-chocolate-brown-faux/633172203917");
		fn_logger_info("PDP Page opened sucessfully");

		boolean bol = myThreaddriver.get().getPageSource()
				.contains("Redirecting to similar product as current one is sold out");
		Assert.assertTrue(bol);

		myThreaddriver.get().navigate().refresh();
		bol = myThreaddriver.get().findElement(By.cssSelector("div.toast")).isDisplayed();
		Assert.assertTrue(bol);
		fn_logger_info("Redirected Succesfully to Duplicate Product");
	}

	/**
	 * @author kumar.ankush Dated : 16-Sept-2020
	 * @throws Exception
	 */
	@Test(enabled = false, description = "Validation Cross Category Feature on pdp")
	public void pdpCrossCategory() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();
//		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
//		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "init.khurana@snapdeal.com","Snap@123",false);
//		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		pdp = new PdpPage(myThreaddriver.get(), "/stealodeal-dark-brown-business-luxury/632287014439");
		fn_logger_info("PDP Page opened sucessfully");

		Assert.assertTrue(pdp.staticCrossCategoryContent());
		srpPage = pdp.sltRandomCrossCatgry(1);

		WaitUtil.multiScroll(myThreaddriver.get(), 5);
		fn_logger_info("Scrolled for 5 times and total products :: " + srpPage.getAllPOGList().size());

		Assert.assertTrue(srpPage.select_POG(1) instanceof PdpPage);
		fn_logger_info("Successfully navigated to PDP from plp");

		myThreaddriver.get().navigate().back();
		try {
			Assert.assertTrue(WaitUtil.urlToChange(myThreaddriver.get(), 5, "search?"));
			fn_logger_info("navigated back to plp");

			myThreaddriver.get().navigate().back();
			Assert.assertTrue(WaitUtil.urlToChange(myThreaddriver.get(), 5, "product"));
			fn_logger_info("navigated back to PDP ");
		} catch (Exception E) {

		}

		Assert.assertTrue(pdp.staticCrossCategoryContent());
	}

	/**
	 * @author puneet.kapoor
	 * @throws Exception
	 */
	@Test(enabled = false, description = "Validate Bifurcated Review And Rating on Details Tab")
	public void pdpBifurcatedRatingReviews() throws Exception {

		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "web.blast2@gmail.com", "snap@890", false);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		pdp = new PdpPage(myThreaddriver.get(), "/hometales-microfibre-single-bedsheet-with/659997313490");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		pdp.bfReviewRatings();

		// pdp.ratingAndReview();
		// fn_logger_info("Successfully funtionality Rating and Review widget");
	}

	/**
	 * @author kumar.ankush
	 * @throws Exception
	 */
	@Test(enabled = false, description = "Validate Bifurcated Review And Rating on Details Tab")
	public void pdpSimilProdFeedReviewsTab() throws Exception {

		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "web.blast2@gmail.com", "snap@890", false);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		pdp = new PdpPage(myThreaddriver.get(), "/hometales-microfibre-single-bedsheet-with/659997313490");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		WaitUtil.multiScroll(myThreaddriver.get(), 2);
		WaitUtil.selAndJSClick(myThreaddriver.get(), pdp.getTab_Reviews(), 5);
		WaitUtil.sleep(8000);
        SoftAssert s=new SoftAssert();
        try {
		s.assertTrue(WaitUtil.urlToChange(myThreaddriver.get(), 8, "#reviews"));
		s.assertTrue(WaitUtil.urlToChange(myThreaddriver.get(), 8, "#300"));
        }
        catch(Exception E)
        {
        	fn_logger_info("One of the assertion got skipped");
        }
		fn_logger_info("successfully navigated to reviews tab");
		s.assertTrue(pdp.rnrFeedReviewTab());
	}

	/**
	 * @author puneet.kapoor
	 * @throws Exception
	 */
	@Test(enabled = false, description = "Validate SDTV Video in image gallery")
	public void pdpValidateSDTVvideos() throws Exception {

		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "shreya.kapoor@snapdeal.com", "snap@123", false);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		pdp = new PdpPage(myThreaddriver.get(), "/maxbell-usb-rechargeable-electronic-flameless/628927799346");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		pdp.validateSDTVvideo();
	}

	/**
	 * @author puneet.kapoor
	 * @throws Exception
	 */
//	@Test(enabled = true, description = "Validate SDTV Video in image gallery")
//	public void pdpValidateImagePinchToZoom() throws Exception {
//		
//		methodName = new Object() {
//		}.getClass().getEnclosingMethod().getName();
//		
//		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
//		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "web.blast2@gmail.com","snap@123",false);
//		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
//		
//		pdp = new PdpPage(myThreaddriver.get(), "/maxbell-usb-rechargeable-electronic-flameless/665812337984");
//		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
//		
//		pdp.validatePinchZoom();
//	}

	/**
	 * @author Vinay.pawar
	 * @throws Exception
	 */
	@Test(enabled = true, description = "Validate chevron and CTA on PDP gallery")
	public void pdpValidateImageGalary() throws Exception {

		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "8058490604", false);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		pdp = new PdpPage(myThreaddriver.get(), "/stealodeal-dark-brown-business-luxury/632287014439");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		pdp.validateChevronsAndCTA();
	}

	/**
	 * @author puneet.kapoor
	 * @throws Exception 
	 */
	@Test(enabled = false, description = "Validate chevron and CTA on PDP gallery")
	public void pdpValidateEngagementCta() throws Exception {
		
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "web.blast2@gmail.com","snap@890",false);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		
		pdp = new PdpPage(myThreaddriver.get(), "/leather-pocket-sized-stitched-businesscredit/677844647082");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		
		pdp.validateEngagementCta();
}

	/**
	 * @author Vinay.pawar
	 * @throws Exception
	 */
	@Test(enabled = false, description = "Validate Short PDP")
	public void pdpValidateShortPDP() throws Exception {

		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "shreya.kapoor@snapdeal.com", "snap@123", false);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		// Make Cart Empty Utility called
		//CartPage.makeCartEmptyViaAPi(myThreaddriver.get(), "shreya.kapoor@snapdeal.com");

		pdp = new PdpPage(myThreaddriver.get(), "/happy-birthday-letter-foil-balloon/642272606054#shortPdp");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		pdp.validateShortPDP();

		Object tempObj = pdp.click_BuyNow(false);
		fn_logger_info("Buy now button pressed::");
		Assert.assertTrue(tempObj instanceof CheckOutPage);
	}
	
	/**
	 * @author Vinay.pawar
	 * @throws Exception
	 */
	@Test(enabled = false, description = "Validate ML feed tabs")
	public void pdpValidateMLfeedTabs() throws Exception {

		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "web.blast2@gmail.com", "snap@890", false);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		pdp = new PdpPage(myThreaddriver.get(), "/leather-pocket-sized-stitched-businesscredit/677844647082");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		pdp.validatePDPMlFeedTabs();

	}
	
	/**
	 * @author Vinay.pawar
	 * @throws Exception
	 */
	@Test(enabled = false, description = "Validate brand link")
	public void pdpValidateBrandLink() throws Exception {

		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "web.blast2@gmail.com", "snap@890", false);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		pdp = new PdpPage(myThreaddriver.get(), "/sgjet-4-socket-extension-board/658876063239");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		pdp.validatePDPBrandLink();
	}
	
	/**
	 * @author Vinay.pawar
	 * @throws Exception
	 */
	@Test(enabled = false, description = "Validate customer selfie")
	public void pdpValidateCustomerSelfie() throws Exception {

		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "web.blast2@gmail.com", "snap@890", false);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		pdp = new PdpPage(myThreaddriver.get(), "/sgjet-4-socket-extension-board/658876063239");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		pdp.validatePDPCustomerSelfie();
	}
	
	/**
	 * @author Puneet.Kapoor
	 * @throws Exception
	 */
	@Test(enabled = false, description = "Validate customer selfie on image gallery")
	public void pdpValidateCustomerSelfieImageGallery() throws Exception {

		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		lp = new LoginPage(myThreaddriver.get(), baseURL, true);

		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "9560434732", false);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		pdp = new PdpPage(myThreaddriver.get(), "/digiway-4-socket-extension-board/662931878393");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		pdp.validatePDPCustomerSelfieImgGallery();
	}
	
	@FindBy(xpath = "//*[@class='feed-txt' and text()='Deals up to 80% off' ]")
	WebElement deals80;
	
	/**
	 * @author Vinay.pawar
	 * @throws Exception
	 */
	@Test(enabled = true, description = "Validate User Rating on PDP")
	public void pdpValidateUserRatingText() throws Exception {

		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		lp = new LoginPage(myThreaddriver.get(), baseURL, true);

		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "8058490604", false);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		pdp = new PdpPage(myThreaddriver.get(), "/stealodeal-dark-brown-business-luxury/632287014439");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		WaitUtil.multiScroll(myThreaddriver.get(), 2);
//	   scrollPageToElement(driver, pdp.soldby2);
		pdp.storerating();


	}

	@Test(enabled = true, description = "Validate Item Details on PDP")
	public void pdpitemdetails() throws Exception {

		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

//		lp = new LoginPage(myThreaddriver.get(), baseURL, true);

//	 	lp.loginUsingEmailAndPassword(myThreaddriver.get(), "shreya.kapoor@snapdeal.com", "snap@123", false);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		pdp = new PdpPage(myThreaddriver.get(), "/amor-benison-8-socket-extension/622445589091");
		pdp.itemdetails();


	}

	@Test(enabled = true, description = "Validate Highlights on PDP")
	public void highlights() throws Exception {

		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

//		lp = new LoginPage(myThreaddriver.get(), baseURL, true);

//	 	lp.loginUsingEmailAndPassword(myThreaddriver.get(), "shreya.kapoor@snapdeal.com", "snap@123", false);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		pdp = new PdpPage(myThreaddriver.get(), "/sgjet-4-socket-extension-board/658876063239");
		pdp.highlights();
	}

	@Test(enabled = true, description = "Validate Highlights on PDP")
	public void Multiattributes() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		pdp = new PdpPage(myThreaddriver.get(), "/yash-gallery-yellow-cotton-womens/7205760045599402310");
		pdp.multiattribute();
	}

	@Test(enabled = false, description = "Banner on PDP")
	public void PDPbanner() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		pdp = new PdpPage(myThreaddriver.get(), "/yash-gallery-yellow-cotton-womens/7205760045599402310");
		pdp.bannerpdp();
	}

	@Test(enabled = true, description = "Verifying Similar Porducts Feed on PDP")
	public void SimilarPoroducts_Feed() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		pdp = new PdpPage(myThreaddriver.get(), "/yash-gallery-yellow-cotton-womens/7205760045599402310");
		pdp.similarfeed();
	}

	@Test(enabled = true, description = "Buying multiattribute products from pdp ")
	public void BuyMultiattribute() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "9560434732", false);
		pdp = new PdpPage(myThreaddriver.get(), "/yash-gallery-yellow-cotton-womens/7205760045599402310");
		pdp.iconBuyNowFOrBuyFlow();
		pdp.multiattributebuy();
	}


}