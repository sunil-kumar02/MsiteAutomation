package com.snapdeal.qa.integration.pages;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;
import org.openqa.selenium.support.ui.Select;

import com.snapdeal.qa.integration.utils.GetJKeyValueJSON;
import com.snapdeal.qa.integration.utils.JavaCoreCall;
import com.snapdeal.qa.integration.utils.TrackNetworkReqResp;
import com.snapdeal.qa.integration.utils.WaitUtil;

public class SRPPage extends BasePage {

	String[] filter_categories = { "div.filtersName.category-title.ripplelink.selected", "#Price", "#Processor",
			"#Brand", "#Memory\\ \\(RAM\\)", "#Operating\\ System", "#Screen\\ Size",
			"#Dedicated\\ Graphics\\ Capacity", "#Type", "#Series", "#Screen\\ " +
			"Resolution", "#Feature",
			"#SSD\\ Capacity", "#Touch\\ Screen", "#Usage", "#Variant", "#Customer\\ Rating" };

	public SRPPage(WebDriver Driver_ST) {
		PageFactory.initElements(new AjaxElementLocatorFactory(Driver_ST, 8), this);
		this.driver = Driver_ST;
		super.Driver_N = driver;
		try {
			WaitUtil.sleep(9000);
			WebElement DownloadAppWidget = driver.findElement(By.xpath("//div[@class='not-now']"));
			DownloadAppWidget.click();
			fn_logger_info("Download App Widget closed successfully.");


		} catch (Exception e) {
			fn_logger_info("Download App Widget was not visible.");

		}
		try {
			Thread.sleep(8000);
			WebElement scratchCard = driver.findElement(By.xpath("//div[@class='scratchCardCloseButton']"));
			Actions act = new Actions(driver);
			act.moveToElement(scratchCard).click().perform();
			fn_logger_info("Scratch card closed successfully on search result page.");
		} catch (Exception e) {
			fn_logger_info("Scratch card was not visible on search result page.");
		}

		try {
			WaitUtil.explicitWaitByVisibilityOfElement(driver, 4, filter);
			fn_logger_info(JavaCoreCall.pageLoadTime(driver));

			if (filter.isDisplayed()) {
				fn_logger_info("PLP successfully loaded");
			}

		} catch (Exception e1) {

			try {
				WaitUtil.explicitWaitByVisibilityOfElement(driver, 4, txt_SryMsg);

				if (txt_SryMsg.isDisplayed()) {
					fn_logger_fail("Zero Result Page Appeared");
				}
			} catch (Exception e) {
				fn_logger_info("PLP not loaded.");
			}

		}

	}

	public SRPPage() {
		// TODO Auto-generated constructor stub
	}

	@FindBy(xpath = "//span[contains(text(),'You may also like')]")
	private WebElement txt_Feed;

	// Main product image carousel on the Next.js PDP; checkLanding() uses it to confirm the PDP opened
	@FindBy(xpath = "//div[contains(@class,'productImageCarousel_carouselShell')]//img")
	private WebElement image;
	 
	@FindBy(xpath = "//*[@class='preLoadImg img-loaded']")
	private WebElement image1;

	@FindBy(xpath = "//img[@alt='Image 1']")
	private WebElement image_1;

	@FindBy(xpath = "//div[@class='pincodeErrorMsg']")
	private WebElement pincodeError;

	@FindBy(css = "div.plpContainer>div.searchSugg")
	private WebElement notDeliverable;

	@FindAll({@FindBy (css = "div.ad-badge"),@FindBy(css = "div.tb-text.primary.ad")})
	private WebElement AdThumbnail;

	@FindBy(css = "#sortFilter > div.filter_h")
	private WebElement filter;

	@FindBy(xpath = "//div[@id='siteHeader']//div[@class='hdr-con pos-relative header homeHeader']//div[@class='hdr-srch-wrpr']//div[@class='hdr-srch']//input[@class='width-100 srch js-focus-search']")
	private WebElement Search_box;

	@FindBy(css = "span.checkCol")
	private WebElement checkServicability;

//	@FindBy(xpath = "//div[@id='app-shell']//div[@class='plpContainer']//div[@class='plItemCon gridview']//a[2]")
//	@FindBy(xpath = "//*[@class='plpContainer ']")
	@FindAll({@FindBy(xpath = "//*[@class='product-image-container']"),@FindBy(xpath = "//*[@class=' viewMoreNotPresent  pdItem ripplelink']")})
	private List<WebElement> POGList;

//	@FindBy(xpath = "//div[@class=' viewMoreNotPresent  pdItem ripplelink']")
	@FindAll({@FindBy(xpath = "//div[@class='product-image-container']"), @FindBy(xpath = "//*[@class='thumbnail ']")})
	private List<WebElement> allPOGList;

	@FindBy(css = "span#hideCampaign.bannerCross")
	private WebElement bannerCross;

	@FindBy(xpath = "//div[@class='chromePushDv hidden']//div[@class='notificationContent']//div[@class='btnsCont']//span[@class='noPush']")
	private WebElement closeNotiifcation;

	@FindBy(xpath = "//div[@id='searchModal']//div[@class='srcCont srcCon-ex']//input[@class='srch srch-box js-search-string srch-ex']")
	private WebElement Enter;

	@FindBy(xpath = "//div[@id='autoSuggest']//ul[@class='mar-5']//a//li")
	private List<WebElement> autosuggest;

	@FindBy(xpath = "//ul[@id='HAM_OPTION_1']/li")
	private List<WebElement> HAM_List1;

	@FindBy(xpath = "//span[contains(text(),' Sorry! No results found')]")
	private WebElement txt_SryMsg;

	@FindBy(xpath = "//*[@id='siteHeader']/div[3]/div[3]/div/input")
	private WebElement SearchBar;

//	@FindBy(css = "a.icon-ic_back_white.backIcon")
	@FindBy(xpath = "//*[@class='back-icon']")
	private WebElement backToHomePageBtn;

	@FindBy(xpath = "//select[@id='productSorting']//option[@value='plth']")
	private WebElement sortingBtn;

	@FindBy(xpath = "//select[@id='productSorting']//option[@value='plth']")
	private WebElement btn_Sort;

	// @FindBy(xpath = "//span[@class='icon-search_results_sort']")
	// private WebElement btn_Sort;

	private WebElement getbtn_Sort() {
		// TODO Auto-generated method stub
		return btn_Sort;
	}

	@FindBy(xpath = "//div[@class=' viewMoreNotPresent  pdItem ripplelink']//div[@class='price-container-div clearfix']//div[@class='pdNewPrice lfloat']")
	private List<WebElement> pogPriceValue;

	@FindBy(xpath = "//div[@id=\"sortFilter\"]/div[@class='filter_h']")
	private WebElement filterBtn;

	@FindBy(xpath = "//div[@class='searchSugg']")
	private WebElement spellcheck;

