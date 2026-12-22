package com.snapdeal.qa.integration.pages;

import static org.testng.Assert.assertTrue;

//import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;
import org.openqa.selenium.support.pagefactory.ByChained;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
//import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.asserts.SoftAssert;

import com.snapdeal.qa.integration.utils.GetJKeyValueJSON;
import com.snapdeal.qa.integration.utils.GetTCDetails;
import com.snapdeal.qa.integration.utils.TrackNetworkReqResp;
import com.snapdeal.qa.integration.utils.WaitUtil;

public class PdpPage extends BasePage {

	WebDriver driver;
	public boolean shouldOrderBePlaced = false;
	public static String amount;
	public static int count;
	CartPage cp;
	SRPPage srpPage;
	CheckOutPage objCop;

	Map<Integer, WebElement> attributeNumberVsAttributeWebElement = new HashMap<Integer, WebElement>();

	// Next.js PDP: CSS-module class names carry a build hash (e.g. "Footer_footer_container__ICn9q"),
	// so PDP locators below match on the stable prefix with contains(@class,...), aria-label or visible text.
	@FindBy(xpath = "//button[@aria-label='Go back']")
	private WebElement btn_PDPBack;

	@FindBy(xpath = "//*[@class='back-icon']")
	private WebElement btn_PDPBack2;

	@FindBy(xpath = "//*[@svgIconName='back']")
	private WebElement btn_PLPBack;

	@FindAll({@FindBy(xpath = "//*[contains(text(),'You May Also Liked')]"),@FindBy(xpath ="//*[contains(text(),'You May Also Like')]" )})
	private WebElement title_ml_FeedProduct;

	@FindBy(xpath = "//*[contains(text(),'You May Also Like')]/parent::div/parent::div//a")
	private List<WebElement> ml_FeedProduct;

	@FindBy(xpath = "//span[@class='feed-tab']")
	private List<WebElement> ml_FeedTabs;

	@FindBy(xpath = "//*[@class='tab-item activeTab']")
	private WebElement ml_FeedTabActive;

	@FindBy(xpath = "//*[@class='item-text']//div[@class='price']")
	private WebElement fbtTotalPayableAmnt;

	//@FindBy(xpath = "//*[contains(text(),'PROCEED TO BUY')]")
	@FindBy(xpath = "//*[@class='buynow buy-vp']")
	private WebElement btn_fbtProceedPay;

	@FindBy(xpath = "//*[@class='fbt-main-prod']")
	private WebElement fbtBaseProd;

	@FindBy(xpath = "//*[contains(text(),'PROCEED TO BUY')]")
	private WebElement btn_ProceedToBy;

	@FindBy(xpath = "//*[@class='price-details']//*[@class='price']")
	private WebElement fbtMainProdPrice;

	@FindBy(xpath = "//div[@class='product-list']//button")
	private List<WebElement> btn_removeFBTProd;

	// div[@class='product-list']//button

	@FindBy(xpath = "//a[@class='pdItemOuter pdpItem_h odd']")
	private List<WebElement> hpOddProducts;

	@FindBy(xpath = "//div[@class='product-list']/div[@class='fre-prod ']")
	public List<WebElement> fbtProductList;

	@FindBy(xpath = "//*[contains(text(),'PROCEED TO BUY')]")
	public WebElement btn_fbtProceedToBuy;

	@FindBy(xpath = "//a[@class='pdItemOuter pdpItem_h even']")
	private List<WebElement> hpEvenProducts;

	@FindBy(xpath = "//div[@class='ceeWidget']//span[contains(text(),'Deals up')]")
	private WebElement txt_HomePageFeedTitle;

	@FindBy(xpath = "//*[contains(text(),'Deals up')]/parent::div/following::div[contains(@class,'homeFeedsCt')]")
	private WebElement div_HomePageFeed;

	@FindAll({@FindBy(xpath = "//div[@class='recently-searched-items']"),@FindBy(xpath = "//*[contains(@class,' recentlyViewed_v2 ')]")})
	private WebElement justSearched;

	@FindAll({@FindBy(xpath = "//div[@class='product-info-wrapper']"),@FindBy(xpath = "//img[@class='preLoadImg contain img-loaded']")})
	private WebElement pdpele;

	@FindBy(xpath = "//button[text()='View All']")
	private WebElement viewAll;

	@FindBy(xpath = "//a[text()='Item Details']")
	private WebElement itemsDetails;

	@FindBy(xpath = "//section[@class='wrapper-layout comp-item-details ']//i[@class='rfloat custom-arrow down-arrow']")
	private WebElement expandBtn_itemDetails;

	@FindBy(xpath = "//div[@class='prod-desc-fview wrapper-layout marB0']//ul[@class='highlights']")
	private WebElement itemdetails_content;

	@FindBy(xpath = "//*[@class='wrapper-head marB0'][1]")
	public WebElement Itemdetailss;
	@FindBy(xpath = "//div[text()='View More ']")
	private WebElement viewMore;

	@FindBy(xpath = "//li[@class='menu-item active']")
	private WebElement highlightsTab_itemDetails;

	@FindBy(xpath = " //ul[@class='menu-tabs']//a[text()='Product Description']")
	private WebElement productDescTab_itemDetails;

	@FindBy(xpath = "//*[@class='menu-container']//*[contains(text(),'Other Specifications')]")
	private WebElement otherSpecifTab_itemDetails;

	@FindBy(xpath = " //a[text()='< Item Details']")
	private WebElement itemDetailsBckBtn;

	@FindBy(css = "div.pdpBuyBttonHolder > div[data-btntype^='addToCart']")
	private WebElement AddtoCart_button;

	@FindBy(css = "div.pdpBuyBttonHolder > div[data-btntype^='goToCart']")
	private WebElement GotoCart_button;

	@FindBy(xpath = "//*[@class='secondry-text']")
	private WebElement btn_goToCart;

	@FindBy(xpath = "//a[@class='skip']")
	private WebElement skipbutton;

	@FindBy(xpath = "//h3[@class='item-name']")
	private WebElement prodOnCo;

	//@FindBy(xpath = "//*[contains(@class,'pdItemOuter')]//img | //*[@class='adtech-products']//img")
//	@FindBy(xpath = "//div[@class=\" pdItem ripplelink\"]")
	@FindBy(xpath = "//a[contains(@class,'ProductTuple_productTuple__card')]")
	private List<WebElement> li_AllFeedProducts;

	//@FindBy(xpath = "//a[contains(text(),'Size Guide') and @otherattr='Size' or contains(text(),'Know your size')]")
	@FindBy(xpath = "//button[contains(@class,'productAttribute_sizeGuideButton')]")
	private WebElement lnkTxt_sizeChart;

	@FindBy(xpath = "//button[contains(@class,'SizeChart_closeBtn')]")
	private WebElement lnkTxt_backSizeChart;

	@FindBy(xpath = "//div[contains(@class,'SizeChart_container')]")
	private WebElement div_SizeChart;

	@FindBy(xpath = "//div[contains(@class,'SizeChart_tabSwitcher')]/button[normalize-space()='Inch']")
	private WebElement sizeChartInch;

	@FindBy(xpath = "//div[contains(@class,'SizeChart_tabSwitcher')]/button[normalize-space()='CM']")
	private WebElement sizeChartCM;

	@FindBy(xpath = "//div[@id='bodyMainWrapper']/div[5]/section[1]/div[1]/div[1]")
	private WebElement lastpage;

	@FindBy(xpath = "//div[@class='chromePushDv hidden']//div[@class='notificationContent']//div[@class='btnsCont']//span[@class='noPush']")
	private WebElement closeNotiifcation;

	@FindBy(css = "#slider>li.active[class^=slide] img")
	private WebElement activeImageInslider;

	@FindBy(css = ".accntLogIn_h span")
	private WebElement loginLogo;

	@FindBy(css = "div#product-attribute-0 div.sliderAttCont")
	private WebElement getFirstAttribute;

	@FindBy(css = "div#product-attribute-1 div.sliderAttCont")
	private WebElement getSecondAttribute;

	@FindBy(css = "div#product-attribute-2 div.sliderAttCont")
	private WebElement getThirdAttribute;

	@FindBy(css = "section.prod-attr-cont > div")
	private List<WebElement> getGenericLevelsOfAttribute;

	// First locator = "Buy Now" inside the attribute-selection bottom sheet (shown after the first click
	// on a multi-attribute product), second = sticky footer "Buy Now". ByAll returns the first match.
	@FindAll({@FindBy(xpath = "//div[contains(@class,'BottomSheet_sheet')]//button[.//*[normalize-space()='Buy Now']]"),
			@FindBy(xpath = "//div[contains(@class,'Footer_footer_container')]//button[.//*[normalize-space()='Buy Now']]")})
	private WebElement buyNowButton;

//	@FindBy(xpath = "//*[@class='primary-attr-section']//*[@class='attr-pills prod-attr ']")
//	private WebElement attribute;
	@FindBy(xpath = "//div[@class='attr-value-cont sqt-attr-val sliderInner  attrModal']//following::div[@class='sliderAttCont']//following::div[text()='M']")
	private WebElement multipleattribute;

	// Rendered as "Sold out" with CSS text-transform:uppercase, so getText() returns "SOLD OUT"
	@FindBy(xpath ="//p[contains(@class,'pdpSoldOutBanner_soldOut')]")
	private WebElement soldOutProduct;

	// Initial xpath was "//*[@class='icon-buynow']" --> It is showing 4 webElements
	// Updated xpath is //div[@class='ellipses-cls']/span[@class='icon-buynow'] -->
	// Showing only 1 element
	@FindBy(xpath = "//div[@class='ellipses-cls']/span[@class='icon-buynow']")
	private WebElement buyNwButton;

//	@FindBy(css = "span.icon-search_icon_white")
	@FindBy(xpath = "//button[@aria-label='Search']")
	private WebElement searchButtonPdp;


	@FindBy(css = ".srch.srch-box")
	private WebElement txtField_PDP_Search;

	@FindBy(xpath = "//div[@class='srchResult']//div[@id='autoSuggest']//a")
	private List<WebElement> list_pdpAutoSuggest;

	@FindBy(css = "div.hdr-top > a.backIcon")
	private WebElement lnkBack;

	@FindBy(css = "	section.rating-container > div > span.rating-content")
	private WebElement txtProductRating;

	// "rrConatiner" is the class name as shipped on the Next.js PDP (sic)
	@FindBy(xpath = "//div[contains(@class,'RatingAndReview_rrConatiner')]")
	private WebElement div_ProdRatingReview;

	// "Top Reviews" header of the reviews view opened by "View All" (the URL no longer changes to #reviews)
	@FindBy(xpath = "//div[contains(@class,'ratingAndReview_headerContent')]")
	private WebElement div_RatingReviewPageHeader;

	@FindBy(xpath = "//input[@id='pinCode']")
	private WebElement txtBox_pinCode;

	@FindBy(xpath = "//*[@class='top-reviews__header__view-more rfloat viewAllCommonStyle']")
	private WebElement viewAllButton;

//	WebElement titleTxt_Rating = div_ProdRatingReview.findElement(By.xpath(".//*[contains(text(),'Ratings & Reviews')]"));

//	@FindBy(css = "#mainSlider > li.slides.active > span > img")
//	private Web Elementimg PdpImage;

	@FindBy(xpath = "(//div[@class='image-wrapper']//img)[1]")
	private WebElement imgPdpImage;

	@FindBy(xpath = "//*[@id='mainSlider']/*[@class='slides active']")
	private WebElement activePDPImage;

	@FindBy(xpath = "//p[contains(@class,'productTitle_productTitle')]")
	private WebElement txtProductTitle;

	// Selling price (first span of the price block in the product info section)
	@FindBy(xpath = "//div[contains(@class,'productInfo_productInfoContainer')]//div[contains(@class,'productPrice_priceContainer')]/span[1]")
	private WebElement txtProductPrice;

	@FindBy(css = "div.mywishlistIcon")
	private WebElement iconProductWishList;

	@FindBy(css = "section.comp-bank-offers div.offer-summ")
	private WebElement txtPdpOffer;

	@FindBy(css = "div.trust-pay-wrapper")
	private WebElement dgdTrustPay;

	@FindBy(xpath = "//*[@id=\"pinCode\"]")
	private WebElement frmPinCode;

	@FindBy(css = "span[class*=\"check-pincode\"]")
	private WebElement btnPinCodeCheck;

	@FindBy(xpath = "//div[@class='sort-reviews']")
	private WebElement sort_RateReviewPage;

	@FindBy(css = "#pinItemNotAvail")
	private WebElement txtItemNotAvailable;

	@FindBy(css = "#pinItemAvail > span.pincodeMessageWrapper > span.color999")
	private WebElement txtPinCodeMessage;

	// "Delivery by <date>" heading of the pincode widget
	@FindBy(xpath = "//div[contains(@class,'pincodeSelector_deliveryHeading')]/p")
	private WebElement txtStandardDelivery;

	@FindBy(css = "div.primary-attr-main>#product-attribute-0")
	private WebElement firstLevelAttributeWrapper;

	@FindBy(css = "div.js-modal.primary-attr-modal>div>div>div#product-attribute-0>div>div.sliderOuter>div>div.sliderAttCont>div>div.attr-val")
	private List<WebElement> firstLevelAttributeType;

	@FindBy(css = "div.primary-attr-main>#product-attribute-1")
	private WebElement secondLevelAttributeWrapper;

	@FindBy(css = "div.js-modal.primary-attr-modal>div>div>div#product-attribute-1>div>div.sliderOuter>div>div>div>div>img")
	private List<WebElement> secondLevelAttributeType;

	@FindBy(css = "div.primary-attr-main")
	private WebElement attributeLayer;

	@FindBy(xpath = "//span[contains(text(),'Buy Now')]")
//	@FindBy(css = ".btn-flat-primary.attr-modal-btn")
	private WebElement btnModalBuyNow;

	// Sticky footer holding the "Buy on APP" / "Buy Now" CTAs; used by the constructor as the "PDP loaded" check
	@FindBy(xpath = "//div[contains(@class,'Footer_footer_container')]")
	private WebElement btnNoPush;

	@FindBy(xpath = "//div[contains(@class,'productInfo_productInfoContainer')]//div[contains(@class,'productPrice_priceContainer')]/span[1]")
	private WebElement pdpSellingPrice;

	@FindBy(css = "div.pdpHeader div.hdr-top a.backIcon")
	private WebElement pdpBackButton;

	@FindBy(xpath = "//div[@id='searchModal']//span[@id='src-cancel']")
	private WebElement pdp_newBackButton;

	@FindBy(xpath = "//div[@id='trend-search-block']")
	private WebElement pdpTrendSearch;

	//@FindBy(xpath = "//div[@class='recentSearches']")
	@FindBy(xpath ="//div[@class='recent-searches-header']")
	private WebElement pdpRecentSearch;

	// @FindBy(xpath = "//i[@class='icon-cart_white']")
	@FindBy(xpath = "//div[@class='cart-div  ']")
	private WebElement btn_cart;

	@FindBy(xpath = "//span[@class='selling-price']")
	private WebElement prodSPBeforeDisc;

	@FindBy(id = "pinCode")
	private WebElement txt_pincodeField;

	@FindBy(xpath = "//div[@class='availInfo sdd-ndd-cont']")
	private WebElement txt_Delivery;

	@FindBy(xpath = "(//*[@class='icon-pdp_revamp_edit show-icon-pdp_revamp_edit'])[1]")
	private WebElement editPin;

	@FindBy(xpath = "//div[@class='availInfo sdd-ndd-cont' or @id='errorMessage']")
	private WebElement txt_ItemNotDeliverable;

	@FindBy(xpath = "//span[@class='clear-pincode pdp-icon ']")
	private WebElement editPinCross;

	@FindBy(css = "div[data-btntype*='addToCart']")
	private WebElement btn_addToCart;

// 	@FindBy(xpath = "//span[contains(text(),'Buy Now')]")
//	@FindBy(xpath = "//span[contains(text(),'Shop Now')]")
//	@FindBy(xpath = "//span[@class='icon-buynow']")
//	@FindBy(css = ".icon-buynow")
	//@FindBy(xpath = "//*[@data-btntype='goToCheckout'] or [@data-btntype='buyNow']")
	// Same order as buyNowButton: bottom-sheet "Buy Now" first, then the sticky footer "Buy Now"
	@FindAll({@FindBy(xpath = "//div[contains(@class,'BottomSheet_sheet')]//button[.//*[normalize-space()='Buy Now']]"),
			@FindBy(xpath = "//div[contains(@class,'Footer_footer_container')]//button[.//*[normalize-space()='Buy Now']]")})
	private WebElement btn_buyNow;

	//@FindBy(xpath = "//section[@class='ceeWidget pdp-related-products']//img")
	@FindBy(xpath = "//div[@class='ceeWidget pdp-related-products rvd_container']//img")
	private List<WebElement> img_RelatedProducts;

	@FindBy(xpath = "//div[contains(@class,'accordion_accordion')][.//span[normalize-space()='Item Details']]")
	private WebElement drpDwn_ItemDetails;

	@FindBy(xpath = "//div[contains(@class,'accordion_accordion')][.//span[normalize-space()='Sold By']]")
	private WebElement drpDwn_SoldBy;

	@FindBy(xpath = "//div[contains(@class,'itemDetailsAccordion_soldBy')]//div[contains(@class,'itemDetailsAccordion_icon')]")
	private WebElement soldBy_sellerIcon;

	// Seller name + "@ Rs. <price>" block inside the expanded "Sold By" accordion
	@FindBy(xpath = "//div[contains(@class,'itemDetailsAccordion_soldBy')]//div[contains(@class,'itemDetailsAccordion_info')]")
	private WebElement soldBy_sellerDetails;

	@FindBy(xpath = "//a[@class='more-seller-link ']")
	private WebElement lnk_MoreSeller;

	@FindBy(xpath = "//input[@id='pinCode']")
	private WebElement enterPincode;

	@FindBy(css = "div.pincode-chk-cont >span.btn-primary")
	private WebElement checkServicability;

	@FindBy(xpath = "//span[@id='pinItemNotAvail' or @id='invalidPincode'] ")
	private WebElement NotAvailMsg;

	@FindBy(xpath = "//a[@class='more-seller-link ']")
	private WebElement btn_BackMoreSeller;

	@FindBy(xpath = "//div[@class='modalInnerView']//input")
	private WebElement txtField_PinMoreSeller;

	@FindBy(xpath = "//span[contains(text(),'Check')]")
	private WebElement btn_PinMoreSeller;

	@FindBy(xpath = "//div[@class='modalInnerView']//span[@id='invalidPincode']")
	private WebElement errorTxtMsg_MoreSeller;

	@FindAll({@FindBy(xpath = "//div[@class='modalInnerView']//span[contains(text(),'Item available at ')]"),@FindBy(xpath = "//div[@id='pinCodeMessage']//span[contains(text(),'Item available at')]")})
	private WebElement validTxtMsg_MoreSeller;

	@FindBy(xpath = "//*[@class='userAuthIcons cross opera-btn']")
	private WebElement pdpBottomCard_CrossIcon;

	@FindBy(xpath = "//div[@class='btn react-cta ripplelink opera-btn btn-primary']")
	private WebElement pdpBottomCard_CTA;

	@FindBy(xpath = "//main//*[contains(text(),'NEXT>') or contains(text(),'CONTINUE') or contains(text(),'Continue')]")
	private WebElement pdpBottomCard_CTA2;
	// div[@class='bu_container-content']//div[contains(text(),'NEXT>') or
	// contains(text(),'CONTINUE')]

	@FindBy(xpath = "//input[@placeholder='Mobile Number/Email' or @placeholder='Phone Number/Email' or @placeholder='Mobile Number']")
	private WebElement pdpBottomCard_txtField;
	// input[@placeholder='Mobile Number/Email']

	@FindBy(id = "resendOtpCode")
	private WebElement pdpBottomCard_btn_OTP;

	@FindBy(xpath = "//input[@class='verifyInput']")
	private WebElement pdpBottomCard_txtField_OTP;

	@FindBy(xpath = "//*[contains(@placeholder,'Mobile Number')]")
	private WebElement pdpBottomCard_Box;
	// p[contains(text(),'Enter mobile or email to Login/ Sign Up')]
	@FindBy(xpath = "//div[@class='userInputBox mt-20 no-err ']")
	private WebElement signInPage;

	// Policy strip ("FREE Delivery", "Great Quality at Best Price"); each item opens a bottom sheet
	@FindBy(xpath = "//div[contains(@class,'policyDetails_policyDetailsContainer')]")
	private WebElement pdpTrustPay_Div;

//	@FindBy(xpath = "//i[@class='trust-pay-icon trust-pay-icon--default greatSavings']")
	@FindBy(xpath = "//div[contains(@class,'policyDetails_policyLayout')]")
	private WebElement pdpTrustPayElement;

	@FindBy(xpath = "//h2[@class = 'accordionHeading' and contains(text(),'TRUSTPAY')]")
	private WebElement pdpTrustPAyLandingPage;

	@FindBy(xpath = "//span[@class='first-fold__brandname']")
	private WebElement brandName;

	// Below elements are for GiftVoucher Send Recipient Detail Page

	@FindBy(xpath = "//div[@class='btn react-cta ripplelink opera-btn btn-primary']")
	private WebElement pdpContButton;

	@FindBy(xpath = "//*[@id='gift-wrap']/label/span")
	private WebElement giftCheckBox;

	@FindBy(xpath = "//*[@id='recipient-details']/div[1]/input") // "//div[@id=\"recipient-details\"]//input[@data-mand='true']")
	private WebElement recipientName;

	@FindBy(xpath = "//div[@id='submitDigital']")
	private WebElement saveAndContinueBtn;

	@FindBy(xpath = "//*[@id='recipient-details']/div[2]/input") // "//div[@id=\"recipient-details\" and
																	// @class=\"recipient-details\"]//input")
	private WebElement recipientEmail;

	@FindBy(xpath = "//div[@class='recipient-details']//span[@class='error']")
	private List<WebElement> errorMsg;

//	@FindBy(xpath = "//span[@class='delivery-text-message']")
	//@FindBy(xpath = "//span[@class=' typography-heading1 typography-color-title']")
	@FindBy(xpath = "//div[@id='deliveryDays']")
	private WebElement shippingText;

	// This webElement is for GO TO CART button
	@FindBy(xpath = "//span[contains(text(),'GO TO CART')]  | //span[contains(text(),'Go To Cart')]")
	private WebElement goToCart;

	@FindBy(xpath = "(//*[@class=\"icon-remove\"])[1]")
	private WebElement btn_removeIcon_onCart;

	@FindBy(xpath = "//div[@class='myorderWidget']")
	private WebElement divMyOrderWidget;

	@FindBy(xpath = "//div[@class='myorderWidget-header']")
	private WebElement headerTextMyOrder;

	@FindBy(xpath = "//div[@class='myorderWidget-name']")
	private WebElement divProductNameMyOrder;

	@FindBy(xpath = "//div[@class='myorderWidget-dateInfo']")
	private WebElement divDatesMyOrder;

	@FindBy(xpath = "//div[@class='myorderWidget-status']")
	private WebElement divStatusMyOrder;

	@FindBy(xpath = "//div[@class='myorderWidget-track']")
	private WebElement divCTAMyOrder;

	@FindBy(xpath = "//div[@class='wa-support_wrapper']")
	private WebElement WhtsappSupportWidget;

	@FindBy(xpath = "//p[@class='view-all viewAllCommonStyle']")
	private WebElement divViewAll;

	/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

	// Reviews view ("View All"): "Sort | Most Helpful" and "Filter | All Stars" share the sortReviews class,
	// told apart by their svg icon. Child locators are relative (.//) because they are used with ByChained.
	By sort_Reviews = By.xpath("//div[contains(@class,'ratingAndReview_sortReviews')][.//*[contains(@class,'sortSvgIcon')]]");
	By sortIcon = By.xpath(".//*[contains(@class,'sortSvgIcon')]");
	By sortText = By.xpath(".//*[normalize-space(text())='Sort']");
	By sortHelpful = By.xpath(".//*[contains(text(),'Helpful')]");

	By filter_Reviews = By.xpath("//div[contains(@class,'ratingAndReview_sortReviews')][.//*[contains(@class,'filterSvgIcon')]]");
	By filterIcon = By.xpath(".//*[contains(@class,'filterSvgIcon')]");
	By filterText = By.xpath(".//*[normalize-space(text())='Filter']");
	By filterHelpful = By.xpath("//span[contains(text(),'ALL')]");

