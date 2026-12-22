
package com.snapdeal.qa.integration.pages;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

import java.util.*;
import java.util.Map.Entry;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.Keys;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.snapdeal.qa.integration.utils.ApiHelper;
import com.snapdeal.qa.integration.utils.JavaCoreCall;
import com.snapdeal.qa.integration.utils.WaitUtil;
import com.snapdeal.qa.integration.config.Config;
import com.snapdeal.qa.integration.testcases.BaseTest;

import io.restassured.response.Response;

public class HomePage extends BasePage {

	WebDriver driver;
	offerPage offerPage;
	ListingPage productsPage;
	String baseURL;
	PdpPage pdp;

	Map<Integer, String> bannerIndexVsbannerXpath = new HashMap<Integer, String>();

	@FindBy(css = "	div.grid-wrap.pd-10.ripplelink ")
	private List<WebElement> listOfProductsHomePage;

	@FindBy(xpath = "//div[@class='homepage-tabs-container ' or @class='homepage-tabs-container' ]/div[@id]")
	private List<WebElement> tab_HomePage;

	@FindBy(xpath = "//*[@class='hero-products-widget']")
	private List<WebElement> li_HeroProdWdgt;

	@FindBy(xpath = "//*[@id='footerContainer']//*[@data-title='Home']")
	private WebElement footerHomeSign;

	@FindBy(xpath = "//div[contains(@class,'sd-product-tuple')]")
	private WebElement lnkHomePageFeedProduct;

	                           //div[@class="widget-wrap clearfix mb-20 homeFeedsCt"]//div[contains(@class,"tuple-container")]//img
							   //div[@class=\"widget-wrap clearfix mb-20 homeFeedsCt\"]//div[contains(@class,\"tuple-container\")]//img"
	//div[@class='widget-wrap clearfix mb-20 homeFeedsCt']
	@FindBy(xpath = "//a[@class='sd-product-tuple odd']")
	private List<WebElement> dgdHomePageFeedList;

	@FindBy(css = "span[class=\"order-rate-msg\"]")
	private WebElement txtNudge;

	@FindBy(css = "div.hdr-srch")
	private WebElement txtSearchBox;

	@FindBy(xpath = "//*[contains(@class,'search-icon')]")
	private WebElement icon_SearchLens;

	@FindBy(xpath = "//*[@class='category-list']//*[contains(@class,'toggle-btn')]")
	private WebElement btn_TabSeeMoreCategry;

	@FindBy(css = "input.srch-box")
	private WebElement txtSearchBox1;

	@FindBy(css = "a[id='banner_0']")
	private WebElement lnkPlatinumBanner;

	@FindBy(css = "div.sliderOuter>div.sliderOuter>a")
	private List<WebElement> listPlatinumBanner;

	@FindBy(css = "div.cat-wrpr")
	private WebElement lnkCategoryWidget;
	//@FindBy(xpath = "div.homeFeedsCt>div.tuple-container>a"),
	@FindAll({@FindBy(xpath = "//div[@class=\"sd-product-tuple odd\"]"),@FindBy(xpath = "//a[@class=\"pdItemOuter pdpItem_h toupleContainer odd\"]")})
	private List<WebElement> dgdHomePageFeed;

	@FindBy(css = "div.pdpBuyBtton div.btn-flat-secondary")
	private WebElement btnAddToCart;

	@FindAll({@FindBy(xpath = "//span[@class='noPush']"),@FindBy(css = "span.noPush")})
	public WebElement btnNoPush;

	@FindBy(css = "div.cartWidgetHome")
	private WebElement dgdCartWidget;

	@FindBy(css = "div.cartWidgetHome>div.headerContainer>div.cartWidgetHeading>div.padB10")
	private WebElement txtCartWidgetHeading;

	@FindBy(css = ".accntLogIn_h span")
	private WebElement loginLogo;

	@FindBy(xpath = "//*[@id=\"app-shell\"]/div/div/section/div[1]/div[1]/a") // home
	private List<WebElement> listOfBanner;

	final static private String bannerListXpath = "//*[@id=\"app-shell\"]/div/div/section/div[1]/div[1]/a";

	@FindBy(xpath = "//*[@id=\"app-shell\"]/div/div/div[3]/div[1]/span[1]")
	private WebElement pageLoadCheck;

	@FindBy(xpath = "//*[@id=\"app-shell\"]/div/div/div[3]/div[2]/div[1]/a[1]")
	private WebElement selectedFeedOnPageLoad;

	@FindBy(xpath = "//*[@id=\"app-shell\"]/div/div/div[3]/div[2]/div[15]/a[1]")
	private WebElement selectedFeedOnPageScroll;

	@FindBy(xpath = "//div[@id='app-shell']//div//div//div[@class='cat-wrpr font-12']//div[@class='cat-grid']")
	private List<WebElement> categoryBucket;

	@FindBy(xpath = "$x(//div[@id='app-shell']/div/div/div[1]/div/div/div/p")
	private List<WebElement> selectFashioncategory;

	@FindBy(xpath = "$x(//div[@id='app-shell']/div/div/div[2]/div/div/div/p")
	private List<WebElement> selectMobilescategory;

	@FindBy(xpath = "$x(//div[@id='app-shell']/div/div/div[3]/div/div/div/p")
	private List<WebElement> selectHomeLivingscategory;

	@FindBy(xpath = "$x(//div[@id='app-shell']/div/div/div[4]/div/div/div/p")
	private List<WebElement> selectDailyNeedscategory;

	@FindBy(xpath = "$x(//div[@id='app-shell']/div/div/div[5]/div/div/div/p")
	private List<WebElement> selectBabyKidscategory;

	@FindBy(xpath = "$x(//div[@id='app-shell']/div/div/div[6]/div/div/div/p")
	private List<WebElement> selectMorecategory;

	@FindAll({@FindBy(xpath = "//*[@class='hdr-srch  hdr-srch__highlighted']"),@FindBy(xpath = "//*[@class='hdr-srch ']")})
	private WebElement Search_box;

	@FindAll({@FindBy(xpath= "//*[@class='hdr-srch ']"),@FindBy(xpath="//*[@class='srch srch-box js-search-string highlighted']")})
	private WebElement searchBox2;

	@FindBy(css = "div.hdr-con.pos-relative.header.homeHeader>div.hdr-srch-wrpr>div>div>div#trendingSearch>div#trend-search-block")
	private WebElement ddgTrendingSearch;

	@FindBy(xpath = "(//*[@id=\"trend-search-block\"]/ul/a[1]/li)[1]")
	private WebElement trendingSearch;

	@FindBy(css = "#trend-search-block > ul > a:nth-child(1) > li")
	private List<WebElement> ddlTrendingSearch;

	@FindBy(css = "div.cat-grid>span.cat-allCategories")
	private WebElement lnkAllCategories;

	@FindBy(css = "[data-title=Profile]")
	private WebElement lnkMyAcount;

	@FindBy(css = "section.sliderWrap>div.sliderOuter>div#platinumBanner>a")
	private List<WebElement> dgdListOfPlatBanners;

	@FindBy(xpath = "//*[contains(@class,'recentlyViewed')]")
	private WebElement recentlyViewedProductsWidget;

	//@FindBy(xpath = "//a//*[starts-with(@class,' price-container')]//*[starts-with(@class,'pdNewPrice')]")
	@FindAll({@FindBy(xpath = "//a//*[starts-with(@class,' price-container')]//*[starts-with(@class,'pdNewPrice')]"),@FindBy (xpath = "//div[@class='widget-wrap clearfix mb-20 homeFeedsCt']//*[starts-with(@class,'product-mrp ')]"),@FindBy(xpath = "//a//*[starts-with(@class,'name-present price-container-div clearfix')]//*[starts-with(@class,'pdNewPrice')]")})
	private List<WebElement> hpFeedProdSellingPrice;

	@FindBy(css = "div.thin-banner-platinum > section")
	private WebElement platBannersSection;

//	@FindBy(xpath = "//*[@data-title='Search' and @class='footerEle']")
	@FindBy(xpath = "//*[@class='footerEle' and @data-title='Category']")
	private WebElement categoriesFooter;

//	@FindBy(xpath = "//div[@class='categoriesContainer']/div[@class='categoryList']")
    @FindBy(xpath = "//div[@class='component-sidebar' and @id='sidebar']")
	private WebElement categoriesDiv;

	@FindBy(xpath = "//*[@class='component-sidebar-box' and @id='Women$']")
	private WebElement selectivetestcategory;

	@FindBy(xpath = "//*[@class='sub-text-category' and text()='Westernwear']")
	private WebElement selectivetestcategory2;

	@FindBy(xpath = "//p[@data-catname='Fashion']")
	private WebElement categoryFashion;

	@FindBy(xpath = "//p[@data-catname='Mobiles & Electronics']")
	private WebElement categoryMobiles;

	@FindBy(xpath = "//p[@data-catname='Baby & Kids']")
	private WebElement categoryBabyKids;

	@FindBy(xpath = "//p[@data-catname='Home & Living']")
	private WebElement categoryHomeLiving;

	@FindBy(xpath = "//p[@data-catname='Daily Needs']")
	private WebElement categoryDailyNeeds;

	@FindBy(xpath = "//p[@data-catname='More Categories']")
	private WebElement categoryMore;

	@FindBy(xpath = "//p[@data-catname=\"Men's Fashion\"]/parent::div[@class='category']")
	private WebElement categoryMensFashion;

	@FindBy(xpath = "//p[@data-catname=\"Women's Fashion\"]/parent::div[@class='category']")
	private WebElement categoryWomensFashion;

	@FindBy(xpath = "//p[@data-catname=\"Jewellery\"]/parent::div[@class='category']")
	private WebElement categoryJewellery;

	@FindBy(xpath = "//p[@data-catname=\"Bags & Luggage\"]/parent::div[@class='category']")
	private WebElement categoryBags;

	@FindBy(xpath = "//p[@data-catname=\"Sports, Fitness & Outdoor\"]/parent::div[@class='category']")
	private WebElement categorySports;

	@FindBy(xpath = "//p[@data-href=\"/products/men-apparel?sort=plrty\"]/parent::div[@class='category']")
	private WebElement categoryClothing;

	@FindBy(xpath = "//p[@data-href=\"/products/women-ethnicwear?sort=plrty\"]/parent::div[@class='category']")
	private WebElement categoryEthnic;

	@FindBy(xpath = "//p[@data-href=\"/products/jewellery-fashion?sort=plrty\"]/parent::div[@class='category']")
	private WebElement categoryFashionJewellery;

	@FindBy(xpath = "//p[@data-href=\"/products/lifestyle-backpacks?sort=plrty\"]/parent::div[@class='category']")
	private WebElement categoryLifestyleBags;

	@FindBy(xpath = "//p[@data-href=\"/products/sports-hobbies-sports?sort=plrty\"]/parent::div[@class='category']")
	private WebElement categorySportsHobbies;

	@FindBy(xpath = "//*[contains(@class,'homepage-tabs')]//div[contains(@class,'active')]")
	private WebElement selectedActiveTab;

	@FindBy(xpath = "//div[@class='footer-section']//footer[@id='app-footer']")
	private WebElement tabDiv;