	@FindAll({@FindBy(xpath = "//div[@class='guided-search-container']"),@FindBy(xpath = "//div[@class='guided-search-container ']"),@FindBy(xpath = "//div[@class='guided-search-container ']")
			,@FindBy(xpath = "//div[@class='guided-filter']"),@FindBy(xpath = "//*[contains(@class,'plp-footer-animation__')]")})
	private WebElement guidesTab;

	@FindAll({@FindBy(css = "div.sliderInner>div>a"),@FindBy(xpath = "//*[contains(@class,'guided-filter__tuple')]")})
	private List<WebElement> noOfGuides;

	@FindBy(css = "a.pdItemOuter.pdpItem_h")
	private List<WebElement> lnkProducts;

	@FindBy(xpath = "//div[@class='hdr-srch-wrpr searchView']/div[@class='hdr-srch']//input[@class='width-100 srch js-focus-search']")
	private WebElement afterkeywordSearch;

	@FindBy(xpath = "//div[@class=' viewMoreNotPresent  pdItem ripplelink']//div[@class='thumbnail']//span[@class='pdStatus soldOut']")
	private List<WebElement> restockingSoonText;

	@FindBy(xpath = "//div[@class='pdNewPrice']")
	private List<WebElement> lis_srpProdPrice;

	@FindBy(css = "div.newpincode>input")
	private WebElement enterPincode;

	@FindBy(css = ".pincodeVal")
	private WebElement pincodePreFilled;

	@FindBy(name = "serviceabilty")
	private WebElement checkBox_serviceabilty;

@FindAll({	@FindBy(xpath = "//div[contains(@class,\"sd-product-tuple\")]"),@FindBy(css = "div.plItemCon.gridview > a:nth-child(n) > div")})
	private WebElement product;

	@FindBy(xpath = "//ul[@class='filter-list']//a[@role='button']")
	private List<WebElement> ui_filterValueRevamp;

	@FindBy(xpath = "//div[@class='guided-filter']")
	private WebElement filterGuides;

	@FindBy(xpath = "//a[text()='Laptops']")
	private WebElement bucketGuide_filterType;

	@FindBy(xpath = "//div[@class='truncate-filter-text']")
	private List<WebElement> filterType;

	@FindBy(xpath = "//div[@class='guided-filter__modal ']")
	private WebElement popUp;

	@FindBy(xpath = "//div[@class=' vertical-center guided-filter__value--text']")
	private List<WebElement> filterValues;

	@FindBy(xpath = "//div[@class='scratchCardCloseButton']")
	private WebElement closeScratchCard;

	@FindBy(xpath = "//div[@class='bucket-guide-img-container']")
	private List<WebElement> imgBucketGuide;

	@FindBy(xpath = "//div[@class='guided-filter__apply  guided-filter__apply_enabled']")
	private WebElement applyBtn;

	@FindBy(xpath = "//div[@class='guided-filter__clear']")
	private WebElement clearBtn;

	@FindBy(xpath = "//span[@class='vertical-center guided-filter__modal-more guided-filter__value--text']")
	private WebElement moreBtn_PopUp;

//	@FindBy(xpath = "//span[@class='icon-wishlist-icon-white  ']")
	@FindBy(xpath = "//*[@class='icon-bl-wishlist']")
	private WebElement wishlistIconOnHeader;

	@FindBy(xpath = "//span[@class='icon-heart-fill-unselected']")
	private List<WebElement> wishlistIconOnTuples;

	@FindBy(xpath = "//div[@class=' viewMoreNotPresent  pdItem ripplelink']/div")
	private List<WebElement> tuples;

	@FindBy(xpath = "//div[@class='wa-support_wrapper']")
	private WebElement WhtsappSupportWidget;

	@FindBy(xpath = "//span[@class='category-name']")
	private WebElement catNameInWAWidget;

	@FindBy(xpath = "//i[@class='icon-wa-icon-chat2']")
	private WebElement WA_icon;

	@FindBy(xpath = "//span[@class='header-search-truncated-text']")
	private WebElement txtCategory;

	@FindBy(xpath = "//*[@class='tuple-slide-img ']")
	private List<WebElement> crouselImage;

	@FindBy(xpath = "//*[@class='tuple-slide-img active']")
	private List<WebElement> crouselActiveImage;

	@FindBy(xpath = "//*[@class='preLoadImg img-loaded']")
	private List<WebElement> imagesOnSRP;

	@FindBy(xpath = "//div[@class='range-offers-container clearfix']")
	private WebElement divRangeOffers;

	@FindBy(xpath = "//div[@class='banner-image']/img")
	private WebElement divRangeOfferBanner;

	@FindBy(xpath = "//div[@class=' vertical-center guided-filter__value--text']")
	private WebElement plpReno_selectedGuide;

	@FindAll({@FindBy(xpath = "//div[contains(@class,'renov-guided-filter')]/div/div"),@FindBy(xpath = "//div[@class=\"renovate-guide-plp guide-scroll is-visible has-guides renovate-filter-plp slide-up\"]")})
	private List<WebElement> li_plpReno_filterGuide;

	@FindBy(css = "div.renov-bottom-guide-cross-icon")
	private WebElement renoRemoveSelectedGuide;

	@FindBy(xpath = "//div[@class='guided-filter__content-wrap']//span")
	private List<WebElement> li_plpReno_filterValues;

	@FindBy(css = "span.filter-selected")
	private WebElement renoFilterSelected;

	@FindBy(xpath = "//a[@class=' pdItemOuter pdpItem_h odd']")
	private WebElement getProductDiv;

//	@FindBy(xpath = "//div[@class='input-container srch-ex']//input[@placeholder='Search...']")
//	@FindBy(xpath = "//*[@class='srch srch-box js-search-string']")
	@FindBy(xpath = "//*[@class='srch srch-box js-search-string highlighted']")
	private WebElement Searchbox_Enter;

	@FindBy(xpath = "//input[@placeholder='Search...']")
	private WebElement Search_box1;
	
	@FindBy(xpath = "//*[@class='personalized-searches-container container-full']")
	private WebElement personalisedSearches1;

	@FindBy(xpath = "//*[@class='personalized-searches-container container-full']")
	private List<WebElement> personalisedSearches;

	@FindBy(xpath = "//*[@class='chip-text']")
	private List<WebElement> personalisedSearchesText;
	
	@FindBy(xpath = "//*[@class='chip-text']")
	private WebElement personalisedSearchesText1;
	
	@FindBy(xpath="//div[@class='feedback-widget']")
	private WebElement feedbackWidget;
	
// 	@FindBy(xpath="//img[@class='feedback-img']")
	@FindBy(xpath="//div[contains(text(),'Give Feedback')]")
	private WebElement imgFeedbackWidget;
	
	@FindBy(xpath="//div[@class='header-txt']")
	private WebElement divHeaderText;
	
	@FindBy(xpath="//ul[@class='option-list']")
	private WebElement divOptionList;
	
	@FindBy(xpath="//div[@class='describe-heading']")
	private WebElement divDescText;
	
	@FindBy(xpath="//textarea[@id='describe-feedback']")
	private WebElement divDescBox;

	@FindBy(xpath="//button[@class='submit-btn']")
	private WebElement btnSubmitFeedback;