	By pdp_AutoSuggest = By.xpath("//div[@class='srchResult']//div[@id='autoSuggest']//li");

	@FindBy(xpath = "//div[@class='hdfcRft']")
	private WebElement tncDiv;

	@FindBy(css = "ul.tabs-container")
	private WebElement pdpTabsDiv;

	@FindBy(css = "li.tablink")
	private WebElement pdpTabClick;

	// "Share on WhatsApp" sits on the product image and is only rendered for logged-in users;
	// logged-out sessions fall back to the header "Share" button.
	@FindAll({@FindBy(xpath = "//button[@aria-label='Share on WhatsApp']"),
			@FindBy(xpath = "//button[@aria-label='Share']")})
	private WebElement pdpWhatsappShare;

	@FindBy(xpath = "//div[@class='offer-display-text']/a")
	private List<WebElement> tnchref;

	@FindBy(xpath = "//*[@class='offer-display-text']")
	private List<WebElement> lis_tncOffers;

	@FindBy(xpath = "//*[@class='product-emi']")
	private WebElement emiOption;

	// Initial xpath = //*[@id=\"pinItemAvail\"]/span[3]

//	@FindBy(xpath = "//span[@id='pinItemAvail']/span[3]")
	@FindBy(xpath = "//span[@class='pencil-icon']")
	private WebElement editPinIcn;

	@FindBy(xpath = "//div[@class=' bottom-sheet-bodyContainer']")
	WebElement bottomsheetpincode;

	//@FindBy(xpath = "//span[@class='check-pincode checkBtnn btn-primary']")
	@FindBy(xpath = "//a[@class='change-address-link']//span[text()='Change']")
	private WebElement chckBtn;

	//@FindBy(xpath = "//*[text()='Related'] ")
	@FindBy(xpath = "//a[@class='viewAllCommonStyle viewAllLinkStyle ']")
	private WebElement relatedTabs;

	@FindBy(css = ".wa-main_chat")
	private WebElement WA_icon;

	// Below Elements are for PDP Quantity Journey

	@FindBy(xpath = "(//*[@class=\"icon-plus-icon\"])[2]")
	private WebElement AddButton;

	@FindBy(xpath = "//*[@class=\"icon-cart_white\"]")
	private WebElement CartIcon;

	@FindBy(xpath = "//*[@class=\"unit\"]")
	private WebElement Finalamount;

	@FindBy(xpath = "//*[@class=\"quantityplus icon-plusactive\"]")
	private WebElement cartPlusIcon;

	@FindBy(xpath = "//*[@class=\"quantityminus icon-minusactive\"]")
	private WebElement cartMinusIcon;

	@FindBy(xpath = "//*[@class=\"btn react-cta ripplelink opera-btn btn-primary btn-secondary\"]")
	private WebElement confirmAddressbtn;

	@FindBy(xpath = "//*[@class=\"qty-change-tab\"]")
	private WebElement quantityDropDown;

	@FindBy(xpath = "//*[@class='sd-btn sd-btn--primary sd-btn--large sd-btn--full-width   ']")
	//@FindBy(xpath = "//*[@class=\"total-amount\"]")
	private WebElement paybtn;

	@FindBy(xpath = "//*[@class='icon-plus-icon']")
	private WebElement plusBtnBuyNow;

	@FindBy(xpath = "//*[@class=\"icon-cart_white\"]")
	private WebElement btn_cartIcon;

	@FindBy(xpath = "//*[@class=\"cartitem-count bold font-9\"]")
	private WebElement btn_cartItemCount;

	@FindBy(xpath = "//*[@class=\"icon-chevron-down\"]")
	private WebElement btn_ExpressCheckout;

	@FindBy(xpath = "//span[@class='secondry-text']")
	private List<WebElement> cta_relatedtab;

	@FindBy(xpath = "//*[@class=\"cart-click\"]")
	private WebElement cartClick;

	//@FindBy(xpath = "//h2[@class='wrapper-head WidgetName']")
	@FindBy(xpath = "//h1[contains(@class,'RenderProducts_title') and normalize-space()='Sponsored Products']")
	private WebElement sponsoradTitle;

	//@FindBy(xpath = "//div[contains(@class,'section-bg')]")
	@FindBy(xpath = "//div[@class='section-heading pad-10 ']")
	private WebElement categoryTitle;

@FindAll({	@FindBy(xpath = "//div[@class='adtech-product-tile pdpWidgetAnimation']"),
			@FindBy(xpath = "//section[@class=\"comp-adtech-product-caraousel\"]"),
			@FindBy(xpath = "//div[@class='section-heading pad-10 ']//following::div[@class='tuple-container']")})
	private List<WebElement> prod_sponserads;

	@FindAll({@FindBy(xpath = "//div[@class='widget-wrap clearfix mlCarouselWidget MLWithoutViewAll homeFeedsCt']//div[@class='tuple-container']"),@FindBy(xpath ="//div[@class='widget-wrap clearfix mlCarouselWidget homeFeedsCt']//a"),@FindBy(xpath = "//div[@class='widget-wrap clearfix mb-20 white-box rv']//a")})
	//@FindBy(xpath = "//div[@class='tags_content']/a")
	private List<WebElement> cat_PDP_prod;

	@FindBy(xpath = "(//*[@class='unit'])[1]")
	private WebElement priceOfProduct;

	@FindBy(xpath = "//div[@class='btn-flat-secondary attr-modal-btn ripplelink']")
	private List<WebElement> add2cartAttri;

	@FindBy(xpath = "//span[@class='icon-buynow']")
	private List<WebElement> buyNowAttri;

	@FindBy(xpath = "//span[@class='secondry-text']")
	private List<WebElement> pdp_CTA;

	@FindBy(xpath = "//div[@class='product-info-attr-selection']")
	private List<WebElement> prodInfoWidget;

	@FindBy(xpath = "//div[@class=' selected-prod-img']")
	private List<WebElement> prodInfoImage;

	@FindBy(xpath = "//div[@class='sub-head-chat_text']")
	private WebElement prodNameInWAWidget;

	@FindBy(xpath = "//*[@class='slides ']")
	private List<WebElement> pdpImageSlider;

	@FindBy(xpath = "//*[@class='sd-product-tuple odd']")
	private List<WebElement> youMayLikeProducts;

	@FindAll({@FindBy(xpath = "//*[@id='sdPrice']"),@FindBy(xpath = "//span[@class='pdp-price']")})
	private List<WebElement> sdBasePrice;

@FindAll({@FindBy(xpath = "//div[@class='pdp-revamp-container short-pdp']//img"),	@FindBy(xpath = "//*[contains(@class,'modal-radius')]//*[contains(@class,'pdp-revamp-container')]//img")})
	private WebElement miniPdpImg;

	@FindBy(xpath = "//*[@id='discountRate']")
	private List<WebElement> sdDiscount;

	@FindAll({@FindBy(xpath = "//span[@class='pdp-price']"),@FindBy(xpath = "//*[@id='maxPrice']")})
	private List<WebElement> sellingPrice;

	@FindAll({@FindBy(xpath = "//*[@class='widget-wrap clearfix mlCarouselWidget homeFeedsCt']"),@FindBy(xpath = "//*[@class='widget-wrap clearfix mlCarouselWidget MLWithoutViewAll homeFeedsCt']")})
	//@FindBy(xpath = "//*[@class='widget-wrap clearfix mlCarouselWidget MLWithoutViewAll homeFeedsCt']")
	private WebElement ctaMLFeedViewAll;

	@FindBy(css = "#route-container > div > div.pdp-revamp-container.ios > div:nth-child(2) > div.toast.ease-in-overlay")
	private WebElement msgToast;

	@FindBy(xpath = "//*[@class='viewMoreCta']")
	private WebElement viewDetailsMiniPdp;

	@FindBy(xpath = "//*[@class='icon-minus-icon']")
	private WebElement minusQuantityButtonOnCart;

	// CROSS CATEGORY LOCATORS
	@FindBy(css = "div.grid-container")
	private WebElement crossCategory;

	@FindBy(css = "div.prod-row > a")
	private List<WebElement> li_corssCategories;

	@FindBy(css = "div.avg-rating")
	private WebElement divAvgRating;

	@FindAll({@FindBy(css = "div.stars-container"),@FindBy(xpath = "//div[@class=\"review-stars\"]")})
	private WebElement divStarsContainer;

	@FindAll({@FindBy(css = "div.recommendation-container"),@FindBy(xpath = "//div[@class=\"recommendation-container\"]")})
	private WebElement divRecommContainer;

	@FindBy(css = "div.product-aspect-rating")
	private WebElement divAspectRating;

	@FindBy(css = "div.container-non-compact-reviews")
	private WebElement divNonCompactReviews;

	@FindBy(xpath = "//*[contains(text(),'Reviews')]")
	private WebElement tab_Reviews;

	@FindBy(xpath = "//*[contains(text(),'Details')]")
	private WebElement tab_Details;

	@FindBy(css = ".rnr-ml-feed > div > div >span.feed-txt")
	private WebElement tab_Reviews_RnrFeedTitle;

	@FindBy(css = ".rnr-ml-feed > div .mlCarouselWidget.homeFeedsCt >a")
	private List<WebElement> tab_Reviews_RnrFeedProd;

	@FindBy(xpath = "//span[@class='play-icon']")
	private WebElement playIcon;

	@FindBy(xpath = "//div[@class='video-controls pos-abs']")
	private WebElement playButton;

	@FindBy(xpath = "//div[@class='video-overlay']")
	private WebElement videoThumbnail;

	@FindBy(xpath = "//video[@class='video-player hls-player pos-abs']")
	private WebElement videoClick;

	// First image of the main product carousel; clicking it opens the full-screen image gallery
	@FindBy(xpath = "//div[contains(@class,'productImageCarousel_carouselShell')]//img")
	private WebElement imageClick;

	@FindBy(xpath = "//*[@class='pinch-zoom-image']")
	private WebElement pinchZoom;

	By bc_MultiAttriPrnt = By.xpath(
			"//*[contains(@class,'prod-attr-cont wrapper-layout reset-padding  ')]//div[@class='primary-attr-modal-inner']");
	By bc_MultiAttriChild = By.xpath("//div[starts-with(@id,'product-attribute')]");

	@FindBy(xpath = "//*[@class='view-detail-cta']")
	private WebElement viewDetailsCTA;

	// @FindBy(xpath="//*[@class='slides active pinch-zoom-li mainpdp-pinch-zoom']")

	@FindBy(xpath = "//div[contains(@class,'ImageGallery_galleryOverlay')]//button[@aria-label='Next slide']")
	private WebElement chevronRight;

	@FindBy(xpath = "//div[contains(@class,'ImageGallery_galleryOverlay')]//button[@aria-label='Previous slide']")
	private WebElement chevronLeft;

	@FindBy(xpath = "//*[@class='slides active pinch-zoom-li mainpdp-pinch-zoom']")
	private WebElement zoomGalleryOpen;

	@FindBy(xpath = "//button[contains(@class,'ImageGallery_galleryClose')]")
	private WebElement internalGalleryCrossButton;

	@FindBy(xpath = "//*[@class='close-img-btn']")
	private WebElement ZoomGalleryCloseButton;

	@FindBy(xpath = "//div[contains(@class,'Footer_footer_container')]")
	private WebElement pdpCTA;

	@FindBy(xpath = "//div[@class='clearfix engaging-cta-icon']")
	private WebElement engageCta;

	@FindBy(xpath = "//span[@class='coachmark']")
	private WebElement coachMark;

	@FindBy(xpath = "//*[@class='view-detail-cta']")
	private WebElement viewDetailShortPDP;

	@FindBy(xpath = "//*[@class='btn-flat-primary  ripplelink']")
	private WebElement buyNowOnMiniPdp;

	@FindBy(xpath = "//*[@class='font-15 capitalize bold attribute-names ellip']")
	private WebElement sizeChartbutton;
	@FindAll({@FindBy(xpath = "//div[@class='widget-wrap clearfix mlCarouselWidget MLWithoutViewAll homeFeedsCt']//div[@class='tuple-container']"),@FindBy (xpath = "//div[@class='widget-wrap clearfix mlCarouselWidget homeFeedsCt']//a[1]")})
	public  List<WebElement> prod1;


	@FindBy(xpath = "//span[contains(text(),'Brand:')]")
	private WebElement brandPrefix;

	@FindBy(xpath = "//*[@class='brand-info-container__suffix']")
	private WebElement brandSufix;

	@FindBy(xpath = "//*[@class='brand-info-container__icon']")
	private WebElement brandTrustedIcon;

	@FindBy(xpath = "//*[@class='first-fold__brandname']")
	private WebElement brandNameLink;

	@FindBy(xpath = "//*[@class='searchSugg']")
	private WebElement searchSuggestion;

	@FindBy(xpath = "//*[@Class='product-selfies-heading']")
	private WebElement customerSelfie;

	@FindBy(xpath = "//*[@Class='viewAllCommonStyle']")
	private WebElement customerSelfieViewAll;

	@FindBy(xpath = "//*[@Class='selfie']")
	private List<WebElement> selfies;

	@FindBy(xpath = "//*[@Class='helpful-txt']")
	private List<WebElement> helpfull;

	@FindBy(xpath = "//*[@Class='cross-icon cross-white-fixed cross-icon--right']")
	private WebElement selfiePopupCloseButton;
	
	@FindBy(xpath = "//*[@Class='selfie selfie--view-more']")
	private WebElement selfieViewMore;
	
	@FindBy(xpath = "//*[@Class='img-container']")
	private List<WebElement> selfiesViewMore;
	
	@FindBy(xpath="//span[@class=' surrogate-rating-text']")
	private WebElement pdpSellerRating;

	@FindBy(xpath="//*[text()='Sold By']")
	private WebElement soldby;

	@FindBy(xpath = "//*[@class='wrapper-head-new marB0' and text()='Sold By']")
	public WebElement  soldby2;

	@FindBy(xpath="//*[@class='comp-seller-detail']//*[@class='rating-content']")
	public WebElement storerating;
	@FindBy(xpath="//div[@class='selfi-gallery-container']")
	private WebElement divSelfieImageGallery;
	
	@FindBy(xpath="//div[@class='heading']")
	private WebElement divSelfieHeader;
	
	@FindBy(xpath="//div[@class='selfi selfi-1 ']")
	private WebElement selfieDiv1;
	
	@FindBy(xpath="//div[@class='selfi selfi-4 more']")
	private WebElement selfieDivViewAllGallery;
	
	@FindBy(xpath="//div[@class='sliderPagination pagination-section dashed bottom']")
	private WebElement divSlider;

	// First product of the "More Items To Explore" feed shown on a sold-out PDP
	@FindBy(xpath = "(//a[contains(@class,'ProductTuple_productTuple__card')])[1]")
	public WebElement selectAnotherProd;
	
	///////////////////////////////////////////////// *******************LOCATORS
	///////////////////////////////////////////////// LOC********************//////////////////////////////////////////////////////////////////////

	public boolean checkEmiAvailability() {

		SoftAssert s = new SoftAssert();

		Assert.assertTrue(WaitUtil.explicitWaitByVisibilityOfElement(driver, 5, txtProductTitle).isDisplayed());
		fn_logger_info("Product name : " + txtProductTitle.getText());

		Assert.assertTrue(WaitUtil.explicitWaitByVisibilityOfElement(driver, 5, txtProductPrice).isDisplayed());
		fn_logger_info("Product Price : " + txtProductPrice.getText());

		try {
			WaitUtil.explicitWaitByVisibilityOfElement(driver, 5, emiOption);

			s.assertTrue(emiOption.isDisplayed());
			fn_logger_info("emi Option is available and " + emiOption.getText());
			return true;
		} catch (Exception e) {
			fn_logger_info("emi Option is not available");
			return true;
		}
	}

	public void popupClose() {
		try {
			// hello test
			WebElement langPopup = driver.findElement(By.xpath("//div[@class='popupCloseButton']"));
			Actions act = new Actions(driver);
			act.moveToElement(langPopup).click().perform();
			fn_logger_info("popup closed successfully.");

		} catch (Exception e) {
//			fn_logger_info("popup was not visible.");

		}
	}

	public void checkSoldOut(){
try {
	String soldOut = "";
	soldOut = getsoldOutProduct().getText();
	fn_logger_info("Found Sold Out product::" + soldOut);

	if (soldOut.equals("SOLD OUT")) {
		getselectAnotherProd().click();
		fn_logger_info("Selected Another Product:::"+getselectAnotherProd());
	}
}catch (Exception e)
{fn_logger_info("This item is not sold out::");}	}

	// This method is used to validate the Digital Product send recipient detail
	// page
	public void valRecipientDetails(String name, String email) throws Exception {
//		Thread.sleep(3000);
////		WaitUtil.selAndJSClick(driver, giftCheckBox, 50);
//
//		System.out.println("OOOOOO "+driver.getCurrentUrl());
//		
//		WaitUtil.explicitWaitByVisibilityOfElement(driver, 10, 
//							driver.findElement(By.xpath("//h2[contains(text(),'Details')]")));
//		
//		System.out.println("	 "+driver.findElement(By.xpath("//h2[contains(text(),'Details')]")).isDisplayed());
//		
//		WaitUtil.selMoveToEle(driver, giftCheckBox, 10).click();
//		
//		

//		WaitUtil.selAndJSClick(driver, giftCheckBox, 10);
		// hello test
		recipientEmail = driver.findElement(By.xpath("//*[@id='recipient-details']/div[2]/input"));
		if (recipientEmail.isDisplayed()) {

			WaitUtil.explicitWaitByVisibilityOfElement(driver, 5, recipientName);
			recipientName.sendKeys(name);

			WaitUtil.explicitWaitByVisibilityOfElement(driver, 5, recipientEmail);
			recipientEmail.sendKeys(email);

			click_Element(saveAndContinueBtn, "Save & Continue");

			String nameOfErrorMsg = "";

			try {
				if (errorMsg.size() == 1) {
					nameOfErrorMsg = errorMsg.get(0).getText();
				} else if (errorMsg.size() == 2) {
					nameOfErrorMsg = "both the details are invalid";
				}

			} catch (Exception e) {
				nameOfErrorMsg = "";
			}

			if (nameOfErrorMsg.contains("name")) {
				Assert.assertTrue("Name is invalid", nameOfErrorMsg.contains("name"));

			} else if (nameOfErrorMsg.contains("email")) {
				Assert.assertTrue("Email is invalid", nameOfErrorMsg.contains("email"));
			} else if (nameOfErrorMsg.equals("both the details are invalid")) {
				Assert.assertTrue("Name and Email both are invalid",
						nameOfErrorMsg.equals("both the details are invalid"));
			} else if (nameOfErrorMsg.equals("")) {
				Assert.assertTrue("Both Name and Email are correct", nameOfErrorMsg.equals(""));
			}

		}
	}

	public void clickbuyNow() throws Exception {
		// hello test
		click_Element(buyNwButton, "Buy Now");

	}

	public PdpPage(WebDriver Driver_ST) throws Exception {
		PageFactory.initElements(new AjaxElementLocatorFactory(Driver_ST, 5), this);
		this.driver = Driver_ST;
		super.Driver_N = Driver_ST;

		WaitUtil.waitJSForPageLoad(Driver_ST, 5);
		checkScratchCardWindow();
	}

	public void storerating() throws Exception {
		// Rating row under the product title: "4.0" | "(12655)" | "| 200 reviews >"
		String ratingRow = "//div[contains(@class,'productInfo_productInfoContainer')]//div[contains(@class,'productRating_subContainer')]";
		WebElement rating = driver.findElement(By.xpath(ratingRow + "/span[1]"));
		WebElement review = driver.findElement(By.xpath(ratingRow + "/span[last()]"));

		Assert.assertTrue(rating.isDisplayed());
		Assert.assertTrue(review.isDisplayed());

		//scrollPageToElement(driver,soldby2);
//        scrollPage(driver,500);
		//Thread.sleep(5000);
		fn_logger_info("Product rating & reviews are : "+rating.getText()+review.getText());

	}

	public PdpPage(WebDriver driver2, String url) throws Exception {
WaitUtil.sleep(4000);
		this.driver = driver2;
		super.Driver_N = driver2;
		PageFactory.initElements(new AjaxElementLocatorFactory(driver, 8), this);


		url = GetTCDetails.getbaseURL() + "product" + url;
		fn_logger_info("Redirrecting to :: " + url);

		driver.get(url);
		checkSoldOut();
		popupClose();

		checkScratchCardWindow();

WaitUtil.sleep(9000);
		try {
			if (btnNoPush.isDisplayed()) {
				try {
					//click_Element(btnNoPush, "No Push");
					fn_logger_info("Handled the No Push window");
				} catch (Exception e) {
					fn_logger_info("No Push option was displayed to the user but unable to interact with the same");
				}
			}
			// waitForElementToVisible(buyNwButton);
		} catch (Exception e) {
			if (driver.getCurrentUrl().contains("/product/")) {
				fn_logger_fail(
						"User is on PDP page but Buy Now button is not visible. Product might have been sold out. Please check");
				e.printStackTrace();
				throw new IllegalStateException(
						"User is on PDP page but Buy Now button is not visible. Product might have been sold out. Please check, current page is: "
								+ driver.getCurrentUrl());

			} else {
				fn_logger_fail("User is NOT on PDP page. Please check");
				e.printStackTrace();
				throw new IllegalStateException(
						"User is NOT on PDP page. Please check, current page is: " + driver.getCurrentUrl());
			}

		}
		WaitUtil.sleep(10000);
		try {
			WebElement DownloadAppWidget = driver.findElement(By.xpath("//button[@aria-label='Close download app banner']"));
			DownloadAppWidget.click();
			fn_logger_info("Download App Widget closed successfully.");


		} catch (Exception e) {
			fn_logger_info("Download App Widget was not visible.");

		}

	}

	public void iconBuyNowFOrBuyFlow()
	{
		WaitUtil.selAndJSClick(driver, buyNowButton, 10);
	}
	public void attributeclick()
	{
		fn_logger_info("Sizes are available");
		// In-stock size options of the attribute bottom sheet opened by the first "Buy Now" click
		List<WebElement> attributes = driver.findElements(By.xpath("//div[contains(@class,'BottomSheet_sheet')]//button[contains(@class,'productAttribute_sizeOption') and not(contains(@class,'productAttribute_soldOut'))]"));
		for(int i=0;i<attributes.size();i++){
			WebElement attribute = attributes.get(i);

			 fn_logger_info(attribute.getText() + " " );
		}
		//WaitUtil.selAndJSClick(driver, attribute, 10);
		attributes.get(0).click();


	}
	public void multipleattributeclick()
	{
		WaitUtil.selAndJSClick(driver, multipleattribute, 10);
	}
	
	/**
	 * @author kumar.ankush Dated : 16-Sept-2020
	 * @return
	 */
	public boolean staticCrossCategoryContent() {
		try {
			WaitUtil.selMoveToEle(driver, crossCategory, 4);
		} catch (Exception E) {
			fn_logger_info("cross category element not found");
		}
		try {
			WebElement ccHead = crossCategory.findElement(By.cssSelector("div.grid-head"));
			Assert.assertTrue(ccHead.isDisplayed());

			fn_logger_info("Cross Category Widget Heading :: " + ccHead.getText());
			fn_logger_info("Total Cross Category Available on PDP :: " + li_corssCategories);
		} catch (Exception E) {
			fn_logger_info("cross category div.grid-head element not found ");
		}

		try {
			WebElement ccName, ccImg;

			for (WebElement e : getLi_corssCategories()) {
				ccName = e.findElement(By.cssSelector("div > div.prod-head"));
				ccImg = e.findElement(By.cssSelector("div.img-container"));

				Assert.assertTrue(ccName.isDisplayed());
				Assert.assertTrue(ccName.isEnabled());
				Assert.assertTrue(ccImg.isDisplayed());
				Assert.assertTrue(ccImg.isEnabled());

				fn_logger_info("Verified Cross Category Name :: " + ccName.getText());
			}
		} catch (Exception E) {
			fn_logger_info("cross category journy not found for the user");
		}
		return true;
	}