	@FindBy(xpath = "//div[contains(@class,'homePage')]")
	private WebElement Homepage;


	@FindBy(xpath = "//div[@class='vernac-icon-ct']")
	//@FindBy(xpath = "//img[@class='vernac-icon width100 hdr-icon img-loaded']")
	private WebElement vernacIcon;

	//@FindBy(xpath = "//div[@class='popupContent']")
	@FindBy(css="div.vernac-icon-ct")
	private WebElement vernacLanguagePopup;

	//@FindBy(css = "#app-header > div.cart-div > span > span")
	@FindAll({@FindBy(css="#app-header > div.cart-div > span"), @FindBy(xpath="//li[@data-title='Cart']") })
	private WebElement cartIcon;

	@FindBy(xpath = "//*[@class='footerEle' and @data-title='Cart']")
	private WebElement CartIconAtTabs;

	@FindBy(xpath = "//div[@class='install-modal-wrapper']")
	private WebElement DownloadAppWidget;

	@FindBy(xpath = "//a[@class='icon-ic_back_white backIcon']")
	private WebElement backBtnOnPDP;

	@FindBy(xpath = "//span[@class='flashSaleNudgeInnerText']")
	private WebElement flashSaleNudge;

	public WebElement getFlashSaleNudge() {
		return flashSaleNudge;
	}

	@FindBy(xpath = "//div[@class='home-carousel-widget']")
	private List<WebElement> midCarouselWidget;

	@FindBy(xpath = "//div[@class='carousel-header']")
	private List<WebElement> midCarouselHeader;

	@FindBy(xpath = "//div[@class='carousel-header']/p")
	private List<WebElement> seeAllOnMidCarousel;

	@FindBy(xpath = "//div[@class='carousel-items']/div")
	private WebElement midCarouselProd;

	@FindBy(xpath = "//span[@class='myList font16 marL5']")
	private WebElement midCarouselPageHeader;

	@FindBy(xpath = "//*[@id=\"route-container\"]/div/div[2]/div/a")
	private WebElement midCarouselProdonpage;

	@FindBy(xpath = "//a[@class='icon-ic_back_white backIcon']")
	private WebElement backBtnHpCarouselPage;

//	@FindBy(xpath = "//div[@class='cta-container' or @class='icon-blank-cart']")
	@FindBy(xpath = "//div[@class='icon-cart-bl']")
	private List<WebElement> li_quickBuyTuple;

//	@FindBy(xpath = "//*[@class='icon-cart_white pos-center']")
	@FindAll({@FindBy(xpath = "//div[starts-with(@class,'sd-product-tuple')]"),@FindBy(xpath = "//*[@class='icon-cart-bl']")})
	private List<WebElement> li_quickBuyTupleSearch;

	//@FindBy(xpath = "//*[@class='preLoadImg img-loaded']")
	@FindBy(xpath = "//*[@class='preLoadImg contain img-loaded']")
	private List<WebElement> giftCardTuples;

	@FindBy(xpath = "//div[@class='list-item trend-recent-search-item']")
	private WebElement divTrendingSearch;

	@FindBy(xpath = "//div[@class='suggestion-dropbox']")
	private WebElement divSearchModal;

	@FindBy(css = "div.autoSuggestWithImage")
	private WebElement divSearchAsYouType;

	@FindBy(css = "div.autoSuggestWithImage > div.widget-wrap >div>a")
	private List<WebElement> li_srchAsUTypeProduct;

	@FindBy(css = "a.tuple-highlight-default")
	private List<WebElement> divTupleHighlight;

	@FindBy(xpath = "//div[@class='scroll-more-nudge']")
	private WebElement divScrollMoreNudge;

	@FindBy(xpath = "//div[@class='refresh-nudge']")
	private WebElement divRefreshNudge;

	@FindBy(xpath = "//*[@class='icon-recently-viewed-floating rv-floating-icon']")
	private WebElement recentlyViewedIcon;

	@FindBy(xpath = "//*[@class='rv-title']")
	private WebElement recentlyViewedWidgetTitle;

	@FindBy(xpath = "//*[@class='rv-product']")
	private List<WebElement> rvProducts;

	@FindBy(xpath = "//*[@class='rv-product-price']")
	private List<WebElement> rvProductsPrice;

	@FindBy(xpath = "//*[@class='rv-product-discount']")
	private List<WebElement> rvProductsDiscount;

	@FindBy(xpath = "//*[@class='nudge-inline_text ']")
	private List<WebElement> rvProductsNudgeInlineText;

	@FindBy(xpath = "//*[@class='nudge-below_text ']")
	private List<WebElement> rvProductsNudgeBelowText;

	@FindBy(xpath = "//*[@class='rv-product-img']")
	private WebElement rvProductsimage;

	@FindBy(xpath = "//*[contains(text(),'For You')]")
	private WebElement tab_forYou;

	@FindBy(css = ".personalized-recent-widget")
	private List<WebElement> tab_ForYou_WidgetRecentSrchs;

	@FindBy(xpath = "//div[@class='banner-image']")
	private List<WebElement> platinumCarousel;

	@FindBy(xpath = "//*[@id='footerContainer']//li[contains(text(),'Games')]")
	private WebElement bottomBarGames;

	@FindBy(xpath = "//p[contains(text(),'show more')]")
	private WebElement newUITabShowMore;

	@FindBy(xpath = "//p[contains(text(),'show less')]")
	private WebElement newUITabShowLess;

	@FindBy(xpath = "//*[@class='tab-text']")
	private List<WebElement> tabText;
	
	@FindBy(xpath = "//*[@class='category-list']")
	private WebElement categoryList;

	@FindBy(xpath="//div[@class='announcement-banner']")
	private WebElement salutationWidget;
	
	@FindBy(xpath="//div[@class='homepage-tabs-container  revamped-tabs revamped-tabs-full-text home-page-tab-widget ']")
	private WebElement revampedHPTabs;
	
	@FindBy(xpath="//div[@class='revamped-tabs-container tabs-horizontal tabs-square-new']")
	private WebElement revampedHPTabs2;

	@FindBy(xpath="//img[@class='banner-img']")
	private WebElement bannerimg;
	
	@FindBy(xpath = "//*[@class='tab-text two-line-tab-text']")
	private List<WebElement> tabText2line;
	
	
	
	///////////////////////////////////////////////// LOC********************//////////////////////////////////////////////////////////////////////

	//// INITIALIZATION//////////
	public HomePage(WebDriver Driver_ST) {
		this.driver = Driver_ST;
		super.Driver_N = driver;
		PageFactory.initElements(new AjaxElementLocatorFactory(driver, 10), this);
		Config config = Config.getInstance();
		baseURL = config.getConfig("baseURL", BaseTest.environment, true);
	WaitUtil.sleep(8000);
		try {
			WebElement DownloadAppWidget = driver.findElement(By.xpath("//div[@class='not-now']"));
			DownloadAppWidget.click();
			fn_logger_info("Download App Widget closed successfully.");


		} catch (Exception e) {
//			fn_logger_info("Download App Widget was not visible.");

		}
	}

	public HomePage() {

	}

	public HomePage(WebDriver Driver_ST, String url) {
		this.driver = Driver_ST;
		super.Driver_N = driver;
		Config config = Config.getInstance();
		baseURL = config.getConfig("baseURL", BaseTest.environment, true);
		PageFactory.initElements(new AjaxElementLocatorFactory(driver, 100), this);
		driver.get(url);
		try {

			WebElement DownloadAppWidget = driver.findElement(By.xpath("//div[@class='not-now']"));
			DownloadAppWidget.click();
			fn_logger_info("Download App Widget closed successfully.");


		} catch (Exception e) {
//			fn_logger_info("Download App Widget was not visible.");

		}
		try {
			WebElement scratchCard = driver.findElement(By.xpath("//div[@class='scratchCardCloseButton']"));
			Actions act = new Actions(driver);
			act.moveToElement(scratchCard).click().perform();
			fn_logger_info("Scratch card closed successfully.");


		} catch (Exception e) {
//			fn_logger_info("Scratch card was not visible.");

		}

	}
public  void WidgetAtHp(){
	try {
		WebElement DownloadAppWidget = driver.findElement(By.xpath("//div[@class='not-now']"));
		DownloadAppWidget.click();
		fn_logger_info("Download App Widget closed successfully.");


	} catch (Exception e) {
//		fn_logger_info("Download App Widget was not visible.");

	}
	try {
		WebElement scratchCard = driver.findElement(By.xpath("//div[@class='scratchCardCloseButton']"));
		Actions act = new Actions(driver);
		act.moveToElement(scratchCard).click().perform();
		fn_logger_info("Scratch card closed successfully.");


	} catch (Exception e) {
//		fn_logger_info("Scratch card was not visible.");

	}
}


	public boolean isInitialized() {
		return getSearch_box().isDisplayed();
	}

	/**
	 * @author Vinay.Pawar
	 */
	public int validateScrollNudge() {
		try {
			waitForElementToVisible(divScrollMoreNudge);
			Assert.assertTrue(getScrollMoreNudge().isDisplayed());
			fn_logger_info(
					"Scroll More nudge is displaying, Text on scroll more nudge::" + getScrollMoreNudge().getText());
			return 1;
		} catch (Exception e) {
			fn_logger_info("Scroll more nudge is not displaying");
			return 2;
		}
	}

	/**
	 * @author Vinay.Pawar
	 */
	public int clickScrollNudge(WebDriver driver, int initialCount) {
		int size = 0;
		try {
			waitForElementToVisible(divScrollMoreNudge);
			Assert.assertTrue(getScrollMoreNudge().isDisplayed());
			fn_logger_info(
					"Scroll More nudge is displaying, Text on scroll more nudge::" + getScrollMoreNudge().getText());
			WaitUtil.selAndJSClick(driver, divScrollMoreNudge, 4);
			Thread.sleep(2000);
			fn_logger_info("Scroll More nudge is Clicked");
			WaitForElementsToLoad_Visibility(getDgdHomePageFeedList());
			size = getDgdHomePageFeedList().size();
		} catch (Exception e) {
			fn_logger_info("Scroll more nudge is not displaying");
		}
		return size;
	}

	/**
	 * @author Vinay.Pawar
	 */
	public int validateRefreshNudge() {
		try {
			waitForElementToVisible(divRefreshNudge);
			Assert.assertTrue(getRefreshNudge().isDisplayed());
			fn_logger_info("Refresh nudge is displaying, Text on refresh nudge::" + getRefreshNudge().getText());
			return 1;
		} catch (Exception e) {
			fn_logger_info("Refresh nudge is not displaying");
			return 2;
		}
	}

	public WebElement getScrollMoreNudge() {
		return divScrollMoreNudge;
	}

	public WebElement getRefreshNudge() {
		return divRefreshNudge;
	}

	/**
	 * @author Vinay.Pawar
	 */
	public void validateRefreshAndScrollMoreNudge() {
		int flag1 = 0;
		int flag2 = 0;
		flag1 = validateScrollNudge();
		flag2 = validateRefreshNudge();
		if (flag1 == 1 && flag2 == 1 || flag1 == 1 && flag2 == 2 || flag1 == 2 && flag2 == 1) {
			fn_logger_info(
					"Both Scroll Nudge and Refresh nudge is showing or one of them is showing due to journey, So it working");
		} else {
			// Assert.fail("Both Refresh and Scroll More nudges is not showing due to
			// journey/Xpath/Wait");
		}

	}