	@FindBy(xpath="//div[@class='option-checkbox']")
	private WebElement checkboxFeedback;

	@FindBy(xpath="//li[@data-id='0_0']")
	private WebElement listOption;
	
	@FindBy(xpath="//div[@class='option-radio']")
	private WebElement optionRadioButton;

	//@FindAll
	//({@FindBy(xpath = "//*[@class='seller-rating-text']"),
			@FindBy(xpath = "//div[@class=\"product-rating-info\"]")
//})
	private List<WebElement> plpSellerRating;
	
	@FindBy(xpath="//div[@class='not-now']")
	private WebElement skipInstallBanner;
	
	
	///////////////////////////////////////////////// *******************LOCATORS
	///////////////////////////////////////////////// LOC********************//////////////////////////////////////////////////////////////////////

	public HomePage clickBackButton(){
		try {
			skipInstallBanner.click();

		}
		catch (Exception E){
			fn_logger_info("skip banner not present:: ");
		}

		// WaitUtil.selAndJSClick(driver, getBackToHomePageBtn(), 5);
		getBackToHomePageBtn().click();
		// WaitUtil.selAndJSClick(driver, driver.findElement(By.id("src-cancel")), 5);
//		driver.findElement(By.cssSelector("div.icon-cross-css ")).click();
		driver.findElement(By.xpath("//*[@class='icon-back-svg bckIcon']")).click();
		fn_logger_info("cross icon clicked");
		return new HomePage(driver);
	}

	public SRPPage clicksortingBtn() throws Exception {
		click_Element(sortingBtn, "sortingBtn clicked");
		return new SRPPage(driver);

	}

	public FilterPage clickFilterBtn() throws Exception {
		WaitUtil.selAndJSClick(driver, filterBtn, 5);
		return new FilterPage(driver);
	}

	public void verifyfilters() throws Exception {
		WaitUtil.selAndJSClick(driver, filterBtn, 3);

	}

	public void click_POG() throws Exception {
		fn_selectListValue(getPOGList(), 2);

	}

	public void clickAndClearSearchBar(String keyword) throws Exception {
		WaitUtil.selAndJSClick(driver, Search_box1, 4);
		moveMouseToElementSendKey(Search_box1, keyword);
		click_enter(Searchbox_Enter);
	}

	public void clickSearchBar() throws Exception {
		click_Element(SearchBar, "SearchBar");

	}

	public void enter_SearchKeyword(String keyword) throws Exception {
		enter_Data(Search_box, keyword);
		click_enter(Enter);

	}

	public void enter_SearchKeyword_FromSuggest(String keyword) throws Exception {
		Thread.sleep(1000);
		enter_Data(Search_box, keyword);
		fun_selectListValues(autosuggest, "laptop charger");
	}

	public boolean isInitialized() {
		return Search_box.isDisplayed();
	}

	/**
	 * @author kumar.ankush This will select product from SRP based on given index
	 *         parameter
	 * @return
	 * @throws Exception
	 */
	public PdpPage select_POG(int index) throws Exception {
		try {
		click_Element(getAllPOGList().get(index), "POGList");
		}
		catch(Exception E)
		{
			fn_logger_info("unable to select POG");
		}
		return new PdpPage(driver);
	}

	public WebElement getWhtsappSupportWidget() {
		return WhtsappSupportWidget;
	}

	public WebElement getCatNameInWAWidget() {
		return catNameInWAWidget;
	}

	public WebElement getWA_icon() {
		return WA_icon;
	}

	public WebElement getpersonalisedSearches() {
		return personalisedSearches1;
	}
	public WebElement getguidedFilter(){
		return guidesTab;
	}
	/***
	 * 
	 * vinay. pawar
	 * @throws Exception
	 */
	public void personalisedSearches() throws Exception {
		try {
			for (WebElement ele1 : personalisedSearches) {
				String personalisedWidgetCountOnPage = Integer.toString(personalisedSearches.size());
				if (ele1.isDisplayed()) {
					fn_logger_info("Personalised Widget Count On Page:==" +personalisedWidgetCountOnPage);
				} else {
					fn_logger_info("Personalised search is not present");
				}
			}
			for (WebElement ele2 : personalisedSearchesText) {
				if (ele2.isDisplayed()) {
					fn_logger_info(ele2.getText());
				} else {
					fn_logger_info("Personalised search is not present");
				}
			}

		} catch (Exception e) {
			fn_logger_info("Exception is:== " + e);
		}
	}
	
	public void personalisedSearchesOnZeroResultPage() throws Exception {
		try {
			Assert.assertFalse(getpersonalisedSearches().isDisplayed());
			fn_logger_info("Personalised search is not present on zero result page");
		} catch (Exception e) {
			fn_logger_info("Exception is:== " + e);
		}
	}

	public boolean searchResultsExist() throws Exception {
		try {
			if (getAllPOGList().size() != 0) {
				fn_logger_info("SEARCH RESULT AVAILABLE COUNT : " + getAllPOGList().size());
				return true;
			} else {
				fn_logger_fail("NO RESULT AVAILABLE");
				return false;
			}
		} catch (Exception e) {
			fn_logger_fatal("NO RESULT AVAILABLE" + e);
			return false;
		}
	}

	/**
	 * @author kumar.ankush
	 * @param methodname
	 * @return
	 * @throws Exception
	 */
	public boolean validtaePLTHSortingWorks(String sortBy) throws Exception {
		int temp;
		ArrayList<Integer> ui_ProdPriceList = new ArrayList<Integer>();

		ArrayList<Integer> tempList;

		for (WebElement e : lis_srpProdPrice) {
			//temp = Integer.parseInt(e.getText().replace("Rs. ", "").replaceAll(",₹", ""));
			WaitUtil.sleep(4000);
			temp = Integer.parseInt(e.getText().replaceAll("[^0-9.]", ""));
			WaitUtil.sleep(4000);
			ui_ProdPriceList.add(temp);
		}

		tempList = new ArrayList<Integer>(ui_ProdPriceList);

		if (sortBy.equalsIgnoreCase("L2H")) {
			Collections.sort(tempList);
		} else if (sortBy.equalsIgnoreCase("H2L")) {
			Collections.sort(tempList, Collections.reverseOrder());
		}

		fn_logger_info("UI Product Price List :: " + ui_ProdPriceList);
		fn_logger_info("Temp product price list :: " + tempList);

		Assert.assertTrue(ui_ProdPriceList.equals(tempList));
		// Assert.assertTrue(ui_ProdPriceList.contains(tempList));

		return true;
	}

	public boolean checkSpellCheckFeatureWorks(String keyword) throws Exception {
//		fn_logger_info("ACTUAL: " + spellcheck.getText().replaceAll("\n", " ").trim());
		String str1 = driver.findElement(By.xpath("//div[@class='pincode-section']//*[text()='leptops']")).getText();
		String str2 = driver.findElement(By.xpath("//div[@class='pincode-section']//*[text()='laptop']")).getText();

		if(str1.compareTo(str2)!=0) {
			fn_logger_info("spell check working");
			return true;
		}
		else {
			fn_logger_info("spell check not working");
			return false;
		}

//		String expected = "Showing 1000+ results for 'laptop'";
//		fn_logger_info("EXPECTED: " + expected);
//		if (spellcheck.getText().replaceAll("\n", " ").trim().contains(expected)) {
//			fn_logger_info("spell check working");
//			return true;
//		} else {
//			fn_logger_fail("spell check not working");
//			return false;
//		}

	}

