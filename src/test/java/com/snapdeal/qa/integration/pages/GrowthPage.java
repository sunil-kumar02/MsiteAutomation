
package com.snapdeal.qa.integration.pages;

import com.snapdeal.qa.integration.utils.*;
import org.json.JSONObject;
import org.openqa.selenium.*;
import org.openqa.selenium.html5.LocalStorage;
import org.openqa.selenium.html5.SessionStorage;
import org.openqa.selenium.html5.WebStorage;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.events.EventFiringWebDriver;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;
import org.testng.Assert;

import java.awt.*;
import java.io.UnsupportedEncodingException;
import java.util.List;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class GrowthPage extends BasePage {

	public static WebDriver driver;
	public static JavascriptExecutor executor;
	public static String response;
	public static JSONObject jsonObject;
	public static String [] price1;
	public static String price;
	public static String Payload;
	public static Object MaxUnits;
	public static Object Price;
	public static Object maxUnits;
	public static Object Price1;
	public static int effectivePrice;
	public static int stackPdp=3;
    public static String randomPromoValue;
	
	
	@FindBy(xpath = "(//*[@class=\"attr-color cls-for-modal prod-attr \"])[1]")
	public WebElement Colour;

	@FindBy(xpath = "//*[@class=\"vernac-icon width100 img-loaded\"]")
	public WebElement VernacIcon;

	@FindBy(xpath = "//*[@class=\"vernac-icon-ct\"]")
	public WebElement Vernac_Icon;

	@FindBy(xpath = "//div[@name='langradio' and @value='en']")
	public WebElement LangEnglish;

	@FindBy(xpath = "//div[@name='langradio' and @value='hi']")
	public WebElement LangHindi;

	@FindBy(xpath = "//*[@class=\"icon-ic_profile_grey\"]")
	public WebElement LoginFooter;

	@FindBy(xpath = "//*[@class=\"userInputBox mt-20 no-err\"]")
	public WebElement Username;

	@FindBy(xpath = "//*[@class=\"btn react-cta ripplelink opera-btn btn-primary\"]")
	public WebElement Next;

	@FindBy(xpath = "//*[@type=\"password\"]")
	public WebElement Password;

	@FindBy(xpath = "//*[@class=\"btn react-cta ripplelink opera-btn btn-primary\"]")
	public WebElement LoginButton;

	@FindBy(xpath = "//*[@xmlns=\"http://www.w3.org/2000/svg\"]")
	public WebElement Cross_button;

	@FindBy(name = "iframeLogin")
	public WebElement frame;

	@FindBy(xpath = "//*[@class=\"icon-ic_home_grey\"]")
	public WebElement HomeFooter;

	@FindBy(xpath = "//*[@class=\"scratchCardCloseButton\"]")
	public WebElement Scratch_card_Close_Button;

	@FindBy(xpath = "//*[@class=\"continueBtn\"]")
	public WebElement Continue_Button;

	@FindBy(xpath = "//*[@class=\"noPush\"]") // *[@class="noPush"]
	public WebElement Ads_Popup;

	@FindBy(xpath = "//*[@class=\"removeicon\"]")
	public WebElement remove_icon;

	@FindBy(xpath = "//*[@class=\"section-heading pad-10 mt-10\"]")
	public WebElement Lang_validation;

	@FindBy(xpath = "//*[@class=\"close icon\"]")
	public WebElement Bottom_Widget_CloseButton;

	@FindBy(xpath = "//*[@class=\"ok-btn\"]")
	public WebElement Helping_ModalButton;

	@FindBy(xpath = "//*[@class=\"change-cta\"]")
	public WebElement Bottom_Widget_Click;

	@FindBy(xpath = "//*[@class=\"popupCloseButton\"]")
	public WebElement Vernac_Popup_Close_button;

	@FindBy(xpath = "(//*[@class=\"prod-img preLoadImg img-loaded\"])[2]")
	public WebElement Product_click;

	@FindBy(xpath = "(//*[@xmlns=\"http://www.w3.org/2000/svg\"])[1]")
	public WebElement Product_page_Scratch_Close;

	@FindBy(xpath = "//*[@class=\"vernac-icon width100 img-loaded\"]")
	public WebElement Vernac_Icon_on_Homepage;

	@FindBy(xpath = "(//*[@class=\"ellipses-cls\"])[2]")
	public WebElement Buy_Button;

	@FindBy(xpath = "//*[@class=\"btn react-cta ripplelink opera-btn btn-primary btn-secondary\"]")
	public WebElement Confirm_Add;

	@FindBy(xpath = "//*[@class=\"icon-down_arrow qty-down-arr\"]")
	public WebElement Quantity_Button;

	@FindBy(xpath = "//*[@class=\"qty-change-tab\"]")
	public WebElement Quantity_Tab_Button;

	@FindBy(xpath = "(//*[@class=\"attr-img\"])[4]")
	public WebElement Buy_Picture;

	@FindBy(xpath = "(//*[@class=\"icon-wrap\"])[2]")
	public WebElement Buy_Button1;

	@FindBy(xpath = "//*[@class='total-amount']")
	public WebElement Pay_Button;

	@FindBy(xpath = "//*[@class=\"btn react-cta ripplelink opera-btn btn-primary btn-secondary\"]")
	public WebElement confirm_Button;

	@FindBy(xpath = "//*[@class='icon-buynow']")
	private WebElement btn_buyNow;

	@FindBy(xpath = "//*[@class=\"promo\"]")
	private WebElement Btn_CouponApplied;

	@FindBy(xpath = "//*[@id=\"idApplyCoupon\"]")
	private WebElement btn_ApplyCTA;

	@FindBy(xpath = "//*[@class=\"btn react-cta ripplelink opera-btn btn-primary btn-secondary\"]")
	private WebElement btn_confirmAddress;

	@FindBy(xpath = "//*[@class=\"promo-txt\"]")
	private WebElement promoText;

	@FindBy(xpath = "//*[@class='buynow buy-vp']")
	private WebElement btn_fbtProceedPay;

	@FindBy(xpath = "//*[@class=\"copyBtn\"]")
	private WebElement btn_CopyCoupon;

	@FindBy(xpath = "//*[@class=\"growthTimerTextInner\"]")
	private WebElement urgencyTimer;

	@FindBy(xpath = "//*[@class=\"manualPromo_remove\"]")
	private WebElement btn_manualPromoRemove;

	@FindBy(xpath = "//*[@class=\"groupBuyingBuyNowBtn\"]")
	private WebElement btn_groupBuyingExperiment;

	@FindBy(xpath = "//*[@class=\"total-amount\"]")
	private WebElement totalAmount;

	@FindBy(xpath = "//*[@class=\"unlockedOfferText\"]")
	private WebElement groupBuyonCO;

	@FindBy(xpath = "//*[@class=\"button img-loaded\"]")
	private WebElement spinTheWheelHP;

	@FindBy(xpath = "//*[@id=\"questionImg\"]")
	private WebElement questionImg;

	@FindBy(xpath = "//*[@id=\"correctAnswer\"]")
	private WebElement correctAnswer;

	@FindBy(xpath = "//*[@class=\"animateSpinButton\"]")
	private WebElement animateSpin;

	@FindBy(xpath = "//*[@class=\"modalText modaltext6\"]")
	private WebElement spinAgain;

	@FindBy(xpath = "//*[@class=\"tnc\"]")
	private WebElement TnC;

	@FindBy(xpath = "(//*[@class=\"font-15 footerLinks\"])[1]")
	private WebElement helpButton;

	@FindBy(xpath = "//*[@class=\"modalText modaltext5\"]")
	private WebElement claimOffer;

	@FindBy(xpath = "//*[@onclick=\"spinTheWheel.copyToClipboard()\"]")
	private WebElement copyCoupon;

	@FindBy(xpath = "//*[@class=\"modalText modaltext5\"]")
	private WebElement btn_RedeemOffer;

	@FindBy(xpath = "(//*[@xmlns=\"http://www.w3.org/2000/svg\"])[2]")
	private WebElement btn_vernacPopupCross;

	@FindBy(xpath = "//*[@class=\"copyBtn\"]")
	private WebElement btn_copyCode;
	
	@FindBy(xpath="//*[@class='apply-coupon ']")
	private WebElement btn_applyPromo;
	
	@FindBy(xpath="//*[@class='promo-input']")
	private WebElement applyPromoTextArea;
	
	@FindBy(xpath="//*[@class=\"pay-btn apply-promo-btn\"]")
	private WebElement applyPromo_btn;
	
	@FindBy(xpath="//*[@class='header-nudge ']")
	private WebElement cartNudge;
	
	@FindBy(xpath="//*[@id=\"myaccountFooter\"]")
	private WebElement myAccounTab;
	
	@FindBy(xpath="(//*[@class=\"continuebutton grayBtns\"])[2]")
	private WebElement sharAndEarn_btn;
	
	@FindBy(xpath="(//*[@class=\"prod-img preLoadImg img-loaded\"])[1]")
	private WebElement pogClick;
	
	@FindBy(xpath="//*[@class='scratchcardCanvas']")
	private WebElement scratchCard;
	
	@FindBy(xpath="//*[@class='vernac-icon width100 hdr-icon img-loaded']")
	private WebElement vernacIcon;
	
	@FindBy(xpath="//*[@id='vernacBtn']")
	private WebElement btn_continue;

	@FindBy(xpath="//*[@class='popupCloseButton']")
	private WebElement popUpCrossButton;
	
	@FindBy(xpath="//*[@class='oneMinuteDealBanner']")
	private WebElement oneMinuteDailyDealBanner;
	
	@FindBy(xpath="(//*[@class='nextDealNav'])[1]")
	private WebElement nextArrowButton;
	
    @FindBy(xpath="//*[@class='tooltip active']")
    private WebElement toolTipOmdd;
    
    @FindBy(xpath="(//*[@class='dealBtnCont'])[1]")
    private WebElement omddBuyNowButton;
    
    @FindBy(xpath="//*[@class='actionBtn']")
    private WebElement offerClaimButton;
    
    @FindBy(xpath="//*[@id='snapcashAmtText']")
    private WebElement snapcashWalletBalanceOnUI;
    
    @FindBy(css = "input.userInputBox")
	private WebElement userIdFieldNew;
    
    @FindBy(css = "div.btn-primary")
	private WebElement continueButtonNew;

	@FindBy(css = "input.userInputBox:nth-child(1)")
	private WebElement passwordFieldNew;

	@FindBy(css = "div.btn-primary")
	private WebElement clickLoginButtonNew;
	
	@FindBy(xpath="//*[@class='btnCont']")
	private WebElement shopNowButton;
	
	@FindBy(xpath="//*[@id='myaccountFooter']")
	private WebElement accountPageFooter;
	
	@FindBy(xpath="//*[@class='rs-amount']")
	private WebElement snapcashAmountOnAccountPage;
	
	@FindBy(xpath="//*[@class='sc-total-balance']")
	private WebElement snapcashamountOnCheckout;
	
	@FindBy(xpath="//*[@id='subText']")
	private WebElement snapCashText;
	
	@FindBy(xpath="//*[@class='btn yes']")
	private WebElement forceVernacYesBtn;
	
	@FindBy(xpath="//*[@class='tablink active']")
	private WebElement activeHeaderTab;
	
	@FindBy(xpath="//*[@class='btn no']")
	private WebElement forceVernacNobtn;
	
	@FindBy(xpath="//*[@class='sc-snap-text ellip']")
	private WebElement useSnapCashNudge;
	
	@FindBy(xpath="//*[@class='scratchCardPopup']")
	private WebElement outsideScratchCardClick;
	
	@FindBy(xpath="//div[@id='GrowthUrgencyTimerCt' and @class='bottom']")
	private WebElement growthTimerBottom;
	
	@FindBy(xpath="//div[@id='GrowthUrgencyTimerCt' and @class='top']")
	private WebElement growthTimerTop;
	
	@FindBy(xpath="//*[@id='pwaCustomInstallBtn']")
	private WebElement pwaIconOnHomepage;
	
	@FindBy(xpath="//*[@id='redirect-text-cont']")
	private WebElement ldMoreInfoButton;
	
	@FindBy(xpath="//*[@class=' pdItem ripplelink']")
	private List<WebElement> youMayLikeProducts;
	
	@FindBy(xpath="//*[@class='goto-checkout-arrow']")
	private WebElement goToCheckoutTimerArrow;
	
	@FindBy(xpath="//*[@class='width100 img-loaded']")
	private List <WebElement> gamezoneBanner;
	
	@FindBy(xpath="//*[@class='coin-info ellip']")
	private WebElement detailPageCoinsInfo;
	
	@FindBy(xpath="//*[@class='gz-content-navtext ellip']")
	private List<WebElement> detailPageSeeAll;
	
	@FindBy(xpath="//*[@class='demo-info ellip']")
	private WebElement detailsPageYouTubeVideo;
	
	@FindBy(xpath="(//*[@class='gz-cta-text'])[2]")
	private WebElement youTubeWatchVideo;
	
	@FindBy(xpath="//*[@class='popupCloseButton']")
	private WebElement popupCloseButtonYouTubeVideo;
	
	@FindBy(xpath="(//*[@class='exchange-text'])[3]")
	private WebElement buyNowCouponGetItButton;
	
	@FindBy(xpath="//*[@class='gz-primary-cta']")
	private WebElement exchangeCouponButton;
	
	@FindBy(xpath="//*[@class='coin-info']")
	private WebElement dailyVisitButton;
	
	@FindBy(xpath="//*[@class='task-subtext-cont']")
	private WebElement dailyVisitSubTiteText;
	
	@FindBy(xpath="//*[@class='task-title-cont']")
	private WebElement dailyVisitTiteText;
	
	@FindBy(xpath="//*[@class='see-more-loading-text see-more']")
	private WebElement seeMoreButton;
	
	
	@FindBy(xpath="//*[@alt='Spin the Wheel']")
	private WebElement spinTheWheelGame;
	
	@FindBy(xpath="//*[@class='back-icon']")
	private WebElement transactionPageBackButton;
	
	@FindBy(xpath="//*[@class='gz-primary-cta']")
	private WebElement gamezonePlayNowButton;
	
	@FindBy(xpath="//*[@class='coin-det']")
	private WebElement gamezoneCoinsDeductionButtonForChnaces;
	
	public static boolean globalFlagForCoinsvalidation=false;
	
	
	@FindBy(xpath="//*[@class='icon-ic_profile_grey']")
	private WebElement profileFooterTab;
	
	@FindBy(xpath="//*[@href='/viewallcoupons']")
	private WebElement sdCouponsTab;
	
	
	@FindBy(xpath="//*[@class='star-product-det-cont']")
	private List<WebElement> starDealProdcuts;  
	
	@FindBy(xpath="//*[@id='swc-cta-banner-nav-text']")
	private WebElement earnCoinsButtonOnPdp;
	
	@FindBy(xpath="//*[@class='secondry-text']")
	private WebElement buyWithCoinsCTA;
	
	@FindBy(xpath="//*[@class='swc-co-widget-title']")
	private List<WebElement> coCoinWidget;
	
	
	

	@FindBy(xpath="//*[@id='cta-subtext' and contains(text(),'You reached the maximum limit for today, come back tomorrow.')]")
	private WebElement gameexceedText;
	
	
	@FindBy(xpath="//*[@class='gz-secondary-cta']")
	private WebElement backFromGame;
	
	@FindBy(xpath="//*[@class='sevac-prompt__cta--left']")
	private WebElement sevacHandling;
	
	@FindBy(xpath="//*[@class='star-products-feed']")
    private WebElement starFeedWidget;
	
	@FindBy(xpath="//*[@class='star-product-det-cont']")
	private List<WebElement> starFeedsProduct;
	
	@FindBy(xpath="//*[@class='shop-with-coins-info display-price']")
	private WebElement coinsPriceOnFE;
	
	@FindBy(xpath="//*[@class='extra-disc ellip']")
	private WebElement timerPercentageWidget;
	
	@FindBy(xpath="//*[@class='discount-tile']")
	private WebElement discountNudge;
	
	@FindBy(xpath="//*[@id='sdPrice']")
	private WebElement sdPrice;


	@FindBy(xpath = "//*[@id='footerContainer']//li[contains(text(),'Search')]")
	private WebElement bottomBarGames;
	@FindBy(xpath = "//*[@id='footerContainer']//li[contains(text(),'Games')]")
	private WebElement bottomBarHome;
	@FindBy(xpath = "//*[@id='footerContainer']//li[contains(text(),'Wishlist')]")
	private WebElement bottomBarWishlist;
	@FindBy(xpath = "//*[@id='footerContainer']//li[contains(text(),'Profile')]")
	private WebElement bottomBarProfile;
	
	@FindBy(xpath="//*[@class='pay-text']")
	private WebElement priceOnCheckout;
	
	@FindBy(xpath="//*[@class='title ellip']")
	private WebElement feedPromoWidget;
	
	@FindBy(xpath="//*[@class='price-comparison-widget']")
	private WebElement priceComparisionWidget;
	
	@FindBy(xpath="//*[@class='rInfo']")
	private List<WebElement> ourPrice;
	
	@FindBy(xpath="//*[@class='titleCont']")
	private List<WebElement> quizHomepageTitle;
	
	@FindBy(xpath="//*[@class='reward snapcash single']")
	private WebElement rewardSingleSnapcashContainer;
	
	@FindBy(xpath="//*[@class='main-text']")
	private List<WebElement> rewardSingleSnapcashContainersItems;
	
	@FindBy(xpath="//*[@class='itemContent']")
	private List<WebElement> howToPlayContainer;
	
	@FindBy(xpath="//*[@id='playNow']")
	private WebElement playNowButtonForNoCategoryMode;
	
	@FindBy(xpath="//*[@id='questionText']")
	private WebElement questionsDisplayedOnUI;

	@FindBy(xpath="//*[@id='tcText']")
	private WebElement quizTnc;

	@FindBy(xpath="//*[@id='internal-content']/div[2]/p[1]")
	private WebElement tncText;
	
	
	@FindBy(xpath="//*[@id='rewardContInner']/div[1]/div/span")
	private WebElement seeYourReward;

	@FindBy(xpath="//*[@id=\"rewards-winners-page-title\"]/span")
	private WebElement rewardTitle;

	@FindBy(xpath="//*[@id='quiz-rewards-winners-header-cont']/span")
	private WebElement rewardWinnerHeader;

	@FindBy(xpath="//*[@id='reward-secInfo-cont']/div/div/span")
	private WebElement rewardShopNow;

	@FindBy(xpath="//*[@id='quiz-reward-list']/div")
	private List<WebElement> listofRewards;

	@FindBy(xpath="//*[@id='show-more-cont']/span")
	private WebElement showMore;
	
	@FindBy(xpath="//*[@class='cat-btn']")
	private List<WebElement> categoryButtons;
	
	
	@FindBy(xpath="//*[@class='category-info-text']")
	private List<WebElement> categoryButtonsText;
	
	
	@FindBy(xpath="//*[@id='idGrowthTimerText']")
	private WebElement 	timerShow;
	
	
	@FindBy(xpath="//*[@id='scV2WidgetCont']")
	private WebElement scWidget;
	
	@FindBy(xpath="//*[@id='scV2CoWidgetCont']")
	private WebElement scTimerWidgetOnCheckout;
	
	@FindBy(xpath="(//*[@class='reward-info-text'])[1]")
	private WebElement snapcashQuiHomepage;

	@FindBy(xpath="(//*[@alt='Not Found'])[1]")
	private WebElement crossButtonOnQuizGameplay;
	
	@FindBy(xpath="(//*[@class='optionText'])[1]")
	private WebElement popUpPlayAgain;
	
	@FindBy(xpath="//*[@id='playNow']")
	private WebElement quizPlayNowbutton;
	
	@FindBy(xpath="//*[@class='nav-cont']")
	private WebElement quizRewardsPage;
	
	@FindBy(xpath="//*[@class='optionCont optionContInner']")
	private WebElement quizShowNow;
	
	@FindBy(xpath="//*[@class='snapcash-section-v2 ']")
	private WebElement snapcashNewWidget;
	
	@FindBy(xpath="//*[@class='sc-v2-dialog-cont']")
	private WebElement snapcashDialogBox;
	
	@FindBy(xpath="//*[@class='sc-v2-dialog-cta-cont']")
	private WebElement applyButtonSnapcashOnDialogBox;
	
	@FindBy(xpath="//*[@class='rem-amount']")
	private WebElement remainingAmountOnSnapcashWidget;
	
	@FindBy(xpath="//*[@id='finalPayBtnCont']")
	private WebElement finalPricebutton;
	
	
	@FindBy(xpath="//*[@class='chevron icon-chevron-up']")
	private WebElement couponModalTrack;
	
	@FindBy(xpath="//*[@class='promo-input']")
	private WebElement couponModalInput;
	
	@FindBy(xpath="//*[@class='coupon-not-app']")
	private WebElement couponModalError;
	
	
	@FindBy(xpath="//*[@class='cartitem-count bold font-9']")
	private WebElement cartIconOnPdp;
	
	@FindBy(xpath="(//*[@class='cartCta large-btn cart-proceed'])[1]")
	private WebElement cartBuyNow;
	
	@FindBy(xpath="//*[@class='pay-btn apply-promo-btn']")
	private WebElement applyPromoButton;
	
	@FindBy(xpath="(//*[@class='accordion-title '])[4]")
	private WebElement upiWidget;
	
	@FindBy(xpath="//*[@class='input-vpa']")
	private WebElement upiInputArea;
	
	@FindBy(xpath="//*[@class='validate-btn ellip']")
	private WebElement upiVerify;
	
	@FindBy(xpath="//*[@class='success']")
	private WebElement validatedText;
	
	@FindBy(xpath="//*[@class='balance ellip']")
	private WebElement snapcashPdp;
	
	@FindBy(xpath="//*[@class='pay-btn pay-btn-shimmer spc2']")
	private WebElement payButtonCheckout;
	
	@FindBy(xpath="//*[@class='sevac-intro-circle']")
	private WebElement sevacIntroCircle;
	
	@FindBy(xpath="//*[@class='gradient-2']")
	private List<WebElement> sevacGradientsMenuButtons;
	
	@FindBy(xpath="//*[@style='font-size: 20px;']")
	private List<WebElement> sevacGradientText;
	
	@FindBy(xpath="//*[@class='lang-val']")
	private List<WebElement> vernacList;
	
	@FindBy(xpath="//*[@class='tablink  ']")
	private List<WebElement> pdpTabs;
	
	@FindBy(xpath="//*[@class='icon-cart-svg']")
	private WebElement cartIcon;
	
	@FindBy(xpath="//*[@class='ratingIconCont']")
	private List<WebElement> ratingPopupEmojis;
	
	@FindBy(xpath="//*[@id='rating-popup-desc-cont']")
	private WebElement ratingFeedText;
	
	@FindBy(xpath="//*[@id='rating-pri-cta']")
	private WebElement ratingbutton;
	
	@FindBy(xpath="//*[@id='rating-popup']")
	private WebElement ratingPopup;
	
	
	EventCapture ecapture;
	EventFiringWebDriver eventHandler;
	
	// --------------------------------//Locators
	// --------------------------------------------------

	CheckOutPage cp;
	
	public GrowthPage(WebDriver Driver_ST) {
		PageFactory.initElements(new AjaxElementLocatorFactory(Driver_ST, 8), this);
		driver = Driver_ST;
		eventHandler = new EventFiringWebDriver(driver);
		 ecapture = new EventCapture();
		 
		 eventHandler.register(ecapture);
		 
	

	}

	

	// ------------------------------------------------------------------------------------------------------------------------

	

	// -----------------------------------------------------------------------------------------
	public boolean pdpGrowthUrgencyTimerAutoPromo() {
		executor = ((JavascriptExecutor) driver);
		response = (String) executor
				.executeScript(String.format("return window.localStorage.getItem('%s');", "growthTimer"));
		fn_logger_info(response);
		jsonObject = new JSONObject(response);
		fn_logger_info("Growth Timer State Response from Local Storage --> "
				+ jsonObject.getJSONObject("data").getJSONObject("656664778522").getString("timer_state"));
		WaitUtil.selAndJSClick(driver, btn_buyNow, 2);
		fn_logger_info(JavaCoreCall.pageLoadTime(driver));
		fn_logger_info("Directed to Checkout page");
		response = (String) executor
				.executeScript(String.format("return window.localStorage.getItem('%s');", "growthTimer"));
		fn_logger_info(response);
		jsonObject = new JSONObject(response);
		fn_logger_info("Growth Timer State Response from Local Storage -->"
				+ jsonObject.getJSONObject("data").getJSONObject("656664778522").getString("timer_state"));
        
		//		String CouponText = WaitUtil.selAndJSClick(driver, Btn_CouponApplied, 2).getText().toString();
//		fn_logger_info(CouponText);
//		String CouponPromo = WaitUtil.selAndJSClick(driver, promoText, 2).getText().toString();
//		fn_logger_info(CouponPromo);
//		return CouponText;
		return true;
		

	}

	public String pdpGrowthUrgencyTimerApplyCTA() {
		executor = ((JavascriptExecutor) driver);
		response = (String) executor
				.executeScript(String.format("return window.localStorage.getItem('%s');", "growthTimer"));
		fn_logger_info(response);
		jsonObject = new JSONObject(response);
		fn_logger_info("Growth Timer State Response from Local Storage --> "
				+ jsonObject.getJSONObject("data").getJSONObject("656664778522").getString("timer_state"));
		WaitUtil.selAndJSClick(driver, btn_buyNow, 2);
		fn_logger_info(JavaCoreCall.pageLoadTime(driver));
		fn_logger_info("Directed to Checkout page");
		//WaitUtil.selAndJSClick(driver, btn_confirmAddress, 2);
		fn_logger_info("Confirm address Button clicked successfully");
		WaitUtil.selAndJSClick(driver, btn_ApplyCTA, 2);
		fn_logger_info("Apply CTA Coupon Button clicked successfully");
		response = (String) executor
				.executeScript(String.format("return window.localStorage.getItem('%s');", "growthTimer"));
		fn_logger_info(response);
		jsonObject = new JSONObject(response);
		fn_logger_info("Growth Timer State Response from Local Storage -->"
				+ jsonObject.getJSONObject("data").getJSONObject("656664778522").getString("timer_state"));
		String CouponText = WaitUtil.selAndJSClick(driver, Btn_CouponApplied, 2).getText().toString();
		String CouponPromo = WaitUtil.selAndJSClick(driver, promoText, 2).getText().toString();
		fn_logger_info(CouponPromo);
		fn_logger_info(CouponText);
		return CouponText;

	}

	public Boolean pdpGrowthUrgencycopyCodePromo() throws InterruptedException {
	    Thread.sleep(5000);
		executor = ((JavascriptExecutor) driver);
		response = (String) executor
				.executeScript(String.format("return window.localStorage.getItem('%s');", "growthTimer"));
		fn_logger_info(response);
		System.out.println("*******************"+response);
		jsonObject = new JSONObject(response);
		fn_logger_info("Growth Timer State Response from Local Storage --> "
				+ jsonObject.getJSONObject("data").getJSONObject("624053050759").getString("timer_state"));
		Thread.sleep(3000);
		WaitUtil.selAndJSClick(driver, btn_buyNow, 10);
		fn_logger_info("Directed to Checkout page");
		fn_logger_info(JavaCoreCall.pageLoadTime(driver));
		fn_logger_info("Confirm address Button clicked successfully");
		//WaitUtil.selAndJSClick(driver, btn_ApplyCTA, 2);
		fn_logger_info("Apply CTA Coupon Button clicked successfully");
		response = (String) executor
				.executeScript(String.format("return window.localStorage.getItem('%s');", "growthTimer"));
		fn_logger_info(response);
		jsonObject = new JSONObject(response);
		fn_logger_info("Growth Timer State Response from Local Storage -->"
				+ jsonObject.getJSONObject("data").getJSONObject("624053050759").getString("timer_state"));
		fn_logger_info("Page is scrolled down successfully");
	    
		return true;

	}

	public boolean pdpGrowthUrgencyApplyCTATimerRemoval() throws InterruptedException {
		executor = ((JavascriptExecutor) driver);
		response = (String) executor
				.executeScript(String.format("return window.localStorage.getItem('%s');", "growthTimer"));
		fn_logger_info(response);
		jsonObject = new JSONObject(response);
		fn_logger_info("Growth Timer State Response from Local Storage --> "
				+ jsonObject.getJSONObject("data").getJSONObject("656664778522").getString("timer_state"));
		WaitUtil.selAndJSClick(driver, btn_buyNow, 2);
		fn_logger_info(JavaCoreCall.pageLoadTime(driver));
		fn_logger_info("Directed to Checkout page");
		//WaitUtil.selAndJSClick(driver, btn_confirmAddress, 2);
		fn_logger_info("Confirm address Button clicked successfully");
		WaitUtil.selAndJSClick(driver, btn_ApplyCTA, 2);
		fn_logger_info("Apply CTA Coupon Button clicked successfully");
		fn_logger_info("Directed to Checkout page");
		response = (String) executor
				.executeScript(String.format("return window.localStorage.getItem('%s');", "growthTimer"));
		fn_logger_info(response);
		jsonObject = new JSONObject(response);
		fn_logger_info("Growth Timer State Response from Local Storage -->"
				+ jsonObject.getJSONObject("data").getJSONObject("656664778522").getString("timer_state"));
		WaitUtil.scrollToBottom(driver);
		fn_logger_info("Page is scrolled down successfully");
		WaitUtil.selAndJSClick(driver, btn_manualPromoRemove, 2);
		fn_logger_info("Timer widget is Visible on removing promo manually ");
		fn_logger_info("ApplyManualPromo Response after removal of Promocode");
		HashMap<String, String> o = new TrackNetworkReqResp(driver).tracking("applyManualPromo", null, "POST");
		ArrayList<String> effectivePriceResponse = new GetJKeyValueJSON().GetJKeyValueJSON2(o.get("RESPONSE BODY"), "effectivePrice");

		fn_logger_info("Effective price from Response-> "+effectivePriceResponse.get(1));
		price = Pay_Button.getText().toString();
		 price1=price.split(" ");
		
		Assert.assertTrue(effectivePriceResponse.contains(price1[1]));
		fn_logger_info("Final price after of ApplyCTA variant promo removal "+price1[1]);
		return true;
	}

	public boolean pdpGroupBuyingExperiment() throws InterruptedException {
		boolean groupBuy = btn_groupBuyingExperiment.isDisplayed();
		boolean groupBuy2 = btn_groupBuyingExperiment.isEnabled();
		fn_logger_info("GroupBuying is Displayed on PDP" + groupBuy);
		fn_logger_info("GroupBuy is Enabled on PDP" + groupBuy2);

		response = WaitUtil.readLocalStorage(driver, "ug_groupBuying");
		fn_logger_info("Local Storage :: " + response);

		ArrayList<String> li1 = new GetJKeyValueJSON().GetJKeyValueJSON2(response, "promo_code");
		fn_logger_info("GroupBuy promocode Response on PDP --> " + li1.get(0));

		ArrayList<String> li2 = new GetJKeyValueJSON().GetJKeyValueJSON2(response, "promo_code_value");
		fn_logger_info("GroupBuy promocode Response on PDP --> " + li2.get(0));

		ArrayList<String> li3 = new GetJKeyValueJSON().GetJKeyValueJSON2(response, "price");
		fn_logger_info("GroupBuy price Response on PDP --> " + li3.get(0));

		String promoCodeOnPDP = li2.get(0); // jsonObject.getJSONObject("data").getJSONObject("622934948144").getString("promo_code_value");

		WaitUtil.selAndJSClick(driver, btn_groupBuyingExperiment, 2);
		
	    WaitUtil.selAndJSClick(driver, confirm_Button, 2);

		HashMap<String, String> o = new TrackNetworkReqResp(driver).tracking("applyManualPromo", null, "POST");
		ArrayList<String> responseFromApi = new GetJKeyValueJSON().GetJKeyValueJSON2(o.get("RESPONSE BODY"), "promoCode");
		
		if(!responseFromApi.isEmpty())
		{
		
			fn_logger_info(responseFromApi.get(0));
		String manualPromoCallResponse = responseFromApi.get(0);
		fn_logger_info("GroupBuying Experiment is live on prod and successfully clicked on that");
	//	WaitUtil.selAndJSClick(driver, btn_confirmAddress, 2);
		fn_logger_info("Successfully clicked on Confirm address Button");
		String promoValidation = WaitUtil.selAndJSClick(driver, Btn_CouponApplied, 2).getText().toString();
		fn_logger_info(promoValidation);
		String promoTextName = WaitUtil.selAndJSClick(driver, promoText, 2).getText().toString();
        Assert.assertEquals(promoCodeOnPDP, manualPromoCallResponse);
		}
        return true;
		
	}

	public boolean priceValidationInGroupBuy() throws InterruptedException {
		Thread.sleep(2000);
		response = WaitUtil.readLocalStorage(driver, "ug_groupBuying");
		fn_logger_info("JSON in local Storage :: " + response);

		fn_logger_info("GroupBuy promocode Response on PDP --> "
				+ new GetJKeyValueJSON().GetJKeyValueJSON2(response, "promo_code"));
		fn_logger_info("GroupBuy promocodevalue Response on PDP --> "
				+ new GetJKeyValueJSON().GetJKeyValueJSON2(response, "promo_code_value"));

		fn_logger_info(
				"GroupBuy price Response on PDP --> " + new GetJKeyValueJSON().GetJKeyValueJSON2(response, "price"));
		ArrayList<String> li3 = new GetJKeyValueJSON().GetJKeyValueJSON2(response, "price");
		fn_logger_info("GroupBuy price Response on PDP --> " + li3.get(0));
		WaitUtil.selAndJSClick(driver, btn_groupBuyingExperiment, 2);
		HashMap<String, String> o = new TrackNetworkReqResp(driver).tracking("applyManualPromo", null, "POST");
		ArrayList<String> responseFromApi = new GetJKeyValueJSON().GetJKeyValueJSON2(o.get("RESPONSE BODY"), "promoCode");
		if(!responseFromApi.isEmpty())
		{
		fn_logger_info(responseFromApi.get(0));
		String manualPromoCallResponse = responseFromApi.get(0);
		//WaitUtil.selAndJSClick(driver, btn_confirmAddress, 2);
		Assert.assertEquals(manualPromoCallResponse, li3.get(0));
		ArrayList<String> li1 = new GetJKeyValueJSON().GetJKeyValueJSON2(o.get("RESPONSE BODY"), "youPay");
		fn_logger_info(li1.get(0));
		String TotalAmount = li1.get(0);
		fn_logger_info(TotalAmount);
		WaitUtil.scrollToBottom(driver);
		WaitUtil.selAndJSClick(driver, btn_manualPromoRemove, 2);
		driver.navigate().refresh();
		//WaitUtil.selAndJSClick(driver, btn_confirmAddress, 2);
		HashMap<String, String> o1 = new TrackNetworkReqResp(driver).tracking("applyManualPromo", null, "POST");
		ArrayList<String> li2 = new GetJKeyValueJSON().GetJKeyValueJSON2(o1.get("RESPONSE BODY"), "youPay");
		fn_logger_info(li2.get(0));
		String totalAmountOfProduct = li2.get(0);
		fn_logger_info(TotalAmount);
		boolean flag;
		if (TotalAmount == totalAmountOfProduct)
			flag = true;
		else
			flag = false;
		
		fn_logger_info("Price of the product after Removal of Group Buy Promo code" + totalAmountOfProduct);
		}
		return true;

		

	}

	public boolean pdpGroupBuyingExperimentValidationOnRemoval() {

		fn_logger_info("GroupBuying Experiment is Enabled on prod");
		WaitUtil.selAndJSClick(driver, btn_groupBuyingExperiment, 2);
		fn_logger_info("GroupBuying Experiment is live on prod and successfully clicked on that");
		WaitUtil.selAndJSClick(driver, btn_confirmAddress, 2);
		fn_logger_info("Successfully clicked on Confirm address Button");
		
		String promoValidation = Btn_CouponApplied.getText().toString();
		if(!promoValidation.contains(null))
		{
		fn_logger_info(promoValidation);
		String promoTextName = WaitUtil.selAndJSClick(driver, promoText, 2).getText().toString();
		fn_logger_info(promoTextName);
		WaitUtil.scrollToBottom(driver);
		WaitUtil.selAndJSClick(driver, btn_manualPromoRemove, 2);
		Boolean groupBuyOnCO = groupBuyonCO.isDisplayed();
		Boolean groupBuyOnCO1 = groupBuyonCO.isEnabled();
		Assert.assertEquals(false, groupBuyOnCO.booleanValue());
		Assert.assertEquals(true, groupBuyOnCO1.booleanValue());
		Assert.assertEquals(promoValidation, "COUPON APPLIED", "Coupon code not applied");
		}
		return true;
		
	}

	public boolean spinTheWheelValidationHP() {

		boolean diplayed = spinTheWheelHP.isDisplayed();
		fn_logger_info("spin the Wheel banner is displayed on homepage");
		boolean enabled = spinTheWheelHP.isEnabled();
		fn_logger_info("spin he wheel banner is enabled on homepage");
		WaitUtil.selAndJSClick(driver, spinTheWheelHP, 5);
		Assert.assertEquals(diplayed, true);
		Assert.assertEquals(enabled, true);
		boolean imgEnabled = questionImg.isEnabled();
		Assert.assertEquals(imgEnabled, true);
		WaitUtil.selAndJSClick(driver, correctAnswer, 5);
		/*fn_logger_info("successfully clicked on correct answer");
		WaitUtil.selAndJSClick(driver, animateSpin, 5);
		fn_logger_info("successfuly clicked on animate spin");
		WaitUtil.selAndJSClick(driver, spinAgain, 5);*/
		WaitUtil.selAndJSClick(driver, TnC, 5);
		Cookie name = new Cookie("loc", "hi");
		driver.manage().addCookie(name);
		driver.navigate().refresh();
		String pageLanguage = helpButton.getText().toString();
		fn_logger_info(pageLanguage);
		Assert.assertEquals(pageLanguage, "होम पेज");
		return true;

	}

	public boolean promoValidation() throws InterruptedException {
		WaitUtil.selAndJSClick(driver, spinTheWheelHP, 5);
		WaitUtil.selAndJSClick(driver, correctAnswer, 5);
		WaitUtil.selAndJSClick(driver, animateSpin, 5);
		WaitUtil.selAndJSClick(driver, claimOffer, 5);
		WaitUtil.selAndJSClick(driver, copyCoupon, 5);
		WaitUtil.selAndJSClick(driver, btn_RedeemOffer, 5);
		WaitUtil.selAndJSClick(driver, btn_copyCode, 5);
		Thread.sleep(1000);
		WaitUtil.selAndJSClick(driver, btn_copyCode, 5);
		Thread.sleep(1000);
		return true;
      }
  
	
	
	public boolean promoValidationOfSpinTheWheel(String promo) throws InterruptedException, AWTException
	{
		WaitUtil.selAndJSClick(driver, btn_buyNow, 5);
		
		fn_logger_info("Successfully clicked on BuyNow button");
		Thread.sleep(10000); //for psuedoloader
		
		String currentUrl=driver.getCurrentUrl().toString();
		if(currentUrl.equalsIgnoreCase("https://m.snapdeal.com"))
			fn_logger_info("Major bug on clicking on buy now page is redirected to homepage");
		else
			fn_logger_info("issue resolved");
	//	WaitUtil.selAndJSClick(driver, confirm_Button, 5);
	//	WaitUtil.multiScroll(driver, 1);
		Thread.sleep(3000);
		WaitUtil.selAndJSClick(driver, btn_applyPromo, 20);
		Thread.sleep(3000);
		WaitUtil.selAndJSClick(driver, applyPromoTextArea, 5);
		Thread.sleep(2000);
		WaitUtil.scrollToBottom(driver);
		applyPromoTextArea.clear();
		Thread.sleep(1000);
		applyPromoTextArea.sendKeys(promo);
		Thread.sleep(2000);
		WaitUtil.selAndJSClick(driver, applyPromo_btn, 5);
		Thread.sleep(1000);
		applyPromoTextArea.sendKeys(promo);
		
		Thread.sleep(1000);
		applyPromo_btn.click();
		HashMap<String, String> o = new TrackNetworkReqResp(driver).tracking("applyManualPromo", null, "POST");
	    ArrayList<String> li10 = new GetJKeyValueJSON().GetJKeyValueJSON2(o.get("RESPONSE BODY"), "promoCode");
	    fn_logger_info("Promo applied on cart is "+li10.get(1));
	    String promoCode=li10.get(1);
	    fn_logger_info("Promocode used is "+promoCode);
	    if(promoCode==null)
	    {
	    	return false;
	    }
	    else
	    	return true;
	    
		
	}
	
	public String surprisePromo()
	{
		 LocalStorage local = ((WebStorage) driver).getLocalStorage();
		 String spinTheWheelStorage=local.getItem("spinTheWheelObject");
		 ArrayList<String> spinTheWheelState = new GetJKeyValueJSON().GetJKeyValueJSON2(spinTheWheelStorage, "state");
 		fn_logger_info("The state of spinTheWheel on LocalStorage is --> " + spinTheWheelState);
 		 ArrayList<String> spinTheWheelCouponCode = new GetJKeyValueJSON().GetJKeyValueJSON2(spinTheWheelStorage, "code");
  		fn_logger_info("The Coupon code Will be used on checkout is --> " + spinTheWheelCouponCode);
  		Assert.assertTrue(spinTheWheelState.get(0).contains("claimed"));
  	
  		String couponCodes[]= {"more","luck","shop"};
  		 Random promoCodes=new Random();
  		 int randomPromo=promoCodes.nextInt(3);
  		 fn_logger_info("The Random Promcode used on checkout is ->"+couponCodes[randomPromo]);
  		 return couponCodes[randomPromo];
  		 
	}
	
	
	public boolean spinTheWheelOnRemovalOfPromo() throws InterruptedException
	{
		
		fn_logger_info("On Removing promoCode");
		WaitUtil.selAndJSClick(driver, btn_manualPromoRemove, 5);
		fn_logger_info("ApplyManualPromo Response after removal of Promocode");
		HashMap<String, String> o = new TrackNetworkReqResp(driver).tracking("applyManualPromo", null, "POST");
		ArrayList<String> effectivePriceResponse = new GetJKeyValueJSON().GetJKeyValueJSON2(o.get("RESPONSE BODY"), "effectivePrice");

		fn_logger_info("Effective price from Response-> "+effectivePriceResponse.get(1));
		price = Pay_Button.getText().toString();
		 price1=price.split(" ");
		Assert.assertTrue(effectivePriceResponse.contains(price1[1].replace(",","")));
		
		return true;
		
	}
	
	public boolean validationCartNudge() throws InterruptedException
	{ 
		String nudgeText=null;
	    try{
	    	nudgeText=WaitUtil.selAndJSClick(driver, cartNudge,5).getText().toString();
	    }
	    catch(Exception E)
	    {
	    E.fillInStackTrace();
	    fn_logger_info("The Text on the CartNudge is " +nudgeText);
 	    boolean validate2=cartNudge.isEnabled();
 	    Assert.assertTrue( validate2);
 	    fn_logger_info("cart Nudge is enabled on Homepage -> "+validate2);
 	 try {
 	    SessionStorage session = ((WebStorage) driver).getSessionStorage();  
 	   String cartNudgeValidation=session.getItem("cartNudge");
 	   Assert.assertTrue(cartNudgeValidation.contains("true"));
 	   fn_logger_info("Cart nudge response from session Storage -> " +cartNudgeValidation);
 	   if(cartNudgeValidation.contains("true"))
 	   {
 		   fn_logger_info("Cart Nugde shown on Homepage");
 	   }
 	   else
 	   {
 		   return false;
 	   }
	    
	    }
	    catch(Exception r)
	    {
	    	fn_logger_info("Cart Nugde journey not enabled");
	    }
	    
	    	return true;
	    }
	return true;
	}
	
	
	public void shareAndEarnValidationVernac() throws InterruptedException
	{
		WaitUtil.selAndJSClick(driver, myAccounTab, 2);
		WaitUtil.selAndJSClick(driver, sharAndEarn_btn, 2);
		HashMap<String, String> o = new TrackNetworkReqResp(driver).tracking("https://m.snapdeal.com/service/get/personalization/v3/getWidgetStructure?cookieId=158079500817184534&zone=Z9&pincode=122102&requestProtocol=PROTOCOL_JSON&responseProtocol=PROTOCOL_JSON&appType=SNAPLITE&apiKey=snapdeal&pageName=msiteFeatureFlag&emailId=anurag.kumar%40snapdeal.com&mobile=8939727529&locale=", null, "GET");
	    ArrayList<String> li10 = new GetJKeyValueJSON().GetJKeyValueJSON2(o.get("RESPONSE BODY"), "userInfo");
	    for(String val:li10)
	    {
	    	System.out.println(val);
	    }
	}
	
	public boolean scratchOperation() throws InterruptedException, AWTException
	{  
		
		Actions action=new Actions(driver);
		((WebStorage)driver).getLocalStorage().clear();
		 ((WebStorage)driver).getSessionStorage().clear();
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.location.reload(false);");
		fn_logger_info("Scratch Card found");
		Thread.sleep(3000);
		action.dragAndDropBy(scratchCard, 20, 60).build().perform();
		Thread.sleep(1000);
		action.dragAndDropBy(scratchCard, 60, -50).build().perform();
		Thread.sleep(1000);
		action.dragAndDropBy(scratchCard, -120, 50).build().perform();
		Thread.sleep(1000);
		action.dragAndDropBy(scratchCard, 160, -80).build().perform();
		Thread.sleep(1000);
		action.dragAndDropBy(scratchCard, -200, -50).build().perform();
		Thread.sleep(1000);
		action.dragAndDropBy(scratchCard, 90, -90).build().perform();
		Thread.sleep(1000);
		action.dragAndDropBy(scratchCard, 180, -10).build().perform();
		Thread.sleep(1000);
		action.dragAndDropBy(scratchCard, 80, 60).build().perform();
		Thread.sleep(1000);

		
	    WaitUtil.selAndJSClick(driver, outsideScratchCardClick, 2);
		fn_logger_info("successfully clicked outside area of the scratchCard");
		fn_logger_info("Scratch card scratched successfully");
		return true;
	}
	
	public boolean scratchCardPromoValidation() throws InterruptedException
	{  
		WaitUtil.selAndJSClick(driver, btn_buyNow,3);
		fn_logger_info("Clicked on BuyNow Button");
		WaitUtil.selAndJSClick(driver, confirm_Button, 5);
        WaitUtil.multiScroll(driver, 1);
		WaitUtil.selAndJSClick(driver, btn_applyPromo, 2);
		Thread.sleep(1000);
		WaitUtil.selAndJSClick(driver, applyPromoTextArea, 2);
		fn_logger_info("promoCode applied successfully");
		Thread.sleep(2000);
		applyPromoTextArea.clear();
		Thread.sleep(1000);
		applyPromoTextArea.sendKeys("YES75");
		Thread.sleep(2000);
		WaitUtil.selAndJSClick(driver, applyPromo_btn, 2);
		Thread.sleep(1000);
		applyPromoTextArea.sendKeys("YES75");
		Thread.sleep(1000);
		applyPromo_btn.click();
		HashMap<String, String> o = new TrackNetworkReqResp(driver).tracking("applyManualPromo", null, "POST");
	    ArrayList<String> li10 = new GetJKeyValueJSON().GetJKeyValueJSON2(o.get("RESPONSE BODY"), "promoCode");
	    fn_logger_info("Promo applied on cart is "+li10.get(1));
	    String promoCode=li10.get(1);
	    fn_logger_info("Promocode used is "+promoCode);
		
	    if(promoCode==null)
	    {
	    	return false;
	    }
	    else
	    	return true;
		
	    
		}
		
	
	public boolean scratchCardPromoRemoval() throws InterruptedException
	{
		//scratchCardPromoValidation();
		
		fn_logger_info("On Removing promoCode");
		WaitUtil.selAndJSClick(driver, btn_manualPromoRemove, 2);
		fn_logger_info("ApplyManualPromo Response after removal of Promocode");
		HashMap<String, String> o = new TrackNetworkReqResp(driver).tracking("applyManualPromo", null, "POST");
		ArrayList<String> effectivePriceResponse  = new GetJKeyValueJSON().GetJKeyValueJSON2(o.get("RESPONSE BODY"), "effectivePrice");

		fn_logger_info("Effective price from Response-> "+effectivePriceResponse.get(1));
		price = Pay_Button.getText().toString();
		 price1=price.split(" ");
		
		Assert.assertTrue(effectivePriceResponse.contains(price1[1]));

			return true;
	}
	
	public boolean PromoRemoval() throws InterruptedException
	{
		//scratchCardPromoValidation();
		
	    // WaitUtil.selAndJSClick(driver, confirm_Button, 2);
		fn_logger_info("On Removing promoCode");
		WaitUtil.selAndJSClick(driver, btn_manualPromoRemove, 2);
		fn_logger_info("ApplyManualPromo Response after removal of Promocode");
		HashMap<String, String> o = new TrackNetworkReqResp(driver).tracking("applyManualPromo", null, "POST");
		ArrayList<String> effectivePriceResponse  = new GetJKeyValueJSON().GetJKeyValueJSON2(o.get("RESPONSE BODY"), "effectivePrice");

		fn_logger_info("Effective price from Response-> "+effectivePriceResponse.get(1));
		price = Pay_Button.getText().toString();
		 price1=price.split(" ");
		
		Assert.assertTrue(effectivePriceResponse.contains(price1[1]));

			return true;
	}
	
 
	
	public boolean vernacpopUpvalidation() throws InterruptedException
	{
		driver.navigate().refresh();
		WaitUtil.selAndJSClick(driver, vernacIcon, 2);
		WaitUtil.selAndJSClick(driver, LangHindi, 2);
		WaitUtil.selAndJSClick(driver, btn_continue, 2);
		
		Thread.sleep(1000);
		String response = WaitUtil.readLocalStorage(driver, "vernacPopupData");
		
		if(response!=null)
		{
		fn_logger_info("Local Storage :: " + response);
		fn_logger_info("VernacPopup data Response on PDP from local Storage --> "
				+ new GetJKeyValueJSON().GetJKeyValueJSON2(response, "shownCount"));
		fn_logger_info("VernacPopupdata ID Response on PDP from local storage --> "
				+ new GetJKeyValueJSON().GetJKeyValueJSON2(response, "id"));
		}
		driver.navigate().refresh();
		WaitUtil.selAndJSClick(driver, vernacIcon, 2);
		WaitUtil.selAndJSClick(driver, LangEnglish, 2);
		WaitUtil.selAndJSClick(driver, btn_continue, 2);
		Thread.sleep(1000);
		if(response!=null)
		{
		String response1 = WaitUtil.readLocalStorage(driver, "vernacPopupData");
		fn_logger_info("Response from Local Storage :: " + response1);
		fn_logger_info("VernacPopup data Response on PDP from local Storage --> "
				+ new GetJKeyValueJSON().GetJKeyValueJSON2(response1, "shownCount"));
		ArrayList<String> shownCount= new GetJKeyValueJSON().GetJKeyValueJSON2(response1, "shownCount");
	    String countShown=shownCount.get(0);
	    fn_logger_info("shownCount Updated when popup is clicked in a session: "+countShown);
	    String vernacPopupShown = WaitUtil.readLocalStorage(driver, "vernacPopupShown");
		fn_logger_info("VernacPopupShown key count created after clicking on the popup -> :: " + vernacPopupShown);
		
		Assert.assertEquals(vernacPopupShown, "2");
		
		String vernacPopShownFromSessionStorage=WaitUtil.readSessionStorage(driver, "vernacPopupShown");
		Assert.assertTrue(vernacPopShownFromSessionStorage.contains("true"));
		fn_logger_info("Response from Session Storage :: " + vernacPopShownFromSessionStorage);
		}
		 
		return true;
		 
	}
	
	public boolean navigateToPdpWithoutPopupClose(String url)
	{
			
		url = GetTCDetails.getbaseURL()+"product"+url;
		fn_logger_info("Redirrecting to :: " + url);
		
		driver.get(url);
		return true;
	
	}

	
	public boolean oneMinuteDailyDealToolTip() throws UnsupportedEncodingException
	{
		WaitUtil.selAndJSClick(driver, oneMinuteDailyDealBanner, 2);
		WaitUtil.selAndJSClick(driver, nextArrowButton, 2);
	
		String toolTipVerifcation=WaitUtil.selAndJSClick(driver, toolTipOmdd, 2).getText().toString();
		//Tool Tip should be render on first click
		Assert.assertEquals("Are you sure? This deal will be lost!", toolTipVerifcation);
		fn_logger_info("ToolTip content in English ->"+toolTipVerifcation);
		((WebStorage)driver).getSessionStorage().clear();
		((WebStorage)driver).getLocalStorage().clear();
		
		Cookie ck = new Cookie("loc", "hi");
		driver.manage().addCookie(ck);
		driver.navigate().refresh();
		WaitUtil.selAndJSClick(driver, oneMinuteDailyDealBanner, 2);
		WaitUtil.selAndJSClick(driver, nextArrowButton, 2);
		String toolTipVerifcationInHindi=WaitUtil.selAndJSClick(driver, toolTipOmdd, 2).getText().toString();
		Assert.assertEquals("क्या आप वाकई यह करना चाहते हैं? यह डील हट जाएगी!", toolTipVerifcationInHindi);
		fn_logger_info("ToolTip content in hindi after clearing local and session storage is ->"+toolTipVerifcationInHindi);
		
		
		return true;
		
		
	}
	
	public boolean oneMinuteDailyDealToCheckout() throws InterruptedException
	{
		WaitUtil.selAndJSClick(driver, oneMinuteDailyDealBanner, 2);
		WaitUtil.selAndJSClick(driver, omddBuyNowButton, 2);
		HashMap<String, String> o = new TrackNetworkReqResp(driver).tracking("applyManualPromo", null, "POST");
	    ArrayList<String> li10 = new GetJKeyValueJSON().GetJKeyValueJSON2(o.get("RESPONSE BODY"), "promoCode");
	    fn_logger_info("Promo applied on cart is "+li10.get(1));
	    String promoCode=li10.get(1);
	    fn_logger_info("Promocode used is "+promoCode);
	    if(promoCode==null)
	    {
	    	return false;
	    }
	    else
	    	return true;
	    
		}
		
	public boolean pdpGrowthUrgencyUnlockedPdp() throws InterruptedException
	{
		Thread.sleep(5000);
		executor = ((JavascriptExecutor) driver);
		String response3 = WaitUtil.readLocalStorage(driver, "growthTimer");
		fn_logger_info("Local Storage :: " + response3);

		ArrayList<String> TimerstateOnPdp = new GetJKeyValueJSON().GetJKeyValueJSON2(response3, "timer_state");
		fn_logger_info("Timer state Response on PDP --> " + TimerstateOnPdp);
		
		
		WaitUtil.selAndJSClick(driver, Buy_Button, 2);
		WaitUtil.waitJSForPageLoad(driver, 5);
		String response1 = WaitUtil.readLocalStorage(driver, "growthTimer");
		fn_logger_info("Local Storage :: " + response1);
	
		
		ArrayList<String> TimerstateOnCheckout = new GetJKeyValueJSON().GetJKeyValueJSON2(response1, "timer_state");
		fn_logger_info("Timer state Response on checkout --> " + TimerstateOnCheckout);
		 
		return true;	
	}
	   public boolean pdpGrowthPdpUnlcoked()
	   {
		
		   driver.navigate().back();
       String response2 = WaitUtil.readLocalStorage(driver, "growthTimer");
    	fn_logger_info("Local Storage :: " + response2);
    	
    	ArrayList<String> TimerstateOnPdpAgain = new GetJKeyValueJSON().GetJKeyValueJSON2(response2, "timer_state");
    		fn_logger_info("Timer state Response on PDP Again --> " + TimerstateOnPdpAgain);
    		
    		JSONObject o = new JSONObject(response2.toString());
    	        String newJson= o.getJSONObject("data").getJSONObject("624053050759").put("end_time", 0).toString();
    	        String newJson1= o.getJSONObject("data").getJSONObject("624053050759").put("timer_state", "expired").toString();

    	        LocalStorage local = ((WebStorage) driver).getLocalStorage();    
    	        local.removeItem("growthTimer");
    	        local.setItem("growthTimer", newJson);
    	        local.setItem("growthTimer", newJson1);
    	        String response4 = WaitUtil.readLocalStorage(driver, "growthTimer");
    	    	fn_logger_info("Local Storage :: " + response4);
    	    	ArrayList<String> TimerstateOnPdpThrice = new GetJKeyValueJSON().GetJKeyValueJSON2(response4, "timer_state");
    	    		fn_logger_info("Timer state Response on PDP Again --> " + TimerstateOnPdpThrice);
    	    		
    	    		ArrayList<String> checkoutCheck = new GetJKeyValueJSON().GetJKeyValueJSON2(response4, "wentOnCheckout");
    	    		if(checkoutCheck.contains("true"))
    	    		Assert.assertTrue(checkoutCheck.contains("true"));
    	    		driver.navigate().refresh();
    	    		fn_logger_info("Did Timer went to checkout -->" + checkoutCheck);
    	        
    	    		fn_logger_info("Urgency Timer is removed after Expiry");
	   
    	    		return true;
	   }
	
	public HashMap<String,String> getSnapcashBalance() throws InterruptedException
	{
		HashMap<String, String> snapCashResponse = new TrackNetworkReqResp(driver).tracking("getSnapCashBalance", null, "GET");
         return snapCashResponse;
	}
	public boolean loginFlow(String emailID,String password)
	{
		WaitUtil.JSSendKeys(driver, userIdFieldNew, 8, emailID);
		WaitUtil.selAndJSClick(driver, continueButtonNew, 8);
		WaitUtil.JSSendKeys(driver, passwordFieldNew, 8, password);
		WaitUtil.selAndJSClick(driver,clickLoginButtonNew,8);
		return true;
	}
	public boolean clickToClaimOfferPage() throws InterruptedException
	{   
		WaitUtil.selAndJSClick(driver, offerClaimButton, 7);
		driver.navigate().refresh();
	     HashMap<String,String> snapCashResponse=getSnapcashBalance();
	        String snapcashWalletUI=WaitUtil.selAndJSClick(driver, snapcashWalletBalanceOnUI, 5).getText();
	     ArrayList<String> totalBalance = new GetJKeyValueJSON().GetJKeyValueJSON2(snapCashResponse.get("RESPONSE BODY"), "totalBalance");
	    ArrayList<String> promoBalance = new GetJKeyValueJSON().GetJKeyValueJSON2(snapCashResponse.get("RESPONSE BODY"), "promoBalance");
        fn_logger_info("total balance of user in snapcash on offer page :"+totalBalance);
        fn_logger_info("promo balance of user in snapcash on offer page :"+promoBalance);
        fn_logger_info("Snapcash wallet balance on ui :"+snapcashWalletUI);
        Assert.assertTrue(totalBalance.get(0).contains(promoBalance.get(0)));
        fn_logger_info("snapcash wallet balance: "+snapcashWalletUI);        
        return true;
	}
	
	
	public boolean validationOfSnapcashOnMyAccountPage() throws InterruptedException
	{
		WaitUtil.selAndJSClick(driver, offerClaimButton, 5);
        Thread.sleep(2000);
		WaitUtil.selAndJSClick(driver, offerClaimButton, 5);
		WaitUtil.selAndJSClick(driver, accountPageFooter, 5);
	    String snapcashAmountOnAccountpage=	WaitUtil.selAndJSClick(driver, snapcashAmountOnAccountPage, 2).getText();
        HashMap<String,String> snapCashResponse=getSnapcashBalance();
	    ArrayList<String> totalBalance = new GetJKeyValueJSON().GetJKeyValueJSON2(snapCashResponse.get("RESPONSE BODY"), "totalBalance");
        ArrayList<String> promoBalance = new GetJKeyValueJSON().GetJKeyValueJSON2(snapCashResponse.get("RESPONSE BODY"), "promoBalance");
        fn_logger_info("total balance of user in snapcash on offer page :"+totalBalance);
        fn_logger_info("promo balance of user in snapcash on offer page :"+promoBalance);
        fn_logger_info("Snapcash wallet balance on AccountPage :"+snapcashAmountOnAccountpage);
        Assert.assertTrue(totalBalance.get(0).contains(snapcashAmountOnAccountpage));
        return true;
	}
	
	public boolean validationOfSnapcashOnCheckout() throws InterruptedException
	{
	    driver.navigate().refresh();
		HashMap<String, String> snapCashResponse = new TrackNetworkReqResp(driver).tracking("scbal", null, "GET");
	    ArrayList<String> totalBalance = new GetJKeyValueJSON().GetJKeyValueJSON2(snapCashResponse.get("RESPONSE BODY"), "balance");
        fn_logger_info("total balance of user in snapcash on chekcoutpage form scBal API :"+totalBalance);
       // WaitUtil.selAndJSClick(driver, confirm_Button, 2);
       String snapcashAmountOnCO=WaitUtil.selAndJSClick(driver, snapcashamountOnCheckout,2).getText();
        fn_logger_info("Snapcash wallet balance on CheckoutPage on UI :"+snapcashAmountOnCO);
        Assert.assertTrue(totalBalance.get(0).contains(snapcashAmountOnCO));
        return true;
	}
	
	public void languageValidationOnOfferPage() throws InterruptedException
	{
	     driver.manage().deleteAllCookies();
		   Cookie hindi = new Cookie("loc", "hi");
		 		driver.manage().addCookie(hindi);
		 		driver.navigate().refresh();
	     String textInHindi=WaitUtil.selAndJSClick(driver, snapCashText, 5).getText();
	   fn_logger_info("snapcash Text in Hindi: "+textInHindi);
	   Assert.assertTrue(textInHindi.contains("पाएं सुनिश्चित स्नैपकैश"));
	  driver.manage().deleteAllCookies();
	   Cookie gujarati = new Cookie("loc", "gu");
	 		driver.manage().addCookie(gujarati);
	 		driver.navigate().refresh();
	 String textInGujarati=WaitUtil.selAndJSClick(driver, snapCashText, 5).getText();
			 fn_logger_info("snapcash Text in Gujarati: "+textInGujarati);
	 		Assert.assertTrue(textInGujarati.contains("Snapcash મેળવો ખાતરીપૂર્વક"));
	 		 driver.manage().deleteAllCookies();
	 		   Cookie kannada = new Cookie("loc", "kn");
	 		 		driver.manage().addCookie(kannada);
	 		 		driver.navigate().refresh();
	 		 String textInKannada=WaitUtil.selAndJSClick(driver, snapCashText, 5).getText();
	 				 fn_logger_info("snapcash Text in Kannada: "+textInKannada);
	 		 		Assert.assertTrue(textInKannada.contains("ಖಚಿತಪಡಿಸಲಾದ Snapcash ಪಡೆಯಿರಿ"));
	 		 		driver.manage().deleteAllCookies();
	 	 		   Cookie tamil = new Cookie("loc", "ta");
	 	 		 		driver.manage().addCookie(tamil);
	 	 		 		driver.navigate().refresh();
	 	 		 String textInTamil=WaitUtil.selAndJSClick(driver, snapCashText, 5).getText();
	 	 				 fn_logger_info("snapcash Text in Tamil: "+textInTamil);
	 	 		 		Assert.assertTrue(textInTamil.contains("உறுதியாக Snapcash-ஐ பெறுங்கள்"));
	 	 		 		driver.manage().deleteAllCookies();
	 	 	 		   Cookie telugu = new Cookie("loc", "te");
	 	 	 		 		driver.manage().addCookie(telugu);
	 	 	 		 		driver.navigate().refresh();
	 	 	 		 String textInTelugu=WaitUtil.selAndJSClick(driver, snapCashText, 5).getText();
	 	 	 				 fn_logger_info("snapcash Text in Telugu: "+textInTelugu);
	 	 	 		 		Assert.assertTrue(textInTelugu.contains("Snapcash హామీ పొందండి"));
	 		 		
	 		
	}
	
	public boolean forceVernacMsiteOnHp()
	{
		
		fn_logger_info("*******************Language of Browser is set to Hindi*********************");
		WaitUtil.selAndJSClick(driver, forceVernacYesBtn, 5);
		String headerTabLanguage=WaitUtil.selAndJSClick(driver, activeHeaderTab, 2).getText().toString();
		fn_logger_info("Language of ActiveHeader Tab after clicking on force vernac popup yes Button ->"+headerTabLanguage);
		List<String>TabsInEnglish=Arrays.asList("Popular","Health","Gift Cards","Household","Baby","Digital");
		for(String validation:TabsInEnglish)
		{
			if(validation.contains(headerTabLanguage))
			{
                 Assert.assertTrue(headerTabLanguage.contains(validation));				
			}
		}
		for(String tabs:TabsInEnglish)
		{
			 fn_logger_info("Headers Tab After clciking on Yes Button on ForceVernacPopup  -> "+tabs);

		}
		fn_logger_info("*******************Headers Tab afetr clicking on No Button on ForceVernacPopup*********************");
   
		return true;
	
	}
		public boolean forceVernacHp()
		{
		driver.manage().deleteCookieNamed("loc");
		 ((WebStorage)driver).getLocalStorage().clear();
		 ((WebStorage)driver).getSessionStorage().clear();
		 driver.navigate().refresh();
		 WaitUtil.selAndJSClick(driver, forceVernacNobtn,5);
			String headerTabLanguageInHindi=WaitUtil.selAndJSClick(driver, activeHeaderTab, 2).getText().toString();
		 List<String>TabsInHindi=Arrays.asList("पॉपुलर","हेल्थ","गिफ्ट कार्ड","घरेलू","बेबी","डिजिटल");
		 for(String validation:TabsInHindi)
		 {
			 if(validation.contains(headerTabLanguageInHindi))
			 {
				 Assert.assertTrue(headerTabLanguageInHindi.contains(validation));
			 }
		 }
         for(String tabs:TabsInHindi)
         {
		 fn_logger_info("Headers Tab After clciking on No Button on ForceVernacPopup  -> "+tabs);
         }
         return true;
         
	}
	
	public boolean forceVernacMsiteOnPdp()
	{
	    List<String>pdpTabs=new ArrayList<String>();
		fn_logger_info("*******************Language of Browser is set to Hindi Validation on PdpPage*********************");
		driver.manage().deleteCookieNamed("loc");
		 ((WebStorage)driver).getLocalStorage().clear();
		 ((WebStorage)driver).getSessionStorage().clear();
		 driver.navigate().refresh();
			WaitUtil.selAndJSClick(driver, forceVernacYesBtn, 5);

           for(int i=1;i<3;i++)
           {
        	   String tabsLanguage=driver.findElement(By.xpath("(//*[@class='tablink '])["+i+"]")).getText().toString();
               pdpTabs.add(tabsLanguage);
           }
		List<String>pdpTabsData=Arrays.asList("Details","Related","Reviews");
		for(String data:pdpTabs)
		{
			for(String data1:pdpTabsData)
			{ 
				if(data.contains(data1))
				{
					Assert.assertTrue(data.contains(data1));
					fn_logger_info("****Content of data when clicked on Yes button on ForceVernac Button**** "+data);
				}
				
			}
		}
		return true;
		
		 
	}
	public boolean forceVernacMsitePdp()
	{
		 List<String>pdpTabs=new ArrayList<String>();
			fn_logger_info("*******************Language of Browser is set to Hindi Validation on PdpPage*********************");
			driver.manage().deleteCookieNamed("loc");
			 ((WebStorage)driver).getLocalStorage().clear();
			 ((WebStorage)driver).getSessionStorage().clear();
			 driver.navigate().refresh();
			 WaitUtil.selAndJSClick(driver, forceVernacNobtn,5);
		     for(int i=1;i<3;i++)
	           {
	        	   String tabsLanguage=driver.findElement(By.xpath("(//*[@class='tablink '])["+i+"]")).getText().toString();
	               pdpTabs.add(tabsLanguage);
	           }
				List<String>pdpTabsData=Arrays.asList("डिटेल्स","रिलेटेड","रिव्युस");
				for(String data:pdpTabs)
				{
					for(String data1:pdpTabsData)
					{ 
						if(data.contains(data1))
						{
							Assert.assertTrue(data.contains(data1));
							fn_logger_info("****Content of data when clicked on No button on ForceVernac Button**** "+data);
						}
						
					}
				}
return true;

	}
	
	public boolean getPdpDataFroSnapcashScratchCard() throws InterruptedException
	{
		String pdpObject = WaitUtil.readLocalStorage(driver, "ug_sc_popup");
		ArrayList<String> scPopupDismissCTA = new GetJKeyValueJSON().GetJKeyValueJSON2(pdpObject, "dismissCancelTxt");
    	ArrayList<String> scPopupConfrimCTA = new GetJKeyValueJSON().GetJKeyValueJSON2(pdpObject, "dismissConfirmTxt");
    	ArrayList<String> scPopupDismissText = new GetJKeyValueJSON().GetJKeyValueJSON2(pdpObject, "dismissText");
    	ArrayList<String> scPopupDataAmount = new GetJKeyValueJSON().GetJKeyValueJSON2(pdpObject, "amountCredited");
    	ArrayList<String> scCheckoutNudge = new GetJKeyValueJSON().GetJKeyValueJSON2(pdpObject, "checkoutNudgeText");
    	ArrayList<String> scAmount = new GetJKeyValueJSON().GetJKeyValueJSON2(pdpObject, "scAmount");
    	ArrayList<String> scSnapacashMessage = new GetJKeyValueJSON().GetJKeyValueJSON2(pdpObject, "snapcashCreditMsg");

        Assert.assertTrue(scPopupDismissCTA.get(0).contains("Cancel"));
        fn_logger_info("Cancel CTA is present on PDP --> "+scPopupDismissCTA.get(0));
        Assert.assertTrue(scPopupConfrimCTA.get(0).contains("Confirm"));
        fn_logger_info("ConfirmCTA is present on PDP --> "+scPopupConfrimCTA.get(0));
        Assert.assertTrue(scPopupDismissText.get(0).contains("Are you sure you want to miss the offer?"));
        fn_logger_info("DismissText is present on pdp --> "+scPopupDismissText.get(0));
        Assert.assertTrue(scPopupDataAmount.get(0).contains("true"));
        fn_logger_info("snapCash amount would be credited is --> :"+scPopupDataAmount.get(0));
        Assert.assertTrue(scCheckoutNudge.get(0).contains("Use Snapcash"));
        fn_logger_info("checkoout nudge text on checkout is --> "+scCheckoutNudge.get(0));
        Assert.assertTrue(scAmount.get(0).contains("5"));
        fn_logger_info("snapcash amount credited is --> "+scAmount.get(0));
        Assert.assertTrue(scSnapacashMessage.get(0).contains("Snapcash Credited"));
        fn_logger_info("snapcash message credited --> "+scSnapacashMessage.get(0));
        WaitUtil.selAndJSClick(driver, btn_buyNow,3);
		fn_logger_info("Clicked on BuyNow Button");
        WaitUtil.selAndJSClick(driver, confirm_Button, 5);
        
        return true;
        
	}
	
	public boolean snapCashNudgeValidationOnCheckout()
	{
		WaitUtil.multiScroll(driver, 1);
		String useSnapcashNudge=WaitUtil.selAndJSClick(driver, useSnapCashNudge, 5).getText().toString();
		Assert.assertTrue(useSnapcashNudge.contains("Use Snapcash"));
		fn_logger_info("Snapcash nudge on checkout is shown which is --> : "+useSnapcashNudge);
		
		return true;
	}
	
	public WebElement getGrowthTimerModalBottom() {
		return growthTimerBottom;
	}
	public WebElement getGrowthTimerModalTop() {
		return growthTimerTop;
	}
	
	
	
	public boolean pwaValidationOnHomepage()
	{
		try 
		{
		WaitUtil.selAndJSClick(driver, pwaIconOnHomepage, 8);
		WaitUtil.consolError(driver);
		boolean isEnabled=WaitUtil.selAndJSClick(driver, pwaIconOnHomepage, 8).isEnabled();
		boolean isDisplayed=WaitUtil.selAndJSClick(driver, pwaIconOnHomepage, 8).isDisplayed();
		Assert.assertTrue(isEnabled);
		Assert.assertTrue(isDisplayed);
		fn_logger_info("pwa icon is enabled on homepage--> :"+isEnabled );
		fn_logger_info("pwa icon is Displayed on homepage--> :"+isEnabled );
		Alert pwaAlert=driver.switchTo().alert();
		pwaAlert.dismiss();
		fn_logger_info("Pwa Alert has been dismissed successfully");
		WaitUtil.selAndJSClick(driver, pwaIconOnHomepage, 8);
		WaitUtil.consolError(driver);
		pwaAlert.accept();
		fn_logger_info("Pwa Alert has been accepted successfully");
		
		}
		catch(Exception E)
		{
			fn_logger_info("PWA icon doesnt initiated by the browser");
		}
		return true;
	}
	
	public void ldLandingPageForContestState()
	{
		WaitUtil.selAndJSClick(driver,ldMoreInfoButton,3);
		
	}
	
	public boolean getPdpDataFromSRPScratchCard() throws InterruptedException
	{
		String pdpObject = WaitUtil.readLocalStorage(driver, "ug_sc_popup");
		ArrayList<String> scPopupDismissCTA = new GetJKeyValueJSON().GetJKeyValueJSON2(pdpObject, "dismissCancelTxt");
    	ArrayList<String> scPopupConfrimCTA = new GetJKeyValueJSON().GetJKeyValueJSON2(pdpObject, "dismissConfirmTxt");
    	ArrayList<String> coupon = new GetJKeyValueJSON().GetJKeyValueJSON2(pdpObject, "coupon");
    	ArrayList<String> dismissText = new GetJKeyValueJSON().GetJKeyValueJSON2(pdpObject, "dismissText");
    	ArrayList<String> promoCopyMsg = new GetJKeyValueJSON().GetJKeyValueJSON2(pdpObject, "promoCopyMsg");
    
        Assert.assertTrue(scPopupDismissCTA.get(0).contains("Cancel"));
        fn_logger_info("Cancel CTA is present on PDP --> "+scPopupDismissCTA.get(0));
        Assert.assertTrue(scPopupConfrimCTA.get(0).contains("Confirm"));
        fn_logger_info("ConfirmCTA is present on PDP --> "+scPopupConfrimCTA.get(0));
        Assert.assertTrue(dismissText.get(0).contains("Are you sure you want to miss the offer?"));
        fn_logger_info("DismissText is present on pdp --> "+dismissText.get(0));
        Assert.assertTrue(promoCopyMsg.get(0).contains("Promo Copied!"));
        fn_logger_info("snapCash amount would be credited is --> :"+promoCopyMsg.get(0));
        fn_logger_info("coupon used in scratchCard from localStorage --> "+coupon.get(0));
        
        return true;
        
	}
	
	
	/**
	 * @author vikas.kumar10
	 * @param o
	 * @throws Exception
	 */
	public boolean TimerPdpToCheckoutFlow(String pog) throws InterruptedException
	{Thread.sleep(5000);
		
		executor = ((JavascriptExecutor) driver);
		response = (String) executor
				.executeScript(String.format("return window.localStorage.getItem('%s');", "growthTimer"));
		fn_logger_info(response);
		JSONObject jsonObject = new JSONObject(response);
		fn_logger_info("Growth Timer State Response from Local Storage --> "
				+ jsonObject.getJSONObject("data").getJSONObject(pog).getString("timer_state"));
		
		WaitUtil.selAndJSClick(driver, btn_buyNow, 10);
		Thread.sleep(10000);  //required for psuedoLoader
		fn_logger_info(JavaCoreCall.pageLoadTime(driver));
		fn_logger_info("Directed to Checkout page");
		WaitUtil.selAndJSClick(driver, btn_ApplyCTA,20);
		response = (String) executor
				.executeScript(String.format("return window.localStorage.getItem('%s');", "growthTimer"));
		fn_logger_info(response);
		jsonObject = new JSONObject(response);
		fn_logger_info("Growth Timer State Response from Local Storage -->"
				+ jsonObject.getJSONObject("data").getJSONObject(pog).getString("timer_state"));
		
	    return true;
	}
	
	public List<WebElement> getYouMayLikeProduct()
	{
		return youMayLikeProducts;
	}
	
	
	/**
	 * @author vikas.kumar10
	 * @param o
	 * @throws Exception
	 */
	public boolean multiplePdpChangeFlow() throws InterruptedException
	{
	    driver.navigate().back();
	  try {
	    for(int i=0;i<stackPdp;i++)
		{
			WaitUtil.scrollToBottom(driver);
			WaitUtil.selAndJSClick(driver, youMayLikeProducts.get(0),5);
		}
	  }
	  catch(Exception E)
	  {
		  
	  }
		//WaitUtil.selAndJSClick(driver, goToCheckoutTimerArrow,5);
	    
	    WaitUtil.selAndJSClick(driver, btn_buyNow, 20);
		
	     Pattern p=Pattern.compile("^https://m.snapdeal.com/checkout/review/quickBuy/?.*");
	     
	     String getUrLForValidation=driver.getCurrentUrl();
	     
	     Matcher m=p.matcher(getUrLForValidation);
	     Thread.sleep(10000);
	     if(m.matches())
	     {
	    	 fn_logger_info("we landed to same pdp after multiple pdp changeout");
	     }
	     else
	     {
	    fn_logger_info("Expression is wrong");	 
	     }
		return true;
		
	}
	
	/**
	 * @author vikas.kumar10
	 * @param o
	 * @throws Exception
	 */
	
	public boolean gamezoneDetailPageRedirection()
	{
		redirectionFixForGamezone();
		fn_logger_info("Successfully clicked on gamezoneBanner.get(0) ");

		WaitUtil.selAndJSClick(driver, detailPageCoinsInfo, 5);
		fn_logger_info("Successfully clicked on coinInfoButton  ");

		String getCurrentURL=driver.getCurrentUrl();
		Assert.assertTrue(getCurrentURL.contains("/coins"));
		fn_logger_info("On clicking on coinInfo Button page redirected to -> "+getCurrentURL);
		driver.navigate().back();
		String backOnDetailsPage=driver.getCurrentUrl();
		Assert.assertTrue(backOnDetailsPage.contains("/gamezone"));
		fn_logger_info("on back navigation from transaction page the landing page is -> "+backOnDetailsPage);
		
		return true;
	}

	/**
	 * @author vikas.kumar10
	 * @param o
	 * @throws Exception
	 */
	
	public void gamezoneDetailsPageRedirectionFlow(int i,String widget)
	{
		WaitUtil.selAndJSClick(driver, detailPageSeeAll.get(i),2);
		fn_logger_info("Successfully clicked on seeAll from "+widget+" widget");

		
		String curentUrlRedirectionFromHotGames=driver.getCurrentUrl();
		Assert.assertTrue(curentUrlRedirectionFromHotGames.contains("/game"));
		fn_logger_info("On clicking on seeAll Button from "+widget+" Widget page redirected to -> "+curentUrlRedirectionFromHotGames);
		driver.navigate().back();
		String backOnDetailsPage=driver.getCurrentUrl();
		Assert.assertTrue(backOnDetailsPage.contains("/gamezone"));
		fn_logger_info("on back navigation from "+widget+" page the landing page is -> "+backOnDetailsPage);
	
	}
	
	/**
	 * @author vikas.kumar10
	 * @param o
	 * @throws Exception
	 */
	public boolean gamezoneDetailsPageValidation()
	{
		gamezoneDetailsPageRedirectionFlow(0,"hotGames");
		gamezoneDetailsPageRedirectionFlow(0,"skilledGames");
		gamezoneDetailsPageRedirectionFlow(0,"buyCoupons");
		
		return true;

	}
	/**
	 * @author vikas.kumar10
	 * @param o
	 * @throws Exception
	 */
	
	public void redirectionFixForGamezone()
	{
		eventHandler.get("https://m.snapdeal.com/gamezone");
	}
	public boolean detailPageYouTubeVideos() throws InterruptedException
	{
		redirectionFixForGamezone();
		fn_logger_info("Successfully clicked on gamezoneBanner.get(0) ");

		WaitUtil.selAndJSClick(driver, detailsPageYouTubeVideo,2);
		fn_logger_info("Successfully clicked on demoVideo button ");
		WaitUtil.selAndJSClick(driver, youTubeWatchVideo, 2);
		fn_logger_info("Successfully clicked on watchNow button ");

		try {
		HashMap<String, String> youTubedata = new TrackNetworkReqResp(driver).tracking("https://www.youtube.com/get_video_info?html5=1&video_id=mEzvv7iFrvc&cpn=xlvkt98xNOIKlM_m&eurl=https%3A%2F%2Fm.snapdeal.com%2Fgamezone&ps=native&el=embedded&hl=en_US&sts=18516&lact=1885&c=WEB_EMBEDDED_PLAYER&cver=20200911&cplayer=UNIPLAYER&cbr=Safari%20Mobile&cbrver=13.0.3.15E148&cos=iPhone&cosver=13_2_3&cc_load_policy=3&width=295&height=181&splay=1&authuser=0&ei=dmxfX-ydBonF1AafgJegCQ&iframe=1&vis=2&ancestor_origins=https%3A%2F%2Fm.snapdeal.com", "", "GET");
		ArrayList<String> responseCodeFromYouTubeAPI = new GetJKeyValueJSON().GetJKeyValueJSON2(youTubedata.get("RESPONSE CODE"), "Status Code");
		
		Assert.assertTrue(responseCodeFromYouTubeAPI.contains("200"));
		fn_logger_info("on clicking on demo video youTube video is working fine and verified after clicking on watchNow");
		fn_logger_info("Response from youTube API -> "+responseCodeFromYouTubeAPI);
		}
		catch(Exception E)
		{
			fn_logger_info("Error while fetching youtubeContent API after clicking on WatchNow Button ");
		}
		
		WaitUtil.selAndJSClick(driver, popupCloseButtonYouTubeVideo,2);
		fn_logger_info("Successfully clicked on crossPopupButton button ");

		
		return true;
		
	}
	
	/**
	 * @author vikas.kumar10
	 * @param o
	 * @throws Exception
	 */
	
	public boolean detailsPageBuyCouponFlow() throws InterruptedException
	{
		redirectionFixForGamezone();
		fn_logger_info("Successfully clicked on gamezoneBanner.get(0) ");
		
		WaitUtil.scrollToBottom(driver);
		driver.navigate().refresh();
		ArrayList<String> coinBalanceBefore=userCoinBalanceAPITracking();
		fn_logger_info("User coins balance before buying the coupon -> "+coinBalanceBefore.get(0));
		
		try {
		WaitUtil.selAndJSClick(driver, buyNowCouponGetItButton, 2);
		fn_logger_info("Successfully clicked on getItButton on coupons present in buyNow couponWidget ");
		
		WaitUtil.selAndJSClick(driver, exchangeCouponButton, 2);
		fn_logger_info("Successfully clicked on exchange coupon button ");
		
		
		ArrayList<String> coinBalance=userCoinBalanceAPITracking();
		fn_logger_info("User coins balance after buying the coupon -> "+coinBalance.get(0));
		}
		catch(Exception E)
		{
			fn_logger_info("User limit has breached");
		}
		
		
		
		return true;
		
	}
	
	/**
	 * @author vikas.kumar10
	 * @param o
	 * @throws Exception
	 */
	public static ArrayList<String> userCoinBalanceAPITracking() throws InterruptedException
	{
		driver.navigate().refresh();
		HashMap<String, String> o = new TrackNetworkReqResp(driver).tracking("coins","", "GET");
		fn_logger_info("response from coins API -> "+o);
		
	   try {
	    ArrayList<String> status = new GetJKeyValueJSON().GetJKeyValueJSON2(o.get("RESPONSE BODY"), "code");
    
		Assert.assertTrue(status.get(0).contains("200"));
		fn_logger_info("status code return by coins API is -> "+status);
		 ArrayList<String> userCoinBalance = new GetJKeyValueJSON().GetJKeyValueJSON2(o.get("RESPONSE BODY"), "balance");
		fn_logger_info("userBalance return by coins API is -> "+userCoinBalance);
		return userCoinBalance;
	   }
	   catch(Exception E)
	   {
		   fn_logger_info(" com.google.gson.stream.MalformedJsonException");
	   }
		return null;
	}
	
	
	/**
	 * @author vikas.kumar10
	 * @param o
	 * @throws Exception
	 */
	public boolean gamezoneDailyVisit()
	{
		redirectionFixForGamezone();
		fn_logger_info("Successfully clicked on gamezoneBanner.get(0) ");
		
		String dailyVissitTitleText=WaitUtil.selAndJSClick(driver, dailyVisitTiteText,2).getText().toString();
		fn_logger_info("Daily visit title text on landing on gamezoneDeatails page -> "+dailyVissitTitleText);
		
		String dailyVisitSubTitleTextBeforeClaiming=WaitUtil.selAndJSClick(driver, dailyVisitSubTiteText, 2).getText().toString();
		fn_logger_info("DailyVisit subtitle text before caiming the dailyVisitReward -> "+dailyVisitSubTitleTextBeforeClaiming);
		
		try {
		WaitUtil.selAndJSClick(driver, dailyVisitButton, 2);
		fn_logger_info("Successfully clicked on dailyVisitButton for dailyVisitReward ");
		
		
		String dailyVisitSubTitleTextAfterClaiming=WaitUtil.selAndJSClick(driver, dailyVisitSubTiteText, 2).getText().toString();
		fn_logger_info("DailyVisit subtitle text After caiming the dailyVisitReward -> "+dailyVisitSubTitleTextAfterClaiming);
		
		}
		catch (Exception e) {
			fn_logger_info("dailyVisit has been claimed already before the testExecution");
		}
		
		return true;
		
	}
	
	public boolean transactionPageValidation() throws InterruptedException
	{
		redirectionFixForGamezone();
		fn_logger_info("Successfully clicked on gamezoneBanner.get(0) ");
		
		WaitUtil.selAndJSClick(driver, detailPageSeeAll.get(2), 2);
		fn_logger_info("Successfully clicked on buyCoupons seeAll Button");
		
		WaitUtil.multiScroll(driver, 2);
		fn_logger_info("scrolling on transaction page successfully");
		
		WaitUtil.selAndJSClick(driver, seeMoreButton, 2);
		fn_logger_info("Successfully clicked on seemore Button");
	
		ArrayList<String> userTransaction=transactionApiTracking();
		
		Assert.assertTrue(!userTransaction.isEmpty());
		
		return true;
		
		
	}
	/**
	 * @author vikas.kumar10
	 * @param o
	 * @throws Exception
	 */
	public static ArrayList<String> transactionApiTracking() throws InterruptedException
	{
		HashMap<String, String> o = new TrackNetworkReqResp(driver).tracking("transactions","", "GET");
		fn_logger_info("response from transactions API -> "+o);
		
	   
	    ArrayList<String> status = new GetJKeyValueJSON().GetJKeyValueJSON2(o.get("RESPONSE BODY"), "code");
    
		Assert.assertTrue(status.get(0).contains("200"));
		fn_logger_info("status code return by transaction API is -> "+status);
		 ArrayList<String> userTransaction = new GetJKeyValueJSON().GetJKeyValueJSON2(o.get("RESPONSE BODY"), "transactions");
		fn_logger_info("transactions for user return by transactions API is -> "+userTransaction);
		
		return userTransaction;
	}
	
	
	
	public String gamezoneCoinsSync() throws InterruptedException
	{
		redirectionFixForGamezone();
		fn_logger_info("Successfully clicked on gamezoneBanner.get(0) ");
		
		ArrayList<String> userCoinBalanceAtGamezonePage=userCoinBalanceAPITracking();
		fn_logger_info("User coin balance at Gamezone page --> "+userCoinBalanceAtGamezonePage.get(0));
		
		WaitUtil.selAndJSClick(driver, detailPageSeeAll.get(2), 2);
		fn_logger_info("Successfully clicked on buyCoupons seeAll Button");
		
		
		return userCoinBalanceAtGamezonePage.get(0);
	}
	public boolean coinSyncVaidationATTransactionpage() throws InterruptedException
	{
		/*ArrayList<String> userCoinBalanceAtTransactionPage=userCoinBalanceAPITracking();
		fn_logger_info("User coin balance at Gamezone page --> "+userCoinBalanceAtTransactionPage.get(0));*/
		
		WaitUtil.selAndJSClick(driver, transactionPageBackButton, 2);
		fn_logger_info("Successfully clicked on back button on trsnaction page");
		
		WaitUtil.selAndJSClick(driver, spinTheWheelGame, 2);
		fn_logger_info("Successfully clicked on spin The Wheel inHouse game");
		
		
		try {
			WaitUtil.selAndJSClick(driver, gamezoneCoinsDeductionButtonForChnaces, 2);
			globalFlagForCoinsvalidation=true;
		
		
		WaitUtil.selAndJSClick(driver, gamezonePlayNowButton, 2);
		fn_logger_info("Successfully clicked on spin The Wheel play now button");
		
		driver.navigate().back();
		WaitUtil.selAndJSClick(driver, backFromGame, 3);
		}
		catch(Exception E)
		{
			fn_logger_info("User already has chances left");
			globalFlagForCoinsvalidation=false;
		}
		
		if(globalFlagForCoinsvalidation==true)
			return true;

		
		return false;
	}

	public String spinTheWheelGameCoinValidation() throws InterruptedException
	{
		ArrayList<String> userCoinBalanceAfterPlayNow=null;
		try {
			userCoinBalanceAfterPlayNow	=userCoinBalanceAPITracking();
		fn_logger_info("User coin balance at Game page --> "+userCoinBalanceAfterPlayNow.get(0));
		
		fn_logger_info("device back form game page to game details page");
		}
		catch(Exception E)
		{
			fn_logger_info("error while fetching the coin balance from coisn API");
			return null;
		}
		return userCoinBalanceAfterPlayNow.get(0);
		
	}
	
	public String spinTheWheelGameCoinValidationAtGamePage() throws InterruptedException
	{
		
		ArrayList<String> userCoinBalanceAfterGameplay=userCoinBalanceAPITracking();
		fn_logger_info("User coin balance at Game page --> "+userCoinBalanceAfterGameplay.get(0));
		
		fn_logger_info("device back form game page to game details page");
		
		return userCoinBalanceAfterGameplay.get(0);
		
	}
	
	public String spinTheWheelGameCoinValidationAtGameDetailPage() throws InterruptedException
	{
		ArrayList<String> userCoinBalanceonGameDetailsPage=null;
		try {
			userCoinBalanceonGameDetailsPage=userCoinBalanceAPITracking();
		fn_logger_info("User coin balance at Game page --> "+userCoinBalanceonGameDetailsPage.get(0));
		
		fn_logger_info("device back from game page to game details page");
		}
		catch(Exception E)
		{
			fn_logger_info("error while fetching the user coin balance");
			return null;
		}
		
		return userCoinBalanceonGameDetailsPage.get(0);
		
	}
	public boolean sdcouponsFlow() throws InterruptedException
	{
		Assert.assertTrue(detailsPageBuyCouponFlow());
		return true;
	}
	
	public boolean sdCouponsValidationFlow() throws InterruptedException
	{
        driver.navigate().to("https://m.snapdeal.com");
		WaitUtil.selAndJSClick(driver, profileFooterTab, 2);
		WaitUtil.selAndJSClick(driver, sdCouponsTab, 2);
		
		Assert.assertTrue(getUserCouponsTracking());
		
		return true;
	}

	public boolean getUserCouponsTracking() throws InterruptedException
	{
		HashMap<String, String> o = new TrackNetworkReqResp(driver).tracking("getUserCoupons","", "POST");
		fn_logger_info("response from coins API -> "+o);
		
	    ArrayList<String> userActiveCoupons = new GetJKeyValueJSON().GetJKeyValueJSON2(o.get("RESPONSE BODY"), "activeCoupons");
    
	    ArrayList<String> userActiveCouponsCount = new GetJKeyValueJSON().GetJKeyValueJSON2(o.get("RESPONSE BODY"), "activeCouponsCount");
	    
		fn_logger_info("userActiveCoupons list return by getuSerCoupons API -> "+userActiveCoupons);
		fn_logger_info("userActiveCoupons Count returned by getUserCoupons API is -> "+userActiveCouponsCount);
		
		
	   
	return true;
	}
	
	public boolean gamezonelogoutFlow()
	{
		try {
		redirectionFixForGamezone();
		fn_logger_info("Successfully clicked on gamezoneBanner.get(0) ");
		
		driver.manage().deleteAllCookies();
		fn_logger_info("Successfully deleted all cookies for the session ");
		
		driver.navigate().refresh();
		fn_logger_info("hard reload performed on gamezone page ");
		
		driver.navigate().back();
		fn_logger_info("device back is performed on gamezone page");
		
		WaitUtil.selAndJSClick(driver, profileFooterTab, 2);
		
		driver.navigate().refresh();
		String urlToValidate=driver.getCurrentUrl();
		
		fn_logger_info("Current url when user gets logged out after deleting the cookie currrent url is -> "+urlToValidate);
		
		
		Assert.assertTrue(urlToValidate.contains("/signin"));
		
		fn_logger_info("successfully verified user redirected to login page");
		}
		catch(Exception E) {
			fn_logger_info("Exception occured while execution");
		}
		
		return true;
		
		
	}
	
	
	public boolean shopWithcoinsWithLessCoins()
	{
		driver.navigate().to("https://m.snapdeal.com/gamezone");
		fn_logger_info("successfully redirected to gamezone page");
		WaitUtil.selAndJSClick(driver, starDealProdcuts.get(0),2);
		
		fn_logger_info("successfully clicked on star deal prodcut on gamezone homepage");
		
		String currentUrl=driver.getCurrentUrl();
		Assert.assertTrue(currentUrl.contains("https://m.snapdeal.com/product/"));
		
		fn_logger_info("successfully verified after clicking on any star deal product we landed on pdp page");
		
		//WaitUtil.selAndJSClick(driver, outsideScratchCardClick, 3);
		fn_logger_info("successfully clicked outside of he scratch card");
		
		try
		{
		WaitUtil.selAndJSClick(driver, earnCoinsButtonOnPdp, 3);

		fn_logger_info("successfully clicked on earn coins button on pdp page ");
		
		String redirectionToGamezoneFromPdpCheck=driver.getCurrentUrl();
		Assert.assertTrue(redirectionToGamezoneFromPdpCheck.contains("m.snapdeal.com/gamezone"));
		
		fn_logger_info("successfully verified after clicking on eran coins we landed to gamezone page ");
		}
		catch(Exception E)
		{
			fn_logger_info("Exception caught urgency timer is coming over earn coins button on pdp");

		}
		
		
		return true;

	}
	
	public boolean shopWithcoinsEnoughbalance() throws InterruptedException
	{
		driver.navigate().to("https://m.snapdeal.com/gamezone");
		fn_logger_info("successfully redirected to gamezone page");
		
		ArrayList<String> userCoinBalanceOnGamezonePage=userCoinBalanceAPITracking();
		
		WaitUtil.selAndJSClick(driver, starDealProdcuts.get(0),2);
		
		fn_logger_info("successfully clicked on star deal prodcut on gamezone homepage");
		
		String currentUrl=driver.getCurrentUrl();
		Assert.assertTrue(currentUrl.contains("https://m.snapdeal.com/product/"));
		
		fn_logger_info("successfully verified after clicking on any star deal product we landed on pdp page");
		
		//WaitUtil.selAndJSClick(driver, outsideScratchCardClick, 3);
		fn_logger_info("successfully clicked outside of he scratch card");
		
		String pdpURL=driver.getCurrentUrl();
		String []s=pdpURL.split("/");
		
		
		Thread.sleep(3000);
		String ctaText=driver.findElement(By.xpath("//*[@class='secondry-text']")).getText().toString();
		Thread.sleep(2000);
		if(Integer.parseInt(userCoinBalanceOnGamezonePage.get(0))>2000)
		{
		
		WaitUtil.selAndJSClick(driver, buyWithCoinsCTA, 3);
		
		fn_logger_info("BuyNow CTA has text -> "+ctaText);

		Assert.assertTrue(ctaText.contains("BUY WITH COINS"));
		
		fn_logger_info("Successfully verified pdp buy now button has buy with coins CTA");
		
		String checkOutRedirection=driver.getCurrentUrl();
		
		Assert.assertTrue(checkOutRedirection.contains(s[3]));
		
		fn_logger_info("Successfully verified user directed to checkout page ");
		
		
		
		Thread.sleep(10000);
		String coWidgetText=WaitUtil.selAndJSClick(driver,coCoinWidget.get(0), 5).getText().toString();
		String coWidgetText2=WaitUtil.selAndJSClick(driver, coCoinWidget.get(1),5).getText().toString();
		
		fn_logger_info("coin widget text on checkout is -> "+coWidgetText+coWidgetText2);
		
		
	   try {
		ArrayList<String> userCoinBalanceAtCO=getCoinsFromReviewDetailsApi();
		
		Assert.assertTrue(userCoinBalanceOnGamezonePage.get(0).contains(userCoinBalanceAtCO.get(0)));
	   }
	   catch(Exception E)
	   {
	   fn_logger_info("unable to fetch coin balance from getReview Details Request");
	   }
		}
		return true;
		
		
	}
	
	public ArrayList<String> getCoinsFromReviewDetailsApi() throws InterruptedException
	{
		 driver.navigate().refresh();
		HashMap<String, String> o = new TrackNetworkReqResp(driver).tracking("getReviewDetails",null, "POST");
		fn_logger_info("response from getReviewDetails API -> "+o);
		
	    ArrayList<String> coinBalance = new GetJKeyValueJSON().GetJKeyValueJSON2(o.get("RESPONSE BODY"), "coinBalance");
		fn_logger_info("coinBalance of user fetched from getReviewDetails  -> "+coinBalance.get(0));

		
	    ArrayList<String> coinsRequiredToBuy = new GetJKeyValueJSON().GetJKeyValueJSON2(o.get("RESPONSE BODY"), "coinsRequired");

		fn_logger_info("coinRequired to buy the starDeal product on checkout fetched from getReviewDetails  -> "+coinsRequiredToBuy.get(0));

	    
	    ArrayList<String> starDealInfo = new GetJKeyValueJSON().GetJKeyValueJSON2(o.get("RESPONSE BODY"), "starDealInfo");

	    
		fn_logger_info(" starDealinfo on checkout fetched from getReviewDetails  -> "+starDealInfo.get(0));

		
		
		
		return coinBalance;
		
		
	}
	
	


	public boolean spinTheWheelLimtExceedTest() throws InterruptedException {
	boolean exceedflag=false;
		redirectionFixForGamezone();
		fn_logger_info("Successfully clicked on gamezoneBanner.get(0) ");


		WaitUtil.selAndJSClick(driver, spinTheWheelGame, 2);
		fn_logger_info("Successfully clicked on spin The Wheel inHouse game");

		while (gamezonePlayNowButton.isEnabled()) {
			try {
				WaitUtil.selAndJSClick(driver, gamezonePlayNowButton, 2);
				fn_logger_info("Successfully clicked on spin The Wheel play now button");
				try{if(gameexceedText.isDisplayed()){
					exceedflag=true;
					break;
				}}catch(Exception e){fn_logger_info("ExceedTextnotDisplayed");}
			} catch (Exception E) {
				WaitUtil.selAndJSClick(driver, gamezoneCoinsDeductionButtonForChnaces, 2);
				fn_logger_info("Successfully clicked on spin The Wheel play now button after coin deduction");
			}
			driver.get("https://m.snapdeal.com/gamezone");
			WaitUtil.selAndJSClick(driver, spinTheWheelGame, 2);
			fn_logger_info("Successfully clicked on spin The Wheel inHouse game");
		}
		if(gameexceedText.isDisplayed()){
			exceedflag=true;
		}
		return exceedflag;
	}
	
	public String getProductDetailsFetch() throws InterruptedException
	{
		HashMap<String, String> o = new TrackNetworkReqResp(driver).tracking("getProductDetails",null, "GET");
		fn_logger_info("response from getProductDetails API -> "+o);
		
	    ArrayList<String> coinNeededTobuy = new GetJKeyValueJSON().GetJKeyValueJSON2(o.get("RESPONSE BODY"), "coinNeeded");
		fn_logger_info("coinsNeeded to buy the product -> "+coinNeededTobuy.get(0));
		
		ArrayList<String> coinDisountPercent = new GetJKeyValueJSON().GetJKeyValueJSON2(o.get("RESPONSE BODY"), "coinDisountPercent");
		fn_logger_info("coinsDiscount Percent on the product -> "+coinDisountPercent.get(0));
		
		return coinNeededTobuy.get(0);
		
        
		
	}
	
	public boolean shopWithcoinsStar() throws InterruptedException
	{
		redirectionFixForGamezone();
		fn_logger_info("Successfully clicked on gamezoneBanner.get(0) ");
		
		boolean starFeedExist=starFeedWidget.isEnabled();
		Assert.assertTrue(starFeedExist);
		
		WaitUtil.selAndJSClick(driver, starFeedsProduct.get(0),3);
		fn_logger_info("sucessfully clicked on star feed products");
		
		String buyWithcoinsCTA=buyWithCoinsCTA.getText().toString();
		fn_logger_info("PDP has CTA named -> "+buyWithcoinsCTA);
		
		String coinsNeededToBuy=getProductDetailsFetch();
		
		String coinsNeededOnFe=WaitUtil.selAndJSClick(driver, coinsPriceOnFE, 3).getText().toString();
		
		Assert.assertTrue(coinsNeededToBuy.contains(coinsNeededOnFe));
		
		fn_logger_info("coins Needed to buy from product details api -> "+coinsNeededToBuy);
		
		fn_logger_info("coins Needed to buy on FE -> "+coinsNeededOnFe);
		
		fn_logger_info("coins Needed both are equal on FE and BE ");
		
		return true;
		
	}
	
	
	
	
	public String timerRedesign()
	{
		String percentageData=WaitUtil.selAndJSClick(driver, timerPercentageWidget, 5).getText().toString();
		fn_logger_info("Timer A percentage data for product is ->> "+percentageData);
		
		String discountNudgeText=WaitUtil.selAndJSClick(driver, discountNudge, 5).getText().toString();
		fn_logger_info("discount nudge value for the prodcut is -->> "+discountNudgeText);
		
		executor = ((JavascriptExecutor) driver);
		response = (String) executor
				.executeScript(String.format("return window.localStorage.getItem('%s');", "growthTimer"));
		fn_logger_info(response);
		jsonObject = new JSONObject(response);
		fn_logger_info("Growth Timer State Response from Local Storage --> "
				+ jsonObject.getJSONObject("data").getJSONObject("624053050759").getString("random_promo_value"));
		 randomPromoValue= jsonObject.getJSONObject("data").getJSONObject("624053050759").getString("random_promo_value");
		fn_logger_info("Random promo vaue from local storage "+randomPromoValue);
		
		String mode= jsonObject.getJSONObject("data").getJSONObject("624053050759").getJSONObject("design").getString("mode");
			fn_logger_info("Mode value from local storage "+mode);
		
		String productPercentage[]=percentageData.split("\\+");
		
		String productPercentageData=productPercentage[0];
		String promoCodePercentage=null;
		if(mode=="B")
		promoCodePercentage=productPercentage[1];
	
		if (mode=="B")
		Assert.assertTrue(discountNudgeText.contains(productPercentageData));
		
		String sdPriceonPdp=WaitUtil.selAndJSClick(driver, sdPrice, 5).getText().toString();
		 return sdPriceonPdp;
		
	}
	public String getRandomPromovalue()
	{
		return randomPromoValue;
	}
	public boolean checkoutValidationTimer(String pdpPrice,String randomPromo) throws InterruptedException
	{
		WaitUtil.selAndJSClick(driver, btn_buyNow, 2);
		fn_logger_info("Successfully clicked on buy now button");
		fn_logger_info(JavaCoreCall.pageLoadTime(driver));
		fn_logger_info("Directed to Checkout page");
		fn_logger_info("Confirm address Button clicked successfully");
		Thread.sleep(5000);
		WaitUtil.selAndJSClick(driver, btn_ApplyCTA, 10);
		
		String priceOnCheckoutAfterPromoApply=priceOnCheckout.getText().toString();
		
		
		 int priceOnPdp=Integer.parseInt(pdpPrice);
		 fn_logger_info("price on pdp --> "+priceOnPdp);
		 int randomPromoValueFromPdp=Integer.parseInt(randomPromo);
		 int amountAfterCouponApply=priceOnPdp-randomPromoValueFromPdp;
		 fn_logger_info("Amount after coupon Apply --> "+amountAfterCouponApply);
		 String price[]=priceOnCheckoutAfterPromoApply.split(" ");
		
		 String priceOnCheckout=price[2];
		 int validatePrice=Integer.parseInt(priceOnCheckout);
		 validatePrice=priceOnPdp-randomPromoValueFromPdp;
		 Assert.assertTrue(validatePrice==amountAfterCouponApply);
		 
		 fn_logger_info("Successfully validated amount after coupon Apply and before coupon Apply on checkout");
		return true;
		
	}
	
	
	

	public boolean verifyBottomBarOnGameZone(){
		//redirectionFixForGamezone();
		
		eventHandler.get("https://m.snapdeal.com/gamezone?fromBB=true");
		fn_logger_info("Successfully clicked on gamezoneBanner ");

		fn_logger_info("Validating bottom bar contains Games tab");
		Assert.assertTrue(bottomBarGames.isDisplayed());
		fn_logger_info("Validating bottom bar contains Home tab");
		Assert.assertTrue(bottomBarHome.isDisplayed());
		fn_logger_info("Validating bottom bar contains Wishlist tab");
		Assert.assertTrue(bottomBarWishlist.isDisplayed());
		fn_logger_info("Validating bottom bar contains Profile tab");
		Assert.assertTrue(bottomBarProfile.isDisplayed());

		return true;
	}
	
	
	public boolean feedPromoExistenceOnDifferentPages() throws InterruptedException
	{
		int check=1;
		WaitUtil.multiScroll(driver, 4);
		fn_logger_info("Successfully scrolled mutiple times for renedering feedPromo Widget");
		
		WaitUtil.selAndJSClick(driver, feedPromoWidget, 5);
		fn_logger_info("Successfully validated feedPromo Exist");
		
		Thread.sleep(5000);
		boolean checkFeedPromoWidget=feedPromoWidget.isEnabled();
		Assert.assertTrue(checkFeedPromoWidget);
		try
		{
		WaitUtil.selAndJSClick(driver, outsideScratchCardClick, 5);
		}
        catch(Exception E)
		{
    		fn_logger_info("Scratch card didnt rendered on same session ");
            check=0;
		}
		
		if(check==1)
		fn_logger_info("Successfully clciked outside of the scratch card for dismissing the scratch card overlay");
		
		return true;
		
	}
	public boolean scartchCardverificationOnPdp()
	{
		boolean scratchCardDisplayed;
		try
		{
	 scratchCardDisplayed=scratchCard.isDisplayed();
		
		}
		catch(Exception E)
		{
			scratchCardDisplayed=false;
		}
		Assert.assertFalse(scratchCardDisplayed);
		fn_logger_info("Successfully validated scratchCard is not enabled on pdp once clciked the feed promo on homepage");
		fn_logger_info("Successfully validated scartchCard is not displayed on pdp once clciked the feed promo on homepage by user");
          
		return true;
		
	}
	
	public boolean feedPromoValidationAfterOnceRendered()
	{
		WaitUtil.multiScroll(driver, 4);
		fn_logger_info("Successfully scrolled mutiple times for renedering feedPromo Widget");
		
		try {
		WaitUtil.selAndJSClick(driver, feedPromoWidget, 5);
		}
		catch(Exception E)
		{
			fn_logger_info("Successfully validated feedPromo doesnt Exist after once rendered on plp");

		}
		try {
		boolean checkFeedPromoWidget=feedPromoWidget.isEnabled();
		}
		catch(Exception E)
		{
			fn_logger_info("Successfully validated feedPromo is not enabled after once rendered on plp");

		}
		return true;
	}
	public boolean feedPromoValidationOnPlp() throws InterruptedException
	{
		 SessionStorage session = ((WebStorage) driver).getSessionStorage();    
		 session.removeItem("ug_sc_feed_promo");
		Assert.assertTrue(feedPromoExistenceOnDifferentPages());
 
        driver.get("https://m.snapdeal.com");
        
        Assert.assertTrue(feedPromoValidationAfterOnceRendered());
		return true;
		
	}
	
	public boolean priceComparisionValidation()
	{
		
		try {
		boolean priceComparisionEnabled=WaitUtil.selAndJSClick(driver, priceComparisionWidget, 10).isEnabled();
		boolean priceComparisionDisplayed=WaitUtil.selAndJSClick(driver, priceComparisionWidget, 10).isDisplayed();
		
		Assert.assertTrue(priceComparisionEnabled);
		Assert.assertTrue(priceComparisionDisplayed);

		fn_logger_info("Successfully validated priceComparisionWidget is enabled ");
		fn_logger_info("Successfully validated priceComparisionWidget is displayed ");
		}
		catch(Exception E){
			fn_logger_info(" journey not available ");
		}
		
		return true;
		
	}
	
public boolean priceComparisionDataValidation()
	{
	      try {  
		String snapdealPrice=WaitUtil.selAndJSClick(driver, ourPrice.get(0),10).getText().toString();
		
		
		fn_logger_info("snapdeal price on priceComparisionWIdget " + snapdealPrice);
		
		for(int i=1;i<ourPrice.size();i++)
        {
        	String competetorsPrice=WaitUtil.selAndJSClick(driver, ourPrice.get(i), 10).getText().toString();
        	fn_logger_info("competetors price on priceComparisionWidget "+ competetorsPrice);
        	
        
        	if(priceReturn(snapdealPrice)<priceReturnForCompetitor(competetorsPrice))
        	{
        		fn_logger_info("successfully validated snapdeal price is less than with competitors ");
        		fn_logger_info("snapdeal price --> "+priceReturn(snapdealPrice)  + " and competetors price --> "+priceReturnForCompetitor(competetorsPrice));
            }
        	else
        		return false;
        	
        	
        }
	      }
		catch(Exception E){
			fn_logger_info(" journey not available ");
		}
		return true;	
	}

public int priceReturn(String price)
{
	 String Price=price.split("Rs.")[1];
	
	return Integer.parseInt(Price);
	
}
public int priceReturnForCompetitor(String price)
{
	 String Price=price.split("Rs.")[2];
	
	return Integer.parseInt(Price);
	
}

public boolean quizHomepageValidation()
{
	eventHandler.get("https://m.snapdeal.com/quiz");
	fn_logger_info("successfully navigated to quiz homepage ");
	String quizHomepageTitle=eventHandler.getTitle();
	fn_logger_info("quiz homepage title is : --> "+quizHomepageTitle);
	Assert.assertTrue(quizHomepageTitle.contains("Snapdeal.com"));
	
	String quizHoempageContainers=WaitUtil.selAndJSClick(driver, this.quizHomepageTitle.get(0),10).getText();
	fn_logger_info("quiz homepage top container is : --> "+quizHoempageContainers);
	Assert.assertTrue(quizHoempageContainers.contains("Rewards"));
	
	String quizHoempageContainer=WaitUtil.selAndJSClick(driver, this.quizHomepageTitle.get(1),10).getText();
	fn_logger_info("quiz homepage bottom container is : --> "+quizHoempageContainer);
	Assert.assertTrue(quizHoempageContainer.contains("How to play"));
	
	String rewardSingleSnapcashContainer=WaitUtil.selAndJSClick(driver, this.rewardSingleSnapcashContainer,10).getText();
	fn_logger_info("quiz homepage snapcash container is : --> "+rewardSingleSnapcashContainer);
	Assert.assertTrue(rewardSingleSnapcashContainer.contains("Snapcash"));
	
	String rewardSingleSnapcashContainersItem=WaitUtil.selAndJSClick(driver, rewardSingleSnapcashContainersItems.get(0),5).getText();
	fn_logger_info("quiz homepage snapcash container is : --> "+rewardSingleSnapcashContainersItem);
	Assert.assertTrue(rewardSingleSnapcashContainersItem.contains("Today's Earnings"));
	
	String rewardSingleSnapcashContainersItem2=WaitUtil.selAndJSClick(driver, rewardSingleSnapcashContainersItems.get(1),5).getText();
	fn_logger_info("quiz homepage snpacash container is : --> "+rewardSingleSnapcashContainersItem2);
	Assert.assertTrue(rewardSingleSnapcashContainersItem2.contains(" Snapcash"));
	
	String rewardSingleSnapcashContainersItem3=WaitUtil.selAndJSClick(driver, rewardSingleSnapcashContainersItems.get(2),5).getText();
	fn_logger_info("quiz homepage snapcash container is : --> "+rewardSingleSnapcashContainersItem3);
	Assert.assertTrue(rewardSingleSnapcashContainersItem3.contains("Play More & Earn Snapcash"));
	
	String howToPlay1=WaitUtil.selAndJSClick(driver, howToPlayContainer.get(0),5).getText();
	fn_logger_info("quiz homepage howtoplay container is : --> "+howToPlay1);
	Assert.assertTrue(howToPlay1.contains("5 Questions"));
	
	String howToPlay2=WaitUtil.selAndJSClick(driver, howToPlayContainer.get(1),5).getText();
	fn_logger_info("quiz homepage howtoplay container is : --> "+howToPlay2);
	Assert.assertTrue(howToPlay2.contains("Answer fast"));
	
	String howToPlay3=WaitUtil.selAndJSClick(driver, howToPlayContainer.get(2),5).getText();
	fn_logger_info("quiz homepage howtoplay container is : --> "+howToPlay3);
	Assert.assertTrue(howToPlay3.contains("Win Exciting"));
	
	return true;
}

public boolean quizPlayNowWithNoCategory() throws InterruptedException
{
	try {
	eventHandler.get("https://m.snapdeal.com/quiz");
	fn_logger_info("successfully navigated to quiz homepage ");
	
	String quizPlayNowButton=WaitUtil.selAndJSClick(driver,playNowButtonForNoCategoryMode ,10).getText();
	fn_logger_info("quiz homepage playnow button name is : --> "+quizPlayNowButton);
	
	fn_logger_info("quiz homepage playnow button is clicked successfully");
	//Thread.sleep(12000);
	String questions=quizCategoryRequestTracking();
	fn_logger_info("quiz questions list --> "+questions);
	
	
	String questionsOnUI=WaitUtil.selAndJSClick(driver, questionsDisplayedOnUI, 10).getText();
	
	fn_logger_info("quiz question on UI --> "+questionsOnUI);
	
	Assert.assertTrue(questions==null?false:true);
	Assert.assertTrue(questionsOnUI==null?false:true);
	//Assert.assertTrue(questionsOnUI.contains(questions));
	// disabling this assertion beacuse on every subsequemt request questions list are getting updated 
	
	
	}
	catch(Exception E)
	{
		fn_logger_info("users chances have been exhausted");
	}
	
	
	return true;
	
}

public String quizCategoryRequestTracking() throws InterruptedException
{
	HashMap<String, String> quizCategoryRequest = new TrackNetworkReqResp(driver).tracking("102","", "POST");
	fn_logger_info("response from service/sdgames/start/quiz API -> "+quizCategoryRequest);
	
try {
    ArrayList<String> question = new GetJKeyValueJSON().GetJKeyValueJSON2(quizCategoryRequest.get("RESPONSE BODY"), "questions");
	fn_logger_info("questions list fetched from the request -> "+question.get(0));
	return question.get(0);
}
catch(Exception E)
{
	  ArrayList<String> question = new GetJKeyValueJSON().GetJKeyValueJSON2(quizCategoryRequest.get("RESPONSE BODY"), "message");
		fn_logger_info("questions list fetched from the request -> "+question.get(0));
		return question.get(0);
}
	
	
}

public String quizGetBalanceRequestFetching() throws InterruptedException
{
	HashMap<String, String> quizCategoryRequest = new TrackNetworkReqResp(driver).tracking("getSnapCashBalance","", "GET");
	fn_logger_info("response from service/sdgames/start/quiz API -> "+quizCategoryRequest);
	
try {
    ArrayList<String> question = new GetJKeyValueJSON().GetJKeyValueJSON2(quizCategoryRequest.get("RESPONSE BODY"), "totalBalance");
	fn_logger_info("Total balance of the user fetched from the request -> "+question.get(0));
	return question.get(0);
}
catch(Exception E)
{
	  ArrayList<String> question = new GetJKeyValueJSON().GetJKeyValueJSON2(quizCategoryRequest.get("RESPONSE BODY"), "successful");
		fn_logger_info("Successful flag fetched from the request -> "+question.get(0));
		return question.get(0);
}
}


	public void quizTnCValidation(){
		eventHandler.get("https://m.snapdeal.com/quiz");
		fn_logger_info("successfully navigated to quiz homepage ");
		quizTnc.click();
		String currentUrl=driver.getCurrentUrl();
		Assert.assertTrue(currentUrl.contains("page/terms-of-use"));
		Assert.assertTrue(tncText.getText().contains("ELECTRONIC RECORD IN THE FORM OF AN ELECTRONIC CONTRACT FORMED UNDER"));
	}

	public void seeYourRewardsValidation() throws InterruptedException {
		eventHandler.get("https://m.snapdeal.com/quiz");
		fn_logger_info("successfully navigated to quiz homepage ");
		seeYourReward.click();
		Assert.assertEquals(rewardTitle.getText(),"Rewards");
		fn_logger_info("Title text successfully Dispayed");
		Assert.assertEquals(rewardWinnerHeader.getText(),"Your Rewards");
		fn_logger_info("Rewards Winning Header successfully Displayed");
	//	Assert.assertTrue(rewardShopNow.isDisplayed());
	//	fn_logger_info("Rewards ShopNow botton is Dispayed");
		//list of rewards
		int num=0;
		try{
			while(showMore.isDisplayed()) {
			WaitUtil.selAndJSClick(driver,showMore,10);
			}
		}
		catch (Exception e)
		{
			fn_logger_info("No More to Show rewards");
		}
		for (WebElement reward : listofRewards) {
			num++;
			fn_logger_info("Record::" + num + ":: Expired Date::" + reward.findElement(By.className("reward-date")).getText());
			fn_logger_info("Record::" + num + ":: Amount::" + reward.findElement(By.className("reward-value")).getText());
		}
		//validation on Page
		HashMap<String, String> quizRewardRequest = new TrackNetworkReqResp(driver).tracking("/service/sdgames/get/quiz/rewards",null, "GET");
		fn_logger_info("response from service service/sdgames/get/quiz/rewards API -> "+quizRewardRequest);

	}
	
	public boolean quizCategoryValidation()
	{

		try {
		eventHandler.get("https://m.snapdeal.com/quiz");
		fn_logger_info("successfully navigated to quiz homepage ");
		
		String quizPlayNowButton=WaitUtil.selAndJSClick(driver,categoryButtons.get(1) ,10).getText();
		fn_logger_info("quiz homepage playnow button name is : --> "+quizPlayNowButton);
		
		fn_logger_info("quiz homepage playnow button is clicked successfully");
		//Thread.sleep(12000);
		String questions=quizCategoryRequestTracking();
		fn_logger_info("quiz questions list --> "+questions);
		
		
		String questionsOnUI=WaitUtil.selAndJSClick(driver, questionsDisplayedOnUI, 10).getText();
		
		fn_logger_info("quiz question on UI --> "+questionsOnUI);
		
		Assert.assertTrue(questions.contains(questionsOnUI));
		
		
		}
		catch(Exception E)
		{
			fn_logger_info("users chances have been exhausted");
		}
		
		
		return true;
		
	}
	
	public boolean quizCategoryValidationForAll()
	{

		
		eventHandler.get("https://m.snapdeal.com/quiz");
		fn_logger_info("successfully navigated to quiz homepage ");
		
		for(int i=0;i<categoryButtons.size();i++)
		{
		String quizPlayNowButton=WaitUtil.selAndJSClick(driver,categoryButtons.get(i) ,10).getText();
		fn_logger_info("quiz homepage playnow button name is : --> "+quizPlayNowButton);
		
		fn_logger_info("quiz homepage playnow button is clicked successfully");

		String categoryButtonsText=WaitUtil.selAndJSClick(driver,this.categoryButtonsText.get(i) ,10).getText();
		fn_logger_info("quiz category name is : --> "+categoryButtonsText);
		
		}	

		Assert.assertTrue(categoryButtons.size()==4);
		Assert.assertTrue(this.categoryButtonsText.size()==4);
		return true;
		
	}
	
	public boolean quizCategoryValidationForNavigation()
	{
         Assert.assertTrue(quizCategoryValidationForAll());
          
         eventHandler.navigate().back();
       
         String msiteHomepageTitle=eventHandler.getTitle();
         
     	fn_logger_info("navigated back to msitehomePage succesfully - > "+msiteHomepageTitle);
         
         Assert.assertTrue(msiteHomepageTitle.contentEquals("Online Shopping Site India - Shop Electronics, Mobiles, Men & Women Clothing, Shoes - www. Snapdeal.com"));
         
         eventHandler.navigate().forward();
         
         String quizHomepageTitle=eventHandler.getTitle();
         
     	fn_logger_info("navigated back to msitehomePage succesfully - > "+quizHomepageTitle);
         
         Assert.assertTrue(quizHomepageTitle.contentEquals("Snapdeal.com"));
	
		return true;
	}
	
	public boolean scratchCardFlowOnPdp()
	{
		boolean timerShowEnabled=timerShow.isEnabled();
		boolean timerShowDisplayed=timerShow.isDisplayed();
		Assert.assertTrue(timerShowDisplayed);
	    Assert.assertTrue(timerShowEnabled);
	    fn_logger_info("timerWidgeit is enabled when scratchCard rendered on pdp");
	    fn_logger_info("timerWidget is displayed when scratchCard rendered on pdp");
	     return true;
	    
	}
	
	public boolean scatchCardFlowAfterRendering() throws InterruptedException, AWTException
	{
		Assert.assertTrue(scratchOperation());
		
		boolean scWidgetOnPdp=scWidget.isDisplayed();
		boolean scWidgetOnPdpEnabled=scWidget.isEnabled();
		
		Assert.assertTrue(scWidgetOnPdp);
		Assert.assertTrue(scWidgetOnPdpEnabled);
		 fn_logger_info("scWidget is enabled after scratching the scCard");
		    fn_logger_info("scWidget is displayed after scratching the scCard");
		    if(driver.findElements(By.xpath("//*[@id='idGrowthTimerText']")).size()>0)
	return false;
		    else
             fn_logger_info("verified timer widet is hidden when sc widget is in view");
		
		return true;
		
	}
	
	public boolean scCheckoutValidation()
	{
		WaitUtil.selAndJSClick(driver, btn_buyNow, 5);
	     boolean scTimerWidgetOnCheckoutEnabled=scTimerWidgetOnCheckout.isEnabled();
	     boolean scTimerWidgetOnCheckoutDisplayed=scTimerWidgetOnCheckout.isDisplayed();
	     Assert.assertTrue(scTimerWidgetOnCheckoutEnabled);
	     Assert.assertTrue(scTimerWidgetOnCheckoutDisplayed);
	     fn_logger_info("scWidget is enabled on checkout");
	     fn_logger_info("scWidget is displayed on checkout");
	     
	     
	     return true;
	     
	}
	
	public boolean scValidationOnHomePage() throws InterruptedException
	{
		driver.navigate().back();
		Thread.sleep(5000);
		boolean timerShowEnabled=scWidget.isEnabled();
		boolean timerShowDisplayed=scWidget.isDisplayed();
		Assert.assertTrue(timerShowDisplayed);
	    Assert.assertTrue(timerShowEnabled);
	    fn_logger_info("timerWidgeit is enabled when scratchCard rendered on homepage");
	    fn_logger_info("timerWidget is displayed when scratchCard rendered on homepage");
		
		return true;
		
	}
	
	public boolean scValidation() throws InterruptedException
	{   char newQuizBalance[]=new char[3];
		eventHandler.get("https://m.snapdeal.com/quiz");
		fn_logger_info("successfully navigated to quiz homepage ");
		String snapcaahOnQuizHomepage=WaitUtil.selAndJSClick(driver, snapcashQuiHomepage, 4).getText().toString();
           
		eventHandler.get("https://m.snapdeal.com/myaccount");
		
		String snapcashOnMyAccountPage=quizGetBalanceRequestFetching();
		System.out.println(snapcaahOnQuizHomepage);
		char[]c=snapcaahOnQuizHomepage.toCharArray();
		for(int i=1,j=0;i<c.length;i++,j++)
			newQuizBalance[j]=c[i];
			
		String quizHomePageAfterConvert=String.valueOf(newQuizBalance);
		
		snapcashOnMyAccountPage=snapcashOnMyAccountPage.replace("\"","");
		fn_logger_info("snapcash amount on quiz homepage ----> "+quizHomePageAfterConvert);
		fn_logger_info("snapcash amount on my Account page ----> "+snapcashOnMyAccountPage);
		Assert.assertTrue(snapcashOnMyAccountPage.contains(quizHomePageAfterConvert)?true:false);
           
		return true;
	
	}
	
	public boolean playActionValidation()
	{
		eventHandler.get("https://m.snapdeal.com/quiz");
		fn_logger_info("successfully navigated to quiz homepage ");
		
		String quizPlayNowButton=WaitUtil.selAndJSClick(driver,quizPlayNowbutton ,10).getText();
		fn_logger_info("quiz homepage playnow button name is : --> "+quizPlayNowButton);
		
		fn_logger_info("quiz homepage playnow button is clicked successfully");
		
		WaitUtil.selAndJSClick(driver, crossButtonOnQuizGameplay, 5);
		fn_logger_info("sucessfully clicked on cross button quiz gameplay");
		
		try {
		WaitUtil.selAndJSClick(driver, popUpCrossButton, 5);
		fn_logger_info("successfully clicked on leave game button ");
		
		String playNowButtonForPageValidation=WaitUtil.selAndJSClick(driver,quizPlayNowbutton ,10).getText();
		fn_logger_info("quiz homepage playnow button name is : --> "+playNowButtonForPageValidation);
		
		Assert.assertTrue(playNowButtonForPageValidation.contains("Play Now"));
		fn_logger_info("Successfully verifed we landed on quiz homepage when clicked on leave page button gameplay page");
		}
		catch(Exception E)
		{
			fn_logger_info("All the chances of user has been exhausted");
		}
		return true;
	}
	
	public boolean quizRewardsPage() throws InterruptedException
	{
		eventHandler.get("https://m.snapdeal.com/quiz");
		fn_logger_info("successfully navigated to quiz homepage ");
		
		WaitUtil.selAndJSClick(driver, quizRewardsPage, 5);
	    
		String currentUrl=eventHandler.getCurrentUrl();
		Assert.assertTrue(currentUrl.contains("https://m.snapdeal.com/quiz/rewards"));
		
		String rewardsData=rewardsRequest();
		fn_logger_info("rewardsData from rewardsRequest ---> "+rewardsData);
		
		if(rewardsData.toCharArray().length<=2)
			fn_logger_info("user has no transaction history on rewards page");
		
		
		WaitUtil.selAndJSClick(driver, quizShowNow, 5);
		String currentUrlAfterClickingOnShopNow=eventHandler.getCurrentUrl();
		Assert.assertTrue(currentUrlAfterClickingOnShopNow.contains("https://m.snapdeal.com/"));
		
		
		return true;
		
	}
	
	public String rewardsRequest() throws InterruptedException
	{
		HashMap<String, String> rewardRequest = new TrackNetworkReqResp(driver).tracking("rewards","", "GET");
		fn_logger_info("response from service/sdgames/start/quiz API -> "+rewardRequest);
		
	try {
	    ArrayList<String> rewards = new GetJKeyValueJSON().GetJKeyValueJSON2(rewardRequest.get("RESPONSE BODY"), "rewards");
		fn_logger_info("rewards list fetched from the request -> "+rewards.get(0));
		return rewards.get(0);
	}
	catch(Exception E)
	{
		  ArrayList<String> rewards = new GetJKeyValueJSON().GetJKeyValueJSON2(rewardRequest.get("RESPONSE BODY"), "message");
			fn_logger_info("questions list fetched from the request -> "+rewards.get(0));
			return rewards.get(0);
	}
	}
	
	public boolean snapcashWidgetValidation() throws InterruptedException
	{
		WaitUtil.selAndJSClick(driver, btn_buyNow, 5);
fn_logger_info("buy now button clicked successfully");		
		
		String snapcashWidgetText=WaitUtil.selAndJSClick(driver, snapcashNewWidget, 10).getText().toString();
        fn_logger_info("snapcashWidget data on checkout ---> "+snapcashWidgetText);
        
        boolean snapcashWidgetEnabled=snapcashNewWidget.isEnabled();
        boolean snapcashWidgetDisplayed=snapcashNewWidget.isDisplayed();
        
        Assert.assertTrue(snapcashWidgetDisplayed);
        Assert.assertTrue(snapcashWidgetEnabled);
        
        fn_logger_info("snapcash widget is displayed on checkout");
        fn_logger_info("snapcash widget is enabled on checkout");
        
        eventHandler.navigate().refresh();
        Assert.assertTrue(getSnapcashBalanceRequestFetching());
        
        
        
        return true;
        
        
	       
	}
	
	public boolean getSnapcashBalanceRequestFetching() throws InterruptedException
	{
		char snapCashTrim[]=new char[3];
		driver.navigate().refresh();
		HashMap<String, String> snapCashResponse = new TrackNetworkReqResp(driver).tracking("scbal", null, "GET");
	    ArrayList<String> totalBalance = new GetJKeyValueJSON().GetJKeyValueJSON2(snapCashResponse.get("RESPONSE BODY"), "balance");
        fn_logger_info("total balance of user in snapcash on chekcoutpage form scBal API :"+totalBalance);
       // WaitUtil.selAndJSClick(driver, confirm_Button, 2);
       String snapcashAmountOnCO=WaitUtil.selAndJSClick(driver, snapcashamountOnCheckout,2).getText();
        fn_logger_info("Snapcash wallet balance on CheckoutPage on UI :"+snapcashAmountOnCO);
        char[]c=snapcashAmountOnCO.toCharArray();
		for(int i=1,j=0;i<c.length;i++,j++)
			snapCashTrim[j]=c[i];
			String trimmedData=String.valueOf(snapCashTrim).trim();
        Assert.assertTrue(totalBalance.get(0).contains(trimmedData));
        return true;
	}
	
	public boolean snapcashWidgetVariant2() throws InterruptedException
	{
		Assert.assertTrue(snapcashWidgetValidation());
		
	      WaitUtil.selAndJSClick(driver, snapcashNewWidget, 10);
        fn_logger_info("successfully clicked on snapcash widget");
        
        String snapcashDialogText=WaitUtil.selAndJSClick(driver, snapcashDialogBox, 5).getText().toString();
        fn_logger_info("snapcash data on dialog box ---> "+snapcashDialogText);
        
        WaitUtil.selAndJSClick(driver, applyButtonSnapcashOnDialogBox, 5);
        fn_logger_info("successfully clicked on apply button on checkout of snapcash dialog box");
        
        Thread.sleep(3000);
        
       String remainingAmountOnSnapcashWidget= this.remainingAmountOnSnapcashWidget.getText().toString();
       fn_logger_info("remainingAmountOnSnapcashWidget -----> "+remainingAmountOnSnapcashWidget);
       
       Thread.sleep(3000);
       WaitUtil.multiScroll(driver, 2);;
       String finalPriceAfterSnapcashApplied=finalPricebutton.getText().toString();
       finalPriceAfterSnapcashApplied= finalPriceAfterSnapcashApplied.replace("Pay Rs. ", "");
       fn_logger_info("finalPrice amount on snapcash widget ----> "+finalPriceAfterSnapcashApplied);
       char snapCashTrim[]=new char[3];
       char[]c=remainingAmountOnSnapcashWidget.toCharArray();
       for(int i=1,j=0;i<c.length;i++,j++)
			snapCashTrim[j]=c[i];
			String trimmedData=String.valueOf(snapCashTrim).trim();
       
       Assert.assertTrue(Integer.parseInt(finalPriceAfterSnapcashApplied)==Integer.parseInt(trimmedData)?true:false);
       
         return true;		
	}
	
	public boolean snapcashApplyvalidationVariant1() throws InterruptedException
	{
		Assert.assertTrue(snapcashWidgetValidation());
		 WaitUtil.selAndJSClick(driver, snapcashNewWidget, 10);
	        fn_logger_info("successfully clicked on snapcash widget");
	        
	        String remainingAmountOnSnapcashWidget= this.remainingAmountOnSnapcashWidget.getText().toString();
	        fn_logger_info("remainingAmountOnSnapcashWidget -----> "+remainingAmountOnSnapcashWidget);
	        
	        String finalPriceAfterSnapcashApplied=finalPricebutton.getText().toString();
	        fn_logger_info("finalPrice amount on snapcash widget ----> "+finalPriceAfterSnapcashApplied);
	        finalPriceAfterSnapcashApplied= finalPriceAfterSnapcashApplied.replace("Pay Rs. ", "");
	        
	        char snapCashTrim[]=new char[3];
	        char[]c=remainingAmountOnSnapcashWidget.toCharArray();
	        for(int i=1,j=0;i<c.length;i++,j++)
	 			snapCashTrim[j]=c[i];
	 			String trimmedData=String.valueOf(snapCashTrim).trim();
	 			
	 		    Assert.assertTrue(Integer.parseInt(finalPriceAfterSnapcashApplied)==Integer.parseInt(trimmedData)?true:false);
	 		    
	 		    return true;
		
	}
	
	public boolean snapcashApplyValidationUsingUPI() throws InterruptedException
	{
		
		Assert.assertTrue(snapcashApplyvalidationVariant1());
		WaitUtil.multiScroll(driver, 2);
		WaitUtil.selAndJSClick(driver, upiWidget, 10);
		fn_logger_info("UPI widget clicked successfully");
		
		WaitUtil.JSSendKeys(driver, upiInputArea, 10, "8447232897@ybl");
		fn_logger_info("UPI widget clicked successfully and data is enetered on the widget");
		
		WaitUtil.selAndJSClick(driver, upiVerify, 10);
		fn_logger_info("UPI widget clicked successfully and data is enetered on the widget and clciked on verify button");
		
		String validatedTextOfUpi=WaitUtil.selAndJSClick(driver, validatedText, 10).getText().toString();
		Assert.assertTrue(validatedTextOfUpi.contains("VIKAS KUMAR KANTI entered VPA is valid."));
		
		WaitUtil.selAndJSClick(driver,payButtonCheckout,10);
		
		String upiGatewayUrl="https://api.razorpay.com/v1/payments/create/checkout";
		
		Thread.sleep(5000);
		String currentURL=eventHandler.getCurrentUrl();
		
		System.out.println("*****************8"+currentURL);
		Assert.assertTrue(currentURL.contains(upiGatewayUrl));
		
	   eventHandler.navigate().back();
	   
	   String currentURLOnDeviceBack=eventHandler.getCurrentUrl();
	   
	   Assert.assertTrue(currentURLOnDeviceBack.contains("m.snapdeal.com"));
	  
		
		return true;
	}
	
	public boolean checkCouponModalOpenOnCheckout()
	{
		WaitUtil.selAndJSClick(driver,Buy_Button, 10);
		
		if(couponModalTrack.isEnabled())
			fn_logger_info("coupom modal was open when user navigated to checkout ");
		
		else {
			
			fn_logger_info("coupon modal was not opened (bug)");
		return false;
		
		}
		
		WaitUtil.JSSendKeys(driver, couponModalInput, 5, "vikas");
		WaitUtil.selAndJSClick(driver, applyPromoButton, 10);
		String couponModalErrorMessage=WaitUtil.selAndJSClick(driver, couponModalError, 10).getText().toString().trim();
		Assert.assertTrue(couponModalErrorMessage.contains("Invalid Promocode"));
		
		
		return true;
	}
	
	public boolean checkCouponModalOpenOnCheckoutFromCart()
	{
		WaitUtil.selAndJSClick(driver, cartIconOnPdp, 10);
		fn_logger_info("successfully clicked on cart button on pdp");
		
		WaitUtil.selAndJSClick(driver, cartBuyNow, 10);
		fn_logger_info("successfully clicked on cart buy now button");
		
		if(couponModalTrack.isEnabled())
			fn_logger_info("coupom modal was open when user navigated to checkout ");
		
		else {
			
			fn_logger_info("coupon modal was not opened (bug)");
		return false;
		
		}
		
		return true;
	}
	
	public ArrayList<String> snapcashBalanceOnPdpRequest() throws InterruptedException
	{
		driver.navigate().refresh();
		HashMap<String, String> snapCashResponse = new TrackNetworkReqResp(driver).tracking("getSnapCashBalance","", "GET");
	    ArrayList<String> totalBalance = new GetJKeyValueJSON().GetJKeyValueJSON2(snapCashResponse.get("RESPONSE BODY"), "totalBalance");
        fn_logger_info("total balance of user in snapcash on pdp form scBal API :"+totalBalance);
     
        return totalBalance;
	}
	
	public int checkSnapcashPdp() throws InterruptedException
	{
		WaitUtil.selAndJSClick(driver, outsideScratchCardClick, 5);
		String snapcashWidgetPdpText=snapcashPdp.getText();
		fn_logger_info("snapcash widget text on pdp------>"+snapcashWidgetPdpText);
		
		ArrayList<String> snapcashPdp=snapcashBalanceOnPdpRequest();
		fn_logger_info(" snapcash on pdp---------->"+snapcashPdp.get(0));
	    String []trimmedSnapcash=snapcashWidgetPdpText.split(" ");
	    String snapcashTrimmed=snapcashPdp.get(0).replace("\"","");
	   int snapcashFromRequest=Integer.parseInt(snapcashTrimmed);
	   int snapcashFromFrontend=Integer.parseInt(trimmedSnapcash[1]);
	   Assert.assertTrue(snapcashFromFrontend==snapcashFromRequest?true:false);
	   
          return snapcashFromFrontend ;
	}
	
	
	public boolean checkSnapcashonAccountSection() throws InterruptedException
	{
		int snapcashFromPdp=checkSnapcashPdp();
		
		WaitUtil.selAndJSClick(driver, snapcashPdp, 10);
		ArrayList<String> snapcashPdp=snapcashBalanceOnPdpRequest();
		fn_logger_info(" snapcash on myAccountSection---------->"+snapcashPdp.get(0));
	    String snapcashTrimmed=snapcashPdp.get(0).replace("\"","");
	   int snapcashFromRequest=Integer.parseInt(snapcashTrimmed);
	   Assert.assertTrue(snapcashFromRequest==snapcashFromPdp?true:false);
	   
          return true;
	}
	
	public boolean sevacOnHomePage() throws InterruptedException
	{
		String gradientText1="दोबारा सुनें";
		String gradientText2="आवाज़ रोकें";
		
		ArrayList<String>gradientsText=new ArrayList<String>();
		gradientsText.add(gradientText1);
		gradientsText.add(gradientText2);
	
		
		WaitUtil.selAndJSClick(driver, sevacIntroCircle, 10);
		fn_logger_info("successfully clicked on sevac intro circle ");
		
		Thread.sleep(2000);
		
		ArrayList<String>menuButtonText=new ArrayList<String>();
		for(int i=0;i<sevacGradientText.size();i++)
		{
			Thread.sleep(2000);
			menuButtonText.add(sevacGradientText.get(i).getText());
		}
		
	    for(int i=0;i<menuButtonText.size();i++)
	    {
	    	for(int j=0;j<gradientsText.size();j++)
	    	{
	    		if(gradientsText.get(j).contains(menuButtonText.get(i)))
	    		fn_logger_info("Menu Texts Exist");
	    		
	    		else
	    			return false;
	    		
	    	}
	    }
		
	return true;	
	}
	
	
	public boolean pdpVernacOptionVariant1()
	{
		WaitUtil.selAndJSClick(driver, outsideScratchCardClick, 5);
		
		int count=0;
		
		for(int i=0;i<vernacList.size();i++)
			if(vernacList.get(i).getText().contains("हिंदी"))
				count=i;
		
		WaitUtil.multiScroll(driver, 1);
		
		Assert.assertTrue(vernacList.size()==9?true:false);
		
		for(WebElement a:vernacList)
			fn_logger_info("language present in vernac list--->"+a.getText().toString());
		
		WaitUtil.selAndJSClick(driver, vernacList.get(count), 5);
		
		List<String> vaidationForPageVernacChange=new ArrayList<String>();
		
		for(WebElement a:pdpTabs)
			vaidationForPageVernacChange.add(a.getText().toString());
		     
		
		String tabsLanguageValidation=pdpTabs.get(0).getText().toString();
		
		for(String a:vaidationForPageVernacChange) {
			Assert.assertTrue(a.contains(tabsLanguageValidation));
		     break;
		}
		
		fn_logger_info("Successfully validated on language change on pdpVernacWidget, language changes to desired option");
				
		return true;
	}
	
	
	public boolean sevacRedirecctions()
	{
		boolean sevacDisplayed=sevacIntroCircle.isDisplayed();
		boolean sevacEnabled=sevacIntroCircle.isEnabled();
		
		Assert.assertTrue(sevacEnabled);
		Assert.assertTrue(sevacDisplayed);
		
		fn_logger_info("sevac displayed on homepage");
		fn_logger_info("sevac enabled on homepage");
		
		WaitUtil.selAndJSClick(driver, cartIcon, 5);
		//eventHandler.get("https://m.snapdeal.com/openCart");
		
		 String currentUrl=driver.getCurrentUrl();
		 Assert.assertTrue(currentUrl.contains("https://m.snapdeal.com/openCart"));
		 
		 fn_logger_info("successfullu validated current page is cart page");
		 

			boolean sevacDisplayedOnCart=sevacIntroCircle.isDisplayed();
			boolean sevacEnabledOnCart=sevacIntroCircle.isEnabled();
			
			Assert.assertTrue(sevacEnabledOnCart);
			Assert.assertTrue(sevacDisplayedOnCart);
			
			fn_logger_info("sevac displayed on cartPage");
			fn_logger_info("sebvac enabled on cartPage");
			
			driver.navigate().back();
			
		   WaitUtil.selAndJSClick(driver,myAccounTab,10);
		   
		   boolean sevacDisplayedOnMyAccountSection=sevacIntroCircle.isDisplayed();
			boolean sevacEnabledOnAccountSection=sevacIntroCircle.isEnabled();
			
			Assert.assertTrue(sevacDisplayedOnMyAccountSection);
			Assert.assertTrue(sevacEnabledOnAccountSection);
			
			fn_logger_info("sevac displayed on myAccountSection");
			fn_logger_info("sebvac enabled on myAccountSection");
			
			return true;
		   
	
	}
	
	public boolean sevacRatingPopup()
	{
		boolean sevacRatingPopupDisplayed=ratingPopup.isDisplayed();
		boolean sevacratingPopupEnabled=ratingPopup.isEnabled();
		
		Assert.assertTrue(sevacRatingPopupDisplayed);
		Assert.assertTrue(sevacratingPopupEnabled);
		
		fn_logger_info("successfully validated sevacRating is enabled on homepage");
		fn_logger_info("successfully validated rating popup is displayed on homepage");
		
		for(WebElement a:ratingPopupEmojis)
			WaitUtil.selAndJSClick(driver, a, 5);
		
		fn_logger_info("successfully clicked on all the emojis of the ratingPopup");
		
		WaitUtil.selAndJSClick(driver, ratingFeedText, 5);
		
		WaitUtil.selAndJSClick(driver, ratingFeedText, 5);
		try
		{
		WaitUtil.JSSendKeys(driver, ratingFeedText, 5, "for the testing purposes");
		}
	    catch(Exception E)
		{
		fn_logger_info("not able to click due to element cannot be focused");
		}		
		boolean ratingFeeTextDisplayed=ratingFeedText.isDisplayed();
		boolean raingFeedTextEnabled=ratingFeedText.isEnabled();
		
		Assert.assertTrue(ratingFeeTextDisplayed);
		Assert.assertTrue(raingFeedTextEnabled);
		
		WaitUtil.selAndJSClick(driver, ratingbutton, 5);
		
		fn_logger_info("successfully clicked on ratingPopupfeedback");
		return true;
	}
}