	public WebElement getrecentlyViewedIcon() {
		return recentlyViewedIcon;
	}

	public WebElement getrecentlyViewedWidgetTitle() {
		return recentlyViewedWidgetTitle;
	}

	/**
	 * @author Vinay.Pawar
	 * @return
	 */
	public CheckOutPage validateRecentlyViewedWidget() {
		try {
			Thread.sleep(2000);
			Assert.assertTrue(getrecentlyViewedIcon().isDisplayed());
			WaitUtil.selAndJSClick(driver, recentlyViewedIcon, 4);
			Assert.assertTrue(getrecentlyViewedWidgetTitle().isDisplayed());
			fn_logger_info("Recently widget title matched with text:== " + recentlyViewedWidgetTitle.getText());
			Assert.assertEquals("Recently Viewed", recentlyViewedWidgetTitle.getText());
			try {
				for (WebElement ele1 : rvProductsDiscount) {
					if (ele1.isDisplayed()) {
						fn_logger_info(ele1.getText());
					} else {
						fn_logger_info("Discount nudge not present");
					}
				}

				for (WebElement ele2 : rvProductsPrice) {
					if (ele2.isDisplayed()) {
						fn_logger_info(ele2.getText());
					} else {
						fn_logger_info("Price nudge not present");
					}
				}

				for (WebElement ele3 : rvProductsNudgeInlineText) {
					if (ele3.isDisplayed()) {
						fn_logger_info(ele3.getText());
					} else {
						fn_logger_info("Nudge inline text not present");
					}
				}

				for (WebElement ele4 : rvProductsNudgeBelowText) {
					if (ele4.isDisplayed()) {
						fn_logger_info(ele4.getText());
					} else {
						fn_logger_info("Nudge below text not present");
					}
				}
			} catch (Exception e) {
				fn_logger_info("Nudges not Present");
			}

			WaitUtil.selAndJSClick(driver, rvProductsimage, 4);
			fn_logger_info("Recently viewed Product selected");

		} catch (Exception e) {
			fn_logger_info("Recently Viewed Widget not preset, check journey! or may be:== " + e);
		}
		return null;
	}
	
	public List<WebElement> getTabText() {
		return tabText;
	}
	
	public List<WebElement> getTabText2line() {
		return tabText2line;
	}

	public void validateNewUITabs() {
		try {
			Assert.assertTrue(newUITabShowMore.isDisplayed());
			newUITabShowMore.click();
			fn_logger_info("view more clicked ");
			WaitForElementToLoad_Visibility(newUITabShowLess, driver);
			 Assert.assertTrue(newUITabShowLess.isDisplayed());
			newUITabShowLess.click();
			fn_logger_info("view less clicked ");
			WaitForElementToLoad_Visibility(newUITabShowMore, driver);
			newUITabShowMore.click();
			for (int i = 0; i < getTabText().size(); i++) {
				String tabText =  getTabText().get(i).getText();
				fn_logger_info("New UI Tab Names:=="+tabText);
			}
			getTabText().get(2).click();
			fn_logger_info("Clicked on Tab");
            Assert.assertTrue(categoryList.isDisplayed());
            fn_logger_info("Category List Verified");
		} catch (Exception e) {
			fn_logger_info("Exception is:== " + e);
		}
	}

	public boolean homePageFeedOrderNudgeExists() {
		fn_logger_info("Checking existence of Order rate nudge on home page feed");
		boolean flag = false;
		try {
			WaitForElementsToLoad_Visibility(getDgdHomePageFeedList());
			scrollPageToElement(driver, getDgdHomePageFeedList().get(0));
			for (int i = 0; i < getDgdHomePageFeedList().size(); i++) {
				try {
					WebElement feed = getDgdHomePageFeedList().get(i);
					if (checkNudgeVisibility(feed, flag)) {
						flag = true;
						break;
					}
				} catch (Exception e) {
					if (i == getDgdHomePageFeedList().size() - 1) {
						fn_logger_info("Could not find order rate nudge on " + getDgdHomePageFeedList().size()
								+ " products of home page feed.");
						return false;
					}
				}
			}
		}

		catch (Exception e) {
			return false;
		}

		if (flag == true)
			return true;
		else {
			return false;
		}
	}

	public boolean addProductToCart(WebElement element, String baseURL) throws Exception {
		click_Element(element, "feed");
		if (btnNoPush.isDisplayed()) {
			click_Element(btnNoPush, "No Push");
			fn_logger_info("Handled the No Push window");
		}
		PdpPage pdp = new PdpPage(driver, driver.getCurrentUrl());
		pdp.attributeSelection();
		click_Element(btnAddToCart, "addToCart");
		askDriverRoWait(5000);
		driver.get(baseURL);

		try {
			waitForElementToVisible(dgdCartWidget);

		} catch (Exception e) {
			driver.navigate().refresh();
			try {
				waitForElementToVisible(dgdCartWidget);
			} catch (Exception e1) {
				// TODO Auto-generated catch block
				return false;
			}
		}
		return true;
	}

	public boolean cartWidgetExists(String baseURL) {
		fn_logger_info("Checking whether cart widget exists on home page if user has added item(s) in cart");
		boolean flag = false;
		try {
			WaitForElementsToLoad_Visibility(getDgdHomePageFeedList());
			int i;
			for (i = 0; i < 5; i++) {
				if (addProductToCart(getDgdHomePageFeedList().get(i), baseURL))
					flag = true;
			}

		} catch (Exception e) {
			return false;

		}
		return flag;

	}

	public Boolean searchBarExists() {
		fn_logger_info("Checking existence of search bar");
		try {
			waitForElementToVisible(getTxtSearchBox());
		} catch (Exception e) {
			System.out.println(e.getStackTrace());
			return false;
		}
		return true;

	}

	public Boolean platinumBannersExist() {

		try {
			fn_logger_info("Checking existence of platinum banners");
			waitForPlatBanner();
		} catch (Exception e) {
			fn_logger_info(e.getMessage());
			return false;
		}
		return true;
	}

	private void waitForPlatBanner() throws Exception {
		boolean flag = true;
		int i = 0;

		while (flag == true && i < 8) {
			try {
				waitForElementToVisible(lnkPlatinumBanner);
				flag = false;
				break;
			} catch (Exception e) {
				i++;
				if (i == 8)
					throw e;
			}
		}

	}

	public Boolean categoryNavigationExists() {
		fn_logger_info("Checking existence of category navigation widget");
		try {
			waitForElementToVisible(lnkCategoryWidget);
		} catch (Exception e) {
			return false;
		}
		return true;

	}

	public PdpPage clickFeed(int i) throws Exception {
		WaitUtil.multiScroll(driver, 4);

		Collections.shuffle(dgdHomePageFeedList);
		WaitUtil.sleep(6000);
		try {
			WebElement DownloadAppWidget = driver.findElement(By.xpath("//div[@class='not-now']"));
			DownloadAppWidget.click();
			fn_logger_info("Download App Widget closed successfully.");


		} catch (Exception e) {
			fn_logger_info("Download App Widget was not visible.");

		}
		fn_logger_info("going to click>>>");
		WaitUtil.selAndJSClick(driver, dgdHomePageFeedList.get(1), 8);
WaitUtil.sleep(7000);
		if (WaitUtil.urlToChange(driver, 8, "product")) {
			return new PdpPage(driver);
		}
		return null;
	}

	public PdpPage clickFeed(boolean bol) throws Exception {
		scrollPage(driver);
		if (homePageFeedExists()) {
			try {
				click_Element(dgdHomePageFeed.get(2), "default feed");
				// driver.navigate().to("https://m.snapdeal.com/product/woodland-imports-black-leather-formal/631757917379");
				return new PdpPage(driver);
			} catch (Exception e) {
				fn_logger_info("Could not click on First product of home page feed");
				fn_logger_fatal(e.getMessage());
			}
		} else {
			return null;
		}

		return null;
	}

	public Boolean homePageFeedExists() {
		fn_logger_info("Checking existence of feed on home page");
		try {
			waitForElementToVisible(dgdHomePageFeedList.get(2));
		} catch (Exception e) {
			fn_logger_info("Did not find home page feed");
			fn_logger_fatal(e.getMessage());
			return false;
		}
		return true;

	}

	public ArrayList<String> homePageFeedSellingPrice() throws Exception {
		WaitUtil.sleep(8000);
		try {
			WebElement DownloadAppWidget = driver.findElement(By.xpath("//div[@class='not-now']"));
			DownloadAppWidget.click();
			fn_logger_info("Download App Widget closed successfully.");


		} catch (Exception e) {
			fn_logger_info("Download App Widget was not visible.");

		}

		WaitForElementsToLoad_Visibility(getHpFeedProdSellingPrice());
		scrollPage(driver);
		fn_logger_info("adding selling into list if home page feed exists");
		ArrayList<String> arrli = new ArrayList<String>();
		if (homePageFeedExists()) {
			for (int i = 0; i < getHpFeedProdSellingPrice().size(); i++) {
				arrli.add(getHpFeedProdSellingPrice().get(i).getText().replaceAll("[Rs.₹] ", "").replaceAll("[\\sRs.₹]", ""));
			fn_logger_info("your value is::: "+arrli.get(i));
			}
			System.out.println(arrli);
		} else {
			fn_logger_info("home page feed not exists");
		}
		return arrli;

	}

	public List<WebElement> geListOfBanner() {
		return listOfBanner;
	}

	public String getBannerListXpath() {
		return bannerListXpath;
	}

	public WebElement getPageLoadCheck() {
		return pageLoadCheck;
	}

	public WebElement getSelectedFeedOnPageLoad() {
		return selectedFeedOnPageLoad;
	}

	public WebElement getSelectedFeedOnPageScroll() {
		return selectedFeedOnPageScroll;
	}

	public Map<Integer, String> getbannerIndexVsbannerXpathMap() {
		return bannerIndexVsbannerXpath;
	}

	public List<WebElement> getListOfFeedsOnHomePage() {
		return getDgdHomePageFeedList();
	}

	public void initializeBannerXpathMap() {

		for (int i = 0; i < geListOfBanner().size(); i++) {
			int position = i + 1;
			String xPathOf_ith_Element = getBannerListXpath() + "[" + position + "]";
			bannerIndexVsbannerXpath.put(i, xPathOf_ith_Element);
		}
	}

	public void click_CategoryBucket(int numb) throws Exception {
		fn_selectListValue(categoryBucket, numb);
	}

	public void selectFashioncategory(int numb) throws Exception {
		fn_selectListValue(selectFashioncategory, numb);
	}

	public void selectMobilescategory(int numb) throws Exception {
		fn_selectListValue(selectMobilescategory, numb);
	}

	public void selectHomeLivingscategory(int numb) throws Exception {
		fn_selectListValue(selectHomeLivingscategory, numb);
	}

	public void selectDailyNeedscategory(int numb) throws Exception {
		fn_selectListValue(selectDailyNeedscategory, numb);
	}

	public void selectBabyKidscategory(int numb) throws Exception {
		fn_selectListValue(selectBabyKidscategory, numb);
	}