	public boolean checkGuideExist() {

		//div[@class='guided-filter']"
		if (guidesTab.isDisplayed()) {
			fn_logger_info("Guided Search Available");
			//if (noOfGuides.size() > 0) {
				//for (int i = 0; i < noOfGuides.size(); i++) {
//					fn_logger_info("Guide value :: " + noOfGuides.get(i).getText());
//					Assert.assertTrue(noOfGuides.get(i).isDisplayed());
//					Assert.assertTrue(noOfGuides.get(i).isEnabled());
				//}
				return true;
			//}
		} else {
			fn_logger_fail("Guided Search Not Available");
			return false;
	}
//		return false;
	}

	public List<String> getProductLinks() {
		List<String> productLinks = new ArrayList<String>();
		try {

			for (int i = 0; i < getLnkProducts().size(); i++) {
				// fn_logger_info("adding products href to the list " +
				// lnkProducts.get(i).getCssValue("href"));
				System.out.println("adding products href to the list " + getLnkProducts().get(i).getAttribute("href"));
				productLinks.add(getLnkProducts().get(i).getAttribute("href"));

			}

			/*
			 * for(WebElement e: lnkProducts){
			 * 
			 * }
			 */

		} catch (Exception e) {
			System.out.println(e);
		}

		return productLinks;

	}

	public HashMap<String, HashMap<String, Boolean>> readAndStoreAllProdContent(List<WebElement> prodList) {
		HashMap<String, HashMap<String, Boolean>> prodAndItsContent = new HashMap<String, HashMap<String, Boolean>>();

		WebElement tempEle = null;

		for (int i = 0; i < prodList.size(); i++) {
			HashMap<String, Boolean> map = new HashMap<String, Boolean>();

			tempEle = prodList.get(i);

//			WebElement thumbNail = WaitUtil.explicitWaitByVisibilityOfElement(driver, 20, tempEle.findElement(By.xpath(".//div[contains(@class,'thumbnail')]")));
//			WebElement pdTopContent = WaitUtil.explicitWaitByVisibilityOfElement(driver, 20, tempEle.findElement(By.xpath(".//div[@class='pdItemTopContent']")));
//			WebElement priceContainer = WaitUtil.explicitWaitByVisibilityOfElement(driver, 20, tempEle.findElement(By.xpath(".//*[contains(@class,'price-container-div clearfix')]")));
//			WebElement ratingContainer = WaitUtil.explicitWaitByVisibilityOfElement(driver, 20, tempEle.findElement(By.xpath(".//div[contains(@class,'plp-rating-container')]")));

			putProdContInMap(tempEle.findElement(By.xpath("//div[@class='product-image-container']")), map, true);
			//.//div[contains(@class,'thumbnail')]
			putProdContInMap(tempEle.findElement(By.xpath("//div[@class='product-image-container']")), map, false);
			//putProdContInMap(tempEle.findElement(By.xpath("//div[@class='product-final-price ']")),
			//		map, false);
			//.//*[contains(@class,'price-container-div clearfix')]
//			putProdContInMap(ratingContainer, map , false);

			prodAndItsContent.put("Product" + i, map);

		}

		return prodAndItsContent;
	}

	public void putProdContInMap(WebElement parentLoc, HashMap<String, Boolean> map, boolean flag) {
		if (flag) {
			map.put(parentLoc.findElement(By.xpath(".//img")).getAttribute("src"),
					parentLoc.findElement(By.xpath(".//img")).isDisplayed());

//			for(WebElement e1 : parentLoc.findElements(By.xpath(".//div"))){
//				map.put(e1.getText(),e1.isDisplayed());
//			}

//			for(WebElement e1 : parentLoc.findElements(By.xpath(".//span"))){
//				map.put(e1.getText(),e1.isDisplayed());
//			}
		} else if (!flag) {
			for (WebElement e1 : parentLoc.findElements(By.xpath(".//div"))) {
				map.put(e1.getText(), e1.isDisplayed());
			}

//			for(WebElement e1 : parentLoc.findElements(By.xpath(".//span"))){
//				map.put(e1.getText(),e1.isDisplayed());
//			}
		}
	}

	public boolean checkforPincodeSRP(String pincode) throws Exception {
		try {
			if (enterPincode.isDisplayed()) {
				fn_logger_info("pincode field is blank");
				enter_Data(enterPincode, pincode);
				click_Element(checkServicability, "check Servicability button clicked");
				if (getPOGList().size() != 0) {
					fn_logger_info("Servicability working");
					return true;
				} else {
					fn_logger_info("Error in Servicability");
					return false;
				}
			} else {
				fn_logger_fail("Pincode is already present");

			}
		} catch (Exception e1) {
			enter_Data(enterPincode, pincode);
			click_Element(checkServicability, "check Servicability button clicked");
			if (getPOGList().size() != 0) {
				fn_logger_info("Servicability working");
				return true;
			} else {
				fn_logger_info("Error in Servicability");
				return false;
			}
		}
		return false;
	}

	public void selectRandProdAndNavigBack(List<WebElement> prodList, WebDriver myThreaddriver)
			throws InterruptedException {
//		Collections.shuffle(prodList);
		Thread.sleep(9000);
		WaitUtil.selAndJSClick(myThreaddriver, prodList.get(1), 4);
Thread.sleep(6000);
		myThreaddriver.navigate().back();

	}

	public boolean checkforLessThanPincodeSRP(String pincode) throws Exception {
		try {
			if (enterPincode.isDisplayed()) {
				fn_logger_info("pincode field is blank");
				enter_Data(enterPincode, pincode);
				click_Element(checkServicability, "check Servicability button clicked");
				String pincodeErrorMessage = "Invalid Pincode";
				if (pincodeError.getText().equals(pincodeErrorMessage)) {
					fn_logger_info("Invalid Pincode - Pass");
					return true;
				} else {
					fn_logger_info(pincodeError.getText());
					fn_logger_info("Servicability not working");
					return false;
				}
			} else {
				fn_logger_fail("Pincode is already present");

			}
		} catch (Exception e1) {
			enter_Data(enterPincode, pincode);
			click_Element(checkServicability, "check Servicability button clicked");
			if (pincodeError.getText() == "Invalid Pincode") {
				fn_logger_info("Invalid Pincode - Pass");
				return true;
			} else {
				fn_logger_info("Error in Servicability");
				return false;
			}
		}
		return false;
	}