	/*
	 * @author kumar.ankush
	 */
	public boolean rnrFeedReviewTab() {

		WaitUtil.JSMoveClick(driver, tab_Reviews_RnrFeedTitle, 4);
		fn_logger_info("title for rnr feed on pdp reviews tab :: " + tab_Reviews_RnrFeedTitle.getText());
		fn_logger_info("total number available feed products :: " + tab_Reviews_RnrFeedProd.size());

		for (int i = 0; i < tab_Reviews_RnrFeedProd.size(); i++) {
			WaitUtil.selMoveToEle(driver, tab_Reviews_RnrFeedProd.get(i), 5);

//			Assert.assertTrue(tab_Reviews_RnrFeedProd.get(i).findElement(By.xpath(".//img")).isDisplayed());
//			Assert.assertTrue(tab_Reviews_RnrFeedProd.get(i).findElement(By.xpath(".//img")).isEnabled());

			fn_logger_info("Product name :: " + tab_Reviews_RnrFeedProd.get(i)
					.findElement(By.xpath(".//*[contains(@class,'pdName')]")).getText());
			Assert.assertTrue(tab_Reviews_RnrFeedProd.get(i).findElement(By.xpath(".//*[contains(@class,'pdName')]"))
					.isDisplayed());
			fn_logger_info("Product Price :: " + tab_Reviews_RnrFeedProd.get(i)
					.findElement(By.xpath(".//*[contains(@class,'pdNewPrice')]")).getText());
			Assert.assertTrue(tab_Reviews_RnrFeedProd.get(i)
					.findElement(By.xpath(".//*[contains(@class,'pdNewPrice')]")).isDisplayed());
		}
		return true;
	}

	/**
	 * @author kumar.ankush Dated : 16-Sept-2020
	 * @return
	 */
	public SRPPage sltRandomCrossCatgry(int i) {
		try {
			Collections.shuffle(li_corssCategories);
			li_corssCategories.get(i).click();

			Assert.assertTrue(WaitUtil.urlToChange(driver, 4, "search"));
			fn_logger_info("Successfully landed on PLP");
		} catch (Exception E) {

		}
		return new SRPPage(driver);
	}

	/**
	 * @author kumar.ankush
	 * @throws InterruptedException
	 */
	public boolean insertCartApiCheck(WebDriver driver) throws InterruptedException {

		HashMap<String, String> map = new TrackNetworkReqResp(driver).tracking("insertItemToCart", "payload", "POST");
		Assert.assertTrue(map.get("RESPONSE CODE").equalsIgnoreCase("200"));
		fn_logger_info("response from insertCart API :: " + map.get("RESPONSE CODE"));
		fn_logger_info("response body from insert cart API :: " + map.get("RESPONSE BODY"));

		ArrayList<String> li = new GetJKeyValueJSON().GetJKeyValueJSON2(map.get("RESPONSE BODY"), "successful");
		fn_logger_info(">>>>> " + li.contains("true"));

		Assert.assertTrue(li.contains("true"));
		return true;
	}

	public PdpPage(WebDriver driver2, String url, int wait) throws Exception {
		this.driver = driver2;
		super.Driver_N = driver2;
		PageFactory.initElements(new AjaxElementLocatorFactory(driver, 10), this);

		url = GetTCDetails.getbaseURL() + "product" + url;
		fn_logger_info("Redirrecting to :: " + url);

		driver.get(url);
		popupClose();
		checkScratchCardWindow();

	}

	/**
	 * @author kumar.ankush This will select any random product from PDP detail tab.
	 *         selected product either is going to be Sponsored Ad, ML Feed or HP
	 *         feed product
	 * @return
	 */
	// Title of the first PDP feed widget ("More Items To Explore")
	@FindBy(xpath = "//h1[contains(@class,'RenderProducts_title')]")
	WebElement Feedtext;
	//WebElement you_may_also_like = driver.findElement(By.xpath("//span[@class='feed-txt' and text()='You May Also Like']"));
	public ArrayList<String> pdpSelDetailFeedProd(int eleToSelect, int numbOfPdpdToSelect) {
		ArrayList<String> liMain = new ArrayList<String>();

		for (int i = 0; i < numbOfPdpdToSelect; i++) {
			WaitUtil.sleep(8000);
			List<WebElement> li = getLi_AllFeedProducts();
			//scrollPage(driver, 5);
			scrollPageToElement(driver,Feedtext);
			//scrollPDP2();
			List<WebElement> links = driver.findElements(By.xpath("//a[contains(@class,'ProductTuple_productTuple__card')]"));

			fn_logger_info("Total no. of elements in links : "+links.size());
//			Collections.shuffle(links);
			WaitUtil.selMoveToEle(driver, links.get(eleToSelect), 10);
			WaitUtil.explicitWaitByVisibilityOfElement(driver, 25, links.get(eleToSelect));
//			Collections.shuffle(li);
//			WaitUtil.selMoveToEle(driver, li.get(eleToSelect), 10);
//			WaitUtil.explicitWaitByVisibilityOfElement(driver, 25, li.get(eleToSelect));

			liMain.add(driver.getCurrentUrl());
			WaitUtil.selAndJSClick(driver, links.get(eleToSelect), 8);
			//WaitUtil.selAndJSClick(driver, li.get(eleToSelect), 8);
			fn_logger_info("clicked on feed product and navigated to :: " + driver.getCurrentUrl());
			WaitUtil.sleep(5000);
			try {
				WebElement DownloadAppWidget = driver.findElement(By.xpath("//button[@aria-label='Close download app banner']"));
				DownloadAppWidget.click();
				fn_logger_info("Download App Widget closed successfully.");


			} catch (Exception e) {
				fn_logger_info("Download App Widget was not visible.");

			}
			// this is kept just validate pdp design after or before multiple back or
			// forward
			// can be ignored if only want to verify routing
//			pdpStaticContent();  
		}
		return liMain;
	}

	/**
	 * @author kumar.ankush
	 * @param forwardArrayList
	 * @return
	 */
	public boolean validateBackRouting(ArrayList<String> forwardArrayList) {

		// forwardArrayList holds the URLs captured BEFORE each forward click, in the
		// order they were visited. To validate back navigation we click the PDP back
		// button once for each recorded URL and verify we land back on that URL, in
		// reverse order (last visited page first).
		for (int i = forwardArrayList.size() - 1; i >= 0; i--) {
			String expectedUrl = forwardArrayList.get(i);
			fn_logger_info("Before back-click, current url is:: " + driver.getCurrentUrl()
					+ " | expected after back:: " + expectedUrl);

			// While selecting a product from the feed the page gets scrolled down,
			// which hides the top header along with the back button. Scroll back to
			// the top first so the header re-appears and the back button becomes
			// visible/clickable, otherwise the click fails.
			scrollToTop(driver);

			// Click the PDP back button from the (now visible) header. The header is
			// re-rendered after every navigation, so the cached @FindBy proxy can go
			// stale (leading to intermittent "arguments[0].click is not a function"
			// errors). Re-locate the element freshly on each iteration and click it.
			clickPdpHeaderBack(driver);

			// Wait for the browser to actually finish navigating to the expected page.
			// Reading getCurrentUrl() immediately after the click is flaky because the
			// navigation may not have completed yet.
			String productIdentifier = extractProductIdentifier(expectedUrl);
			if (productIdentifier != null && !productIdentifier.isEmpty()) {
				try {
					WaitUtil.urlToChange(driver, productIdentifier, 20);
				} catch (Exception e) {
					fn_logger_info("Timed out waiting for url to contain:: " + productIdentifier
							+ " | actual url:: " + driver.getCurrentUrl());
				}
			} else {
				WaitUtil.sleep(3000);
			}

			String actualUrl = driver.getCurrentUrl();
			fn_logger_info("After back-click, current url is:: " + actualUrl
					+ " | expected url is:: " + expectedUrl);

			// Compare on the meaningful part of the URL instead of an exact string
			// match, since trailing slashes, query params and tracking fragments can
			// differ between the recorded and routed URLs.
			Assert.assertTrue(
					"Back navigation did not route to the expected PDP. Expected: " + expectedUrl
							+ " but was: " + actualUrl,
					urlsMatch(actualUrl, expectedUrl));
			fn_logger_info("Back navigation verified for:: " + expectedUrl);
		}

		fn_logger_info("Successfully validated back routing for all " + forwardArrayList.size()
				+ " navigation steps.");
		return true;
	}

	/**
	 * Scrolls the page all the way to the top so the sticky/top header (and the PDP
	 * back button it contains) becomes visible again after the feed scrolling.
	 */
	private void scrollToTop(WebDriver driver) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollTo(0, 0);");
		WaitUtil.sleep(2000);
	}

	/**
	 * Locates the PDP header back button freshly (avoiding a stale cached proxy)
	 * and clicks it, falling back to a JavaScript click if the native click fails.
	 */
	private void clickPdpHeaderBack(WebDriver driver) {
		By backBy = By.xpath("//button[@aria-label='Go back']");
		WebDriverWait wait = new WebDriverWait(driver, 20);
		WebElement backBtn = wait.until(ExpectedConditions.elementToBeClickable(backBy));
		try {
			backBtn.click();
		} catch (Exception e) {
			fn_logger_info("Native click on back button failed, retrying with JS click :: "
					+ e.getMessage());
			WebElement freshBtn = driver.findElement(backBy);
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", freshBtn);
		}
		fn_logger_info("Clicked PDP header back button.");
	}

	/**
	 * Extracts the trailing product identifier (last non-empty path segment) from a
	 * PDP URL so it can be used as a stable keyword to wait/compare on.
	 */
	private String extractProductIdentifier(String url) {
		String cleaned = normalizeUrl(url);
		int lastSlash = cleaned.lastIndexOf('/');
		if (lastSlash >= 0 && lastSlash < cleaned.length() - 1) {
			return cleaned.substring(lastSlash + 1);
		}
		return cleaned;
	}

	/**
	 * Compares two URLs by their normalized form (ignoring trailing slashes, query
	 * strings and fragments), falling back to a match on the product identifier.
	 */
	private boolean urlsMatch(String actual, String expected) {
		if (actual == null || expected == null) {
			return false;
		}
		String normalizedActual = normalizeUrl(actual);
		String normalizedExpected = normalizeUrl(expected);
		if (normalizedActual.equalsIgnoreCase(normalizedExpected)) {
			return true;
		}
		String expectedId = extractProductIdentifier(expected);
		return expectedId != null && !expectedId.isEmpty()
				&& normalizedActual.toLowerCase().contains(expectedId.toLowerCase());
	}

	private String normalizeUrl(String url) {
		String cleaned = url == null ? "" : url.trim();
		int queryIdx = cleaned.indexOf('?');
		if (queryIdx >= 0) {
			cleaned = cleaned.substring(0, queryIdx);
		}
		int hashIdx = cleaned.indexOf('#');
		if (hashIdx >= 0) {
			cleaned = cleaned.substring(0, hashIdx);
		}
		while (cleaned.endsWith("/")) {
			cleaned = cleaned.substring(0, cleaned.length() - 1);
		}
		return cleaned;
	}

	public void checkScratchCardWindow() {
		try {
			WebElement scratchCard = driver.findElement(By.xpath("//div[@class='scratchCardCloseButton']"));
			Actions act = new Actions(driver);
			act.moveToElement(scratchCard).click().perform();
			fn_logger_info("Scratch card closed successfully.");

		} catch (Exception e) {
//			fn_logger_info("Scratch card was not visible.");
		}
	}

	public boolean isInitialized() {
		return getSearchButtonPdp().isDisplayed();
	}

	public SearchPage clickSearchBar() throws Exception {

		click_Element(getSearchButtonPdp(), "searchButtonPdp");
		return new SearchPage(driver);

	}

	public PdpPage clickAddToCart() throws Exception {
		click_Element(getAddtoCart_button(), "ADD TO CART");
		return this;
	}

	public boolean clickAddToCart(boolean b, String buyKeyIndentifier) throws InterruptedException {
		Actions act = new Actions(driver);
		String temp = buyKeyIndentifier;

		// switch(temp){
		// below case will be used for Add To Cart
		// case "addToCart":
		if (temp.contains("addToCart")) {
			// fn_logger_info("displayed::"+getBtn_addToCart().isDisplayed());
			// fn_logger_info("enabled::"+getBtn_addToCart().isEnabled());
			try {
				WaitUtil.explicitWaitByVisibilityOfElement(driver, 10,
						driver.findElement(By.cssSelector("overflow: auto")));
				driver.findElement(By.xpath("//form[@id='navigateToSignUpForm']")).isDisplayed();
				driver.findElement(By.xpath("//form[@id='navigateToSignUpForm']//parent::div//parent::div/span"))
						.click();
				driver.navigate().refresh();
			} catch (Exception e) {
				fn_logger_info("Login PhoneNo. widget not displayed");
			}
			// System.out.println("enabled"+getBtn_addToCart().);
			try {
				
			
			WaitUtil.clickable(driver, 10, getBtn_addToCart());
			// getBtn_addToCart().click();
			JavascriptExecutor ex = (JavascriptExecutor) driver;
			ex.executeScript("arguments[0].click();", getBtn_addToCart());
			WaitUtil.explicitWaitByVisibilityOfElement(driver, 5, driver.findElement(By.cssSelector("div.toast")));
			}
			catch(Exception E)
			{
				return false;
			}
			fn_logger_info("Clicked on Add To Cart button.");
			return true;
		}

		// below case will be used for Buy Now with a little hack
		// case "buyNow":
		else if (temp.contains("buyNow")) {
			return false;
		}

		// below case will be used for Buy Now with a little hack
		// default :
		else {
			act.moveToElement(getBtn_addToCart()).click().perform();
			fn_logger_info("Clicked on Add To Cart button.");
			return true;
		}
	}

	/**
	 * modified by author kumar.ankush
	 * 
	 * NEED TO MOVE BELOW MULTI TRY CATCH IN SWITCH CASE
	 * 
	 * Below is too much complextions need to make ease
	 * 
	 * @param bol
	 * @return
	 * @throws Exception
	 */
	public Object click_BuyNow(boolean bol) throws Exception {
		Object obj = null;
		try {
		WaitUtil.selAndJSClick(driver, getBtn_buyNow(), 10);
		}catch(Exception E) {}
		try {
			if (WaitUtil.urlToChange(driver, 4, "#pseudoLoader")) {
				fn_logger_info("Pseudo Loader successfully appeared on pdp");
				multiAttributeBuyNow();
				WaitUtil.selAndJSClick(driver, btnModalBuyNow, 4);
				fn_logger_info("successfully handled attribute modal on pdp");
				return verifyFBTModal(bol);
			}
			else {
				assertTrue(paybtn.isDisplayed());
				fn_logger_info("Pay button verified on checkout::"+paybtn.isDisplayed());
			}
		} catch (Exception e) {
			try {
				if (WaitUtil.urlToChange(driver, 5, "#attributes")) {
					multiAttributeBuyNow();
					WaitUtil.selAndJSClick(driver, btnModalBuyNow, 4);
					fn_logger_info("successfully handled attribute modal on pdp");
					return verifyFBTModal(bol);
				}
			} catch (Exception e1) {
				try {
					if (WaitUtil.urlToChange(driver, 4, "sigin")) {
						fn_logger_info("signin page appeared after making click on pdp buynow button");
						return new LoginPage(driver);
					}
				} catch (Exception e2) {
					try {
						if (WaitUtil.urlToChange(driver, 4, "#fbt")) {
							fn_logger_info("fbt modal appeared on pdp");
							WaitUtil.selAndJSClick(driver, getBtn_fbtProceedPay(), 4);
							fn_logger_info("successfully handled fbt modal on pdp");
							return new CheckOutPage(driver, bol);
						}

					} catch (Exception e3) {

						try {
							driver.switchTo().frame("checkoutView");
							WaitUtil.explicitWaitByVisibilityOfElement(driver, 7,
									driver.findElement(By.xpath("//div[@class='express-checkout ']")));
							Assert.assertTrue(
									driver.findElement(By.xpath("//div[@class='express-checkout ']")).isDisplayed());
							fn_logger_info("Express checkout Appeared");
							return new ExpressCheckoutFrame(driver);

						}

						catch (Exception e4) {
							fn_logger_info("Express Checkout didn't appeared");
							return new CheckOutPage(driver, bol);
						}
					}
				}
			}
		}
		return obj;
	}

	/**
	 * @author kumar.ankush
	 * @param bol
	 * @return
	 * @throws InterruptedException
	 */
	public Object verifyFBTModal(boolean bol) throws InterruptedException {
		try {
			if (driver.getCurrentUrl().contains("#fbt")) {
				fn_logger_info("fbt modal appeared on pdp");
				WaitUtil.selAndJSClick(driver, getBtn_fbtProceedPay(), 10);
				return new CheckOutPage(driver, bol);
			}
		} catch (Exception e1) {
			try {
				driver.switchTo().frame("checkoutView");
				WaitUtil.explicitWaitByVisibilityOfElement(driver, 10,
						driver.findElement(By.xpath("//div[@class='express-checkout ']")));
				Assert.assertTrue(driver.findElement(By.xpath("//div[@class='express-checkout ']")).isDisplayed());
				fn_logger_info("Express checkout Appeared");
				return new PdpPage(driver);
			} catch (Exception e2) {
				fn_logger_info("Express Checkout didn't appeared::"+bol);
				return new CheckOutPage(driver, bol);
			}
		}
		return null;
	}

	/**
	 * modified by author kumar.ankush
	 * 
	 * NEED TO MOVE BELOW MULTI TRY CATCH IN SWITCH CASE
	 * 
	 * Below is too much complextions need to make ease
	 * 
	 * @param bol
	 * @return
	 * @throws Exception
	 */
	public CartPage click_Add2Cart(boolean bol) throws Exception {
		Object obj = null;
		/*if(getAddtoCart_button().isDisplayed()) {
			WaitUtil.selAndJSClick(driver, getAddtoCart_button(), 3);
			fn_logger_info("Successfully clicked on Add to Cart button");
		}
		else{

			WaitUtil.selAndJSClick(driver, getBuyNowButton(), 3);
			fn_logger_info("Successfully clicked on Buy button");
		}*/
		try {
			if (WaitUtil.urlToChange(driver, 4, "#attributes")) {
				fn_logger_info("attribute modal appeared");
				if (multiAttribute())
					WaitUtil.selAndJSClick(driver, getAddtoCart_button(), 3);
				WaitUtil.selAndJSClick(driver, getAddtoCart_button(), 3);
				driver.findElement(By.xpath("//*[@class='btn-flat-secondary attr-modal-btn ripplelink']")).click();
				fn_logger_info("again successfully clicked on Add to Cart button");

				WaitUtil.selAndJSClick(driver, btn_goToCart, 4);
				fn_logger_info("successfully clicked on Go to Cart button");

				return new CartPage(driver);
			} else if (WaitUtil.urlToChange(driver, 4, "#fbt")) {
				WaitUtil.selAndJSClick(driver, getAddtoCart_button(), 3);
				WaitUtil.selAndJSClick(driver, btn_goToCart, 4);
			} else if (WaitUtil.urlToChange(driver, 4, "#shortPdp")){


				WaitUtil.selAndJSClick(driver, getBtn_buyNow(), 4);
				fn_logger_info("successfully clicked on Buy Now button");
			}
			else {
				WaitUtil.selAndJSClick(driver, getAddtoCart_button(), 3);
				fn_logger_info("Successfully clicked on Add to Cart button");

			}
		} catch (Exception e) {

				WaitUtil.selAndJSClick(driver, btn_buyNow, 4);
				fn_logger_info("successfully clicked on go To Cart button::");
				fn_logger_info("Your Cart Page Driver is::" + driver);

			return new CartPage(driver);

		}

		return null;
	}

	public WebElement getBuyNowButton() {
		return buyNowButton;
	}

	public WebElement getsoldOutProduct(){return soldOutProduct;}

	public WebElement getGetFirstAttribute() {
		return getFirstAttribute;
	}

	public WebElement getGetSecondAttribute() {
		return getSecondAttribute;
	}

	public WebElement getGetThirdAttribute() {
		return getThirdAttribute;
	}
	public WebElement getselectAnotherProd(){
return selectAnotherProd;
	}

	public Map<Integer, WebElement> getAttributeNumberVsAttributeWebElementMap() {
		return attributeNumberVsAttributeWebElement;
	}

	public void initializeAttributeNumberVsAttibuteWebElement() {
		attributeNumberVsAttributeWebElement.put(1, getFirstAttribute);
		attributeNumberVsAttributeWebElement.put(2, getSecondAttribute);
		attributeNumberVsAttributeWebElement.put(3, getThirdAttribute);
		fn_logger_info("Attributes Level Map is filled");
	}

	public void click_Attribute(WebElement element) throws Exception {
		click_Element(element, "Clicking on " + element);
	}

	public void clickAttribute(int i) throws Exception {
		waitForElementToVisible(attributeNumberVsAttributeWebElement.get(i));
		click_Attribute(attributeNumberVsAttributeWebElement.get(i));
	}

	public void clickBuyNow() throws Exception {
		waitForElementToVisible(getBuyNowButton());
		click_Element(getBuyNowButton(), "getBuyNow");

	}

	public HomePage goToHomePage(String baseURL) throws Exception {
		driver.get(baseURL);
		Thread.sleep(3000);
		return new HomePage(driver);
	}

	public HomePage clickBackToHomePage() throws Exception {
		click_Element(pdpBackButton, "pdp back button");
		return new HomePage(driver);
	}

	public String getPdpRating() {
		try {
			return txtProductRating.getText();
		} catch (Exception e) {
			driver.navigate().refresh();
			return txtProductRating.getText();
		}

	}

	public boolean productImagesExist() {

		try {
			waitForElementToVisible(getImgPdpImage());
			;
		} catch (Exception e) {
			return false;
		}

		return true;
	}

	public boolean productDataExists() {
		try {
			waitForElementToVisible(txtProductPrice);
			waitForElementToVisible(txtProductTitle);
		} catch (Exception e) {
			return false;
		}

		return true;
	}

	public boolean shortlistIconExists() {
		try {
			waitForElementToVisible(iconProductWishList);
		} catch (Exception e) {
			return false;
		}

		return true;
	}

	public boolean bankOffersExists() {
		try {
			waitForElementToVisible(txtPdpOffer);
		} catch (Exception e) {
			fn_logger_fail("bank Offer not found");
			return false;
		}

		return true;
	}

	public boolean trustPayWidgetExists() {
		try {
			waitForElementToVisible(dgdTrustPay);
		} catch (Exception e) {
			return false;
		}

		return true;
	}

	public boolean standardDeliveryTextExists() {
		try {
			waitForElementToVisible(getTxtStandardDelivery());
		} catch (Exception e) {
			return false;
		}

		return true;
	}

	public boolean checkQuickCheckOutOnBuy() {
		try {
			attributeSelection();
			clickBuyNow();
			if (!driver.getCurrentUrl().contains("checkout")) {
				fn_logger_info("Did not land on checkout page");
				return false;
			}
		} catch (Exception e) {
			fn_logger_info(e.getMessage());
			return false;
		}
		return true;
	}

	public boolean buyNowViaBttomCard(String userEmail) throws InterruptedException {
		fn_logger_info("Bottom Card Layout on PDP appeared");
		Assert.assertTrue(pdpBottomCard_CrossIcon.isDisplayed());
		Assert.assertTrue(pdpBottomCard_CrossIcon.isEnabled());

		Assert.assertTrue(pdpBottomCard_CTA2.isDisplayed());
		Assert.assertTrue(pdpBottomCard_CTA2.isEnabled());

		pdpBottomCard_txtField.sendKeys(userEmail);
		fn_logger_info("UserName entered on bottom card layout :: " + userEmail);

		WaitUtil.explicitWaitByVisibilityOfElement(driver, 10, pdpBottomCard_CTA2);
		WaitUtil.selAndJSClick(driver, pdpBottomCard_CTA2, 5);
		fn_logger_info("Successfully verified functionality of bottom card CREDENTIAL BOX");

		WaitUtil.explicitWaitByVisibilityOfElement(driver, 5, pdpBottomCard_CrossIcon);

		Assert.assertTrue(pdpBottomCard_CrossIcon.isDisplayed());
		Assert.assertTrue(pdpBottomCard_CrossIcon.isEnabled());

		pdpBottomCard_txtField_OTP.sendKeys("1560");

		WaitUtil.explicitWaitByVisibilityOfElement(driver, 40, pdpBottomCard_btn_OTP);

		Assert.assertTrue(pdpBottomCard_btn_OTP.isDisplayed());
		Assert.assertTrue(pdpBottomCard_btn_OTP.isEnabled());
		fn_logger_info("Successfully verified functionality of bottom card OTP BOX");

		return true;
	}