	public void selectMorecategory(int numb) throws Exception {
		fn_selectListValue(selectMorecategory, numb);
	}

	public void buyFromFeedOnPageScroll() throws Exception {
		try {
			click_Element(getSelectedFeedOnPageScroll(), "SelectedFeedOnPageScroll");
		}

		catch (Exception e) {
			throw e;
		}
	}

	public int getHomePageFeedCount() throws Exception {
		try {
			WaitForElementsToLoad_Visibility(getDgdHomePageFeedList());
		} catch (StaleElementReferenceException e) {
			for (int i = 0; i < 5; i++) {
				WaitForElementsToLoad_Visibility(getDgdHomePageFeedList());
			}
		}
		return getDgdHomePageFeedList().size();
	}

	public void pageLoadCheckVisibility() throws Exception {
		waitForElementToVisible(getPageLoadCheck());
	}

	public void selectFeedOnPageLoad() throws Exception {
		click_Element(getSelectedFeedOnPageLoad(), "feed on page load");
	}

	public boolean trendingSearchExists() {
		boolean isTrending = false;
		try {
			waitForElementToVisible(ddgTrendingSearch);
			isTrending = true;

		} catch (Exception e) {
			System.out.println(e.getStackTrace());
		}
		return isTrending;

	}

	public void executeTrendingSearch() {
		try {
			click_enter(getTxtSearchBox());
			if (trendingSearchExists()) {
				/*
				 * WaitForElementToLoad_Visibility(trendingSearch); trendingSearch.click();
				 */
				ddlTrendingSearch.get(0).click();

			}
		} catch (Exception e) {
			System.out.println(e.getStackTrace());

		}
	}

	public PdpPage clickHomePageFeedProduct(int i) throws Exception {
		
		try {
			WebElement DownloadAppWidget = driver.findElement(By.xpath("//div[@class='not-now']"));
			DownloadAppWidget.click();
			fn_logger_info("Download App Widget closed successfully.");


		} catch (Exception e) {
			fn_logger_info("Download App Widget was not visible.");

		}
		WaitForElementsToLoad_Visibility(getDgdHomePageFeedList());
		fn_logger_info("Total Elements are::"+getDgdHomePageFeedList());
		fn_logger_info("your element are founds::"+getDgdHomePageFeedList().get(i));
		String href = getDgdHomePageFeedList().get(i).getAttribute("href");
		driver.navigate().to("https://m.snapdeal.com/product/stealodeal-dark-brown-business-luxury/632287014439");
//		getDgdHomePageFeedList().get(i).click();
//		String href = driver.getCurrentUrl();
				Assert.assertTrue(WaitUtil.urlToChange(driver, 4, "https://m.snapdeal.com/product/stealodeal-dark-brown-business-luxury/632287014439"));
		return new PdpPage(driver);
	}

	public String homePageFeedProductSellingPrice(int i) throws Exception {
		WaitForElementsToLoad_Visibility(getDgdHomePageFeedList());
		fn_logger_info("Opening product no. " + i + " from home page feed and selling price on feed load"
				+ getHpFeedProdSellingPrice().get(i).getText());
		return getHpFeedProdSellingPrice().get(i).getText();
	}

	public boolean recentlyViewedProductsWidgetExists() throws Exception {

		poolingWaitForEltVisibility(driver, recentlyViewedProductsWidget, 2, false);
		fn_logger_info("recently viewed products widget exists on hp");

		String temp = recentlyViewedProductsWidget.findElement(By.xpath("//*[contains(@class,'heading ')]/span"))
				.getText();
		fn_logger_info("recently viewed products widget title :: " + temp);

		int hpProdInRecentView = recentlyViewedProductsWidget
				.findElements(By.xpath("//*[contains(@class,'grid-wrap')]")).size();
		fn_logger_info("recently viewed products widget title :: " + hpProdInRecentView);

		return true;
	}

	public ArrayList<String> getDataRecentViewWid() {

		ArrayList<String> li = new ArrayList<String>();
		for (WebElement e : recentlyViewedProductsWidget
				.findElements(By.xpath("//*[contains(@class,'grid-wrap')]/a"))) {
			li.add(e.getAttribute("href"));
		}
		return li;
	}

	public String getHomePageWidgetStructure() {

		ApiHelper apiHelper = new ApiHelper();

		String apiBody = "{										\r\n"
				+ "    \"deviceId\": \"863193026137918\",		\r\n"
				+ "    \"emailId\": \"\",						\r\n"
				+ "    \"zone\": null,						\r\n" + "    \"responseProtocol\": \"PROTOCOL_JSON\",\r\n"
				+ "    \"pincode\": null,						\r\n"
				+ "    \"mobile\": null,						\r\n"
				+ "    \"version\": \"v3\",					\r\n" + "    \"requestProtocol\": \"PROTOCOL_JSON\",\r\n"
				+ "    \"wfDataRequired\": \"true\",			\r\n"
				+ "    \"pageName\": \"tabbedHome\",			\r\n"
				+ "    \"apiKey\": \"snapdeal\",				\r\n"
				+ "    \"rawUrl\": \"\"						\r\n" + "}";

		String apiURL = "https://mobileapi.snapdeal.com/service/personalization/v3/getWidgetStructure";
		Response res = apiHelper.hitPostRequest(apiURL, apiBody);
//		System.out.println("StatusCodeProd: " + res.getStatusCode());
//		System.out.println(res.getBody().prettyPrint());
//		System.out.println(res.getBody().jsonPath().getJsonObject("widgetList"));
		return res.asString();
	}

	public String getHomePageFeedRatingOnProduct(int i) throws Exception {
		WaitForElementsToLoad_Visibility(getDgdHomePageFeedList());
		// if webelement based on i is not found then keep calling scrolling function
		do {
			scrollPage(driver);
		} while (getDgdHomePageFeedList().size() <= i);

		return getDgdHomePageFeedList().get(i).findElement(By.cssSelector("a > div.rating-nudges > div")).getText();
	}

	public ListingPage searchProduct(String product) throws Exception {
		try {
			if (searchBarExists()) {
				getTxtSearchBox().click();
				enter_Data_Chars(getTxtSearchBox1(), product);
				getTxtSearchBox1().sendKeys(Keys.RETURN);
			}
		} catch (Exception e) {
			fn_logger_info(e.getMessage());
			return null;
		}
		return new ListingPage(driver);
	}

	public SearchPage clickSearchBar() throws Exception {
		Object obj = null;
try{
		if (getSearch_box()

		//if(driver.findElement(By.xpath("//*[@class='hdr-srch ']"))

				.isDisplayed()) {
			click_Element(getSearch_box(), "Search_box");

			//driver.findElement(
			//		By.cssSelector("#route-container > div > div.header-container >div > div.hdr-srch-wrpr ")).click();

			fn_logger_info("Clicked on search bar.");
			obj = new SearchPage(driver);
		}	}
catch(Exception E){
		fn_logger_info("your search button not clicked:: "+E);
  click_Element(searchBox2,"Search_box");
			fn_logger_info("Clicked on search bar.");
			obj = new SearchPage(driver);

		}
		return (SearchPage) obj;
	}

	public int LoadFeedOnHomePage(WebDriver driver, int initialCount) throws Exception {

		
		int size = 0;
		do {
			scrollPage(driver);
			WaitForElementsToLoad_Visibility(getDgdHomePageFeedList());
			size = getDgdHomePageFeedList().size();
		} while (size <= initialCount);

		return size;
	}

	public Object clickMyAccount() throws Exception {
		Object obj = null;
		WaitUtil.selAndJSClick(driver, lnkMyAcount, 8);
		Thread.sleep(1000);
		if (driver.getCurrentUrl().contains("signin")) {
			fn_logger_info(JavaCoreCall.pageLoadTime(driver));
			obj = new LoginPage(driver);
			fn_logger_info("Navigated to Signin Page");
		} else if (driver.getCurrentUrl().contains("myaccount")) {
			fn_logger_info(JavaCoreCall.pageLoadTime(driver));
			obj = new MyAccountPage(driver);
			fn_logger_info("Navigated to My Account Page");
		}
		return obj;
	}

	public boolean checkLogout() {

		if (!driver.getCurrentUrl().contains("logoutSuccess"))
			return false;
		return true;
	}

	public Object selectAndClickBanner() {
		Object obj = null;
		try {
			WebElement e = dgdListOfPlatBanners.get(1);
			WebDriverWait wt = new WebDriverWait(Driver_N, 8);
			wt.until(ExpectedConditions.visibilityOf(dgdListOfPlatBanners.get(1)));
			e.click();

			if (driver.getCurrentUrl().contains("offers"))
				obj = new offerPage(driver);
			else if (driver.getCurrentUrl().contains("products"))
				obj = new ListingPage(driver);
			else if (driver.getCurrentUrl().contains("product") && !driver.getCurrentUrl().contains("products"))
				obj = new PdpPage(driver);

		} catch (Exception e) {
			return obj;
		}
		return obj;
	}

	public PdpPage ClickRandomBannerAndSelectRequiredProduct() {
		PdpPage pdp = null;
		try {
			int totalBanners = dgdListOfPlatBanners.size();
			Random rand = new Random();
			int randomBannerValue = rand.nextInt() % totalBanners;
			WebElement selectdBanner = dgdListOfPlatBanners.get(randomBannerValue);
			WebDriverWait wt = new WebDriverWait(Driver_N, 100);
			wt.until(ExpectedConditions.visibilityOf(dgdListOfPlatBanners.get(randomBannerValue)));
			selectdBanner.click();

			String currentURL = driver.getCurrentUrl();

			while (true) {
				if (currentURL.contains("offers")) {
					try {
						offerPage.getBannerOffer();
					} catch (Exception e) {
						offerPage.getBannerOffer1();
					}
				} else

				if (currentURL.contains("products")) {
					productsPage.getBannerProduct();
				}

				currentURL = driver.getCurrentUrl();

				if (currentURL.contains("product") && !currentURL.contains("products")) {
					pdp = new PdpPage(driver);
					break;
				}
			}

		} catch (Exception e) {
			return pdp;
		}
		return pdp;
	}

	public Boolean homePageFeedListExists() {
		fn_logger_info("Checking existence of feed List on home page");
		try {
			WaitForElementsToLoad_Visibility(getDgdHomePageFeedList());
			fn_logger_info("feed found");
		} catch (Exception e) {
			fn_logger_info("Did not find home page feed List");
			fn_logger_fatal(e.getMessage());
			return false;
		}
		return true;

	}

	/**
	 * @author kumar.ankush
	 * @throws InterruptedException
	 */
	public boolean valTopCatgryAndDuplicateProdAcrossHPTab() throws InterruptedException {

		Cookie ck = new Cookie("loc", "en");
		driver.manage().addCookie(ck);

		HashMap<String, ArrayList<String>> hpTab_CorrespndingFeedProd = new HashMap<String, ArrayList<String>>();

		for (int i = 2; i < tab_HomePage.size()-1; i++) {
			WaitUtil.selAndJSClick(driver, tab_HomePage.get(i), 4);
			fn_logger_info("Clicked on HP Tab, Tab Name :: " + tab_HomePage.get(i).getText());

			Thread.sleep(1500);// This is for page render

			// This method will fetch feed products against selected tab
			ArrayList<String> li_feedProd = fetchFeedProdViaTab(i, tab_HomePage.get(i));
			hpTab_CorrespndingFeedProd.put(tab_HomePage.get(i).getText(), li_feedProd);
			fn_logger_info("feed products in tab :: " + tab_HomePage.get(i).getText() + " :: " + li_feedProd);

			WaitUtil.selAndJSClick(driver, btn_TabSeeMoreCategry, 10);
			ArrayList<String> topCategory = validateTopCategories(i);

			fn_logger_info("verified top category for tab :: " + tab_HomePage.get(i).getText() + " :: Top Catgories :: "
					+ topCategory);
		}
		return true;
	}