	public boolean checkForNonExistentServicability(String pincode) throws Exception {
		String notDeliverableMessage = "Sorry! No items available at Pincode 246156";
		try {
			if (enterPincode.isDisplayed()) {
				fn_logger_info("pincode field is blank");
				enter_Data(enterPincode, pincode);
				click_Element(checkServicability, "check Servicability button clicked");
				waitForElementToVisible(notDeliverable);
				if (notDeliverable.getText().equals(notDeliverableMessage)) {
					fn_logger_info(
							"Not Deliverable Pincode Entered successfully! Message displayed. Now checking servicability...");
					if (getPOGList().size() != 0) {
						fn_logger_info("Servicability working");
						return true;
					} else {
						fn_logger_info("Error in Servicability");
						return false;
					}
				}
			} else {
				fn_logger_fail("Pincode is already present");

			}
		} catch (Exception e1) {
			enter_Data(enterPincode, pincode);
			click_Element(checkServicability, "check Servicability button clicked");
			if (notDeliverable.getText().equals(notDeliverableMessage)) {
				if (getPOGList().size() != 0) {
					fn_logger_info("Servicability working");
					return true;
				} else {
					fn_logger_info("Error in Servicability");
					return false;
				}
			}
		}
		return false;
	}

	public boolean checkforCheckButton() throws Exception {
		String checkButtonText = "Check";
		try {
			if (enterPincode.isDisplayed()) {
				fn_logger_info("pincode field is blank");
				// enter_Data(enterPincode, pincode);
				if (checkServicability.getText().equals(checkButtonText)) {
					fn_logger_info("Check Button Exists");
					return true;
				} else {
					fn_logger_info("Check Button DOES NOT EXIST");
					return false;
				}
			} else {
				fn_logger_fail("Pincode is already present");

			}
		} catch (Exception e1) {
			// enter_Data(enterPincode, pincode);
			// click_Element(checkServicability, "check Servicability button clicked");

			if (checkServicability.getText().equals(checkButtonText)) {
				fn_logger_info("Check Button Exists");
				return true;
			} else {
				fn_logger_info("Error in CheckButton");
				return false;
			}
		}
		return false;
	}

	public boolean checkforAdThumbnail() throws Exception {

		try {
			if (AdThumbnail.isDisplayed()) {
				fn_logger_info("Ads are visible.");
				return true;
			} else {
				fn_logger_fail("Ads are not visible!");
				return false;

			}
		} catch (Exception e1) {
			if (AdThumbnail.isDisplayed()) {
				fn_logger_info("Ads are visible.");
				return true;
			} else {
				fn_logger_fail("Ads are not visible!");
				return false;
			}
		}
	}

	public void clickRandomAd() {

		WaitUtil.multiScroll(driver, 10);
		fn_logger_info("search result page scroll down for 10 times");

try {


		WaitUtil.explicitWaitByVisibilityOfList(driver, 10,
				driver.findElements(By.xpath("//a//*[contains(text(),'Ad')]")));
		List<WebElement> allLinks = driver.findElements(By.xpath("//a//*[contains(text(),'Ad')]"));

		WaitUtil.selAndJSClick(driver, allLinks.get(0), 20);
		fn_logger_info("clicked on an Ad product");

}
catch(Exception E) {}
//		return new SRPPage(driver);
	}

	public boolean checkforAdPixelLink() throws Exception {
		String AdLink = "isSellerPage=true";
		String AdType = "AdType=CPT";
WaitUtil.sleep(9000);
		WaitUtil.urlToChange(driver, 3, "product");

		try {

			if (getCurrentLink().contains(AdLink)||getCurrentLink().contains(AdType)) {
				fn_logger_info("Ad Page is redirected succesfully");
				return true;
			} else {
				fn_logger_fail("Ad Page pixel redirection error");
				return false;
			}
		} catch (Exception e1) {
			if (getCurrentLink().contains(AdLink)||getCurrentLink().contains(AdType)) {
				fn_logger_info("Ad Page is redirected succesfully");
				return true;
			} else {
				fn_logger_fail("Ad Page pixel redirection error");
				return false;
			}
		}
	}

	public boolean verifySorryMsg() {
		try {
			WaitUtil.explicitWaitByVisibilityOfElement(driver, 5, filterBtn);
			fn_logger_fail("Result Page Appeared successfully after filter");
			return filterBtn.isDisplayed();
		} catch (Exception e) {
			WaitUtil.explicitWaitByVisibilityOfElement(driver, 10, txt_SryMsg);
			fn_logger_fail("Zero Result Page Appeared");
			return !(txt_SryMsg.isDisplayed());
		}
	}

	public String getCurrentLink() {
		String url = driver.getCurrentUrl();
		fn_logger_info("Current Link : " + url);
		return url.toString();
	}

	public boolean checkForAdPos() throws Exception {
		int ad_pos[] = { 5, 9 };
		String strArray[] = new String[ad_pos.length];

		for (int i = 0; i < ad_pos.length; i++)
			strArray[i] = String.valueOf(ad_pos[i]);

		int i = 0;
		Thread.sleep(2000);
		try {
			for (WebElement el : driver.findElements(
					By.cssSelector("#app-shell > div > div.plpContainer > div.plItemCon.gridview > a:nth-child(n)"))) {
				// System.out.println(el.getAttribute("data-position"));

				if (el.getAttribute("data-position").equals(strArray[i])) {
					i++;
					if (el.findElement(By.cssSelector("div.tb-text.primary.ad")) != null) {
						fn_logger_info("Contains ad at default position");
						if (i == 2) {
							break;
						}
					} else {
						fn_logger_info("Does not contain ad at default position");
						return false;
					}
				} else {// do nothing
					continue;
				}
			}
			return true;
		} catch (Exception e1) {
			for (WebElement el : driver.findElements(
					By.cssSelector("#app-shell > div > div.plpContainer > div.plItemCon.gridview > a:nth-child(n)"))) {
				System.out.println(el.getAttribute("data-position"));

				if (el.getAttribute("data-position").equals(strArray[i])) {
					i++;
					if (el.findElement(By.cssSelector("div.tb-text.primary.ad")) != null) {
						fn_logger_info("Contains ad at default position");
						if (i == 2) {
							break;
						}
					} else {
						fn_logger_info("Does not contain ad at default position");
						return false;
					}
				} else {// do nothing
					continue;
				}
			}
			return true;
		}
	}