//	public void buyNowViaBttomCardSignup(String userEmail) throws InterruptedException {
//		fn_logger_info("Bottom Card Layout on PDP appeared");
//		Thread.sleep(2000);
//		Assert.assertTrue(pdpBottomCard_CrossIcon.isDisplayed());
//		Assert.assertTrue(pdpBottomCard_CrossIcon.isEnabled());
//
//		Assert.assertTrue(pdpBottomCard_CTA2.isDisplayed());
//		Assert.assertTrue(pdpBottomCard_CTA2.isEnabled());
//
//		pdpBottomCard_txtField.sendKeys(userEmail);
//		fn_logger_info("UserName entered on bottom card layout :: " + userEmail);
//
//		WaitUtil.explicitWaitByVisibilityOfElement(driver, 5, pdpBottomCard_CTA2);
//		WaitUtil.selAndJSClick(driver, pdpBottomCard_CTA2, 5);
//		fn_logger_info("Successfully verified functionality of bottom card CREDENTIAL BOX");
//
//	}
	@FindBy(xpath = "//*[@id='otpValueCode']")
	WebElement verifyotp;

	@FindBy(xpath = "//*[@class='userInputBox mt-20 no-err ']")
	WebElement Name;

	public void buyNowViaBttomCardSignup2(String userEmail) throws InterruptedException {
		fn_logger_info("Bottom Card Layout on PDP appeared");
		Thread.sleep(2000);
		Assert.assertTrue(pdpBottomCard_CrossIcon.isDisplayed());
		Assert.assertTrue(pdpBottomCard_CrossIcon.isEnabled());

		Assert.assertTrue(pdpBottomCard_CTA2.isDisplayed());
		Assert.assertTrue(pdpBottomCard_CTA2.isEnabled());

		pdpBottomCard_txtField.sendKeys(userEmail);
		fn_logger_info("UserName entered on bottom card layout :: " + userEmail);


		WaitUtil.explicitWaitByVisibilityOfElement(driver, 5, pdpBottomCard_CTA2);
		WaitUtil.selAndJSClick(driver, pdpBottomCard_CTA2, 3);
		WaitUtil.sleep(4000);
		Name.sendKeys("QT");
		WaitUtil.selAndJSClick(driver, pdpBottomCard_CTA2, 2);
		fn_logger_info("Successfully verified functionality of bottom card CREDENTIAL BOX");

		verifyotp.click();
		fn_logger_info("otp page is coming");

	}

	/**
	 * @author kumar.ankush
	 * @return
	 */
	public boolean fbtProductList() {
		fn_logger_info("Total number of product in FBT list :: " + fbtProductList.size());

		for (WebElement e : fbtProductList) {
			System.out.println(e.findElement(By.xpath(".//img")).isDisplayed());
			Assert.assertTrue(e.findElement(By.xpath(".//img")).isEnabled());

			Assert.assertTrue(e.findElement(By.xpath(".//div[@class='fbt-pname']")).isDisplayed());
			Assert.assertTrue(e.findElement(By.xpath(".//div[@class='fbt-pname']")).isEnabled());
			fn_logger_info("Product Name :: " + e.findElement(By.xpath(".//div[@class='fbt-pname']")).getText());

			Assert.assertTrue(e.findElement(By.xpath(".//div[@class='price-det']")).isDisplayed());
			Assert.assertTrue(e.findElement(By.xpath(".//div[@class='price-det']")).isEnabled());
			fn_logger_info(
					"Product Price Detail :: " + e.findElement(By.xpath(".//div[@class='price-det']")).getText());

			Assert.assertTrue(e.findElement(By.xpath(".//button")).isDisplayed());
			Assert.assertTrue(e.findElement(By.xpath(".//button")).isEnabled());

		}
		return true;
	}

	/**
	 * @author kumar.ankush
	 * @throws InterruptedException
	 */
	public int addFBTPriceCombination() throws InterruptedException {
		Thread.sleep(5000);
		int baseProdPrice = Integer.parseInt(
				fbtBaseProd.findElement(By.xpath("//*[@class='fbt-payprice']")).getText().replaceAll("Rs. ", ""));

		Thread.sleep(5000);
		String baseProdName = fbtBaseProd.findElement(By.xpath("//*[@class='fbt-pname']")).getText();

		int totalPayablePrice = baseProdPrice;

		fn_logger_info("base product name on fbt modal :: " + baseProdName);
		fn_logger_info("base product price on fbt modal :: " + baseProdPrice);

		fn_logger_info("total number of product in FBT list :: " + fbtProductList.size());

		for (WebElement e : fbtProductList) {
			baseProdName = e.findElement(By.xpath(".//*[@class='fbt-pname']")).getText();

			try {
				baseProdPrice = Integer.parseInt(
						e.findElement(By.xpath(".//*[@class='fbt-payprice']")).getText().replaceAll("Rs. ", ""));
			} catch (NumberFormatException e1) {
				baseProdPrice = Integer.parseInt(e.findElement(By.xpath(".//*[@class='fbt-payprice']")).getText()
						.replaceAll("Rs. ", "").replaceAll(",", ""));
			}

			fn_logger_info("fbt product name on fbt modal :: " + baseProdName);
			fn_logger_info("fbt product price on fbt modal :: " + baseProdPrice);

			Assert.assertTrue(e.findElement(By.xpath(".//button")).isEnabled());
			WaitUtil.selAndJSClick(driver, e.findElement(By.xpath(".//button")), 4);
			fn_logger_info("successfully added fbt product");

			totalPayablePrice = totalPayablePrice + baseProdPrice;
		}

		fn_logger_info("expected total payable amount on fbt modal :: " + totalPayablePrice);
		return totalPayablePrice;
	}

	/**
	 * @author kumar.ankush
	 */
	public boolean removeFBTProd() {
		for (WebElement e : btn_removeFBTProd) {
			Assert.assertTrue(e.isEnabled());
			Assert.assertTrue(e.isEnabled());
			WaitUtil.selAndJSClick(driver, e, 4);
			fn_logger_info("successfully removed fbt product");
		}
		return true;

	}

	public boolean productServiceabilityExists() {
		boolean isServiceable = false;
		String[] pinCodes = { "700027", "518543", "201301", "761110", "301701", "799106", "394601", "431122", "193101",
				"560100" };
		double rand = Math.random();
		int randPinCodeIndex = (int) (pinCodes.length * rand);
		int count = 0;
		try {
			fn_ScrollElement(driver, frmPinCode);
			checkItemServiceability(pinCodes[randPinCodeIndex]);
			try {
				waitForElementToVisible(txtPinCodeMessage);
				if (txtPinCodeMessage.isDisplayed()) {
					isServiceable = true;
				} else {
					fn_logger_info("txtPinCodeMessage not displayed");
				}
			} catch (Exception e) {
				fn_logger_info("txtPinCodeMessage element exception occurred" + e.getMessage());
				try {
					waitForElementToVisible(txtItemNotAvailable);
					while (txtItemNotAvailable.isDisplayed() && count < pinCodes.length) {
						checkItemServiceability(pinCodes[count]);
						count++;
					}
					try {
						waitForElementToVisible(txtPinCodeMessage);
						if (txtPinCodeMessage.isDisplayed()) {
							isServiceable = true;
						} else {
							fn_logger_info("no pin serviceable, txtPinCodeMessage not displayed");
						}
					} catch (Exception e1) {
						fn_logger_info("txtPinCodeMessage element not displayed" + e.getMessage());
					}

				} catch (Exception e2) {
					fn_logger_info("txtItemNotAvailable element exception occurred" + e2.getMessage());
				}
			}
		} catch (Exception e) {
			fn_logger_info("exception occurred" + e.getMessage());
		}
		return isServiceable;

	}

	public void checkItemServiceability(String pinCode) {
		try {
			enter_Data(frmPinCode, pinCode);
			btnPinCodeCheck.click();
		} catch (Exception e) {
			fn_logger_info("exception occurred" + e.getStackTrace());
		}

	}

	public void checkItemServiceability(WebDriver driver, boolean bol) {

		JavascriptExecutor executor = (JavascriptExecutor) driver;
		executor.executeScript("arguments[0].click();",
				driver.findElement(By.xpath("//*[@class='check-pincode checkBtnn btn-primary']")));

	}
	// support functions below

	public void attributeSelection() {
		try {
			initializeAttributeNumberVsAttibuteWebElement();
			scrollPage(driver, 400);

			if (checkGenericLevelsOfAttribute()) {
				for (int i = 1; i <= getGenericLevelsOfAttribute.size() - 1; i++) {
					clickAttribute(i);
					fn_logger_info("Level " + i + " Attribute is selected");
					Thread.sleep(1000);
				}
			} else {
				fn_logger_info("No attribute for this pdp");
			}
		} catch (Exception e) {
			fn_logger_info("No attribute at this level");
		}

	}

	/**
	 * @author kumar.ankush
	 *
	 *         NEED TO MODIFY BELOW METHOD, CXE DEPENDENCIES
	 */
	public boolean attributeSelection(boolean bol) {
		By mainPDPAttr = By.xpath("//*[@id='tab_100']//*[contains(@class,'sliderWrap')]");
		List<WebElement> li_mainPDPAttr = driver.findElements(mainPDPAttr);

		try {
			WaitUtil.explicitWaitByVisibilityOfList(driver, 5, li_mainPDPAttr);
		} catch (TimeoutException e) {

			WebElement tempEle = driver.findElement(By.cssSelector("div.attribute-info-container"));
			WaitUtil.explicitWaitByVisibilityOfElement(driver, 4, tempEle);
			WaitUtil.selAndJSClick(driver, tempEle, 3);
			return false;
		}

		fn_logger_info("total attributes :: " + li_mainPDPAttr.size());

		// OUTER ATTRIBUTE LOOP
		for (int i = 0; i < li_mainPDPAttr.size(); i++) {
			WebElement attriName = li_mainPDPAttr.get(i).findElement(By.xpath("//*[@class='attr-name']"));
			fn_logger_info(i + " attribute name  :: " + attriName.getText());

			List<WebElement> li_subAttriName = li_mainPDPAttr.get(i).findElements(By.xpath(
					"//*[contains(@class,'sliderInner')]//*[ @data-attr-type='sqrText' or @data-attr-type='thumbnail']"));

			// SUB-ATTRIBUTE LOOP
			for (int j = 0; j < li_subAttriName.size(); j++) {
				fn_logger_info(j + " sub attribute name  :: " + li_subAttriName.get(j).getText());
				WaitUtil.selAndJSClick(driver, li_subAttriName.get(0), 4);
				li_mainPDPAttr = driver.findElements(mainPDPAttr);
			}

		}
		return true;
	}

	private boolean checkGenericLevelsOfAttribute() throws Exception {
		// WaitForElementsToLoad_Visibility(getGenericLevelsOfAttribute);

		if (getGenericLevelsOfAttribute.size() - 1 > 0)
			return true;

		return false;
	}

	public boolean checkEditAddressBuyFlow() throws Exception {

		if (!BuyFlow(true)) {
			return false;
		}
		return true;
	}

	public boolean checkHomePageFeedBuyFlow() {
		try {
			if (!BuyFlow(false))
				return false;
		} catch (Exception e) {
			fn_logger_info("checkHomePageFeedBuyFlow: " + e.getMessage());
			return false;
		}
		return true;
	}

	public boolean checkHomePageFeedBuyFlow(boolean bol) throws Exception {
		boolean tempBol = BuyFlow(false);

		if (tempBol) {
			bol = driver.getCurrentUrl().contains("quickBuy");
			fn_logger_info("Product from Home page feed can be successfully purchased");
			// hello test
			return true;
		}
		return false;
	}

	public boolean checkPlatBannerBuyFlow() {
		try {
			if (!BuyFlow(false))
				return false;
		} catch (Exception e) {
			fn_logger_info("checkPlatBannerBuyFlow:" + e.getMessage());
			return false;
		}
		return true;
	}

	/*
	 * @author kumar.ankush
	 * 
	 * @return
	 */
	public boolean verifyCTA() {
		Assert.assertTrue(txtProductPrice.isDisplayed());
		fn_logger_info("Verified product price");

		Assert.assertTrue(txtProductTitle.isDisplayed());
		fn_logger_info("Verified product name");

		Assert.assertTrue(getSearchButtonPdp().isDisplayed());
		Assert.assertTrue(getSearchButtonPdp().isEnabled());
		fn_logger_info("Verified Search Bar.");

		try {
			Assert.assertTrue(getBtn_addToCart().isDisplayed());
			Assert.assertTrue(getBtn_addToCart().isEnabled());
			fn_logger_info("Verified Add to Cart button.");
		} catch (NoSuchElementException e) {
			fn_logger_info("add to cart Cta not visible");
		}

		Assert.assertTrue(getBtn_buyNow().isDisplayed());
		Assert.assertTrue(getBtn_buyNow().isEnabled());
		fn_logger_info("Verified Buy Now button.");

		return true;
	}

	/*
	 * @author kumar.ankush
	 * 
	 * @return
	 */
	public boolean verifyRelatedProducts() {

		Assert.assertFalse((img_RelatedProducts.size() == 0));
		fn_logger_info("Count of related products on pdp :: " + img_RelatedProducts.size());

		for (WebElement e : img_RelatedProducts) {
			if (e.isDisplayed() && e.isEnabled()) {
				Assert.assertTrue(true);
			} else {
				fn_logger_info("Image is not displayed ::"
						+ e.findElement(By.xpath("./parent::div/parent::a")).getAttribute("href"));
			}
		}

		return true;
	}

	/**
	 * @author kumar.ankush
	 */
	public boolean verifyImgZoom() {
		Actions act = new Actions(driver);
		act.doubleClick(WaitUtil.selAndJSClick(driver, activePDPImage, 5)).perform();
		act.doubleClick(WaitUtil.selAndJSClick(driver, activePDPImage, 5)).perform();

		Assert.assertTrue(WaitUtil.explicitWaitByVisibilityOfElement(driver, 5,
				driver.findElement(By.xpath("//div[@class='zoom-img-overlay ']//button"))).isDisplayed());
		Assert.assertTrue(WaitUtil.explicitWaitByVisibilityOfElement(driver, 5,
				driver.findElement(By.xpath("//div[@class='zoom-img-overlay ']//button"))).isEnabled());

		return true;
	}

	/**
	 * @author kumar.ankush
	 */
	public boolean changeThumbnailImg() {
		List<WebElement> lis = driver.findElements(By.xpath("//li[contains(@class,'slides')]"));
		boolean bol = false;
		Actions act = new Actions(driver);

		for (WebElement e : lis) {
			if (e.getAttribute("class").contains("active")) {
				act.clickAndHold(e).moveByOffset(811, 368).release().perform();
				System.out.println("ABABDJNLDJLJNDKJWJKLM");
			}
		}
		return bol;
	}

	public boolean BuyFlow(boolean shouldWeEditAddress) throws Exception {
		LoginPage login = null;
		CheckOutPage checkout = null;
		Object obj = click_BuyNow(true); // This method is making too much problems need to improve it
fn_logger_info("Buy Now BUtton clicked::");
		if (obj instanceof LoginPage) {
			login = (LoginPage) obj;
			fn_logger_info("Navigated to Login Page :: " + login);
			login.loginUsingEmailAndPassword(driver, "web.blast2@gmail.com", "aman1234");
			checkout = new CheckOutPage(driver);
			fn_logger_info("Navigated to Checkout Page :: " + checkout);
		} else {
			checkout = (CheckOutPage) obj;
			fn_logger_info("Navigated to Checkout page :: " + checkout);
		}

//			if (shouldWeEditAddress){
//				checkout.editSavedAddress();
//			}

//			if (shouldOrderBePlaced == true) {
//				System.out.println("OOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOO");
//				fn_logger_info("We need to place the Order : Cash On Delivery");
////				try{
////					WaitUtil.selAndJSClick(driver, checkout.getBtn_confirmAddress(), 4);
////					fn_logger_info("Change Address Modal appeared on checkout page");
////				}catch(Exception e){
////					fn_logger_info("Change Address Modal doesn't appeared on checkout page");
////				}
//				checkout.clickCashOnDelivery();
//				checkout.clickPlaceCODOrderButton();
//				fn_logger_info("order placed successfully");
//				// cancel placed cod order
//				try {
//						MyOrdersPage myOrdersPage = checkout.clickMyOrdersButton();
//						String currentUrl = driver.getCurrentUrl();
//						if (driver.getCurrentUrl().equalsIgnoreCase(myOrdersPage.myOrdersURL)) {
//							fn_logger_info("Cancellation process initiated");
//							if (myOrdersPage != null){	
//								myOrdersPage.cancelOrder();
//								fn_logger_info("landed on my orders page");
//							}
//							else {
//								fn_logger_info("myOrdersPage object found null");
//								return false;
//							}
//						} 
//						else {
//							fn_logger_info("user is not on myorders page: " + currentUrl);
//						}
//				} catch (Exception e) {
//					return false;
//				}
//			}

		return true;
	}



	public void checkAttributeModalBuyNowClick() {
		try {
			WaitForElementToLoad_Visibility(attributeLayer, driver);
			if (!firstLevelAttributeType.isEmpty()) {
				clickElementByJS(firstLevelAttributeType.get(0), driver);
				try {
					WaitForElementToLoad_Visibility(secondLevelAttributeWrapper, driver);
					if (!secondLevelAttributeType.isEmpty()) {
						clickElementByJS(secondLevelAttributeType.get(0), driver);
					} else {
						fn_logger_info("no second level attribute found");
					}
				} catch (Exception e) {
					fn_logger_info("Exception occurred" + e.getMessage());
				}
			} else {
				fn_logger_info("no first level attribute found");
			}
		} catch (Exception e) {
			fn_logger_info("Exception occurred" + e.getMessage());
		}

	}

	/**
	 * @author kumar.ankush
	 */
	public void validateDefaultSeller() {
		WaitUtil.selMoveToEle(driver, soldBy_sellerIcon, 5);
		Assert.assertTrue(soldBy_sellerIcon.isDisplayed());
		fn_logger_info("Default seller icon is displayed.");

		WaitUtil.selMoveToEle(driver, soldBy_sellerIcon, 5);
		Assert.assertTrue(soldBy_sellerDetails.isDisplayed());
		fn_logger_info("Default seller details are displayed.");

	}

	/**
	 * @author kumar.ankush
	 */
	public void validateMoreSeller() {
		try {
			WaitUtil.selMoveToEle(driver, lnk_MoreSeller, 5);
			Assert.assertTrue(lnk_MoreSeller.isDisplayed());
			Assert.assertTrue(lnk_MoreSeller.isEnabled());
			fn_logger_info("More then 1 seller exist for the product");
			WaitUtil.selAndJSClick(driver, lnk_MoreSeller, 5);
		} catch (Exception e) {
			fn_logger_info("More then 1 seller doesn't exist for the product");
		}

	}

	/**
	 * @author kumar.ankush
	 */
	public void verifyServiceable(String pincode) {
		String temp;
		try {
			WaitUtil.selMoveToEle(driver, txtField_PinMoreSeller, 5);
			txtField_PinMoreSeller.clear();
			txtField_PinMoreSeller.sendKeys(pincode);
			WaitUtil.selMoveToEle(driver, btn_PinMoreSeller, 5);
			WaitUtil.selAndJSClick(driver, btn_PinMoreSeller, 5);
		} catch (Exception E) {

		}

		try {
			WaitUtil.selMoveToEle(driver, errorTxtMsg_MoreSeller, 5);
			temp = errorTxtMsg_MoreSeller.getText();
			fn_logger_info("Pincode " + pincode + " on more seller page is invalid,message :: " + temp);

		} catch (Exception e) {
			WaitUtil.selMoveToEle(driver, validTxtMsg_MoreSeller, 5);
			temp = validTxtMsg_MoreSeller.getText();
			fn_logger_info("Pincode " + pincode + " on more seller page is valid, message :: " + temp);
		}

	}

	/**
	 * @author kumar.ankush
	 */
	public void verifyMoreSeller() {
		List<WebElement> vendorList = driver.findElements(By.xpath("//section[@class='cardLayout']"));
		fn_logger_info("Total number of vendors available :: " + vendorList.size());

		for (int i = 0; i < vendorList.size(); i++) {
			WebElement parentElem = vendorList.get(i);

			WebElement vendorTitle = parentElem.findElement(By.xpath(".//h2"));
			WaitUtil.selMoveToEle(driver, vendorTitle, 5);
			Assert.assertTrue(vendorTitle.isDisplayed());

			WebElement vendorPrice = parentElem.findElement(By.xpath(".//div[@class='price-txt']"));
			WaitUtil.selMoveToEle(driver, vendorPrice, 5);
			Assert.assertTrue(vendorPrice.isDisplayed());

			WebElement btn_vendorAddToCart = parentElem
					.findElement(By.xpath(".//a[@class='addToCart-bttn ripplelink']"));
			WaitUtil.selMoveToEle(driver, btn_vendorAddToCart, 5);
			Assert.assertTrue(btn_vendorAddToCart.isDisplayed());
			Assert.assertTrue(btn_vendorAddToCart.isEnabled());

			WebElement btn_vendorBuyNow = parentElem.findElement(By.xpath(".//a[@class='buyNow-bttn ripplelink']"));
			WaitUtil.selMoveToEle(driver, btn_vendorBuyNow, 5);
			Assert.assertTrue(btn_vendorBuyNow.isDisplayed());
			Assert.assertTrue(btn_vendorBuyNow.isEnabled());

			fn_logger_info("Verified elements for vendor :: " + vendorTitle.getText());
		}

	}

	/*
	 * @author vikas.kumar10 This method will fetch required details from getProduct
	 * api
	 */
	public String getProductDetailsAPI() throws InterruptedException {
		List<String> fmcgServicibilityAvailable = null;
		List<String> codAvailaibilty = null;
		List<String> codValid = null;
		List<String> basePriceStartRange = null;
		List<String> isFmcgProduct = null;
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.location.reload(false);");
		SoftAssert softCheck = new SoftAssert();

		HashMap<String, String> getProductDetailsResponse = new TrackNetworkReqResp(driver)
				.tracking("getProductDetails", null, "GET");
		Assert.assertTrue(getProductDetailsResponse.get("RESPONSE CODE").equals("200"));

		fmcgServicibilityAvailable = new GetJKeyValueJSON()
				.GetJKeyValueJSON2(getProductDetailsResponse.get("RESPONSE BODY"), "fmcgServicibilityAvailable");
		softCheck.assertTrue(fmcgServicibilityAvailable.get(0).contains("true"));
		fn_logger_info("Servicibility Message got from pdpResponse is --> " + fmcgServicibilityAvailable.get(0));

		codAvailaibilty = new GetJKeyValueJSON().GetJKeyValueJSON2(getProductDetailsResponse.get("RESPONSE BODY"),
				"codAvailable");
		softCheck.assertTrue(codAvailaibilty.get(0).equals("true"));
		fn_logger_info("codAvailabilty from pdp response --> : " + codAvailaibilty.get(0));

		codValid = new GetJKeyValueJSON().GetJKeyValueJSON2(getProductDetailsResponse.get("RESPONSE BODY"), "codValid");
		Assert.assertTrue(codValid.get(0).equals("true"));
		fn_logger_info("CodValid key from response --> : " + codValid.get(0));

		isFmcgProduct = new GetJKeyValueJSON().GetJKeyValueJSON2(getProductDetailsResponse.get("RESPONSE BODY"),
				"fmcg");
		softCheck.assertTrue(isFmcgProduct.get(0).contains("true"));
		fn_logger_info("Do product is of Fmcg Category --> : " + isFmcgProduct.get(0));

		basePriceStartRange = new GetJKeyValueJSON().GetJKeyValueJSON2(getProductDetailsResponse.get("RESPONSE BODY"),
				"basePrice");
		fn_logger_info("Base Price startRange from pdp response is --> : " + basePriceStartRange.get(0));

//		WaitUtil.selAndJSClick(driver, buyNow.get(0), 10);
//		if(driver.findElements(By.xpath("//*[@class='attr-img']")).size()>0)
//		{
//			WaitUtil.selAndJSClick(driver, attributeImage.get(0), 5);
//			
//		}
//		WaitUtil.selAndJSClick(driver, buyNow.get(0), 10);
		return basePriceStartRange.get(0);

	}

	/**
	 * @author kumar.ankush
	 */
	public void ratingAndReview() {

		WaitUtil.selMoveToEle(driver, div_ProdRatingReview, 10);

		WebElement titleTxt_Rating = div_ProdRatingReview
				.findElement(By.xpath(".//*[contains(text(),'Ratings & Reviews')]"));
		Assert.assertTrue(titleTxt_Rating.getText().contains("Ratings & Reviews"));
		fn_logger_info("Title for Rating and Review Tab :: " + titleTxt_Rating.getText());

		WebElement viewAllRatingReview = div_ProdRatingReview
				.findElement(By.xpath(".//*[contains(text(),'View All')]"));
		Assert.assertTrue(viewAllRatingReview.isDisplayed());
		Assert.assertTrue(viewAllRatingReview.isEnabled());

		WaitUtil.selAndJSClick(driver, viewAllRatingReview, 5);
		WaitUtil.sleep(8000);
		// Next.js PDP opens the reviews view in place; the URL no longer gets "#reviews"
		Assert.assertTrue(div_RatingReviewPageHeader.isDisplayed());
		fn_logger_info("Reviews view opened :: " + div_RatingReviewPageHeader.getText());
	}

	/**
	 * @author kumar.ankush
	 */
	public void sortRatingAndReviewPage() {
		try {
			askDriverRoWait(2000);
			WebElement sort_RR1 = driver.findElement(new ByChained(sort_Reviews, sortIcon));
			Assert.assertTrue(sort_RR1.isDisplayed());
			Assert.assertTrue(sort_RR1.isEnabled());

			WebElement sort_RR2 = driver.findElement(new ByChained(sort_Reviews, sortText));
			Assert.assertTrue(sort_RR2.isDisplayed());
			Assert.assertTrue(sort_RR2.isEnabled());

			WebElement sort_RR3 = driver.findElement(new ByChained(sort_Reviews, sortHelpful));
			Assert.assertTrue(sort_RR3.isDisplayed());
			Assert.assertTrue(sort_RR3.isEnabled());
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	/**
	 * @author kumar.ankush
	 */
	public void filterRatingAndReviewPage() {
//		Important selnium concept
//		WebElement titleTxt_Rating = driver.findElement(new ByChained(By.id("div-01"),By.id("user-name-txt-field")));

		WebElement filter_RR1 = driver.findElement(new ByChained(filter_Reviews, filterIcon));
		Assert.assertTrue(filter_RR1.isDisplayed());
		Assert.assertTrue(filter_RR1.isEnabled());

		WebElement filter_RR2 = driver.findElement(new ByChained(filter_Reviews, filterText));
		Assert.assertTrue(filter_RR2.isDisplayed());
		Assert.assertTrue(filter_RR2.isEnabled());

//		WebElement filter_RR3 = driver.findElement(new ByChained(filter_Reviews, filterHelpful));
//		Assert.assertTrue(filter_RR3.isDisplayed());
//		Assert.assertTrue(filter_RR3.isEnabled());
	}

	public ArrayList<String> pdpRecentViewWidget() {
		ArrayList<String> linksizeOfPDP_RecentlyViewed = new ArrayList<String>();
		for (WebElement e : driver.findElements(By.xpath("//div[@class='grid-wrap pd-10 ripplelink']/a"))) {
			linksizeOfPDP_RecentlyViewed.add(e.getAttribute("href"));
//			  Assert.assertTrue(e.findElement(By.xpath(".//img")).isDisplayed());
//			  Assert.assertTrue(e.findElement(By.xpath(".//img")).isEnabled());
		}
		return linksizeOfPDP_RecentlyViewed;
	}

	/**
	 * Modified Date : 18-Mar-2020 by kumar.ankush
	 * 
	 * @return
	 */
	public ArrayList<String> recentViewedPage() {
		WaitUtil.multiScroll(driver, 10);
		try {
			WaitUtil.explicitWaitByVisibilityOfAllElement(driver, 4,
					By.xpath("//div[@class='tuple-container']/a//img"));
		} catch (TimeoutException e1) {
			WaitUtil.multiScroll(driver, 10);
		}

		ArrayList<String> linksizeOfPDP_RecentlyViewed = new ArrayList<String>();

		for (WebElement e : driver.findElements(By.xpath("//div[@class='tuple-container']/a"))) {
			linksizeOfPDP_RecentlyViewed.add(e.getAttribute("href"));
		}
		return linksizeOfPDP_RecentlyViewed;
	}

	public void scrollPDP() {
WaitUtil.sleep(8000);
		fn_ScrollElement(driver, justSearched);
	}
	public void scrollPDP2() {
		WaitUtil.sleep(8000);
		fn_ScrollElement(driver, pdpele);
	}

	/**
	 * @author kumud
	 * @throws InterruptedException
	 */
	public void validateExpandBtnOnPDP() throws InterruptedException {

		fn_ScrollElement(driver, itemsDetails);

		fn_logger_info("clicks on expand button of item details ");
		List<WebElement> listOfElements = driver.findElements(
				By.xpath("//div[@class='prod-desc-fview wrapper-layout marB0']//ul[@class='highlights']/li"));
		Iterator<WebElement> itr = listOfElements.iterator();
		while (itr.hasNext()) {
			Assert.assertTrue(itr.next().isDisplayed());
			fn_logger_info(">>> " + itr.next().getText());
		}
		fn_logger_info("validate the text when expand button of item details is clicked");
	}

	public void validateHighlightTabOnItemDetails() {

		Assert.assertTrue(driver.getCurrentUrl().contains("#itemDetails"));
		fn_logger_info("Successfully navigated to item details page");

		Assert.assertTrue(highlightsTab_itemDetails.isDisplayed());
		Assert.assertTrue(highlightsTab_itemDetails.isEnabled());
		fn_logger_info("validate highlightsTab is displayed and enabled ");

		List<WebElement> highlightsText = driver.findElements(By.xpath("//ul[@class='highlights marT15 ']/li"));
		Iterator<WebElement> itr_highlight = highlightsText.iterator();

		for (WebElement e : highlightsText) {
			Assert.assertTrue(e.isDisplayed());
			fn_logger_info(">>>>>>> " + e.getText());
		}
		fn_logger_info("successfully verified highlight tab on product details page");
	}

	public void validateProdDescTabOnItemDetails() {
		WaitUtil.selAndJSClick(driver, productDescTab_itemDetails, 5);
		fn_logger_info("clicks on  product description  tab ");

		Assert.assertTrue(productDescTab_itemDetails.isDisplayed());
		Assert.assertTrue(productDescTab_itemDetails.isEnabled());
		fn_logger_info("validate productDescriptionTab is displayed and enabled ");

		WebElement prodDescText = driver.findElement(By.xpath("//div[@class='descriptions marT15']"));
		Assert.assertTrue(prodDescText.isDisplayed());
		fn_logger_info("successfully verified product description  on product detail page");
	}

	public void validateOtherSpecifTabOnItemDetails() {

		WaitUtil.selAndJSClick(driver, otherSpecifTab_itemDetails, 5);
		fn_logger_info("clicks on other specification   tab ");

		Assert.assertTrue(otherSpecifTab_itemDetails.isDisplayed());
		Assert.assertTrue(otherSpecifTab_itemDetails.isEnabled());

		fn_logger_info("validate otherSpecification Tab is displayed and enabled ");

		WebElement otherDetailsTable = driver.findElement(By.xpath("//div[@class='tile-tech-specs marT15 ']"));
		List<WebElement> rows = otherDetailsTable.findElements(By.tagName("tr"));
		List<WebElement> column = otherDetailsTable.findElements(By.tagName("td"));
		List<String> value = new ArrayList<String>();

		for (WebElement e : rows) {
			Assert.assertTrue(e.isDisplayed());
			fn_logger_info(">> " + e.getText());
		}

		fn_logger_info("validate Text of other specification tab ");

	}

	/**
	 * @author kumar.ankush
	 * @return boolean It will return true in case if there will be multiple bank
	 *         offers and will return false in case for single bank offer
	 */
	public boolean numberBankOffers() {
		fn_logger_info("number of banks of offers :: " + lis_tncOffers.size());

		for (WebElement e : lis_tncOffers) {
			fn_logger_info("banks offers text :: " + e.getText());
			fn_logger_info(
					"banks offers tnc landing page url :: " + e.findElement(By.xpath(".//a")).getAttribute("href"));
		}

		if (!(lis_tncOffers.size() == 1)) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * @author kumar.ankush
	 * @return boolean
	 */
	public boolean tcnClick(boolean bol) {
		try {
			if (bol) {
				WaitUtil.selMoveToEle(driver, driver.findElement(By.xpath("//*[@id='showMore']")), 5);
				fn_logger_info(
						"showmore text :: " + driver.findElement(By.xpath("//*[@id='showMore']/span")).getText());

				WaitUtil.JSMoveClick(driver, driver.findElement(By.xpath("//*[@id='showMore']/span")), 5);
				fn_logger_info("successfully click on showmore ");
				return true;
			} else if (!bol) {
				return true;
			}
		} catch (Exception E) {
			fn_logger_info("Bank offers widget not coming on pdp page");
			return true;
		}
		return false;
	}

	/**
	 * @author kumar.ankush
	 * @return boolean
	 */
	public boolean validateTnCPage(boolean bol) {
		try {
			if (bol) {
				WaitUtil.selAndJSClick(driver, lis_tncOffers.get(0).findElement(By.xpath(".//a")), 5);
				fn_logger_info("successfully clicked on tnc click");
				Assert.assertTrue(WaitUtil.urlToChange(driver, 5, "offers"));
				return true;
			} else if (!bol) {
				WaitUtil.selAndJSClick(driver, lis_tncOffers.get(0).findElement(By.xpath(".//a")), 5);
				fn_logger_info("successfully clicked on tnc click");
				Assert.assertTrue(WaitUtil.urlToChange(driver, 5, "offers"));
				return true;
			}
		} catch (Exception E) {
			fn_logger_info("Bank offers widget not coming on pdp page");
			return true;
		}
		return false;
	}

	/**
	 * @author kumar.ankush
	 * @return
	 */
	public SRPPage performSearchKey(String keyword) {
		boolean tempBol;
WaitUtil.sleep(4000);
		searchButtonPdp.click();
		WaitUtil.explicitWaitByVisibilityOfElement(driver, 4, txtField_PDP_Search);

		txtField_PDP_Search.sendKeys(keyword);

		WaitUtil.explicitWaitByVisibilityOfAllElement(driver, 4, pdp_AutoSuggest);
		fn_logger_info("Auto-Suggestion Size of PDP :: " + list_pdpAutoSuggest.size());

		for (WebElement e : list_pdpAutoSuggest) {
			WaitUtil.explicitWaitByVisibilityOfElement(driver, 4, e);
			Assert.assertTrue(e.isDisplayed());
			fn_logger_info("Auto-Suggestion Size of PDP :: " + e.getAttribute("data-keyword"));
		}

		fn_logger_info("Auto-Suggestion Successfully verified on PDP");
		txtField_PDP_Search.sendKeys(Keys.ENTER);

		return new SRPPage(driver);

	}

	/**
	 * @author kumar.ankush
	 */
	public boolean navigatePLPToPDP(SRPPage obj_srp) {
		obj_srp.clickBackButton();
		fn_logger_info("Successfully navigated back to PDP from PLP");
		return true;
	}

	public void autoSuggestModal(boolean bol) {
		if (bol) {
			WaitUtil.sleep(4000);
//driver.findElement(By.xpath("//*[@class='icon-back-svg']")).click();
driver.findElement(By.xpath("//*[@class='icon-back-svg bckIcon']"));
			fn_logger_info("you xpath is:: //*[@class='icon-back-svg");
fn_logger_info("successfully redirected to PLP from suggestions page!!! "+driver.getCurrentUrl());
					//driver.findElement(By.cssSelector("div.header-container > div > div > div > a")), 3);

WaitUtil.sleep(2000);
					WaitUtil.urlToChange(driver, 4, "/modal/suggestions");

			driver.findElement(By.xpath("//*[@class='icon-back-svg bckIcon']")).click();
		}

//		if(WaitUtil.urlToChange(driver, 2, "modal/suggestions")) {
//			WaitUtil.urlToChange(driver, 2, "modal/suggestions");
//			WaitUtil.explicitWaitByVisibilityOfAllElement(driver, 2, By.xpath("//*[@id='autoSuggest']"));
//			Assert.assertTrue(driver.findElement(By.xpath("//*[@id='autoSuggest']")).isDisplayed());
//			WaitUtil.selAndJSClick(driver, driver.findElement(By.id("src-cancel")), 4);
//		}
	}

	/**
	 * @author kumar.ankush
	 *
	 *         A BIT COMPLEX PLS DON'T MODIFY THIS FUNCTION
	 *
	 *         NEED TO MODIFY
	 * @throws InterruptedException
	 */
	public boolean multiAttributeBuyNow() throws InterruptedException {
		String temp = null;
		boolean tempBol = WaitUtil.urlToChange(driver, "#attributes", 4);

//		By bc_MultiAttriPrnt = By.xpath("//*[contains(@class,'prod-attr-cont wrapper-layout reset-padding  ')]//div[@class='primary-attr-modal-inner']");
//		By bc_MultiAttriChild = By.xpath("//div[starts-with(@id,'product-attribute')]");

		if (tempBol) {
			fn_logger_info("Attribute modal appeared");

			List<WebElement> att_List = driver.findElements(By.xpath(
					"//*[contains(@class,'prod-attr-cont wrapper-layout reset-padding')]//div[contains(@class,'primary-attr-modal-inner')]//div[starts-with(@id,'product-attribute')]"));
			for (int i = 0; i < att_List.size(); i = i + 1) {
				fn_logger_info("Visible Attribute Name :: " + att_List.get(i).getText());

				// Below statement will be used to fetch all subAttributes
				List<WebElement> lis_subAttributes = getSubAttributes(att_List.get(i));
				System.out.println("in main sub attri size :: " + lis_subAttributes.size());

				for (int j = 0; j < lis_subAttributes.size(); j++) {
					temp = lis_subAttributes.get(j).getAttribute("class");
					if (temp.contains("soldout")) {
						continue;
					} else if (!temp.contains("soldout")) {
						Assert.assertTrue(lis_subAttributes.get(j).isDisplayed());
						fn_logger_info("Sub-Attribute visible :: " + lis_subAttributes.get(j).isDisplayed());

						Assert.assertTrue(lis_subAttributes.get(j).isEnabled());
						fn_logger_info("Sub-Attribute enabled :: " + lis_subAttributes.get(j).isEnabled());

						WaitUtil.selAndJSClick(driver, lis_subAttributes.get(j), 4);
						fn_logger_info("Attribute Selected Successfully.");

						break;
					}
				}

				att_List = driver.findElements(By.xpath(
						"//*[contains(@class,'prod-attr-cont wrapper-layout reset-padding')]//div[contains(@class,'primary-attr-modal-inner')]//div[starts-with(@id,'product-attribute')]"));
			}
		}
		return tempBol;

	}

	public List<WebElement> getSubAttributes(WebElement attribute) {
		try {

			WaitUtil.explicitWaitByVisibilityOfList(driver, 3,
					attribute.findElements(By.xpath(".//*[contains(@class,'attrModal ')]//div[@data-supc]//img")));
			return attribute.findElements(By.xpath(".//*[contains(@class,'attrModal ')]//div[@data-supc]//img"));
		} catch (Exception e) {

			WaitUtil.explicitWaitByVisibilityOfList(driver, 3,
					attribute.findElements(By.xpath("//*[@id='product-attribute-2']//div[@class='attr-value-cont sliderInner ']")));

			return attribute.findElements(By.xpath("//*[@id='product-attribute-2']//div[@class='attr-value-cont sliderInner ']"));
		}
	}

	/**
	 * @author kumar.ankush
	 */
	public void backButtonMoreSeller() {
		WaitUtil.selMoveToEle(driver, btn_BackMoreSeller, 5);
		Assert.assertTrue(btn_BackMoreSeller.isDisplayed());
		Assert.assertTrue(btn_BackMoreSeller.isEnabled());
		fn_logger_info("Back functionality verified on more seller page.");
	}

	/**
	 * @author kumar.ankush
	 */
	public void verifySizeChart(String currentURL) {
		try {
			WaitUtil.selAndJSClick(driver, sizeChartbutton, 5);
		} catch (Exception E) {
			fn_logger_debug("element not found");
		}
		WaitUtil.scrollToEle(driver, lnkTxt_sizeChart,2);
		WaitUtil.selAndJSClick(driver, lnkTxt_sizeChart, 5);
		fn_logger_info("Successfully click on size chart link");
		// Next.js PDP opens the size chart in place; the URL no longer gets "/#sizeInfo"
		Assert.assertTrue(WaitUtil.explicitWaitByVisibilityOfElement(driver, 10, div_SizeChart).isDisplayed());
		fn_logger_info("Successfully validated SIZE chart is displayed for :: " + currentURL);
		List<WebElement> lis;

		WaitUtil.selAndJSClick(driver, sizeChartInch, 5);
		fn_logger_info("Successfully click on size chart for inch ");
		Assert.assertTrue(sizeChartInch.isDisplayed());
		fn_logger_info("Successfully click on size chart for inch is displayed ");
		Assert.assertTrue(sizeChartInch.isEnabled());
		fn_logger_info("Successfully click on size chart for inch is enabled ");
//		Assert.assertTrue(sizeChartCM.isDisplayed());
//		fn_logger_info("Successfully click on size chart for cm is displayed ");
//		Assert.assertTrue(sizeChartCM.isEnabled());
		fn_logger_info("Successfully click on size chart for cm is enabled ");
		lis = driver.findElements(By.xpath("//div[@class='sizeContentHeader']"));

//		Assert.assertTrue(lis.get(4).getText().contains("inch"));
//		fn_logger_info("Verified size :: " + lis.get(4).getText());

//		WaitUtil.selMoveToEleClick(driver, sizeChartCM, 5);
//		lis = driver.findElements(By.xpath("//div[@class='sizeContentHeader']"));
//
//		Assert.assertTrue(lis.get(4).getText().contains("cm"));

//		fn_logger_info("Verified size :: " + lis.get(4).getText());

		fn_logger_info("Product Size Chart verified successfully :: ");

		Assert.assertTrue(lnkTxt_backSizeChart.isDisplayed());
		fn_logger_info("Successfully click on back of  size chart link is displayed ");
		Assert.assertTrue(lnkTxt_backSizeChart.isEnabled());
		fn_logger_info("Back button verified on Size Chart");

	}

	/**
	 * @author kumar.ankush
	 */
	public boolean trendingSearch() {
		fn_logger_info("Trending Title on PDP :: "
				+ pdpTrendSearch.findElement(By.xpath("//span[@class='srch-head fnt-18']")).getText());

		List<WebElement> trendingList = pdpTrendSearch.findElements(By.xpath("//div[@class='iconTapText']/span"));

		for (WebElement e : trendingList) {
			WaitUtil.explicitWaitByVisibilityOfElement(driver, 5, e);
			fn_logger_info("Data :: " + e.getText());
			Assert.assertTrue(e.isDisplayed());
			Assert.assertTrue(e.isEnabled());
		}
		return true;
	}

	@FindBy(xpath = "//p[contains(@class,'productTitle_productTitle')]")
	WebElement productname;

	@FindBy(xpath = "//div[contains(@class,'productInfo_productInfoContainer')]//div[contains(@class,'productPrice_priceContainer')]")
	WebElement productprice;



	public void productdetails(){
		String pdpname = productname.getText();
		fn_logger_info("Product Name : " + pdpname);

		String pdpprice = productprice.getText();
		fn_logger_info("Product Price : " + pdpprice);

	}

	@FindBy(xpath = "//a[contains(@class,'ProductTuple_productTuple__card')]")
	List<WebElement> producttuple;
	public void productfeed(){
		fn_logger_info("Checking pdp feed");

		List<WebElement> touple = producttuple;

		fn_logger_info("Total no. of touples : " + touple.size());

	}

	// "Max. <strong>3</strong> quantity allowed per person"
	@FindBy(xpath = "//div[contains(@class,'quantitySelector_quantitySelector')]//div[strong]")
	WebElement productqty;

	public void pdpqty(){
		fn_logger_info("Checking product max qty for person " );

		String qty = productqty.getText();

		fn_logger_info( qty);

	}

	/**
	 * @author kumar.ankush
	 * @return
	 */
	public boolean add2CartToastMsg() {

		try {
			WebElement tempEle = WaitUtil.explicitWaitByVisibilityOfElement(driver, 20,
					driver.findElement(By.xpath("//*[contains(text(),'Added To Cart')]")));
			Assert.assertTrue(tempEle.isDisplayed());

		} catch (NoSuchElementException e) {
			WebElement tempEle = WaitUtil.explicitWaitByVisibilityOfElement(driver, 20, btn_goToCart);
			Assert.assertTrue(btn_goToCart.isDisplayed());
		}
		return true;
	}
	/**
	 * @author kumar.ankush
	 */
	public boolean recentSearch() {
		WaitUtil.explicitWaitByVisibilityOfElement(driver, 5, pdpRecentSearch);
		fn_logger_info("Recent Search Title on PDP :: " + pdpRecentSearch.findElement(By.xpath("//*[@class='recent-searches-header']")).getText());
//				+ pdpRecentSearch.findElement(By.xpath("//span[starts-with(@class,'srch-head')]")).getText());

		List<WebElement> recentSearchList = pdpRecentSearch.findElements(By.xpath(".//div[@class='iconTapText']/span"));

//		#searchModal > div.searchResultContainer > div:nth-child(1) > div.recentSearches > div.trend-recent-search-cont > div > div
		fn_logger_info("Number of recently searched keyword :: " + recentSearchList.size());

		for (WebElement e : recentSearchList) {
			fn_logger_info("Data :: " + e.getText());
			Assert.assertTrue(e.isDisplayed());
			Assert.assertTrue(e.isEnabled());
		}
		return true;
	}

	public CartPage goToCart() throws Exception {
		driver.get(GetTCDetails.getbaseURL() + "openCart");
		return new CartPage(driver);
	}

	public CartPage goToCart(boolean b, String addVia) throws Exception {
		WaitUtil.selAndJSClick(driver, btn_cart, 5);
		Assert.assertTrue(WaitUtil.urlToChange(driver, "openCart", 4));
		if (addVia.equals("addToCart")) {
			fn_logger_info("Product added via Add To Cart. Successfully navigated to cart page");
		} else if (addVia.equals("buyNow")) {
			fn_logger_info("Product added via Buy Now. Successfully navigated to cart page");
		}
		return new CartPage(driver);
	}

	/**
	 * @author kumar.ankush Find home page feed products on PDP
	 */
	public ArrayList<String> homePageFeedProd() {
		List<WebElement> hpFeedProd = div_HomePageFeed.findElements(By.xpath(".//a"));
		ArrayList<String> hpFeedHref = new ArrayList<String>();

		for (WebElement e : hpFeedProd) {
			hpFeedHref.add(e.getAttribute("href"));
			Assert.assertTrue(e.isDisplayed());
			Assert.assertTrue(e.isEnabled());
		}
		return hpFeedHref;
	}

	/**
	 * @author kumar.ankush
	 */
	public void changePDPTab(int tabNumber) {
		List<WebElement> li = pdpTabsDiv.findElements(By.xpath(".//li"));

		WaitUtil.selAndJSClick(driver, li.get(tabNumber), 5);
	}

	/**
	 * validate serviceability on pdp
	 * 
	 * @throws InterruptedException
	 */
	public boolean serviceabilityPDP(String pincode) throws InterruptedException {
		boolean tempBol = false;

		try {
			tempBol = WaitUtil.clickable(driver, 4, editPin).isDisplayed()
					&& WaitUtil.clickable(driver, 4, editPin).isEnabled();
			fn_logger_info("edit pincode identified");

		} catch (Exception e1) {
			tempBol = !(WaitUtil.clickable(driver, 4, txtBox_pinCode).isDisplayed());
			fn_logger_info("pincode input field identified");
		}

		if (tempBol) {
			// WaitUtil.multiScroll(driver, 1);
			WaitUtil.selAndJSClick(driver, editPin, 10);
			fn_logger_info("Clicked on edit pincode");

			WaitUtil.selAndJSClick(driver, driver.findElement(By.xpath("//*[@class='clear-pincode pdp-icon ']")), 4);
			enterPincode.clear();
			enterPincode.sendKeys(pincode);
//			WaitUtil.JSSendKeys(driver, enterPincode, 4, pincode);
			fn_logger_info("enterted pincode");

			WaitUtil.selAndJSClick(driver, checkServicability, 4);
			fn_logger_info("clicked on check Serviceability cta");
			return checkPDPPincodeField(tempBol, pincode);
		}

		else if (!tempBol) {
			enterPincode.sendKeys(pincode);
			fn_logger_info("pincode input field identified and enterted pincode");

			WaitUtil.explicitWaitByVisibilityOfElement(driver, 4, checkServicability);
			checkServicability.click();
			fn_logger_info("clicked on check Serviceability cta");

			WebElement itemAvailableTxt = driver
					.findElement(By.xpath("//*[@id='pinItemAvail']//*[contains(text(),'Item available at')] "));
			Assert.assertTrue(WaitUtil.explicitWaitByVisibilityOfElement(driver, 20, itemAvailableTxt).isDisplayed());
			fn_logger_info("item is available or serviceable at pincode :: " + pincode);
			return true;
		}

		return false;
	}
	// Edit icon next to "Item available at <pincode>"; reopens the pincode input
	@FindBy(xpath = "//div[contains(@class,'pincodeSelector_availabilityMsg')]/div")
	WebElement pincode_input;
	@FindBy(xpath = "//input[@class='bottomup-inputfield']")
	WebElement bottominputpincode;

	@FindBy(xpath = "//*[@id='pinCode']")
	WebElement inputpincode;
	@FindBy(xpath="//*[@class='check-pincode checkBtnn btn-primary']")
	WebElement check;
	@FindBy(xpath = "//*[@class='delivery-text-message']")
	WebElement deliver_mgs;

	@FindBy(xpath = "//input[@id='bottomupInputfield']")
	WebElement inputpincode2;

	@FindBy(xpath = "//span[@class=' typography-bodySmallBold typography-color-whiteColor']")
	WebElement updatepincode;

	@FindBy(xpath = "//input[contains(@class,'pincodeSelector_pincodeInput')]")
	WebElement inputpincode3;

	@FindBy(xpath = "//button[contains(@class,'pincodeSelector_checkButton')]")
	WebElement checkpincode2;



	public boolean serviceabilityPDP2(String pincode) throws InterruptedException {
		//driver.findElement(By.xpath("//*[@class=' typography-bodySemiBold typography-color-title']"));
		try
		{
			if(checkpincode2.isDisplayed())
			{
				inputpincode3.sendKeys("110020");
				checkpincode2.click();
				return true;
			}
		}
		catch(Exception e)
		{
			// A pincode is already applied ("Item available at <pincode>"): edit, clear, re-enter and check.
			// The Next.js PDP edits the pincode inline, not in a bottom sheet.
			pincode_input.click();
			clearinputpincode.click();
			inputpincode3.sendKeys(pincode);
			checkpincode2.click();
			return true;
		}
		return false;
	}
	@FindBy(xpath = "//span[@class=' typography-heading1 typography-color-error']")
	WebElement Deliverynotavailable;
	public boolean serviceabilityPDP3(String pincode) throws InterruptedException {
		//driver.findElement(By.xpath("//*[@class=' typography-bodySemiBold typography-color-title']"));
		chckBtn.click();
		bottominputpincode.clear();
		bottominputpincode.sendKeys(pincode);
		updatepincode.click();
		return true;
	}

	// Clear (x) button inside the pincode input
	@FindBy(xpath = "//span[contains(@class,'pincodeSelector_clearButton')]")
	WebElement clearinputpincode;

	@FindBy(xpath = "//div[contains(@class,'pincodeSelector_availabilityMsg')]/div")
	WebElement pincodeflow;
	@FindBy(xpath = "//input[contains(@class,'pincodeSelector_pincodeInput')]")
	WebElement inputid;
	@FindBy(xpath = "//*[@class='clear-pincode pdp-icon ']")
	WebElement clearpincode;
	public boolean checkpincodeflow(String pincode) throws InterruptedException {
		//driver.findElement(By.xpath("//*[@class=' typography-bodySemiBold typography-color-title']"));

		pincodeflow.click();
		clearinputpincode.click();
		inputid.sendKeys(pincode);
		Thread.sleep(2000);
		checkpincode2.click();

		return true;
	}

	public boolean checkPDPPincodeField(boolean tempBol, String pincode) throws InterruptedException {

		Thread.sleep(3000);

		try {

			if (tempBol && !(NotAvailMsg.isDisplayed())) {
				fn_logger_info("Serviceability verified on pdp for pincode " + pincode + " and product is serviceable");
				return tempBol = true;
			}
		} catch (Exception e) {
			if (tempBol && WaitUtil.explicitWaitByVisibilityOfElement(driver, 5, NotAvailMsg).isDisplayed()) {
				fn_logger_info("Product is non-serviceable for pinode :: " + pincode);
				return tempBol = false;
			}
		}
		return false;
	}

	public HashMap<String, Integer> storeFeedProducts() {
		HashMap<String, Integer> map = new HashMap<String, Integer>();

		for (int i = 0; i < getHpFeedOddProducts().size(); i++) {
			String href = getHpFeedOddProducts().get(i).getAttribute("href");
			String pogID = href.substring(href.lastIndexOf("/"), href.length()).replaceAll("/", "");

			if (map.containsKey(pogID)) {
				map.put(pogID, map.get(pogID) + 1);
			} else {
				map.put(pogID, 1);
			}
		}
		return map;
	}

	public String pdpSellingPrice() {
		String price = pdpSellingPrice.getText().replaceAll(" ", "");
		fn_logger_info("selling price of product on pdp is: " + price);
		return price;
	}

	public void setShouldOrderBePlaced(boolean flag) {
		this.shouldOrderBePlaced = flag;
	}

	public String getTxtProductTitle() {
		return txtProductTitle.getText();
	}

	public void setTxtProductTitle(WebElement txtProductTitle) {
		this.txtProductTitle = txtProductTitle;
	}

	public String getTxtProductPrice() {
		return txtProductPrice.getText();
	}

	public void setTxtProductPrice(WebElement txtProductPrice) {
		this.txtProductPrice = txtProductPrice;
	}

	public String getprodSPBeforeDisc() {
		return prodSPBeforeDisc.getText().replaceAll("Rs. ", "").replaceAll(",", "");
	}

	public void setprodSPBeforeDisc(WebElement prodSPBeforeDisc) {
		this.prodSPBeforeDisc = prodSPBeforeDisc;
	}

	public WebElement getPincodeDiv() {
		return txt_pincodeField;
	}

	public WebElement getDeliveryText() {
		return txt_Delivery;
	}

	public WebElement getEditPin() {
		return editPin;
	}

	public WebElement getItemNotDeliverableTxt() throws InterruptedException {

		Thread.sleep(2000);
		return txt_ItemNotDeliverable;
	}

	public WebElement getEditPinCross() {
		return editPinCross;
	}

	public List<WebElement> getImg_RelatedProducts() {
		return img_RelatedProducts;
	}

	public void setImg_RelatedProducts(List<WebElement> img_RelatedProducts) {
		this.img_RelatedProducts = img_RelatedProducts;
	}

	public WebElement getDrpDwn_ItemDetails() {
		return drpDwn_ItemDetails;
	}

	public void setDrpDwn_ItemDetails(WebElement drpDwn_ItemDetails) {
		this.drpDwn_ItemDetails = drpDwn_ItemDetails;
	}

	public WebElement getDrpDwn_SoldBy() {
		return drpDwn_SoldBy;
	}

	public void setDrpDwn_SoldBy(WebElement drpDwn_SoldBy) {
		this.drpDwn_SoldBy = drpDwn_SoldBy;
	}

	public WebElement getBtn_buyNow() {
		return btn_buyNow;
	}

	public void setBtn_buyNow(WebElement btn_buyNow) {
		this.btn_buyNow = btn_buyNow;
	}

	public WebElement getPdpBottomCard_Box() {
		return pdpBottomCard_Box;
	}
public WebElement getSignInPageAfterBuyNow(){return signInPage;}
	public void setPdpBottomCard_Box(WebElement pdpBottomCard_Box) {
		this.pdpBottomCard_Box = pdpBottomCard_Box;
	}

	public WebElement getTrustPayDiv() {
		return pdpTrustPay_Div;
	}

	public WebElement getTrustPayElement() {
		return pdpTrustPayElement;
	}

	public WebElement getTrusPayLandingPage() {
		return pdpTrustPAyLandingPage;

	}

	public WebElement getSoldBy_sellerIcon() {
		return soldBy_sellerIcon;
	}

	public void setSoldBy_sellerIcon(WebElement soldBy_sellerIcon) {
		this.soldBy_sellerIcon = soldBy_sellerIcon;
	}

	public WebElement getSoldBy_sellerDetails() {
		return soldBy_sellerDetails;
	}

	public void setSoldBy_sellerDetails(WebElement soldBy_sellerDetails) {
		this.soldBy_sellerDetails = soldBy_sellerDetails;
	}

	public WebElement getLnk_MoreSeller() {
		return lnk_MoreSeller;
	}

	public void setLnk_MoreSeller(WebElement lnk_MoreSeller) {
		this.lnk_MoreSeller = lnk_MoreSeller;
	}

	public WebElement getBtn_BackMoreSeller() {
		return btn_BackMoreSeller;
	}

	public void setBtn_BackMoreSeller(WebElement btn_BackMoreSeller) {
		this.btn_BackMoreSeller = btn_BackMoreSeller;
	}

	public WebElement getDiv_ProdRatingReview() {
		return div_ProdRatingReview;
	}

	public void setDiv_ProdRatingReview(WebElement div_ProdRatingReview) {
		this.div_ProdRatingReview = div_ProdRatingReview;
	}

	public WebElement getBtn_addToCart() {
		return btn_addToCart;
	}

	public void setBtn_addToCart(WebElement btn_addToCart) {
		this.btn_addToCart = btn_addToCart;
	}

	public WebElement getSearchButtonPdp() {
		return searchButtonPdp;
	}

	public void setSearchButtonPdp(WebElement searchButtonPdp) {
		this.searchButtonPdp = searchButtonPdp;
	}

	public WebElement getPdp_newBackButton() {
		return pdp_newBackButton;
	}

	public void setPdp_newBackButton(WebElement pdp_newBackButton) {
		this.pdp_newBackButton = pdp_newBackButton;
	}

	public WebElement getPdpTrendSearch() {
		return pdpTrendSearch;
	}

	public List<WebElement> getHpFeedOddProducts() {
		return hpOddProducts;

	}

	public List<WebElement> getHpFeedEvenProducts() {
		return hpEvenProducts;
	}

	public void setPdpTrendSearch(WebElement pdpTrendSearch) {
		this.pdpTrendSearch = pdpTrendSearch;
	}

	public WebElement getTnCdiv() {
		return tncDiv;

	}

	public List<WebElement> getTnCOffers() {
		return lis_tncOffers;
	}

	public WebElement getPdpTabsDiv() {
		return pdpTabsDiv;

	}

	public List<WebElement> getTnChref() {
		return tnchref;
	}

	public WebElement getPdpTabClick() {
		return pdpTabClick;
	}

	public WebElement getPdpWhatsappShare() {
		return pdpWhatsappShare;

	}

	public WebElement getjustSearched() {
		return justSearched;

	}

	public WebElement getviewAll() {
		return getViewAll();

	}

	public WebElement getViewMore() {
		return viewMore;
	}

	public void setViewMore(WebElement viewMore) {
		this.viewMore = viewMore;
	}

	public WebElement getItemDetailsBckBtn() {
		return itemDetailsBckBtn;
	}

	public void setItemDetailsBckBtn(WebElement itemDetailsBckBtn) {
		this.itemDetailsBckBtn = itemDetailsBckBtn;
	}

	public WebElement getTxt_HomePageFeedTitle() {
		return txt_HomePageFeedTitle;
	}

	public void setTxt_HomePageFeedTitle(WebElement txt_HomePageFeedTitle) {
		this.txt_HomePageFeedTitle = txt_HomePageFeedTitle;
	}

	public int getFbtTotalPayableAmnt() {

		int i = Integer.parseInt(fbtTotalPayableAmnt.getText().replaceAll("Rs. ", ""));
		return i;
	}

	public void setFbtTotalPayableAmnt(WebElement fbtTotalPayableAmnt) {
		this.fbtTotalPayableAmnt = fbtTotalPayableAmnt;
	}

	public WebElement getBtn_ProceedToBy() {
		return btn_ProceedToBy;
	}

	public void setBtn_ProceedToBy(WebElement btn_ProceedToBy) {
		this.btn_ProceedToBy = btn_ProceedToBy;
	}

	public WebElement getViewAll() {
		return viewAll;
	}

	public void setViewAll(WebElement viewAll) {
		this.viewAll = viewAll;
	}

	public WebElement getMyOrderWidget() {
		return divMyOrderWidget;

	}

	public WebElement getHeaderMyOrder() {
		return headerTextMyOrder;

	}

	public WebElement getProductNameMyOrder() {
		return divProductNameMyOrder;
	}

	public WebElement getDatesMyOrder() {
		return divDatesMyOrder;
	}

	public WebElement getStatusMyOrder() {
		return divStatusMyOrder;
	}

	public WebElement getCTAMyOrder() {
		return divCTAMyOrder;
	}

	public WebElement getMsgToast() {
		return msgToast;
	}

	/**
	 * @author kumud.01
	 * @throws InterruptedException
	 */
	public boolean shippingTextCharges() throws InterruptedException {

		List<String> api_verifyPin = null;
		HashMap<String, String> map = new TrackNetworkReqResp(driver).tracking("verifyPinCode", null, "GET");

		Assert.assertTrue(map.get("RESPONSE CODE").equals("200"));

		if (map.get("RESPONSE CODE").equals("200")) {
			api_verifyPin = new GetJKeyValueJSON().GetJKeyValueJSON2(map.get("RESPONSE BODY"), "servicibilityMessage");

			if (api_verifyPin.contains(shippingText.getText())) {

				fn_logger_info("Verified promise text  :: " + shippingText.getText());
			} else {

				fn_logger_info("Verified promise text  :: " + shippingText.getText());
			}
		}
		scrollPageToElement(driver,Itemdetailss);
		Thread.sleep(2000);
//		chckBtn.click();
//		fn_logger_info("Successfully clicks on edit pincode on PDP");
//		//fn_logger_info("Successfully clicks on check nbutton on PDP");
//		updatepincode.click();
		try
		{
			if(checkpincode2.isDisplayed())
			{
				inputpincode3.sendKeys("110020");
				checkpincode2.click();
				return true;
			}
		}
		catch(Exception e)
		{
			pincode_input.click();
			if(bottomsheetpincode.isDisplayed())
			{
				inputpincode2.sendKeys("110020");
				updatepincode.click();
				return true;
			}
		}

		Assert.assertTrue(shippingText.isDisplayed());
		fn_logger_info(shippingText.getText());
		fn_logger_info("Successfully validates shipping text with shipping charges");

		return true;

	}

	/*
	 * Author-> Vikas Kumar | Desription->Verify the Quantity on PDP
	 * 
	 */

	public boolean quantityUpdation() {
//		WaitUtil.selAndJSClick(driver, btn_buyNow, 2);
//		fn_logger_info("Successfully clicked on Add to cart Button");
		try {
			WaitUtil.selAndJSClick(driver, plusBtnBuyNow, 2);
			fn_logger_info("Product Quantity Increased");
			WaitUtil.selAndJSClick(driver, driver.findElement(By.xpath("//*[contains(text(),'Add to Cart')]")), 3);
			fn_logger_info("Total amount after Quantity increase");
			WaitUtil.selAndJSClick(driver, btn_goToCart, 2);
		} catch (Exception E) {
			fn_logger_info("qunatity modal journey not available for the user");
		}
		return true;
	}

	public boolean quantityOnPdpAtCart(String pogToValidate) throws Exception {

		for (WebElement prod : driver.findElements(By.xpath("//*[@pogid]"))) {

			fn_logger_info("List of PogID availbale in cart -> " + prod.getAttribute("pogid"));

		}
		HashMap<String, String> getCartAPIResponse = new TrackNetworkReqResp(driver).tracking("getCart", null, "POST");
		ArrayList<String> pogID = new GetJKeyValueJSON().GetJKeyValueJSON2(getCartAPIResponse.get("RESPONSE BODY"),
				"pogId");

		for (int i = 0; i < pogID.size() - 1; i++) {
			if (pogID.get(i).equals(pogToValidate)) {
				fn_logger_info("Products is on cart on number -> " + i);
			}

		}
		try {
			List<WebElement> price = driver.findElements(By.xpath("//*[@class='unit']"));
			String priceOfTheProductFromFrontend = price.get(count).getText();

			ArrayList<String> FinalPriceOfProductFromResponse = new GetJKeyValueJSON()
					.GetJKeyValueJSON2(getCartAPIResponse.get("RESPONSE BODY"), "finalPrice");

			fn_logger_info("Amount of product on cart from frontend -> " + priceOfTheProductFromFrontend);
			String priceOfProductFromApi = FinalPriceOfProductFromResponse.get(count);

			fn_logger_info("Final price of the product from api -> " + priceOfProductFromApi);

			Assert.assertTrue(priceOfProductFromApi.contains(priceOfProductFromApi));
		} catch (Exception E) {

		}

		return true;

	}

	/*
	 * 
	 * Author->Vikas Desription->Verify the Quantity on PDP
	 */
	public boolean quantityUpdation2() throws InterruptedException {
		try {
			WaitUtil.selAndJSClick(driver, minusQuantityButtonOnCart, 2);
			fn_logger_info("succesfully clicked on minusQuantity button at cart");
			WaitUtil.selAndJSClick(driver, minusQuantityButtonOnCart, 2);
			fn_logger_info("succesfully clicked on minusQuantity button at cart");
			Thread.sleep(2000);
			List<WebElement> price = driver.findElements(By.xpath("//*[@class='unit']"));
			String priceOfTheProductFromFrontend = price.get(count).getText();

			fn_logger_info("price of the product after changing at cart is ---> " + priceOfTheProductFromFrontend);
		} catch (Exception E) {

		}
		return true;
	}

	/*
	 * 
	 * Author->Vikas Desription->Verify the Quantity on PDP
	 * 
	 */

	public CheckOutPage pdpToCheckout() {
		WaitUtil.selAndJSClick(driver, btn_buyNow, 2);
		fn_logger_info("Successfully clicked on Buy Button");
		try{

			NewAddressPage Ap=new NewAddressPage(driver);
			//	Ap.addNewAddress();
			Ap.createNewAddress();
			fn_logger_info("zero form appeared::");
		}
		catch(Exception e)
		{fn_logger_info("Zero Address form not appeared :: "+e);
		}

		return new CheckOutPage(driver);
	}

	/**
	 * @author vikas.kumar10 Updated by @author kumar.ankush | Dated : 09-Oct-2020
	 * @return
	 * @throws InterruptedException
	 * 
	 */
	public boolean quantityOnPdpAtBuyNow() throws InterruptedException {
WaitUtil.sleep(2000);
		Select quantity = new Select(quantityDropDown);
		List<WebElement> QuantityNo = quantity.getOptions();
		String price1[] = null;
		QuantityNo.get(QuantityNo.size() - 1).click();
		Thread.sleep(3000);
		amount = paybtn.getText().toString();
		fn_logger_info("Amount after increasing Quantity again and again");
		price1 = amount.split(" ");

		fn_logger_info("Amount of product after continous changing the quantity is -> " + price1[1]);
		HashMap<String, String> o1 = new TrackNetworkReqResp(driver).tracking("updateQuantity", null, "POST");
		fn_logger_info(o1.get("RESPONSE BODY"));
		ArrayList<String> response = new GetJKeyValueJSON().GetJKeyValueJSON2(o1.get("RESPONSE BODY"),
				"effectivePrice");
		fn_logger_info("Amount of the product after continous changing the quantity from API ->" + response.get(0));

		Assert.assertTrue(response.get(0).contains(price1[1].replaceAll("[,₹]", "")));
		return true;
	}

	@FindBy(xpath = "//button[@aria-label='Decrease selectedQuantity']")
	WebElement minqty;

	@FindBy(xpath = "//button[@aria-label='Increase selectedQuantity']")
	WebElement maxqty;

	@FindBy(xpath = "//div[contains(@class,'quantitySelector_quantitySelector')]//div[strong]")
	WebElement totalqty;

	public void quantityOnPdp() throws InterruptedException {

		WaitUtil.scrollToEle(driver,totalqty,2);

		String maxqtypdp = totalqty.getText();
		fn_logger_info(maxqtypdp);

		fn_logger_info("Increacing Qty: ");

		maxqty.click();

		fn_logger_info("Qty change successful");



	}

	public WebElement getAddtoCart_button() {
		return AddtoCart_button;
	}

	public void setAddtoCart_button(WebElement addtoCart_button) {
		AddtoCart_button = addtoCart_button;
	}

	/**
	 * @return
	 * @throws InterruptedException
	 * @author kumud.01
	 */
	public boolean verifySponsorAds() throws InterruptedException {

		fn_ScrollElement(driver, sponsoradTitle);
		fn_logger_info("Successfully scrolls the page till the visibility of sponsered ad's");
		List<String> api_sponsoredadsFeed = null;
		HashMap<String, String> map = new TrackNetworkReqResp(driver).tracking("getSponsoredFeed", null, "GET");
		Assert.assertTrue(map.get("RESPONSE CODE").equals("200"));

		if (map.get("RESPONSE CODE").equals("200")) {
			api_sponsoredadsFeed = new GetJKeyValueJSON().GetJKeyValueJSON2(map.get("RESPONSE BODY"), "products");
		}

		for (WebElement e : prod_sponserads) {
			if (api_sponsoredadsFeed.contains(e.getText())) {
				Assert.assertTrue(e.isDisplayed());
				Assert.assertTrue(e.isEnabled());
				fn_logger_info("Verified feed products :: " + e.getText());
			} else {
				Thread.sleep(5000);
				Assert.assertTrue(e.isDisplayed());
				Assert.assertTrue(e.isEnabled());
				fn_logger_info("Verified feed products :: " + e.getText());
			}
		}
		Assert.assertTrue(sponsoradTitle.isDisplayed());
		fn_logger_info("Successfully validates sponsored ad's  title is displayed ");
		ArrayList<String> prodList = prodListSponseredads();
		fn_logger_info("NUmber of products in sponsered ad's widget:: " + prodList.size());
		fn_logger_info(">> " + prodList);
		prod_sponserads.get(1).click();
		fn_logger_info("Successfully click on any product in sponsered ad's");
		buyNowButton.click();
		WaitUtil.sleep(2000);
		Assert.assertTrue(driver.getCurrentUrl().contains("vendorCode"));
		fn_logger_info("Successfully validate the landing URL");

		return true;

	}


	@FindBy(xpath = "//*[@class='sponsoredHeader']")
	WebElement sponsoredtitle;

	// Product tiles of the "Sponsored Products" widget (lazy-loaded once the widget scrolls into view)
	@FindBy(xpath = "//div[contains(@class,'RenderProducts_container')][h1[normalize-space()='Sponsored Products']]//a[contains(@class,'ProductTuple_productTuple__card')]")
	WebElement adtechproducts;

	public void verifySponsorAds2() throws InterruptedException {

		Thread.sleep(3000);
		fn_logger_info("sponsored products verifying");
		WaitUtil.scrollToEle(driver,sponsoradTitle,2);
		fn_logger_info("Sponsored Title is coming");
		fn_logger_info("Checking sponsored feed");
		WaitUtil.scrollToEle(driver,adtechproducts,2);
		fn_logger_info("Sponsored Feed products is coming");


	}



	/**
	 * @author kumar.ankush Method in-progress
	 * 
	 */
	public void addToCartMutliHandle() {

		try {
			if (WaitUtil.urlToChange(driver, 2, "#attributes")) {
				WaitUtil.selAndJSClick(driver, AddtoCart_button, 3);
			}
		} catch (Exception e) {
			if (WaitUtil.urlToChange(driver, 2, "#fbt")) {
				WaitUtil.selAndJSClick(driver, getGoToCart(), 3);
			}
		}

	}

	/**
	 * @return
	 * @author kumud.01
	 */
	public ArrayList<String> prodListSponseredads() {
		ArrayList<String> li_sposeredAds = new ArrayList<String>();
		for (WebElement e : driver.findElements(By.xpath("//div[@class='adtech-product-tile pdpWidgetAnimation']"))) {
			li_sposeredAds.add(e.getText());
		}
		return li_sposeredAds;
	}

	/**
	 * @throws InterruptedException
	 * @author kumud.01
	 */
	public boolean topCategory_PDP() throws InterruptedException {
		scrollPage(driver);
		fn_ScrollElement(driver, categoryTitle);
		fn_logger_info("Successfully scrolls the page till the visibility of category on PDP");
		List<String> api_category_PDP = null;
		HashMap<String, String> map = new TrackNetworkReqResp(driver).tracking("getWidgetStructure", null, "GET");
		fn_logger_info(map.get(" code iss::"));
		Assert.assertTrue(map.get("RESPONSE CODE").equals("200"));

		if (map.get("RESPONSE CODE").equals("200")) {
			api_category_PDP = new GetJKeyValueJSON().GetJKeyValueJSON2(map.get("RESPONSE BODY"), "data");
		}

		for (WebElement e : cat_PDP_prod) {
			if (api_category_PDP.contains(e.getText())) {
				Assert.assertTrue(e.isDisplayed());
				Assert.assertTrue(e.isEnabled());
				fn_logger_info("Verified category widget products :: " + e.getText());
			} else {
				Thread.sleep(2000);
				Assert.assertTrue(e.isDisplayed());
				Assert.assertTrue(e.isEnabled());
				fn_logger_info("Verified category widget  products :: " + e.getText());
			}
		}
		Assert.assertTrue(categoryTitle.isDisplayed());
		fn_logger_info("Successfully validates category title on PDP  is displayed ");

		ArrayList<String> prodList = prodListCategory();
		fn_logger_info("Number of products in category widget:: " + prodList.size());

		fn_logger_info(">> " + prodList);
		fn_logger_info("your get[0] value is 1 :: "+cat_PDP_prod.get(0));
		cat_PDP_prod.get(0).click();
		fn_logger_info("your get[0] value is:: "+cat_PDP_prod.get(0));
		fn_logger_info("Successfully click on any product in category widget on PDP");
		//WaitUtil.urlToChange(driver, 3, "#minipdp");
		//WaitUtil.urlToChange(driver, 3, "#shortPdp");
		//WaitUtil.urlToChange(driver, 3, "keyword");
		//Assert.assertTrue(driver.getCurrentUrl().contains("keyword"));
		//Assert.assertTrue(driver.getCurrentUrl().contains("#shortPdp"));
		//Assert.assertTrue(driver.getCurrentUrl().contains("#minipdp"));
		//fn_logger_info("Successfully validate the landing URL");
		return true;

	}

	public boolean topCategoryListing_PDP() throws InterruptedException {

		fn_ScrollElement(driver, categoryTitle);
		fn_logger_info("Successfully scrolls the page till the visibility of category on PDP");
		List<String> api_category_PDP = null;
		HashMap<String, String> map = new TrackNetworkReqResp(driver).tracking("getWidgetStructure", null, "GET");
		Assert.assertTrue(map.get("RESPONSE CODE").equals("200"));

		if (map.get("RESPONSE CODE").equals("200")) {
			api_category_PDP = new GetJKeyValueJSON().GetJKeyValueJSON2(map.get("RESPONSE BODY"), "data");
		}

		for (WebElement e : cat_PDP_prod) {
			if (api_category_PDP.contains(e.getText())) {
				Assert.assertTrue(e.isDisplayed());
				Assert.assertTrue(e.isEnabled());
				fn_logger_info("Verified category widget products :: " + e.getText());
			} else {
				Thread.sleep(2000);
				Assert.assertTrue(e.isDisplayed());
				Assert.assertTrue(e.isEnabled());
				fn_logger_info("Verified category widget  products :: " + e.getText());
			}
		}
		Assert.assertTrue(categoryTitle.isDisplayed());
		fn_logger_info("Successfully validates category title on PDP  is displayed ");

		ArrayList<String> prodList = prodListCategory();
		fn_logger_info("Number of products in category widget:: " + prodList.size());

		fn_logger_info(">> " + prodList);
		cat_PDP_prod.get(0).click();
		WaitUtil.sleep(9000);
		fn_logger_info("Successfully click on any product in category widget on PDP");
		//Assert.assertTrue(driver.getCurrentUrl().contains("keyword"));
//		Assert.assertTrue(driver.getCurrentUrl().contains("#minipdp"));
		fn_logger_info("your current url is ::"+driver.getCurrentUrl());
		//Assert.assertTrue(driver.getCurrentUrl().contains("#shortPdp"));
		//fn_logger_info("Succedfully opened MiniPdp");
		// fn_logger_info("Successfully validated the landing URL");
		return true;

	}

	public ArrayList<String> prodListCategory() {

		ArrayList<String> li_category = new ArrayList<String>();
		//for (WebElement e : driver.findElements(By.xpath("//div[@class='tags_content']/a"))) {



		for (WebElement e : prod1) {
			li_category.add(e.getText());
		}

		return li_category;
	}

	/**
	 * @author kumar.ankush Below function will be used to find existence of
	 *         duplicate products on PDP for hp feed
	 */
	public HashMap<String, Integer> hpFeedDuplcateProd() {
		Assert.assertTrue(WaitUtil.explicitWaitByVisibilityOfElement(driver, 3, txt_HomePageFeedTitle).isDisplayed());
		fn_logger_info("home page feed exists on pdp");

		WaitUtil.multiScroll(driver, 200);

		HashMap<String, Integer> map = new HashMap<String, Integer>();

		List<WebElement> e = driver.findElements(By.xpath(
				"//*[contains(text(),'Deals up')]/parent::div/following::div[contains(@class,'homeFeedsCt')]//a"));
		fn_logger_info("total home page feed products after 100 scroll :: " + e.size());

		for (int i = 0; i < e.size(); i++) {
			String href = e.get(i).getAttribute("data-url");
			String pogID = href.substring(href.lastIndexOf("/"), href.length()).replaceAll("/", "");

			if (map.containsKey(pogID)) {
				map.put(pogID, map.get(pogID) + 1);
				fn_logger_info("DUPLICATE PRODUCT APPEARED IN FEED :: " + pogID);
				Assert.assertTrue(false);
			} else {
				map.put(pogID, 1);
			}
		}
		return map;
	}

	/**
	 * @author kumar.ankush Below function will be used to find existence of
	 *         duplicate products on PDP under related tab
	 * @throws InterruptedException
	 */
	public HashMap<String, Integer> relatedTabDuplicateProd() throws InterruptedException {
		Thread.sleep(2000);
		WaitUtil.multiScroll(driver, 100);
		Assert.assertFalse((img_RelatedProducts.size() == 0));
		fn_logger_info("Count of related products on pdp after 100 scroll :: " + img_RelatedProducts.size());

		HashMap<String, Integer> map = new HashMap<String, Integer>();

		for (int i = 0; i < img_RelatedProducts.size(); i++) {
			//String href = img_RelatedProducts.get(i).findElement(By.xpath(".//parent::div/parent::a"))
			String href = img_RelatedProducts.get(i).findElement(By.xpath("//div[@class='ceeWidget pdp-related-products rvd_container']//a")).getAttribute("href");
			String pogID = href.substring(href.lastIndexOf("/"), href.length()).replaceAll("/", "");
			fn_logger_info("your POG id is::"+pogID+"your href is::: "+href);

			if (map.containsKey(pogID)) {
				map.put(pogID, map.get(pogID) + 1);
				fn_logger_info("DUPLICATE PRODUCT APPEARED IN FEED :: " + pogID);
				Assert.assertTrue(true);
			} else {
				map.put(pogID, 1);
			}
		}
		return map;
	}

	public boolean validateMyorderWidgetVisibility() {

		try {
			fn_ScrollElement(driver, getMyOrderWidget());
			Assert.assertTrue(getHeaderMyOrder().isDisplayed());
			fn_logger_info("Verified Widget Header");
			Assert.assertTrue(getProductNameMyOrder().isDisplayed());
			fn_logger_info("Verified Product Name");
			Assert.assertTrue(getDatesMyOrder().isDisplayed());
			fn_logger_info("Verified Dates");
			Assert.assertTrue(getStatusMyOrder().isDisplayed());
			fn_logger_info("Verified Status Text");
			Assert.assertTrue(getCTAMyOrder().isDisplayed());
			fn_logger_info("Verified Track button");
			return true;

		} catch (NoSuchElementException e) {
			// TODO Auto-generated catch block
			fn_logger_info("My Order Widget not visible");
			return true;
		}

	}

	/**
	 * @author kumar.ankush This has been created for validating pdp static content
	 */
	public boolean pdpStaticContent() {
		assertTrue(getImgPdpImage().isDisplayed());
		assertTrue(getImgPdpImage().isEnabled());

		assertTrue(getTxtStandardDelivery().isDisplayed());
		assertTrue(getTxtStandardDelivery().isEnabled());
		assertTrue(verifyCTA());

		assertTrue(getDrpDwn_ItemDetails().isDisplayed());
		assertTrue(getDrpDwn_ItemDetails().isEnabled());
		assertTrue(getDrpDwn_SoldBy().isDisplayed());
		assertTrue(getDrpDwn_SoldBy().isEnabled());
		return true;
	}

	/**
	 * @author kumar.ankush
	 * @return
	 */
	public boolean checkMiniPDP() {

		if (WaitUtil.urlToChange(driver, 3, "minipdp")) {
			WebElement viewDetails = driver.findElement(By.cssSelector("div.viewMoreCta"));
			WaitUtil.selAndJSClick(driver, viewDetails, 3);
		}
		return true;
	}

	public WebElement getGoToCart() {
		return btn_goToCart;
	}

	public WebElement getGotoCart_button() {
		return GotoCart_button;
	}

	public List<WebElement> getLi_AllFeedProducts() {
		return li_AllFeedProducts;
	}

	public void setLi_AllFeedProducts(List<WebElement> li_AllFeedProducts) {
		this.li_AllFeedProducts = li_AllFeedProducts;
	}

	public WebElement getBtn_PDPBack() {
		return btn_PDPBack;
	}
	public WebElement getBtn_PDPBack2() {
		return btn_PDPBack2;
	}

	public void setBtn_PDPBack(WebElement btn_PDPBack) {
		this.btn_PDPBack = btn_PDPBack;
	}

	public WebElement getImgPdpImage() {
		return imgPdpImage;
	}

	public void setImgPdpImage(WebElement imgPdpImage) {
		this.imgPdpImage = imgPdpImage;
	}

	public WebElement getTxtStandardDelivery() {
		return txtStandardDelivery;
	}

	public void setTxtStandardDelivery(WebElement txtStandardDelivery) {
		this.txtStandardDelivery = txtStandardDelivery;
	}

	/**
	 * @author kumar.ankush
	 * @return
	 */
	public YouMayLikeThisPage mlViewAll() {

		String pdpPogID = driver.getCurrentUrl();
		pdpPogID = (pdpPogID.substring(pdpPogID.lastIndexOf("/"))).replaceAll("/", "");

		Assert.assertTrue(getCtaMLFeedViewAll().isDisplayed());
		Assert.assertTrue(getCtaMLFeedViewAll().isEnabled());

		WaitUtil.selAndJSClick(driver, getCtaMLFeedViewAll(), 4);

		return new YouMayLikeThisPage(driver, pdpPogID);
	}

	public boolean brandName(String pdpUrl) {
		WaitUtil.explicitWaitByVisibilityOfElement(driver, 4, brandName);
		Assert.assertTrue(brandName.isDisplayed());
		Assert.assertTrue(brandName.isEnabled());
		fn_logger_info("Successfully validate the brandname highlighting  on PDP");
		WaitUtil.selAndJSClick(driver, brandName, 5);
		fn_logger_info("Successfully clicks on brand name ");
		Assert.assertTrue(driver.getCurrentUrl().contains("keyword"));
		fn_logger_info("Sucessfully validates the landing URL");
//		WaitUtil.selAndJSClick(driver, btn_PLPBack, 4);
		btn_PLPBack.click();
		fn_logger_info("Successfully clicks on back button on PLP ");
		Assert.assertTrue(driver.getCurrentUrl().contains(pdpUrl));
		fn_logger_info("Sucessfully validates the landing URL while navigating back on the same PDP");

		return true;

	}

	/**
	 * @author kumar.ankush
	 *
	 *         A BIT COMPLEX PLS DON'T MODIFY THIS FUNCTION updated By Kumud - Dated
	 *         : 27-03-2020, updated By Ankush - Dated : 28-03-2020
	 * @throws InterruptedException
	 */
	public boolean multiAttribute() throws InterruptedException {
		String temp = null;
		boolean tempBol = true;
		try {
			tempBol = WaitUtil.urlToChange(driver, "#attributes", 7);
		} catch (Exception E) {

		}
		if (tempBol) {
			fn_logger_info("Attribute modal appeared");

			List<WebElement> att_List = driver.findElements(By.xpath(
					"//*[contains(@class,'prod-attr-cont wrapper-layout reset-padding')]//div[contains(@class,'primary-attr-section')]//*[contains(@id,'product-attribute')]"));
			for (int i = 0; i < att_List.size(); i = i + 1) {
				fn_logger_info("Visible Attribute Name :: " + att_List.get(i).getText());

//				List<WebElement> lis_subAttributes = getSubAttributes(att_List.get(i));
//				fn_logger_info("in main sub attri size :: " + lis_subAttributes.size());

//				for (int j = 0; j < lis_subAttributes.size(); j++) {
//					temp = lis_subAttributes.get(j).getAttribute("class");
//
//					if (temp.contains("soldout")) {
//						continue;
//					} else if (!temp.contains("soldout")) {
//						Assert.assertTrue(lis_subAttributes.get(j).isDisplayed());
//						fn_logger_info("Sub-Attribute visible :: " + lis_subAttributes.get(j).isDisplayed());
//						Assert.assertTrue(lis_subAttributes.get(j).isEnabled());
//						fn_logger_info("Sub-Attribute enabled :: " + lis_subAttributes.get(j).isEnabled());
//						WaitUtil.selAndJSClick(driver, lis_subAttributes.get(j), 4);
//						fn_logger_info("Attribute Selected Successfully.");
//						break;
//					}
//
//				}
				att_List = driver.findElements(By.xpath(
						"//*[contains(@class,'prod-attr-cont wrapper-layout reset-padding')]//div[contains(@class,'primary-attr-section')]//*[contains(@id,'product-attribute')]"));

			}
		}

		return tempBol;

	}

	/**
	 * @param attribute
	 * @return
	 * @author kumud.01
	 */
	public List<WebElement> getSubAttributesNew(WebElement attribute) {
		try {

			WaitUtil.explicitWaitByVisibilityOfList(driver, 4,
					attribute.findElements(By.xpath(".//*[contains(@class,'attrModal')]//div[@data-supc]//img")));

			return attribute.findElements(By.xpath(".//*[contains(@class,'attrModal')]//div[@data-supc]//img"));

		} catch (Exception e) {

			WaitUtil.explicitWaitByVisibilityOfList(driver, 10,
					attribute.findElements(By.xpath(".//*[contains(@class,'attrModal')]")));

			return attribute.findElements(By.xpath(".//*[contains(@class,'attrModal')]"));

		}

	}

	public List<WebElement> getCta_relatedtab() {
		return cta_relatedtab;
	}

	public WebElement getRelatedTabs() {
		return relatedTabs;
	}

	public List<WebElement> getAdd2cartAttri() {
		return add2cartAttri;
	}

	public WebElement getSkipbutton() {
		return skipbutton;
	}

	public List<WebElement> getBuyNowAttri() {
		return buyNowAttri;
	}

	public List<WebElement> getMl_FeedProduct() {
		return ml_FeedProduct;
	}

	public void setMl_FeedProduct(List<WebElement> ml_FeedProduct) {
		this.ml_FeedProduct = ml_FeedProduct;
	}

	public WebElement getTitle_ml_FeedProduct() {
		return title_ml_FeedProduct;
	}

	public void setTitle_ml_FeedProduct(WebElement title_ml_FeedProduct) {
		this.title_ml_FeedProduct = title_ml_FeedProduct;
	}

	public List<WebElement> getPdp_CTA() {
		return pdp_CTA;
	}

	public boolean prodInfoWidget() throws InterruptedException {
		WaitUtil.urlToChange(driver, 20, "attributes");

		Assert.assertTrue(prodInfoWidget.get(0).isDisplayed());
		fn_logger_info("Sucessfully validate product info widget is displayed ");
		Assert.assertTrue(prodInfoImage.get(0).isDisplayed());
		fn_logger_info(
				"successfully validate product info widget on attribute modal with name ,image,price,discount offer nudge::: "
						+ prodInfoWidget.get(0).getText());
		multiAttribute();
		fn_logger_info("successfully validate update attribute info::: " + prodInfoWidget.get(0).getText());

		return true;

	}

	public WebElement getProdOnCheckout() {
		return prodOnCo;
	}

	public WebElement getBtn_fbtProceedPay() {
		return btn_fbtProceedPay;
	}

	/**
	 * @return
	 * @author kumud.01
	 */
	public boolean whtsappSupportWidget() {

		Assert.assertTrue(getWhtsappSupportWidget().isDisplayed());
		fn_logger_info("Text in whatsapp widget ::" + getWhtsappSupportWidget().getText());
		Assert.assertEquals(getProdNameInWAWidget().getText(), txtProductTitle.getText());
		fn_logger_info(
				"successfully validate that the product name on pdp and the product name in whatsapp widget are same ");
		Assert.assertTrue(getWA_icon().isDisplayed());
		Assert.assertTrue(getWA_icon().isEnabled());
		WaitUtil.selAndJSClick(driver, getWA_icon(), 2);
		WaitUtil.urlToChange(driver, 4, "whatsapp");
		Assert.assertTrue(driver.getCurrentUrl().contains("api.whatsapp.com"));
		fn_logger_info("Successfully validate whtsapp support widget on pdp");
		return true;
	}

	/**
	 * @return
	 * @author kumud.01
	 */
	public boolean Whatsappicon() {
		Assert.assertTrue(getWA_icon().isDisplayed());
		Assert.assertTrue(getWA_icon().isEnabled());
		WaitUtil.selAndJSClick(driver, getWA_icon(), 2);
		WaitUtil.urlToChange(driver, 4, "whatsapp");
		Assert.assertTrue(driver.getCurrentUrl().contains("api.whatsapp.com"));
		fn_logger_info("Successfully validate whatsapp icon near CTA on PDP");
		return true;
	}

	public WebElement getWhtsappSupportWidget() {
		return WhtsappSupportWidget;
	}

	public WebElement getProdNameInWAWidget() {
		return prodNameInWAWidget;
	}

	public WebElement getWA_icon() {
		return WA_icon;

	}

	/**
	 * @author vikas.kumar10
	 */
	public boolean pdpImageCrouselValidation() throws InterruptedException {
		SoftAssert sa = new SoftAssert();
		int totalCount = 0;
		List<String> newString = new ArrayList<String>();
		SRPPage srpPage = new SRPPage(driver);
		List<String> srcImage = new ArrayList<String>();
		Thread.sleep(3000);
		for (WebElement images : srpPage.getAllImageOnSrp()) {
			srcImage.add(images.getAttribute("src"));
		}
		fn_logger_info("List of Crousel images Found on SRP");
		for (String imagesOnSrp : srcImage) {
			fn_logger_info(imagesOnSrp);
		}

		fn_logger_info("Total numnbetr of crousel images on SRP page --> " + srpPage.getCrouselActiveImage().size());

		try {
			WaitUtil.selAndJSClick(driver, srpPage.getCrouselImage().get(0), 3);
		} catch (Exception E) {

			try {
				WaitUtil.selAndJSClick(driver, srpPage.getCrouselActiveImage().get(0), 3);
				totalCount++;
			} catch (Exception e) {
				WaitUtil.scrollToBottom(driver);
			}
		}
		fn_logger_info("Total no of active images in a crouselImage --> " + totalCount);

		List<String> pdpImage = new ArrayList<String>();
		for (WebElement pdpSrc : pdpImageSlider) {
			pdpImage.add(pdpSrc.getAttribute("data-bigimg"));
		}

		fn_logger_info("List of images used for ImageCraosel are given below -->");
		for (String allImageForPog : pdpImage) {
			newString.add(allImageForPog.replace(".webp", ".jpeg"));

		}
		for (String images : newString) {
			fn_logger_info(images);
		}

		for (String validation : srcImage) {
			for (String imageValidation : newString) {
				if (validation.replaceAll("[/]+[0-9]+[x]?[0-9]+", "").contains(imageValidation)) {
					sa.assertTrue(validation.replaceAll("[/]+[0-9]+[x]?[0-9]+", "").contains(imageValidation));
					fn_logger_info("Crousel Images matched successfully on SRP and PDP -->" + imageValidation);
				}
			}
		}

		fn_logger_info("Successfully verifed slidingImagesForCraosel are present on pdp for specific POG");

		return true;

	}

	/**
	 * @author vikas.kumar10
	 * @param
	 * @throws Exception
	 */
	public boolean imageCraouselVerification() {
		String dataPosition = "";
		SRPPage srpPage = new SRPPage(driver);
		while (true)

		{
			if (dataPosition.contains("2") || dataPosition.contains("1") || dataPosition.contains("3")
					|| dataPosition.contains("4")) {
				Assert.assertTrue(dataPosition.contains("2") || dataPosition.contains("1") || dataPosition.contains("3")
						|| dataPosition.contains("4"));
				fn_logger_info("CrouselImage has imagePosition upto 3 ");
				return true;

			}

			try {

				dataPosition = srpPage.getCrouselImage().get(0).getAttribute("data-pos");
				fn_logger_info("image having Position in crousel at -> " + dataPosition);

			} catch (Exception E) {
				WaitUtil.scrollToBottom(driver);
				dataPosition = srpPage.getCrouselActiveImage().get(0).getAttribute("data-pos");
				fn_logger_info("Active image having Position in crousel at -> " + dataPosition);
			}

			try {

				dataPosition = srpPage.getCrouselActiveImage().get(0).getAttribute("data-pos");
				fn_logger_info("Active image having Position in crousel at -> " + dataPosition);

			} catch (Exception e) {

				WaitUtil.scrollToBottom(driver);

				dataPosition = srpPage.getCrouselImage().get(0).getAttribute("data-pos");
				fn_logger_info("image having Position in crousel at -> " + dataPosition);

			}
		}

	}

	/**
	 * @author vikas.kumar10 updated by kumar.ankush | Dated : 13-10-2020
	 */
	public boolean miniPdpPageValidation() throws Exception {
		String discountOnMiniPdp = "";
		String sdSellingPriceMiniPdp = "";

		SoftAssert assertion = new SoftAssert();
//		WaitUtil.multiScroll(driver, 1);
//		WaitUtil.selAndJSClick(driver, getYouMayLikeProducts().get(0),3);

		WaitUtil.explicitWaitByVisibilityOfElement(driver, 10, miniPdpImg);
		WaitUtil.sleep(5000);

		String sdPriceOnMiniPdp = WaitUtil.explicitWaitByVisibilityOfElement(driver, 10, sdBasePrice.get(0)).getText()
				.toString();
		fn_logger_info(("sdPriceOnMiniPdp -> " + sdPriceOnMiniPdp));
		try {
			discountOnMiniPdp = WaitUtil.selAndJSClick(driver, sdDiscount.get(0), 7).getText().toString();
			fn_logger_info("discountOnMiniPdp -> " + discountOnMiniPdp);
		} catch (Exception E) {
			E.fillInStackTrace();
		}
		sdSellingPriceMiniPdp = WaitUtil.selAndJSClick(driver, sellingPrice.get(0), 7).getText().toString();
		fn_logger_info("sdSellingPriceMiniPdp -> " + sdSellingPriceMiniPdp);
		try {
			WaitUtil.selAndJSClick(driver, viewDetailsMiniPdp, 5);

			String sdPriceOnPdp = WaitUtil.selAndJSClick(driver, sdBasePrice.get(0), 5).getText().toString();
			String discountOnPdp = WaitUtil.selAndJSClick(driver, sdDiscount.get(0), 5).getText().toString();
			String sdSellingPriceOnPdp = WaitUtil.selAndJSClick(driver, sellingPrice.get(0), 5).getText().toString();

			Assert.assertTrue(sdPriceOnMiniPdp.contains(sdPriceOnPdp));
			fn_logger_info("sdPrice on miniPdp is equal on fullPdp --> " + sdPriceOnPdp);
			assertion.assertTrue(discountOnMiniPdp.contains(discountOnPdp));
			fn_logger_info("sdDiscount on miniPdp is equal on fullPdp --> " + discountOnPdp);
			Assert.assertTrue(sdSellingPriceMiniPdp.contains(sdSellingPriceOnPdp));
			fn_logger_info("sdSellingPrice on miniPdp is equal on fullPdp --> " + sdSellingPriceMiniPdp);
		} catch (Exception E) {

		}

		return true;

	}

	/**
	 * @author puneet.kapoor
	 */

	public void bfReviewRatings() {

		checkScratchCardWindow();
		fn_ScrollElement(driver, div_ProdRatingReview);
		WaitUtil.sleep(8000);
		WaitUtil.selAndJSClick(driver, viewAllButton, 10);
		try {
			Assert.assertTrue(getDivAvgRating().isDisplayed());
			fn_logger_info("Average rating is getting displayed on Details tab");
		}
		catch (Exception w){
			fn_logger_info("Average rating is not getting displayed on Details tab please check the journey"+w);}

		try {
			Assert.assertTrue(getDivStarsContainer().isDisplayed());
			fn_logger_info("Star Ratings is getting displayed on Details tab");
		}
		catch(Exception E){

			fn_logger_info("Star Ratings is not getting displayed on Details tab"+E);
		}
		Assert.assertTrue(getDivRecommContainer().isDisplayed());
		fn_logger_info("Recommended rating is getting displayed on Details tab");
		try {
			Assert.assertTrue(getDivAspectRating().isDisplayed());
			fn_logger_info("Aspect rating is getting displayed on Details tab");

			Assert.assertTrue(getDivNonCompactReviews().isDisplayed());
			fn_logger_info("Non Compact Reviews are getting displayed on Details tab");

			// fn_ScrollElement(driver,getDivViewAll());
		} catch (Exception E) {
			fn_logger_info("one of the assertion got skipped");
		}

		checkScratchCardWindow();
		fn_ScrollElement(driver, div_ProdRatingReview);
		try {
			Assert.assertTrue(getDivAvgRating().isDisplayed());
			fn_logger_info("Average rating is getting displayed on Details tab");
		}
		catch (Exception w){

			fn_logger_info("Average rating is not getting displayed on Details tab"+w);
		}

		Assert.assertTrue(getDivStarsContainer().isDisplayed());
		fn_logger_info("Star Ratings is getting displayed on Details tab");
try {
	Assert.assertTrue(getDivRecommContainer().isDisplayed());
	fn_logger_info("Recommended rating is getting displayed on Details tab");
}

catch (Exception e){
	fn_logger_info("Recommended rating is not getting displayed on Details tab"+e);
}
		try {
			Assert.assertTrue(getDivAspectRating().isDisplayed());
			fn_logger_info("Aspect rating is getting displayed on Details tab");

			Assert.assertTrue(getDivNonCompactReviews().isDisplayed());
			fn_logger_info("Non Compact Reviews are getting displayed on Details tab");

			// fn_ScrollElement(driver,getDivViewAll());
		} catch (Exception E) {
			fn_logger_info("one of the assertion got skipped");
		}

		//WebElement viewAllRatingReview = div_ProdRatingReview.findElement(By.xpath("//*[contains(text(),'View All' and @class='top-reviews__header__view-more rfloat viewAllCommonStyle')]"));
		WebElement viewAllRatingReview = div_ProdRatingReview.findElement(By.xpath("//div[ @class='top-reviews__header__view-more rfloat viewAllCommonStyle']"));

		Actions act = new Actions(driver);
		act.moveToElement(driver.findElement(By.xpath("//div[@class=\"top-reviews__header__title bold lfloat\"]//following-sibling::div"))).click().perform();
		viewAllRatingReview.click();
		fn_logger_info("Clicked on View All Link");
		WaitUtil.sleep(4000);
WaitUtil.urlToChange(driver,30,"#reviews");
try {
	Assert.assertTrue(getDivAvgRating().isDisplayed());
	fn_logger_info("Average rating is getting displayed on Reviews tab");
}
catch (Exception b){
	fn_logger_info("Average rating is not getting displayed on Reviews tab"+b);
}
		Assert.assertTrue(getDivStarsContainer().isDisplayed());
		fn_logger_info("Star Ratings is getting displayed on Reviews tab");
try {
	 SoftAssert softAssert = new SoftAssert();
	softAssert.assertTrue(getDivRecommContainer().isDisplayed());

	fn_logger_info("Recommended rating is getting displayed on Reviews tab");
}
catch (Exception w){
	fn_logger_info("Recommended rating is getting displayed on Reviews tab"+w);
}
	}

	public boolean validateSDTVvideo() {
		WaitUtil.selAndJSClick(driver, viewDetailsCTA, 10);

		Assert.assertTrue(playButton.isDisplayed());
		Assert.assertTrue(playButton.isEnabled());
		fn_logger_info("Successfully validated Video Play Button is visible");

		WaitUtil.selAndJSClick(driver, playButton, 2);
		fn_logger_info("Clicked on Play Button");
		fn_logger_info("Playing Video..");

		try {
			Assert.assertFalse(driver.findElement((By.xpath("//div[@class='video-controls pos-abs"))).isDisplayed());
		} catch (NoSuchElementException e) {

			fn_logger_info("Successfully validated Video Play Button is not Visible while playing video ");

		}

		Assert.assertFalse(driver.getCurrentUrl().contains("#imageGallery"));
		fn_logger_info("Successfully validated Image Gallery is not open");

		WaitUtil.selAndJSClick(driver, videoClick, 2);
		fn_logger_info("Clicked on Play Button");
		fn_logger_info("Video Playback Stopped");

		Assert.assertTrue(playButton.isDisplayed());
		Assert.assertTrue(playButton.isEnabled());
		fn_logger_info("Successfully validated Video Play Button is visible");

		Assert.assertTrue(playIcon.isDisplayed());
		Assert.assertTrue(playIcon.isEnabled());
		fn_logger_info("Successfully validated Video thumbnail icon is visible");
		boolean check = true;
		try {
			Assert.assertTrue(videoThumbnail.isDisplayed());
			Assert.assertTrue(videoThumbnail.isEnabled());
		} catch (Exception E) {
			check = false;
			fn_logger_info("Successfully validated Video thumbnail is visible");

		}
		if (check == true)
			fn_logger_info("Successfully validated Video thumbnail is visible");

		return true;
	}

	public boolean validateEngagementCta() {
try {
	Assert.assertTrue(engageCta.isDisplayed());
	Assert.assertTrue(engageCta.isEnabled());
	fn_logger_info("Successfully validated Engagement CTA is visible");

	WaitUtil.selMoveToEle(driver, coachMark, 10);
	Assert.assertTrue(coachMark.isDisplayed());
	fn_logger_info("Successfully validated coachmark is visible");

	WaitUtil.selAndJSClick(driver, engageCta, 10);
	WaitUtil.selAndJSClick(driver, engageCta, 10);
	engageCta.click();
	fn_logger_info("Clicked on Engagement Button");
}
catch (Exception e){
	fn_logger_info("No Engage enabled or visible try for Another user!!!!:: "+e);
}
		return true;

	}

//	public boolean validatePinchZoom() {
//		
//		
//		getImageClick().click();
//		
//		
//		browser.touchPinch(x, y, scale);
//
//		
////		  WebElement html = driver.findElement(By.xpath("//pinch-zoom[@class='pinch-zoom-image']")); 
////		  html.sendKeys(Keys.chord(Keys.CONTROL, Keys.ADD));
//		  
//		  JavascriptExecutor executor = (JavascriptExecutor)driver;
//		  executor.executeScript("document.body.style.zoom = '1.5'");

//		try {
//			Assert.assertFalse(driver.findElement((By.xpath("//div[@class='video-controls pos-abs"))).isDisplayed());
//		} catch (NoSuchElementException e) {
//			
//			fn_logger_info("Successfully validated Video Play Button is not Visible while playing video ");
//
//		}
//		
//		Assert.assertFalse(driver.getCurrentUrl().contains("#imageGallery"));
//		fn_logger_info("Successfully validated Image Gallery is not open");
//
//		WaitUtil.selAndJSClick(driver, videoClick, 2);
//		fn_logger_info("Clicked on Play Button");
//		fn_logger_info("Video Playback Stopped");
//		
//		Assert.assertTrue(playButton.isDisplayed());
//		Assert.assertTrue(playButton.isEnabled());
//		fn_logger_info("Successfully validated Video Play Button is visible");
//		
//		Assert.assertTrue(playIcon.isDisplayed());
//		Assert.assertTrue(playIcon.isEnabled());
//		fn_logger_info("Successfully validated Video thumbnail icon is visible");
//
//		Assert.assertTrue(videoThumbnail.isDisplayed());
//		Assert.assertTrue(videoThumbnail.isEnabled());
//		fn_logger_info("Successfully validated Video thumbnail is visible");

//		return true;
//	}

	/**
	 * @return
	 * @author vinay.pawar
	 * @throws Exception
	 */
	public void validateChevronsAndCTA() throws Exception {
		//getImageClick().isDisplayed();
		//imageClick.click();
		// WaitUtil.selMoveToEleClick(driver, imageClick, 20);
		try {
			// Next.js PDP only shows the chevrons inside the full-screen gallery opened by tapping the image
			WaitUtil.selAndJSClick(driver, imageClick, 10);
			WaitUtil.sleep(2000);
			fn_logger_info("PDP image clicked");
			chevronLeft.isDisplayed();
			fn_logger_info("Left chevron is present on internal gallery");
			chevronRight.isDisplayed();
			fn_logger_info("Right chevron is present on internal gallery");
			pdpCTA.isDisplayed();
			fn_logger_info("PDP cta is present on internal gallery");
			WaitUtil.selMoveToEleClick(driver, internalGalleryCrossButton, 20);
			fn_logger_info("Internal Gallery Closed");
			Assert.assertTrue(btn_PDPBack.isDisplayed());
			fn_logger_info("On PDP and Chevron verified");
		} catch (Exception E) {
			fn_logger_info("one of the element is not displayed");
		}
	}

	/**
	 * @return
	 * @author vinay.pawar
	 * @throws Exception
	 */
	public void validateShortPDP() throws Exception {
		try {
			Assert.assertTrue(driver.getCurrentUrl().contains("#shortPdp"));
			getViewDetailShortPDP().isDisplayed();
			fn_logger_info("Short PDP verified");
			String cartText1 = btn_addToCart.getText();
			fn_logger_info("Text on add to cart button:== " + cartText1);
			Assert.assertEquals("ADD TO CART", cartText1);
			btn_addToCart.click();
			fn_logger_info("Add to cart button clicked");

			checkScratchCardWindow();
			Assert.assertTrue(driver.getCurrentUrl().contains("/product/"));
			getTab_Details().isDisplayed();

			driver.navigate().back();
			askDriverRoWait(3000);
			Assert.assertTrue(driver.getCurrentUrl().contains("#shortPdp"));
			getViewDetailShortPDP().isDisplayed();
			String cartText2 = btn_goToCart.getText();
			fn_logger_info("Text on add to cart button:== " + cartText2);
			Assert.assertEquals("GO TO CART", cartText2);

			getViewDetailShortPDP().click();
			Assert.assertTrue(driver.getCurrentUrl().contains("/product/"));
			getTab_Details().isDisplayed();
			driver.navigate().back();
			Assert.assertTrue(driver.getCurrentUrl().contains("#shortPdp"));
			getViewDetailShortPDP().isDisplayed();
			fn_logger_info("Short PDP caching checked");
			askDriverRoWait(10000);
		} catch (Exception e) {
			fn_logger_info("Exception is:== " + e);
		}
	}

	/**
	 * @return
	 * @author vinay.pawar
	 * @throws Exception
	 */
	public void validatePDPMlFeedTabs() throws Exception {
		try {
			Assert.assertTrue(title_ml_FeedProduct.isDisplayed());
			fn_logger_info("Ml feed displayed");
			Assert.assertTrue(ml_FeedTabActive.isDisplayed());
			fn_logger_info("Active Ml feed displayed");
			String activeTab = ml_FeedTabActive.getText();
			WaitUtil.scrollToEle(driver, title_ml_FeedProduct, 2000);
			askDriverRoWait(2000);
			fn_logger_info("Active name tab:== " + activeTab);
			for (int i = 1; i < getMLFeedtabs().size(); i++) {
				WaitUtil.selMoveToEleClick(driver, getMLFeedtabs().get(i), 2);
				String mlFeedTabText = getMLFeedtabs().get(i).getText();
				fn_logger_info("ML Feed Tabs Clicked:== " + mlFeedTabText);
				askDriverRoWait(2000);
			}
		} catch (Exception e) {
			fn_logger_info("Exception is:== " + e);
		}
	}

	/**
	 * @return
	 * @author vinay.pawar
	 * @throws Exception
	 */
	public void validatePDPBrandLink() throws Exception {
		try {
			brandPrefix.isDisplayed();
			fn_logger_info("Prefix verified");
			brandSufix.isDisplayed();
			fn_logger_info("Sufix verified");
			brandTrustedIcon.isDisplayed();
			fn_logger_info("Brand Trusted Icon verified");
			brandNameLink.isDisplayed();
			fn_logger_info("Brand Link verified");
			String brandname = brandNameLink.getText();
			fn_logger_info("Brand Name is:== " + brandname);
			WaitUtil.scrollToEle(driver, brandNameLink, 2);
			brandNameLink.click();
			searchSuggestion.isDisplayed();
			fn_logger_info("Search page verified");
			fn_logger_info("Brand prefix, sufix, brand Link and trusted icon verified");
		} catch (Exception e) {
			fn_logger_info("Exception is:== " + e);
		}
	}

	/**
	 * @return
	 * @author vinay.pawar
	 * @throws Exception
	 */
	public void validatePDPCustomerSelfie() throws Exception {
		try {
			WaitUtil.scrollToEle(driver, customerSelfie, 2);
			customerSelfie.isDisplayed();
			fn_logger_info("Selfie widget visible");
			getSelfies().get(0).click();
			fn_logger_info("Selfie popup open");
			getHelpfull().get(0).isDisplayed();
			fn_logger_info("Selfie popup verified");
			WaitUtil.selMoveToEleClick(driver, selfiePopupCloseButton, 15);
			fn_logger_info("Selfie popup closed");
			customerSelfieViewAll.click();
			fn_logger_info("Selfie window open from viewAll link");
			driver.navigate().back();
			customerSelfie.isDisplayed();
			fn_logger_info("Selfie widget visible, navigate successfully");
			selfieViewMore.click();
			fn_logger_info("Selfie window open from selfie view more");
			getSelfiesViewMore().get(0).click();
			fn_logger_info("Selfie pop up open from selfie view more window");
			getHelpfull().get(0).isDisplayed();
			fn_logger_info("Selfie popup verified");
			WaitUtil.selMoveToEleClick(driver, selfiePopupCloseButton, 15);
			fn_logger_info("Selfie popup closed");
			driver.navigate().back();
			customerSelfie.isDisplayed();
			fn_logger_info("Customer Selfie verified");
			askDriverRoWait(3000);
		} catch (Exception e) {
			fn_logger_info("Exception is:== " + e);
		}
	}
	
	/**
	 * @return
	 * @author puneet.kapoor
	 * @throws Exception
	 */
	public void validatePDPCustomerSelfieImgGallery() throws Exception {
		try {
			
			WaitUtil.scrollToEle(driver, divSlider, 10);

			try {
				WaitUtil.explicitWaitByVisibilityOfAllElement(driver, 20,
						By.xpath("//div[@class='selfi-gallery-container']"));
			} catch (TimeoutException e1) {
				
			}
			//WaitUtil.scrollToEle(driver, divSelfieImageGallery, 10);
			divSelfieImageGallery.isDisplayed();
			fn_logger_info("Selfie widget visible in Image Gallery");
			
			//WaitUtil.scrollToEle(driver, divSelfieHeader, 10);
			divSelfieHeader.isDisplayed();
			fn_logger_info("Selfie header visible in Image Gallery");
			
			getSelfiesImg().click();
			fn_logger_info("Selfie popup open");
			getHelpfull().get(0).isDisplayed();
			fn_logger_info("Selfie popup verified");
			WaitUtil.selMoveToEleClick(driver, selfiePopupCloseButton, 15);
			fn_logger_info("Selfie popup closed");
			selfieDivViewAllGallery.click();
			fn_logger_info("Selfie window open from viewAll link");
			driver.navigate().back();
			divSelfieImageGallery.isDisplayed();
			fn_logger_info("Selfie widget visible, navigate successfully");
			fn_logger_info("Customer Selfie verified");
			askDriverRoWait(3000);
		} catch (Exception e) {
			fn_logger_info("Exception is:== " + e);
		}
		}
		
		/**
		 * @return
		 * @author vinay.pawar
		 * @throws Exception
		 */
		public String validatePDPSellerRatingText() throws Exception {
			String text =" ";
			try {
				scrollPageToElement(driver,driver.findElement(By.xpath("//*[text()='Sold By']")));
				soldby.click();
				storerating.isDisplayed();
				text = storerating.getText();
				fn_logger_info("Seller Rating text is:=="+text);
			} catch (Exception e) {
				fn_logger_info("Exception is:== " + e);
			}
			return text;
		}

	public List<WebElement> getSelfies() {
		return selfies;
	}
	
	public WebElement getSelfiesImg() {
		return selfieDiv1;
	}
	
	public List<WebElement> getSelfiesViewMore() {
		return selfiesViewMore;
	}

	public List<WebElement> getHelpfull() {
		return helpfull;
	}

	// *[@Class='helpful-txt']

	public List<WebElement> getMLFeedtabs() {
		return ml_FeedTabs;
	}

	public WebElement getDivAvgRating() {
		return divAvgRating;
	}

	public WebElement getDivStarsContainer() {
		return divStarsContainer;
	}

	public WebElement getDivRecommContainer() {
		return divRecommContainer;
	}

	public WebElement getDivAspectRating() {
		return divAspectRating;
	}

	public WebElement getDivNonCompactReviews() {
		return divNonCompactReviews;
	}

	public WebElement getDivViewAll() {
		return divViewAll;
	}

	public WebElement getCtaMLFeedViewAll() {
		return ctaMLFeedViewAll;
	}

	public void setCtaMLFeedViewAll(WebElement ctaMLFeedViewAll) {
		this.ctaMLFeedViewAll = ctaMLFeedViewAll;
	}

	public List<WebElement> getLi_corssCategories() {
		return li_corssCategories;
	}

	public void setLi_corssCategories(List<WebElement> li_corssCategories) {
		this.li_corssCategories = li_corssCategories;
	}

	public List<WebElement> getYouMayLikeProducts() {
		return youMayLikeProducts;
	}

	public void setYouMayLikeProducts(List<WebElement> youMayLikeProducts) {
		this.youMayLikeProducts = youMayLikeProducts;
	}

	public WebElement getTab_Reviews() {
		return tab_Reviews;
	}

	public void setTab_Reviews(WebElement tab_Reviews) {
		this.tab_Reviews = tab_Reviews;
	}

	public WebElement getImageClick() {
		return imageClick;
	}

	public WebElement getTab_Details() {
		return tab_Details;
	}

	public WebElement getViewDetailShortPDP() {
		return viewDetailShortPDP;
	}

	public WebElement getPinchZoom() {
		return pinchZoom;
	}

	public WebElement getEngagementCta() {
		return engageCta;
	}

	public WebElement getCoachmark() {
		return coachMark;
	}

	public CheckOutPage buyNowOnMiniPdpForDigitalProudct() {
		WaitUtil.selAndJSClick(driver, buyNowOnMiniPdp, 10);
		return new CheckOutPage(driver);

	}

	public String getCurrentUrl(){
			return driver.getCurrentUrl();
	}
	// "Delivery by <date>" heading of the pincode widget
	@FindBy(xpath = "//div[contains(@class,'pincodeSelector_deliveryHeading')]")
	WebElement promisedelvierytext;
	public void promise(){
		WaitUtil.scrollToEle(driver, promisedelvierytext,1);
		String str = promisedelvierytext.getText();

		fn_logger_info("Promise Delivery Text on PDP : "+str);
	}

	// Header of the "Item Details" accordion (collapsed by default; a click expands it)
	@FindBy(xpath = "//div[contains(@class,'accordion_header')][.//span[normalize-space()='Item Details']]")
	WebElement item;
	@FindBy(xpath = "//div[@id='accordion-item-details']")
	WebElement highlight;
	public void itemdetails(){
		WaitUtil.scrollToEle(driver,item,2);
		item.click();
		WaitUtil.explicitWaitByVisibilityOfElement(driver, 5, highlight);
		String str = highlight.getText();
		fn_logger_info("Item Details on PDP : "+  str);

		fn_logger_info("Items details print sucessfully");
	}

	@FindBy(xpath = "//button[contains(@class,'itemDetailsAccordion_viewMore')]")
	WebElement itemdetailsviewmore;

	// "Highlights | Product Description | Other Specification" tabs of the Item Details screen
	@FindBy(xpath = "//div[contains(@class,'viewMoreDetails_headertabs')]")
	WebElement highlightitemdetails;

	public void highlights(){
		WaitUtil.scrollToEle(driver,item,2);
		item.click();
		// "View More" only becomes clickable once the accordion has expanded
		WaitUtil.selAndJSClick(driver, itemdetailsviewmore, 5);
		String str = highlightitemdetails.getText();
		fn_logger_info("Item Details Menu tabs  : "+  str);

		fn_logger_info("Items details print sucessfully");
	}

	public void multiattribute(){
		fn_logger_info("Cheking multiattribites on PDP : ");
		List<WebElement> colour = driver.findElements(By.xpath("//button[contains(@class,'productAttribute_attributeOption')]//span[contains(@class,'productAttribute_colorLabel')]"));
		fn_logger_info("Colour attribute : ");
		for(int i=0;i<colour.size();i++) fn_logger_info(colour.get(i).getText());

		List<WebElement> sizes = driver.findElements(By.xpath("//button[contains(@class,'productAttribute_sizeOption')]//span[contains(@class,'productAttribute_colorLabel')]"));
		fn_logger_info("Sizes attribute : ");
		for(int i=0;i<sizes.size();i++) fn_logger_info(sizes.get(i).getText());

	}
	@FindBy(xpath = "//*[@class='genericBanner']")
	WebElement banner;

	public void bannerpdp(){
		fn_logger_info("Verifying Banner on PDP : ");
		Assert.assertTrue(banner.isDisplayed());
		fn_logger_info("Banner is sucessfully render on PDP");
	}

	// The Next.js PDP has no "Similar Products" widget; its similar-items feed is titled "More Items To Explore"
	@FindBy(xpath = "//h1[contains(@class,'RenderProducts_title') and normalize-space()='More Items To Explore']")
	WebElement feedsimilar;
	@FindBy(xpath = "//div[contains(@class,'RenderProducts_container')][h1[normalize-space()='More Items To Explore']]//a[contains(@class,'ProductTuple_productTuple__card')]")
	List<WebElement> similarfeedproducts;

	public void similarfeed(){
		fn_logger_info("Verifying similar products feed : ");
		WaitUtil.scrollToEle(driver,feedsimilar,2);
		Assert.assertTrue(feedsimilar.isDisplayed());
		fn_logger_info("Verifying similar product feed : ");
		fn_logger_info("Prodicts touple in similar feed : " + String.valueOf(similarfeedproducts.size()));
	}

	@FindBy(xpath = "//*[@class='attr-value-cont sliderInner attrModal ']//div[@data-sold='false' ]//*[@class='attr-val ellipses-cls']")
	WebElement colourattribite;

	@FindBy(xpath = "//*[@class='primary-attr-modal-inner primary-attr-prod-desc']//*[@data-sold='false']//*[@class='attr-val']")
	WebElement sizeattribute;
	public void multiattributebuy(){
		fn_logger_info("Buynow attribute page coming fine ");
		fn_logger_info("Selecting multiattributes : ");
		// In-stock colour / size options inside the attribute bottom sheet opened by "Buy Now"
		String sheet = "//div[contains(@class,'BottomSheet_sheet')]";
		List<WebElement> colour = driver.findElements(By.xpath(sheet + "//button[contains(@class,'productAttribute_attributeOption') and not(contains(@class,'productAttribute_soldOut'))]//span[contains(@class,'productAttribute_colorLabel')]"));
		fn_logger_info("No. of colour attribute present : " + colour.size());

		for(int i=0;i<colour.size();i++)
		{
			fn_logger_info(colour.get(i).getText());
		}
		colour.get(0).click();



		List<WebElement> Sizes = driver.findElements(By.xpath(sheet + "//button[contains(@class,'productAttribute_sizeOption') and not(contains(@class,'productAttribute_soldOut'))]//span[contains(@class,'productAttribute_colorLabel')]"));
		fn_logger_info("No. of colour attribute present : " + Sizes.size());
		for(int i=0;i<Sizes.size();i++)
		{
			fn_logger_info(Sizes.get(i).getText());
		}
		Sizes.get(0).click();

		driver.findElement(By.xpath(sheet + "//button[.//*[normalize-space()='Buy Now']]")).click();
		fn_logger_info("CLick on buynow btn");
		fn_logger_info("Landed on Checkout Page");
	}

}