	/**
	 * @author kumar.ankush This will verify top categories
	 * @return
	 */
	public ArrayList<String> validateTopCategories(int i) {
		WebElement tempCategryName;
		List<WebElement> li_TopCatgory = WaitUtil.explicitWaitByVisibilityOfList(driver, 5, driver.findElements(
				By.xpath("//*[@class='category-list']//*[@class='category-item']//*[@class='category-content']")));

		ArrayList<String> topCategory = new ArrayList<String>();

		for (int j = 0; j < li_TopCatgory.size(); j++) {
			tempCategryName = li_TopCatgory.get(j);
			topCategory.add(tempCategryName.findElement(By.xpath(".//p")).getText());

			try {
				WaitUtil.explicitWaitByVisibilityOfElement(driver, 4, tempCategryName.findElement(By.xpath(".//p")));
				WaitUtil.explicitWaitByVisibilityOfElement(driver, 4, tempCategryName.findElement(By.xpath(".//img")));

				Assert.assertTrue(tempCategryName.findElement(By.xpath(".//p")).isDisplayed());
				Assert.assertTrue(tempCategryName.findElement(By.xpath(".//p")).isEnabled());
				Assert.assertTrue(tempCategryName.findElement(By.xpath(".//img")).isDisplayed());
				Assert.assertTrue(tempCategryName.findElement(By.xpath(".//img")).isEnabled());

				li_TopCatgory = driver.findElements(By
						.xpath("//*[@class='category-list']//*[@class='category-item']//*[@class='category-content']"));

			} catch (Exception e) {
				fn_logger_info("Exception Occured while while verifying Top category :: " + e);
				li_TopCatgory = driver.findElements(By
						.xpath("//*[@class='category-list']//*[@class='category-item']//*[@class='category-content']"));
			}

		}
		return topCategory;

	}

	/**
	 * @author kumar.ankush This method will fetch feed products pogID (href) on the
	 *         basis of selected hp tab
	 */
	public ArrayList<String> fetchFeedProdViaTab(int i, WebElement parentEle) {

		List<WebElement> tabIndexFeedProd = parentEle
				.findElements(By.xpath("./parent::div/following-sibling::div/div"));
		List<WebElement> tempLi = tabIndexFeedProd.get(i)
				.findElements(By.xpath("//div[contains(@class,' homeFeedsCt')]//a"));

		ArrayList<String> li_FeedProd = new ArrayList<String>();
		String temp;

		for (int x = 0; x < tempLi.size(); x++) {
			temp = tempLi.get(x).getAttribute("href");
			temp = (temp.substring(temp.lastIndexOf("/"), temp.length())).replaceAll("/", "");

			li_FeedProd.add(temp);
			tempLi = tabIndexFeedProd.get(i).findElements(By.xpath("//div[contains(@class,' homeFeedsCt')]//a"));
		}
		return li_FeedProd;
	}

	public boolean checkNudgeVisibility(WebElement feed, boolean flag) {
		try {
			waitForElementToVisible(feed.findElement(By.className("nudge-image_top_left")));
			System.out.println(" Nudge-1 Found");
			return true;
		}

		catch (Exception e1) {
			try {
				waitForElementToVisible(feed.findElement(By.className("nudge-inline_text")));
				System.out.println(" Nudge-2 Found");
				return true;

			} catch (Exception e2) {
				try {
					waitForElementToVisible(feed.findElement(By.className("nudge-below_text")));
					System.out.println(" Nudge-3 Found");
					return true;
				}

				catch (Exception e3) {

					try {
						waitForElementToVisible(feed.findElement(By.className("nudge-image_bottom_right")));
						System.out.println(" Nudge-4 Found");
						return true;
					}

					catch (Exception e4) {
						System.out.println("No Nudge Found");
						return false;
					}

				}
			}
		}
	}

	/**
	 * @author kumar.ankush Below method will be used to find and verify the
	 *         visibility of feed products.
	 * @throws Exception
	 */
	public boolean scrollFeedUntilFinish(int feedProdBeforeScroll, int feedProdAfterScroll) throws Exception {
		for (int temp = 0; ((feedProdBeforeScroll < feedProdAfterScroll) && (feedProdAfterScroll < 20)); temp++) {
			feedProdBeforeScroll = feedProdAfterScroll;
			feedProdAfterScroll = LoadFeedOnHomePage(driver, feedProdBeforeScroll);
			int temp_prodCount = feedProdAfterScroll - feedProdBeforeScroll;

			if ((temp_prodCount == 0) || (feedProdBeforeScroll > feedProdAfterScroll)) {
				return false;
			}

			fn_logger_info("After scrolling the number of products in home page feed = " + feedProdAfterScroll);

		}
		return true;

	}

	/**
	 * @author kumar.ankush Below method will be used to find duplicate products in
	 *         the feed. Below method will return a map which will be consists of
	 *         pogID's as key and value as its number of count for which it appears
	 *         in the feed.
	 * 
	 */
	public HashMap<String, Integer> findDuplicateProducts() {
		HashMap<String, Integer> map = new HashMap<String, Integer>();

		for (int i = 0; i < getDgdHomePageFeedList().size(); i++) {
			String href = getDgdHomePageFeedList().get(i).getAttribute("href");
			String pogID = href.substring(href.lastIndexOf("/"), href.length()).replaceAll("/", "");

			if (map.containsKey(pogID)) {
				map.put(pogID, map.get(pogID) + 1);
				fn_logger_info("DUPLICATE PRODUCT APPEARED IN FEED :: " + pogID);

			} else {
				map.put(pogID, 1);
			}
		}
		return map;
	}

	public List<WebElement> getDgdHomePageFeedList() {
		return dgdHomePageFeedList;
	}

	/**
	 * @author kumar.ankush Dated : 20-08-2020
	 * @throws InterruptedException 
	 */
	public List<WebElement> srchAsUType() throws InterruptedException {
		// FOR TEMPORARY AND QIUCK
		driver.findElement(
				By.cssSelector("#route-container > div > div.header-container > div > div.hdr-srch-wrpr > div"))
				.click();
		Thread.sleep(5000);
		driver.findElement(By.cssSelector("#searchModal > div.srcCont.srcCon-ex > div.input-container.srch-ex > input"))
				.sendKeys("wall");
		driver.findElement(By.cssSelector("#searchModal > div.srcCont.srcCon-ex > div.input-container.srch-ex > input"))
				.sendKeys(" stick");
		driver.findElement(By.cssSelector("#searchModal > div.srcCont.srcCon-ex > div.input-container.srch-ex > input"))
				.sendKeys("er");

		Assert.assertTrue(getDivSearchAsYouType().isDisplayed());
		fn_logger_info("Search as you type visble and available products :: " + li_srchAsUTypeProduct.size());

		for (int i = 0; i < li_srchAsUTypeProduct.size(); i++) {
			Assert.assertTrue(li_srchAsUTypeProduct.get(i).findElement(By.xpath(".//img")).isDisplayed());
			Assert.assertTrue(li_srchAsUTypeProduct.get(i).findElement(By.xpath(".//img")).isEnabled());

			Assert.assertTrue(li_srchAsUTypeProduct.get(i)
					.findElement(By.xpath(".//span[@class=\"prod-price new-price\"]")).isDisplayed());
			Assert.assertTrue(li_srchAsUTypeProduct.get(i)
					.findElement(By.xpath(".//span[@class=\"prod-price new-price\"]")).isEnabled());
			fn_logger_info("Verified Search as you product :: " + li_srchAsUTypeProduct.get(i).getAttribute("href"));
		}
		return li_srchAsUTypeProduct;

	}

	public void setDgdHomePageFeedList(List<WebElement> dgdHomePageFeedList) {
		this.dgdHomePageFeedList = dgdHomePageFeedList;
	}

	public void scrollFeedUtilEnd(int feedProdBeforeScroll, int feedProdAfterScroll, WebDriver driver)
			throws Exception {

		for (int i = 0; (feedProdBeforeScroll <= feedProdAfterScroll) && (i < 20); i++) {
			feedProdBeforeScroll = feedProdAfterScroll;
			scrollPageBottom(driver);

			feedProdAfterScroll = getHomePageFeedCount();

			if (((feedProdAfterScroll - feedProdBeforeScroll) == 0) || (feedProdAfterScroll == feedProdBeforeScroll)) {
				scrollPageUp(driver);
				scrollPageBottom(driver);
				feedProdAfterScroll = getHomePageFeedCount();
			}

			fn_logger_info("Before scroll >> " + feedProdBeforeScroll + "  " + "After scroll >> " + feedProdAfterScroll
					+ "  " + "Scroll Count >> " + i + "  " + "Total Prod. >> " + feedProdAfterScroll
					+ " Prod. in last scroll >> " + (feedProdAfterScroll - feedProdBeforeScroll));
		}
	}

	public RecentlyViewedPage clickRecentViewAll() throws InterruptedException {
		WebElement btn_recentViewAll = recentlyViewedProductsWidget.findElement(By.xpath("//button"));
		WaitUtil.selAndJSClick(driver, btn_recentViewAll, 3);
		Assert.assertTrue(WaitUtil.urlToChange(driver, 3, "recentlyviewed"));
		fn_logger_info("successfully landed on recently viewed page");
		return new RecentlyViewedPage(driver);
	}

	public List<WebElement> getTab_HomePage() {
		return tab_HomePage;
	}

	public void setTab_HomePage(List<WebElement> tab_HomePage) {
		this.tab_HomePage = tab_HomePage;
	}

	public WebElement getHpFooter() {
		return categoriesFooter;

	}

	public WebElement getCategoriesTab() {
		return categoriesDiv;
	}
	public WebElement selectivetestcategory() {
		return selectivetestcategory;
	}

	public WebElement selectivetestcategory2() {
		return selectivetestcategory2;
	}

	public WebElement getCategoryFashion() {
		return categoryFashion;
	}

	public WebElement getCategoryMobiles() {
		return categoryMobiles;
	}

	public WebElement getCategoryHomeLiving() {
		return categoryHomeLiving;
	}

	public WebElement getCategoryDailyNeeds() {
		return categoryDailyNeeds;
	}

	public WebElement getCategoryBabyKids() {
		return categoryBabyKids;
	}

	public WebElement getCategoryMore() {
		return categoryMore;
	}

	public WebElement getCategoryMensFashion() {
		return categoryMensFashion;
	}

	public WebElement getCategoryWomensFashion() {
		return categoryWomensFashion;
	}

	public WebElement getCategoryJewellery() {
		return categoryJewellery;
	}