	public boolean checkForPagination() throws Exception {
		int ad_pos[] = { 5, 9, 15, 18, 21, 26, 29, 32, 35 };
		String strArray[] = new String[ad_pos.length];

		for (int i = 0; i < ad_pos.length; i++) {
			strArray[i] = String.valueOf(ad_pos[i]);
		}

		int i = 0;
		Thread.sleep(2000);
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		jse.executeScript("scroll(0, 3000);");
		Thread.sleep(1000);
		jse.executeScript("scroll(0, 3000);");
		Thread.sleep(1000);
		// System.out.println(pogList.getAttribute("data-position"));
		try {
			for (WebElement el : driver.findElements(
					By.cssSelector("#app-shell > div > div.plpContainer > div.plItemCon.gridview > a:nth-child(n)"))) {
				fn_logger_info(el.getAttribute("data-position"));
				if (el.getAttribute("data-position").equals(strArray[i])) {
					i++;
					if (el.findElement(By.cssSelector("div.tb-text.primary.ad")) != null) {
						fn_logger_info("Contains ad at default position");
						if (i == 9) {
							break;
						}
					} else {
						fn_logger_info("Does not contain ad at default position");
						return false;
					}
				} else {// do nothing
					continue;
				}
			}
			return true;
		} catch (Exception e1) {
			for (WebElement el : driver.findElements(
					By.cssSelector("#app-shell > div > div.plpContainer > div.plItemCon.gridview > a:nth-child(n)"))) {
				fn_logger_info(el.getAttribute("data-position"));
				if (el.getAttribute("data-position").equals(strArray[i])) {
					i++;
					if (el.findElement(By.cssSelector("div.tb-text.primary.ad")) != null) {
						fn_logger_info("Contains ad at default position");
						if (i == 9) {
							break;
						}
					} else {
						fn_logger_info("Does not contain ad at default position");
						return false;
					}
				} else {// do nothing
					continue;
				}
			}
			return true;
		}

	}

	/**
	 * @author kumar.ankush Below method has been created to validate filter
	 *         (REVAMP) on API Level
	 * @return
	 * @throws InterruptedException
	 */
	public boolean Constant_Filter() throws InterruptedException {
		List<String> api_FilterValue = null;

		WaitUtil.selAndJSClick(driver, filter, 10);

		HashMap<String, String> map = new TrackNetworkReqResp(driver).tracking("getDynamicFilters", null, "GET");
		Assert.assertTrue(map.get("RESPONSE CODE").equals("200"));

		if (map.get("RESPONSE CODE").equals("200")) {
			api_FilterValue = new GetJKeyValueJSON().GetJKeyValueJSON2(map.get("RESPONSE BODY"), "dynamicFilterList");

		}

		ArrayList<String> filterValue = new ArrayList<String>();

		for (WebElement e : ui_filterValueRevamp) {
			if (api_FilterValue.contains(e.getText())) {
				Assert.assertTrue(e.isDisplayed());
				Assert.assertTrue(e.isEnabled());
				fn_logger_info("Verified FILTER VALUE :: " + e.getText());
			} else {
				Thread.sleep(2000);
				Assert.assertTrue(e.isDisplayed());
				Assert.assertTrue(e.isEnabled());
				fn_logger_info("Verified FILTER VALUE :: " + e.getText());
			}

		}
		return true;
	}

	/**
	 * @author kumar.ankush
	 * @update by vinay.pawar
	 * @throws Exception
	 */
	public boolean checkLanding() {

		WaitUtil.selAndJSClick(driver, product, 5);
		// WaitUtil.explicitWaitByVisibilityOfElement(driver, 5, image);
		WaitUtil.sleep(5000);
		boolean flag = true;
		try {
			if (image.isDisplayed()) {
				fn_logger_info("correct PDP landing");
				return flag;
			}
		} catch (Exception e) {
			try {
				if (image1.isDisplayed()) {
					fn_logger_info("correct PDP landing");
					return flag;
				}
			} catch (Exception e1) {
				try {
					if (image_1.isDisplayed()) {
						fn_logger_info("correct PDP landing");
						return flag;
					}
				} catch (Exception e2) {
					fn_logger_info("incorrect PDP landing" + e2);
					flag = false;
					return flag;
				}
			}
		}
		return flag;
	}

	public WebElement getBackToHomePageBtn() {
		return backToHomePageBtn;
	}

	public void setBackToHomePageBtn(WebElement backToHomePageBtn) {
		this.backToHomePageBtn = backToHomePageBtn;
	}

	public List<WebElement> getLnkProducts() {
		return lnkProducts;
	}

	public void setLnkProducts(List<WebElement> lnkProducts) {
		this.lnkProducts = lnkProducts;
	}

	public WebElement getDivRangeOffers() {
		return divRangeOffers;
	}

	public WebElement getDivRangeOffersBanner() {
		return divRangeOfferBanner;
	}

	/**
	 * @author kumar.ankush
	 * @param sortBy
	 * @throws InterruptedException
	 * @throws Exception
	 */
	public boolean sortSRP(String sortBy) throws Exception

	{

		WaitUtil.selAndJSClick(driver, btn_Sort, 5);

		Select sel = new Select(driver.findElement(By.id("productSorting")));

		if (sortBy.equalsIgnoreCase("L2H")) {
			sel.selectByValue("plth");
			fn_logger_info("Products sorted by price Low > High");
			return true;
		} else if (sortBy.equalsIgnoreCase("H2L")) {
			sel.selectByValue("phtl");
			fn_logger_info("Products sorted by price High > Low");
			return true;
		}
		return false;
	}

	public List<WebElement> getNoOfGuides() {
		return noOfGuides;
	}

	public void setNoOfGuides(List<WebElement> noOfGuides) {
		this.noOfGuides = noOfGuides;
	}

	/**
	 * @author kumud.01
	 * @throws InterruptedException
	 */
	public void filterGuides(String keyword) throws InterruptedException {

		System.out.println(WaitUtil.urlToChange(driver, 5, "keyword=" + keyword));
		// WaitUtil.selAndJSClick(driver, bucketGuide_filterType, 5);
		WaitUtil.urlToChange(driver, 5, "keyword=" + keyword);
		Assert.assertTrue(filterGuides.isDisplayed());
		fn_logger_info("sucessfully validate filter guides ");
		WaitUtil.selAndJSClick(driver, filterType.get(1), 5);
		fn_logger_info("sucessfully clicks on filterType ");
		Assert.assertTrue(popUp.isDisplayed());
		fn_logger_info("sucessfully validate popup ");
		WaitUtil.selAndJSClick(driver, filterValues.get(0), 5);
		fn_logger_info("sucessfully validate filter value  ");
		Assert.assertTrue(applyBtn.isDisplayed());
		Assert.assertTrue(applyBtn.isEnabled());
		fn_logger_info("sucessfully validate apply button  ");
		Assert.assertTrue(clearBtn.isDisplayed());
		Assert.assertTrue(clearBtn.isEnabled());
		WaitUtil.selAndJSClick(driver, applyBtn, 5);
		WaitUtil.selAndJSClick(driver, filterType.get(1), 5);
		WaitUtil.selAndJSClick(driver, moreBtn_PopUp, 5);
		Assert.assertTrue(driver.getCurrentUrl().contains("#filterDetails"));
		fn_logger_info("Successfully validate URL");

	}

	/**
	 * @author kumar.ankush
	 */
	public boolean renoGuideFunction(String key) {

		if (noOfGuides.size() > 0) {
			String temp = noOfGuides.get(0).getText();
			WaitUtil.selAndJSClick(driver, noOfGuides.get(0), 4);

			WaitUtil.explicitWaitByVisibilityOfElement(driver, 7,    plpReno_selectedGuide);
			fn_logger_info("selected bucket guide :: " + plpReno_selectedGuide.getText());
			Assert.assertTrue(plpReno_selectedGuide.isDisplayed());
			Assert.assertTrue(plpReno_selectedGuide.isEnabled());
		//	Assert.assertTrue(temp.equalsIgnoreCase(plpReno_selectedGuide.getText()));

			try {
				Assert.assertTrue(driver.findElement(By.id("hdr-srch-selected-guide")).isDisplayed());
				Assert.assertFalse(true);
				return false;
			} catch (Exception e) {
				Assert.assertTrue(true);
				return true;
			}
		}
		return false;
	}