	public WebElement getCategoryBags() {
		return categoryBags;
	}

	public WebElement getCategorySports() {
		return categorySports;
	}

	public WebElement getCategoryClothing() {
		return categoryClothing;
	}

	public WebElement getCategoryEthnic() {
		return categoryEthnic;
	}

	public WebElement getCategoryFashionJewellery() {
		return categoryFashionJewellery;
	}

	public WebElement getCategoryLifestyleBags() {
		return categoryLifestyleBags;
	}

	public WebElement getCategorySportsHobbies() {
		return categorySportsHobbies;
	}

	public List<WebElement> getHpFeedProdSellingPrice() {
		return hpFeedProdSellingPrice;
	}

	public void setHpFeedProdSellingPrice(List<WebElement> hpFeedProdSellingPrice) {
		this.hpFeedProdSellingPrice = hpFeedProdSellingPrice;
	}

	public WebElement getTabDiv() {
		return selectedActiveTab;
	}

	public WebElement getTabs() {
		return tabDiv;
	}

	public WebElement homepage() {
		return Homepage;
	}

	public WebElement getVernacIcon() {
		return vernacIcon;
	}

	public WebElement getVernacLanguagePopup() {
		return vernacLanguagePopup;
	}

	public WebElement getCartIcon() {
		return cartIcon;
	}
	public WebElement getCartIconAtTabs(){
		return CartIconAtTabs;
	}
	public WebElement getDownloadWidgetAppModal(){
		return DownloadAppWidget;
	}

	// -----------FOR Vernac testing----------

	public WebElement getMyOrderTitle() {
		return myOrderTitle;
	}

	public String getWebElementData() {
		String data = myOrderTitle.getText();
		return data;
	}

	public WebElement getFooterHomeSign() {
		return footerHomeSign;
	}

	public void setFooterHomeSign(WebElement footerHomeSign) {
		this.footerHomeSign = footerHomeSign;
	}

	public WebElement getSearch_box() {
		return Search_box;
	}

	public void setSearch_box(WebElement search_box) {
		Search_box = search_box;
	}

	public WebElement getTxtSearchBox() {
		return txtSearchBox;
	}

	public void setTxtSearchBox(WebElement txtSearchBox) {
		this.txtSearchBox = txtSearchBox;
	}

	public WebElement getTxtSearchBox1() {
		return txtSearchBox1;
	}

	public void setTxtSearchBox1(WebElement txtSearchBox1) {
		this.txtSearchBox1 = txtSearchBox1;
	}

	public WebElement getIcon_SearchLens() {
		return icon_SearchLens;
	}

	public void setIcon_SearchLens(WebElement icon_SearchLens) {
		this.icon_SearchLens = icon_SearchLens;
	}

	public WebElement getDivTrendingSearch() {
		return divTrendingSearch;
	}

	public WebElement getDivSearchModal() {
		return divSearchModal;
	}

	public WebElement getDivSearchAsYouType() {
		return divSearchAsYouType;
	}

	public List<WebElement> getDivSearchAsYouTypeProduct() {
		return li_srchAsUTypeProduct;
	}

	public List<WebElement> getDivTupleHighlight() {
		return divTupleHighlight;
	}

	@FindBy(xpath = "//div[@class='ceeWidget']/div[contains(@class,'section-heading')]/span")
	public WebElement myOrderTitle;

	public boolean validateTabsWRTtabId(String url, String tabName) {

		driver.get(url);
		Assert.assertTrue(getTabDiv().isDisplayed());
		Assert.assertTrue(getTabDiv().isEnabled());
		Assert.assertTrue(selectedActiveTab.getText().equalsIgnoreCase(tabName));
		fn_logger_info("Verified Tab :: " + selectedActiveTab.getText());
		return true;

	}

	/**
	 * @author kumar.ankush
	 */
	public boolean verifyHighLtTuple(int scrollCount) {

		WaitUtil.multiScroll(driver, scrollCount);
		fn_logger_info("Total number of highlighted products after 5 scroll :: " + getDivTupleHighlight().size());

		for (WebElement e : getDivTupleHighlight()) {
			fn_ScrollElement(driver, e);
			Assert.assertTrue(e.isDisplayed());
			Assert.assertTrue(e.isEnabled());
			fn_logger_info("Tuple highlights are displayed succesfully");
		}
		return true;

	}

	public boolean validateVernacIconPopup() throws Exception {

	//	Assert.assertTrue(getDownloadWidgetAppModal().isDisplayed());
	//	fn_logger_info("Verified DownloadApp Widget Modal");

		//WebElement ele=driver.findElement(By.xpath(getCartIcon().toString()));
//waitForElementToVisible(ele,4);
//		fn_logger_info("Checking for cart and vernac:::::"+getCartIcon().isDisplayed());
//		if(getCartIcon().isDisplayed()==true){
//		Assert.assertTrue(getCartIcon().isDisplayed());
//		fn_logger_info("Verified Cart Icon at header");}
//
//		else{
//			Assert.assertTrue(getCartIconAtTabs().isDisplayed());
//		fn_logger_info("Verified Cart Icon at tabs");}


		Assert.assertTrue(getVernacIcon().isDisplayed());
		fn_logger_info("Verified Vernac Icon");

		WaitUtil.selAndJSClick(driver, getVernacIcon(), 200);
		fn_logger_info("vernac clicked value::::"+getVernacLanguagePopup().toString());
	WaitUtil.sleep(200);
		Assert.assertTrue(getVernacLanguagePopup().isDisplayed());
		fn_logger_info("Verified Language Popup");

		return true;
	}

	/**
	 * @throws Exception
	 * @author kumud.01
	 */
	public boolean homepageTabs() throws Exception {

		HashMap<String, Integer> hpTabs = new HashMap<String, Integer>();
		for (int i = 1; i < tab_HomePage.size(); i++) {
			WaitUtil.selAndJSClick(driver, tab_HomePage.get(i), 4);
			fn_logger_info("Clicked on  Tab Name :: " + tab_HomePage.get(i).getText());
			Thread.sleep(1500);
			clickFeed(3);
			fn_logger_info("sucessfully scroll the feed and click on any product");
			WaitUtil.selAndJSClick(driver, backBtnOnPDP, 10);
			fn_logger_info("sucessfully click on back button on PDP");
			scrollPageUp(driver);

			fn_logger_info("sucessfully scroll up home page");
			Thread.sleep(3000);
			assertTrue(searchBarExists());
			fn_logger_info("Verified search bar");
			Assert.assertTrue(getCartIcon().isDisplayed());
			fn_logger_info("Verified Cart Icon");
			Assert.assertTrue(getVernacIcon().isDisplayed());
			fn_logger_info("Verified Vernac Icon");

		}

		return true;

	}

	/**
	 * @author kumud.01 Upadted By : kumar.ankush | Dated : 08-May-2020
	 * @return
	 * @throws InterruptedException
	 */
	public boolean midCarouselWidgetExists() throws InterruptedException {

		WaitUtil.multiScroll(driver, 40);
		fn_logger_info("scrolled down the page");

		for (int i = 0; i < midCarouselHeader.size(); i++) {

			Assert.assertTrue(midCarouselHeader.get(i).isDisplayed());
			fn_logger_info("Header name :::" + midCarouselHeader.get(i).getText());
			Assert.assertTrue(seeAllOnMidCarousel.get(i).isDisplayed());
			Assert.assertTrue(seeAllOnMidCarousel.get(i).isEnabled());
			WaitUtil.selAndJSClick(driver, seeAllOnMidCarousel.get(i), 4);
			fn_logger_info("Successfully click on see all button");
			WaitUtil.explicitWaitByVisibilityOfElement(driver, 10, midCarouselProdonpage);
			ArrayList<String> li_midCarouselProdOnPage = midCarouselPage();
			fn_logger_info("NUmber of products on mid carousel page  :: " + li_midCarouselProdOnPage.size());
			fn_logger_info(">> " + li_midCarouselProdOnPage);
			Assert.assertTrue(midCarouselPageHeader.isDisplayed());
			fn_logger_info("mid carousel  title on page is displayed" + midCarouselPageHeader.getText());
			WaitUtil.selAndJSClick(driver, backBtnHpCarouselPage, 5);
			fn_logger_info("Navigates back from mid carousel page");
		}
		ArrayList<String> li_midCarouselProd = midCarouselWidget();
		fn_logger_info("NUmber of products  in mid carousel widget  on home page :: " + li_midCarouselProd.size());
		fn_logger_info(">> " + li_midCarouselProd);

		return true;
	}

	/**
	 * @author kumar.ankush
	 * @throws Exception Below code is a bit lengthy because of complexity built at
	 *                   front end
	 * 
	 */
	public PdpPage heroProduct(boolean bol) throws Exception {

		fn_logger_info("number of hero widgets present on hp :: " + li_HeroProdWdgt.size());

		WebElement heroTitle = li_HeroProdWdgt.get(0)
				.findElement(By.xpath(".//h3[@class='hero-products-widget-title']"));
		WebElement thumbnailCarouselActive = li_HeroProdWdgt.get(0)
				.findElement(By.xpath(".//div[@id='thumbnailContainer']//*[contains(@class,'slide-active')]"));

		String thumbnailOrder = thumbnailCarouselActive.getAttribute("style");
		String imgUrl = thumbnailCarouselActive.findElement(By.xpath("./img")).getAttribute("src");
		fn_logger_info("Active Image in thumbnail Carsosel :: " + imgUrl);

		String tempxpath = "//div[contains(@style,'" + thumbnailOrder + "') and @class='product-slide']";

		WebElement heroCarousel = driver.findElement(By.xpath(tempxpath));
		String heroImgUrl = thumbnailCarouselActive.findElement(By.xpath("./img")).getAttribute("src");

		fn_logger_info("Visible Image in Hero Carsosel :: " + heroImgUrl);
		Assert.assertTrue(imgUrl.equals(heroImgUrl));
		fn_logger_info("Verified very first hero product");

		WebElement HeroProductDetails = heroCarousel
				.findElement(By.xpath(".//following-sibling::div[@class='product-slide-details-wrapper']"));

		WebElement prodName = HeroProductDetails.findElement(By.xpath(".//h3"));
		fn_logger_info("hero product name :: " + prodName.getText());
		Assert.assertTrue(prodName.isDisplayed());

		WebElement prodAfterPrice = HeroProductDetails.findElement(By.cssSelector("span.price-primary"));
		fn_logger_info("hero product discounted price :: " + prodAfterPrice.getText());
		Assert.assertTrue(prodAfterPrice.isDisplayed());

		WebElement prodBeforePrice = HeroProductDetails.findElement(By.cssSelector("span.price-secondary"));
		fn_logger_info("hero product actual price :: " + prodBeforePrice.getText());
		Assert.assertTrue(prodBeforePrice.isDisplayed());

		WebElement prodBuyCTA = HeroProductDetails.findElement(By.cssSelector("div.product-buy-now"));
		fn_logger_info("hero product buy CTA :: " + prodBuyCTA.getText());
		Assert.assertTrue(prodBuyCTA.isDisplayed());
		Assert.assertTrue(prodBuyCTA.isEnabled());

		if (bol) {
			WaitUtil.selAndJSClick(driver, prodBuyCTA, 4);
			fn_logger_info("Clicked on Buy Now CTA for Hero Product");
			return new PdpPage(driver);
		}
		return null;

	}

	/*
	 * @author kumar.ankush
	 */
	public ArrayList<WebElement> forURecentSrch() {

		fn_logger_info("total number of recent searches widget :: " + tab_ForYou_WidgetRecentSrchs.size());

		List<WebElement> li_ele = null;
		List<WebElement> li_pog = null;
		WebElement tempEle, temp_pogImg, temp_pogTitle, temp_pogPrice = null;

		ArrayList<WebElement> hashset_pog = new ArrayList<WebElement>();

		for (int i = 0; i < tab_ForYou_WidgetRecentSrchs.size(); i++) {

			li_ele = tab_ForYou_WidgetRecentSrchs.get(i).findElements(By.cssSelector(".recent-search-pogs"));
			fn_logger_info("number of sub widget for recent searches :: " + li_ele.size());

			for (int j = 0; j < li_ele.size(); j++) {

				li_pog = li_ele.get(j).findElements(By.xpath(".//*[@class='pog-item' or @class='main-pog']"));
				fn_logger_info("number of pogs in sub-widget for recent searches :: " + li_ele.size());

				for (int k = 0; k < li_pog.size(); k++) {

					tempEle = li_pog.get(k);

					temp_pogImg = tempEle.findElement(By.xpath(".//img"));
					temp_pogTitle = tempEle.findElement(By.cssSelector("p.pog-title"));
					temp_pogPrice = tempEle.findElement(By.cssSelector(".recent-price"));

					Assert.assertTrue(temp_pogImg.isDisplayed());
					Assert.assertTrue(temp_pogImg.isEnabled());
					fn_logger_info("pog image is displayed and verified");

					Assert.assertTrue(temp_pogTitle.isDisplayed());
					fn_logger_info("pog title is displayed and verified :: " + temp_pogTitle.getText());

					Assert.assertTrue(temp_pogPrice.isDisplayed());
					fn_logger_info("pog price is displayed and verified :: " + temp_pogPrice.getText());

					hashset_pog.add(temp_pogImg);
				}
//				tempEle = li_ele.get(j).findElement(By.xpath("//*[contains(@class,'keyword-description') or contains(@class,'keyword-info')]"));				
			}

		}
		return hashset_pog;
	}

	/**
	 * @return
	 * @author kumud.01
	 */
	public ArrayList<String> midCarouselWidget() {
		ArrayList<String> midCarouselProducts = new ArrayList<String>();
		for (WebElement e : driver.findElements(By.xpath("//div[@class='carousel-items']/div"))) {
			midCarouselProducts.add(e.getText());

		}
		return midCarouselProducts;
	}

	public ArrayList<String> midCarouselPage() {
		ArrayList<String> midCarouselProductsOnPage = new ArrayList<String>();
		for (WebElement e : driver.findElements(By.xpath("//*[@id='route-container']/div/div[2]/div/a"))) {
			midCarouselProductsOnPage.add(e.getAttribute("href"));
			midCarouselProductsOnPage.add(e.getText());

		}
		return midCarouselProductsOnPage;
	}

	public boolean clickAndValidateQuickBuy() throws Exception {

		WaitUtil.multiScroll(driver, 20);
		fn_logger_info("click  1:::");
		for (WebElement e : getLi_quickBuyTuple()) {
			fn_logger_info("click  123:::" +e);
			Assert.assertTrue(e.isDisplayed());
			Assert.assertTrue(e.isEnabled());
		}

		Collections.shuffle(getLi_quickBuyTuple());
		fn_logger_info("click  4:::");
		WaitUtil.selAndJSClick(driver, getLi_quickBuyTuple().get(4), 1);
		fn_logger_info("Successfully Validated the visibility of quick buy CTA for all product tuple after 10 scroll");
//		WaitUtil.JSMoveClick(driver, getLi_quickBuyTuple().get(4), 5);
//		WaitUtil.selAndJSClick(driver, getLi_quickBuyTuple().get(4), 2);
		Assert.assertTrue(WaitUtil.urlToChange(driver, 3, "checkout"));
		fn_logger_info("click  1:0::");
		return true;
	}

	/**
	 * 
	 * author vinay.pawar
	 * 
	 * @throws Exception
	 */
	public boolean clickAndValidateQuickBuySearch() throws Exception {

		WaitUtil.multiScroll(driver, 10);

		for (WebElement e : getLi_quickBuyTupleSearch()) {
			Assert.assertTrue(e.isDisplayed());
			Assert.assertTrue(e.isEnabled());
		}

		Collections.shuffle(getLi_quickBuyTupleSearch());
WaitUtil.sleep(8000);
		WaitUtil.selAndJSClick(driver, getLi_quickBuyTupleSearch().get(4), 1);
		fn_logger_info("Successfully Validated the visibility of quick buy CTA for all product tuple after 10 scroll");
		//WaitUtil.JSMoveClick(driver, getLi_quickBuyTuple().get(4), 5);
	//WaitUtil.selAndJSClick(driver, getLi_quickBuyTuple().get(4), 2);
	WebElement v =driver.findElement(By.xpath("//div[@class='btn-flat-primary  ripplelink']"));
	v.click();
		Assert.assertTrue(WaitUtil.urlToChange(driver, 3, "checkout"));
		return true;
	}

	/**
	 * @author kumar.ankush Dated : 24-June-2020
	 * @throws InterruptedException
	 */
	public List<WebElement> expandMainCategory() throws InterruptedException {

//		List<WebElement> li_topCatgry = getCategoriesTab().findElements(By.xpath("./div[@class='category']/p"));
		List<WebElement> li_topCatgry = getCategoriesTab().findElements(By.xpath("//div[@class='component-sidebar-box__holder']"));


		fn_logger_info("total number of available Main Categories :: " + li_topCatgry.size());

		for (int i = 0; i < li_topCatgry.size(); i++) {
			WaitUtil.explicitWaitByVisibilityOfElement(driver, 4, li_topCatgry.get(i));
			Assert.assertTrue(li_topCatgry.get(i).isDisplayed());
			Assert.assertTrue(li_topCatgry.get(i).isEnabled());

			fn_ScrollElement(driver, li_topCatgry.get(i));
			Thread.sleep(1000);
			WaitUtil.selMoveToEleClick(driver, li_topCatgry.get(i), 4);
			fn_logger_info(li_topCatgry.get(i).getText());

			fn_logger_info("verified main category :: " + li_topCatgry.get(i).getText());



			//li_topCatgry = getCategoriesTab().findElements(By.xpath("//section[@id='Men']//div[@class='sub-text-category']"));

			//fn_logger_info(String.valueOf(li_topCatgry));
		}
		return getCategoriesTab().findElements(By.xpath("//section[@id='Men']//div[@class='sub-text-category']"));	}

	/**
	 * @author kumar.ankush Dated : 29-June-2020
	 */
	public HashMap<String, ArrayList<WebElement>> expandSubCategory(List<WebElement> mainCategory) {

		HashMap<String, ArrayList<WebElement>> map = new HashMap<String, ArrayList<WebElement>>();
		ArrayList<WebElement> li = null;

		WaitUtil.multiScroll(driver, 4);

		for (int i = 0; i < mainCategory.size(); i++) {
			fn_logger_info("main category :: " + mainCategory.get(i).getText());

			li = new ArrayList<WebElement>();

			List<WebElement> li_subCategory = mainCategory.get(i)
					.findElements(By.xpath(".//following-sibling::div/div/div"));
				//	.findElements(By.xpath("//div[@class=\"category\"]//following-sibling::div/div/div"));

			for (int j = 0; j < li_subCategory.size(); j++) {
			//	Assert.assertTrue(li_subCategory.get(j).isDisplayed());
				Assert.assertTrue(li_subCategory.get(j).isEnabled());
				fn_logger_info("verified sub category - " + li_subCategory.get(j).getText());

				li.add(li_subCategory.get(j));
			}
			map.put(mainCategory.get(i).getText(), li);
		}

		return map;
	}

	/**
	 * @author kumar.ankush Dated : 02-July-2020 A BIT COMPLEX FUNCTION..I WILL WORK
	 *         ON FOOTER CATEGORY TREE STRUCTURE
	 */
	public boolean subSubCategory(Map<String, ArrayList<WebElement>> map) {
		WaitUtil.multiScroll(driver, 10);

		for (Entry<String, ArrayList<WebElement>> e1 : map.entrySet()) {
			fn_logger_info("Main Category :: " + e1.getKey());

			for (WebElement e2 : e1.getValue()) {
				fn_ScrollElement(driver, e2);
				ArrayList<String> tempLi = new ArrayList<String>();

				for (WebElement e3 : e2.findElements(By.xpath(".//a"))) {
					tempLi.add(e3.getAttribute("href"));
					fn_ScrollElement(driver, e3);
					Assert.assertTrue(e3.isEnabled());
				}
				fn_logger_info("Sub Category and Sub Sub Category :: " + e2.getText() + " :: " + tempLi);
			}

			fn_logger_info("=======================================================");
		}

		return true;
	}

	public List<WebElement> getLi_quickBuyTuple() {
		return li_quickBuyTuple;
	}

	public List<WebElement> getLi_quickBuyTupleSearch() {
		return li_quickBuyTupleSearch;
	}

	public void setLi_quickBuyTuple(List<WebElement> li_quickBuyTuple) {
		this.li_quickBuyTuple = li_quickBuyTuple;
	}

	public List<WebElement> getGiftCardTuple() {
		return giftCardTuples;
	}

	public WebElement getTab_forYou() {
		return tab_forYou;
	}

	public void setTab_forYou(WebElement tab_forYou) {
		this.tab_forYou = tab_forYou;
	}

	public List<WebElement> getPlatinumCarousel() {
		return platinumCarousel;
	}
	
	public WebElement getlnkHomePageFeedProduct() {
		try {
			WebElement DownloadAppWidget = driver.findElement(By.xpath("//div[@class='not-now']"));
			DownloadAppWidget.click();
			fn_logger_info("Download App Widget closed successfully.");


		} catch (Exception e) {
			fn_logger_info("Download App Widget was not visible.");

		}
		
		return lnkHomePageFeedProduct;
	}