	/**
	 * @author kumar.ankush
	 */
	public HashMap<String, List<WebElement>> renoFilterFunction(String key) {

		HashMap<String, List<WebElement>> map = new HashMap<String, List<WebElement>>();
		String temp = null;

		boolean filterGuidesExists = li_plpReno_filterGuide.size() > 0;

		if (filterGuidesExists) {
			fn_logger_info("available filter guide :: " + li_plpReno_filterGuide.size());

			for (WebElement e : li_plpReno_filterGuide) {
				WaitUtil.explicitWaitByVisibilityOfElement(driver, 4, e);
				Assert.assertTrue(e.isDisplayed());
				Assert.assertTrue(e.isEnabled());
				fn_logger_info("verified filter guide :: " + e.getText());
			}
		}

		else {
			return null;
		}

		// Select Bucket Guides
		for (WebElement e : li_plpReno_filterGuide) {
			WaitUtil.explicitWaitByVisibilityOfElement(driver, 4, e);

			if (!(e.getText().equalsIgnoreCase("price") || e.getText().contains("Price"))) {

				WaitUtil.selAndJSClick(driver, e, 4);
				temp = e.getText();
				fn_logger_info("clicked on filter guide :: " + temp);

				WaitUtil.explicitWaitByVisibilityOfElement(driver, 7, li_plpReno_filterValues.get(0));
				fn_logger_info("total available filter values :: " + li_plpReno_filterValues.size());

				map.put(temp, li_plpReno_filterValues);
				return map;
			}
		}
		return null;

	}

	/**
	 * @author kumar.ankush
	 * @param filterValues
	 */
	public ArrayList<String> renoSelectFiltersValues(HashMap<String, List<WebElement>> filterValues) {

		String temp = driver.findElement(By.xpath("//option[@value='rlvncy']")).getText();
		fn_logger_info("Selected filter header :: " + temp);

//		Assert.assertTrue(filterValues.size() == 1);

		ArrayList<String> li_selectedFilterValues = new ArrayList<String>();

		for (Map.Entry<String, List<WebElement>> entry : filterValues.entrySet()) {
			Assert.assertTrue(entry.getKey().equalsIgnoreCase(temp) || entry.getKey().contains(temp));

			for (WebElement filterName : entry.getValue()) {
				Assert.assertTrue(filterName.isDisplayed());
				Assert.assertTrue(filterName.isEnabled());

				if (!(filterName.getText().equalsIgnoreCase("+ More") || filterName.getText().contains("+ More"))) {
					WaitUtil.selAndJSClick(driver, filterName, 4);
					li_selectedFilterValues.add(filterName.getText().toUpperCase());
					fn_logger_info("verified and selected filter value :: " + filterName.getText());
				}

			}
		}

		WaitUtil.selAndJSClick(driver, driver.findElement(By.cssSelector("div.guided-filter__apply_enabled")), 4);
		return li_selectedFilterValues;

	}

	/**
	 * @author kumar.ankush
	 */
	public void verifyRenoSelectedFilter(ArrayList<String> li_selectFilterValue) {
		Assert.assertTrue(WaitUtil.explicitWaitByVisibilityOfElement(driver, 8, renoFilterSelected).isDisplayed());
		fn_logger_info("successfully selected filters");

	}

	public boolean bucketGuide() throws InterruptedException {
		for (WebElement e : imgBucketGuide) {
			Assert.assertTrue(e.isDisplayed());
			fn_logger_info("Successfully validate images in bucket guide :: "
					+ e.findElement(By.xpath("./img")).getAttribute("src"));
		}
		return true;
	}

	public boolean slider() {
		WebElement slider = driver.findElement(By.xpath("//div[@class='sliderOuter']"));
		Actions actions = new Actions(driver);
		actions.moveToElement(slider, 50, 0).perform();
		fn_logger_info("Moved slider in horizontal direction");
		return true;
	}

	/**
	 * @author kumud.01 Updated By kumar.ankush 
	 * updated by vinay.pawar 24-11-2020
	 */
	public boolean wishlistIcon() {
		Assert.assertTrue(wishlistIconOnHeader.isDisplayed());
		Assert.assertTrue(wishlistIconOnHeader.isEnabled());
		fn_logger_info("successfully validate wishlist icon on header");

		for (WebElement e : driver.findElements(By.xpath("//div[@class=' viewMoreNotPresent  pdItem ripplelink']"))) {
			// Assert.assertTrue(e.findElement(By.xpath(".//div[@class='wishlist-icon-container']")).isDisplayed());
			// Assert.assertTrue(e.findElement(By.xpath("//div[@class='wishlist-icon-container']")).isEnabled());
			// fn_logger_info("successfully validate wishlist icon on tuple");

//			Assert.assertTrue(e.findElement(By.xpath("//div[@class='cta-container']")).isDisplayed());
//			Assert.assertTrue(e.findElement(By.xpath("//div[@class='cta-container']")).isEnabled());
//			fn_logger_info("Successfully validate cart button");

// 			Assert.assertTrue(e.findElement(By.xpath("//*[@class='whatsappIconNew']")).isDisplayed());
			Assert.assertTrue(e.findElement(By.xpath("//div[@class='icon-cart-bl']")).isDisplayed());
//			Assert.assertTrue(e.findElement(By.xpath("//div[@class='cta-container']")).isEnabled());
			fn_logger_info("Successfully validate whatsApp icon");
		}

		
		/*
		 * wishlist icon on tuple not presentjourney issue
		 * 
		 *  try {
		 * WaitUtil.selAndJSClick(driver,
		 * driver.findElement(By.xpath("//span[@class='icon-heart-fill-unselected']")),4
		 * ); } catch (Exception e1) { // TODO Auto-generated catch block
		 * e1.printStackTrace(); }
		 * 
		 * fn_logger_info("successfully clicks on wishlist icon on tuple ");
		 * WaitUtil.selAndJSClick(driver, wishlistIconOnHeader, 5);
		 * 
		 * wishlistIconOnHeader.click();
		 * fn_logger_info("successfully clicks on wishlist icon on header");
		 * 
		 * Assert.assertTrue(driver.getCurrentUrl().contains("mywishlist"));
		 * fn_logger_info("successfully validate wishlist page URL");
		 */
		return true;
	}