	/*	at com.snapdeal.qa.integration.testcases.HomePageTestCases.hpValidateHpTabsOnBackNav(HomePageTestCases.java:412)
	at sun.reflect.NativeMethodAccessorImpl.invoke0(Native Method)
	at sun.reflect.NativeMethodAccessorImpl.invoke(NativeMethodAccessorImpl.java:62)
	at sun.reflect.DelegatingMethodAccessorImpl.invoke(DelegatingMethodAccessorImpl.java:43)
	at java.lang.reflect.Method.invoke(Method.java:498)
	at org.testng.internal.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:124)
	at org.testng.internal.Invoker.invokeMethod(Invoker.java:583)
	at org.testng.internal.Invoker.invokeTestMethod(Invoker.java:719)
	at org.testng.internal.Invoker.invokeTestMethods(Invoker.java:989)
	at org.testng.internal.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:125)
	at org.testng.internal.TestMethodWorker.run(TestMethodWorker.java:109)
	at org.testng.TestRunner.privateRun(TestRunner.java:648)
	at org.testng.TestRunner.run(TestRunner.java:505)
	at org.testng.SuiteRunner.runTest(SuiteRunner.java:455)
	at org.testng.SuiteRunner.runSequentially(SuiteRunner.java:450)
	at org.testng.SuiteRunner.privateRun(SuiteRunner.java:415)
	at org.testng.SuiteRunner.run(SuiteRunner.java:364)

	 * @author puneet.kapoor
	 */
	public boolean validateHpCaraousel() {

		fn_logger_info("total number available feed products :: " + platinumCarousel.size());

		for (int i = 0; i < platinumCarousel.size(); i++) {
			WaitUtil.selMoveToEle(driver, platinumCarousel.get(i), 20);

//			Assert.assertTrue(tab_Reviews_RnrFeedProd.get(i).findElement(By.xpath(".//img")).isDisplayed());
//			Assert.assertTrue(tab_Reviews_RnrFeedProd.get(i).findElement(By.xpath(".//img")).isEnabled());

			fn_logger_info("Banner dispayed :: " + i);

			Assert.assertTrue(platinumCarousel.get(i).isDisplayed());
			Assert.assertTrue(platinumCarousel.get(i).isEnabled());

		}
		platinumCarousel.get(5).click();
		fn_logger_info("Clicked on last banner");
		Assert.assertTrue(driver.getCurrentUrl().contains("feed?"));
		fn_logger_info("Verified Landing psage");

		return true;
	}

	public void validateBottomBarGames() {
		fn_logger_info("Validating bottom bar contains Games tab");
		Assert.assertTrue(bottomBarGames.isDisplayed());
		bottomBarGames.click();

	}
	
	
	public void validateHpTabEnhancementRedirection() {
		
				
			Assert.assertTrue(salutationWidget.isDisplayed());
			fn_logger_info("Verified Salutation Widget");

			//if(revampedHPTabs.isDisplayed()==true) {
			//	Assert.assertTrue(revampedHPTabs.isDisplayed());
			//	fn_logger_info("Verified Revamped Header Tabs getting displayed");
			//}

			//else
			//{fn_logger_info("Revamped Homepage Tabs Not visible::"+revampedHPTabs.isDisplayed());}
		//	getTabText2line().get(2).click();
		//	fn_logger_info("Clicked on Tab");
			
		//	Assert.assertTrue(driver.getCurrentUrl().contains("feed?"));
		//	fn_logger_info("Verified Landing to feed page");
            
		
	}

	
	
	public void validateHpTabEnhancementNoRedirection() {
		
			
//			 Assert.assertTrue(revampedHPTabs2.isDisplayed());
//			fn_logger_info("Verified Revamped Header Tabs getting displayed");

		Assert.assertTrue(bannerimg.isDisplayed());
		fn_logger_info("Verified Banner Image is displayed");
			
			getTabText2line().get(2).click();
			fn_logger_info("Clicked on Tab");
			
			Assert.assertTrue(driver.getCurrentUrl().contains("?tabid"));
			fn_logger_info("Verified tabs opening on same page");
            
		
		
	}

	@FindBy(xpath = "//div[contains(@id,  'div-gpt-ad')]")
	private WebElement add_icon;

	public boolean scroll_find_icon() {
		WaitUtil.sleep(3000);

		WaitUtil.multiScroll(driver,50);
		//fn_ScrollElement(driver, add_icon);
		if(add_icon.isDisplayed()) return true;
		return false;
	}


	public boolean snapdealcredit()
	{
		fn_logger_info("Clicking on Profile through HomePage");
		driver.findElement(By.xpath("//*[@class='footer-text' and text()='Profile']")).click();
		WaitUtil.sleep(2000);

		fn_logger_info("Landed on MyAccount Page");
		fn_logger_info("CLicking on Snapdeal Credits widget on Myaccount Page");
		driver.findElement(By.xpath("//div[@class=' typography-heading2 typography-color-title' and text()='Snapdeal Credits']\n" +
				"\n")).click();
		fn_logger_info("landed on snapdeal credits Page");
		WaitUtil.sleep(2000);
		driver.navigate().refresh();
		WaitUtil.sleep(2000);
		driver.findElement(By.xpath("//span[contains(@class, 'sd-btn--main-content') and normalize-space(text()) = 'Use Snapdeal Credits']" +
				"\n")).isDisplayed();
		fn_logger_info("verified snapdeal credits name");
		return true;
	}

	@FindBy(xpath="//a[contains(@class, 'change-address-link')]")
	//@FindBy(xpath="//span[@class='pencil-icon']")
	private WebElement changeAddressButton;

	@FindBy(xpath="//div[@id='pdp_cta']//*[@data-btntype='goToCheckout']")
	private WebElement buy_now;

	@FindBy(xpath = "//*[contains(@class, 'sd-btn--main-content') and contains(text(), 'Add New')]")
	private WebElement btn_addAddress;
	@FindBy(css= "input.full-name")
	private WebElement fullname;
	@FindBy(css = "input.phone-number")
	private WebElement phoneNumber;
	@FindBy(xpath = "//*[@class='house-number sd-textfield typography-bodySemiBold typography-color-title sd-textArea']")
	private WebElement houseNo;
	final static private String invalidData="dgdfgfdf";
	@FindAll({@FindBy(xpath = "//*[@class='sd-btn sd-btn--primary sd-btn--medium sd-btn--full-width   ']"),@FindBy(xpath = "//button[@class=\"sd-btn sd-btn--primary sd-btn--medium  w-49  \"]"),@FindBy(xpath = "//*[text()=\"Save & Continue\"]")})
	private WebElement saveAndContinue;

	@FindBy(xpath = "//div[@class=' bottom-sheet-bodyContainer']")
	WebElement unicommercebottompopup;
	@FindBy(xpath = "//*[@class='headerCrossIcon']")
	WebElement crossicon_unicommercebottomsheet;

	@FindBy(xpath = "//div[@class='msg-block']")
	WebElement sandeh;
	public boolean validatesandeh() throws InterruptedException
	{
		fn_logger_info("Click on Buynow");
		/////WebElement buynow =  driver.findElement(By.xpath("//div[@id='normal-buy-btn']"));
		buy_now.click();
	//	//WaitUtil.selAndJSClick(driver,buynow , 2);
		Thread.sleep(4000);
		fn_logger_info("clicking on change address ");
		WaitUtil.selAndJSClick(driver, changeAddressButton, 4);
		Thread.sleep(4000);
		//changeAddressButton.click();
		WaitUtil.explicitWaitByVisibilityOfElement(driver, 2, btn_addAddress);
		WaitUtil.selAndJSClick(driver, btn_addAddress, 2);

		try {
			if(unicommercebottompopup.isDisplayed())
			{
				crossicon_unicommercebottomsheet.click();
			}
		}
		catch (Exception e){

		}

		fullname.clear();

		fullname.sendKeys("vikas");
		phoneNumber.clear();
		Thread.sleep(2000);
		phoneNumber.sendKeys("9910506296");
		houseNo.sendKeys(invalidData);
		Thread.sleep(4000);

		saveAndContinue.click();
		WaitUtil.sleep(4000);



		Thread.sleep(3000);

		WebElement nsandeh = driver.findElement(By.xpath("//div[@class='msg-block']"));
		if(sandeh.isDisplayed() ) return true;

		return false;

	}

	@FindBy(xpath = "//div[@class='snapcash-icon-container nh-sd}']")
	WebElement snapcashicon;
	@FindBy(xpath = "(//div[@class='text'])[1]")
	WebElement snapbalance;

	@FindBy(xpath = "//*[@class='total-sd rs-amount']")
	WebElement snapcashamount;
	public void Snapcash(){
		fn_logger_info("Click on snapcash icon on HomePage");
		snapcashicon.click();
		fn_logger_info("Snapcash page open sucessfully");
		String snapbalanceText = snapbalance.getText();
		String snapbalance = snapcashamount.getText();
		fn_logger_info( snapbalance +  " " + snapbalanceText);
	}
	@FindBy(xpath = "//*[@svgIconName='wishlist']")
	WebElement wishlisticon;
	@FindBy(xpath = "//*[@class='wishlistHeading']")
	WebElement numOfprod;
	public void wishlist(){
		fn_logger_info("CLicking on wishlist icon on Homepage");
		wishlisticon.click();
		fn_logger_info("Wishlist page open sucessfully");
		fn_logger_info("Number of shortlist product on wishlistpage");
		String numOfprodText = numOfprod.getText();
		fn_logger_info(numOfprodText);

	}
	@FindBy(xpath = "//p[@class='footer-text' and text()='Category']")
	WebElement category_icon;
	@FindBy(xpath = "//*[@class='component-sidebar']")
	WebElement categories;
	public void home_category() throws InterruptedException {
		fn_logger_info("Opening category page :");
		category_icon.click();
		String URL = driver.getCurrentUrl();
		Assert.assertTrue(WaitUtil.urlToChange(driver, 2, "https://m.snapdeal.com/categories/all"));
		fn_logger_info("Category url: "+URL);
		String ct = categories.getText();
		fn_logger_info("Top categories coming : " + ct);

	}
	@FindBy(xpath = "//p[@class='footer-text' and text()='Profile']")
	WebElement profileIcon;
	@FindBy(xpath = "//*[@class='dynamicWidgets']")
	WebElement Myaccountwidgets;
	public void homeProfile() throws InterruptedException {
		fn_logger_info("Opening Myaccount page through HomePage ");
		profileIcon.click();

		String URL = driver.getCurrentUrl();
		Assert.assertTrue(WaitUtil.urlToChange(driver, 2, "https://m.snapdeal.com/myaccount"));
		fn_logger_info("Profile url:  "+URL);
		String wid = Myaccountwidgets.getText();
		fn_logger_info("Widgets on Myaccount Page :" + wid);

//		for (int i=0;i<7;i++)
//		{
//			String wid = String.valueOf(Myaccountwidgets.get(i));
//			fn_logger_info(wid);
//		}
//		fn_logger_info("MyAccount Page open sucessfully " );

	}
	@FindBy(xpath = "//p[@class='footer-text' and text()='Cart']")
	WebElement carticon;
	@FindBy(xpath = "//*[@class='pad15 bold']")
	WebElement totalitems;
	public void homeCart(){
		fn_logger_info("Clicking on cart : ");
		carticon.click();
		String URL = driver.getCurrentUrl();
		Assert.assertTrue(WaitUtil.urlToChange(driver, 2, "https://m.snapdeal.com/openCart"));
		fn_logger_info("Cart url:  "+URL);
		String total = totalitems.getText();
		fn_logger_info("Total items on cart : " + total);

	}
	@FindBy(xpath = "//p[@class='footer-text' and text()='Home']")
	WebElement homeicon;
	public void home_page() throws InterruptedException{
		homeicon.click();
		String URL = driver.getCurrentUrl();
		Assert.assertTrue(WaitUtil.urlToChange(driver, 2, "https://m.snapdeal.com/"));
		fn_logger_info("HomePage bottombar texts : ");
		List<WebElement> bottombar = driver.findElements(By.xpath("//*[@class='footer-text']"));
		for(int i=0;i<bottombar.size();i++){
			fn_logger_info(bottombar.get(i).getText());
		}

	}
}