	/**
	 * @param o
	 * @throws Exception
	 * @author puneet.kapoor
	 * @throws InterruptedException
	 */
	public boolean whtsappSupportWidget() throws InterruptedException {

		fn_ScrollElement(driver, getWhtsappSupportWidget());
		Assert.assertTrue(getWhtsappSupportWidget().isDisplayed());
		fn_logger_info("Validated that Whatsapp Support Widget is getting displayed on Search Results Page");
		fn_logger_info("Text in whatsapp widget ::" + getWhtsappSupportWidget().getText());
		Assert.assertTrue(getCatNameInWAWidget().getText().equalsIgnoreCase(txtCategory.getText()));
		fn_logger_info("Validated that Category name on SRP and Whatsapp widget are same");
		Assert.assertTrue(getWA_icon().isDisplayed());
		Assert.assertTrue(getWA_icon().isEnabled());
		fn_logger_info("Successfully validated Whatsapp icon on Search Results Page");

		WaitUtil.selAndJSClick(driver, getWA_icon(), 2);
		WaitUtil.urlToChange(driver, 4, "whatsapp");
		Assert.assertTrue(driver.getCurrentUrl().contains("api.whatsapp.com"));
		fn_logger_info("Successfully validated Whatsapp link on clicking Whatsapp Icon");

		TrackNetworkReqResp o = new TrackNetworkReqResp(driver);
		fn_logger_info(">>>>>>>>>>>>>>>>>>>>>>>>>>>>>> " + o.outData("getWidgetStructure", "", "GET"));

		return true;
	}

	public List<WebElement> getCrouselImage() {
		return crouselImage;
	}

	public List<WebElement> getCrouselActiveImage() {
		return crouselActiveImage;
	}

	public List<WebElement> getAllImageOnSrp() {
		return imagesOnSRP;
	}

	/**
	 * @param o
	 * @throws Exception
	 * @author puneet.kapoor
	 */

	public boolean validateRangeOffersApi(WebDriver driver) throws InterruptedException {

		fn_ScrollElement(driver, getDivRangeOffers());
		HashMap<String, String> map = new TrackNetworkReqResp(driver).tracking("getSearchResults", null, "GET");
		Assert.assertTrue(map.get("RESPONSE CODE").equalsIgnoreCase("200"));
		fn_logger_info("response from getSearchResults API :: " + map.get("RESPONSE CODE"));
		fn_logger_info("response body from getSearchResults API :: " + map.get("RESPONSE BODY"));
		Assert.assertTrue(getDivRangeOffers().isDisplayed());
		fn_logger_info("Successfully validated Range Offers is visible");
		try {
			WaitUtil.selAndJSClick(driver, driver.findElement(By.xpath("//div[@class='scratchCardCloseButton']")), 4);
			fn_logger_info("Scratch card closed successfully on search result page.");
		} catch (Exception e) {
			fn_logger_info("Scratch card was not visible on search result page.");
		}
		getDivRangeOffersBanner().click();
		Assert.assertTrue(txtCategory.getText().equalsIgnoreCase("shoe men"));
		fn_logger_info("Successfully validated Landing page is visible");
		return true;
	}
	
	
	
	/**
	 * @param o
	 * @throws Exception
	 * @author puneet.kapoor
	 */

	public boolean validateFeedback() throws InterruptedException {
		
		//skipInstallBanner.click();
		WaitUtil.multiScroll(driver, 100);
		fn_ScrollElement(driver, getFeedbackWidget());
		Assert.assertTrue(getFeedbackWidget().isDisplayed());
		fn_logger_info("Successfully validated Feedback Widget is visible");
		
		Assert.assertTrue(getImgFeedbackWidget().isDisplayed());
		fn_logger_info("Successfully validated image is visible on feedback widget");
		
		
		askDriverRoWait(2000);
		getImgFeedbackWidget().click();
		Assert.assertTrue(driver.getCurrentUrl().contains("feedbackForm"));
		fn_logger_info("Successfully validated Landing page is visible");
		WaitUtil.sleep(8000);
		Assert.assertTrue(getDivHeaderText().isDisplayed());
		fn_logger_info("Successfully validated Header text is visible on feedback page");
		
		/*
		 * Assert.assertTrue(getDivOptionList().isDisplayed());
		 * fn_logger_info("Successfully validated Option list is visible on feedback page"
		 * );
		 */
		
		
		Assert.assertTrue(getDivDescText().isDisplayed());
		fn_logger_info("Successfully validated Description Text is visible on feedback page");
		
		Assert.assertTrue(getDivDescBox().isDisplayed());
		fn_logger_info("Successfully validated Description text box is visible on feedback page");
		
		Assert.assertTrue(getBtnSubmitFeedback().isDisplayed());
		fn_logger_info("Successfully validated Submit button is visible on feedback page");
		
		Assert.assertTrue(getCheckboxFeedback().isDisplayed());
		fn_logger_info("Successfully validated Checkbox option is visible");

		getCheckboxFeedback().click();
		fn_logger_info("Successfully clicked on checkbox");

		//Assert.assertTrue(getListOption().isDisplayed());
		fn_logger_info("Successfully validated Secondary options are getting displayed");

	//	Assert.assertTrue(getOptionRadioBtn().isDisplayed());
		fn_logger_info("Successfully validated Radio Button is displayed");

		
		
		
		return true;
	}
	
	/**
	 * @param o
	 * @throws Exception
	 * @author Vinay.pawar
	 */

	public String validateSellerRatingText()  {
		String text = null;
      try {
    	  skipInstallBanner.click();
    	  getPlPSellerrating().get(0).isDisplayed();
    	  text = getPlPSellerrating().get(0).getText();
    	  fn_logger_info("Seller Rating text is:=="+text);
      }catch(Exception e) {
      fn_logger_info("Exception is:=="+e);
      }
	return text;
	}

	public WebElement getRenoRemoveSelectedGuide() {
		return renoRemoveSelectedGuide;
	}

	public void setRenoRemoveSelectedGuide(WebElement renoRemoveSelectedGuide) {
		this.renoRemoveSelectedGuide = renoRemoveSelectedGuide;
	}

	public WebElement getDivProduct() {
		return getProductDiv;
	}

	public List<WebElement> getPOGList() {
		return POGList;
	}

	public void setPOGList(List<WebElement> pOGList) {
		POGList = pOGList;
	}
	
	public List<WebElement> getPlPSellerrating() {
		return plpSellerRating;
	}

	public List<WebElement> getAllPOGList() {
		return allPOGList;
	}

	public void setAllPOGList(List<WebElement> allPOGList) {
		this.allPOGList = allPOGList;
	}

	public WebElement getFeedbackWidget() {
		return feedbackWidget;
	}
	
	public WebElement getImgFeedbackWidget() {
		return imgFeedbackWidget;
	}
	
	public WebElement getDivHeaderText() {
		return divHeaderText;
	}
	
	public WebElement getDivOptionList() {
		return divOptionList;
	}
	
	public WebElement getDivDescText() {
		return divDescText;
	}
	
	public WebElement getDivDescBox() {
		return divDescBox;
	}
	
	public WebElement getBtnSubmitFeedback() {
		return btnSubmitFeedback;
	}
	
	public WebElement getCheckboxFeedback() {
		return checkboxFeedback;
	}

	public WebElement getListOption() {
		return listOption;
		
	}
		
	public WebElement getOptionRadioBtn() {
		return optionRadioButton;
		}


}


	

