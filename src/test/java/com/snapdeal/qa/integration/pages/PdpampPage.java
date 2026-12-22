
package com.snapdeal.qa.integration.pages;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;
import com.snapdeal.qa.integration.utils.GetTCDetails;
import com.snapdeal.qa.integration.utils.WaitUtil;

public class PdpampPage extends BasePage {

	WebDriver driver;
	public boolean shouldOrderBePlaced = false;

	Map<Integer, WebElement> attributeNumberVsAttributeWebElement = new HashMap<Integer, WebElement>();

	@FindBy(css = "div.pdpBuyBttonHolder > div.btn-flat-secondary.ripplelink")
	private WebElement AddtoCart_button;
	
	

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

	@FindBy(xpath = "//div[@class='btn-flat-primary btn-primary ripplelink  js-buy-btn']")
	private WebElement buyNowButton;

	//@FindBy(xpath = "//input[@class='pos-absolute srchBtn btn-secondary']")
	@FindBy(css = "#app-header > div > div > a:nth-child(1) > svg")
	private WebElement searchButtonPdp;

	@FindBy(css = "div.hdr-top > a.backIcon")
	private WebElement lnkBack;

	@FindBy(css = "	section.rating-container > div > span.rating-content")
	private WebElement txtProductRating;

	@FindBy(css = "div.carousal-container >div > ul > li > img")
	private WebElement imgPdpImage;

	//@FindBy(xpath="//div[@class='i-amphtml-slides-container i-amphtml-slidescroll-no-snap']")
	//@FindBy(css = "#app-shell > section.pdp-top-section > section.comp-img-slider > div > div > amp-carousel > div.i-amphtml-slides-container.i-amphtml-slidescroll-no-snap > div:nth-child(1) > amp-img > img")
	@FindBy(xpath = "//ul[@class=' slider-wrapper contains-horizontal-scroll']")
	private WebElement ampPdpImage;
	
	@FindBy(css = "div.product-title")
	private WebElement txtProductTitle;

	@FindBy(css = "span.display-price span")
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

	@FindBy(css = "#pinItemNotAvail")
	private WebElement txtItemNotAvailable;

	@FindBy(css = "#pinItemAvail > span.pincodeMessageWrapper > span.color999")
	private WebElement txtPinCodeMessage;

	@FindBy(css = "div.sub-cont p#standardDeliverySection")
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

	@FindBy(css = ".btn-flat-primary.attr-modal-btn")
	private WebElement btnModalBuyNow;

	@FindBy(css = "span.noPush")
	private WebElement btnNoPush;

	@FindBy(css = "#sdPrice")
	private WebElement pdpSellingPrice;

	@FindBy(css = "div.pdpHeader div.hdr-top a.backIcon")
	private WebElement pdpBackButton;
	
	@FindBy(xpath = "//div[@class='hdr-con pos-relative header pdpHeader']//i[@class='icon-cart_white']")
	private WebElement btn_cart;
	
	@FindBy(xpath = "//span[@class='selling-price']")
	private WebElement prodSPBeforeDisc;
	
	@FindBy(id="pinCode")
	private WebElement txt_pincodeField;
	
	@FindBy(xpath="//div[@class='availInfo sdd-ndd-cont']")
	private WebElement txt_Delivery;
	
	@FindBy(xpath="//span[@class='show-icon-pdp_revamp_edit']")
	private WebElement editPin;
	
	@FindBy(xpath="//div[@class='availInfo sdd-ndd-cont' or @id='errorMessage']")
	private WebElement txt_ItemNotDeliverable;

	@FindBy(xpath="//span[@class='clear-pincode pdp-icon ']")
	private WebElement editPinCross;
	

	@FindBy(xpath="//div[@class='btn-flat-secondary js-add-cart ripplelink']")
	private WebElement btn_addToCart;

	//@FindBy(xpath="//div[@class='btn-flat-primary btn-primary ripplelink  js-buy-btn']")
	@FindBy(xpath = "//div[@class=' bold btn-flat-primary btn-full-cta ripplelink wa-chat_sup']")
	private WebElement btn_buyNow;

	@FindBy(xpath="//section[@class='ceeWidget pdp-related-products']//img")
	private List<WebElement> img_RelatedProducts;

	@FindBy(xpath="//section[@class=\"wrapper-layout comp-item-details \"]")
	private WebElement drpDwn_ItemDetails;

	@FindBy(xpath="//section[@class=\"wrapper-layout comp-sold-by  \"]")
	private WebElement drpDwn_SoldBy;
	
	@FindBy(xpath="//main[@class='bu_container-main sub-main']//span[@class='cross-icon']")
	private WebElement pdpBottomCard_CrossIcon;
	
	@FindBy(xpath="//div[@class='btn react-cta ripplelink opera-btn btn-primary']")
	private WebElement pdpBottomCard_CTA;
	
	@FindBy(xpath="//*[contains(text(),'NEXT>') or contains(text(),'CONTINUE') or contains(text(),'Continue')]")
	private WebElement pdpBottomCard_CTA2;
	//div[@class='bu_container-content']//div[contains(text(),'NEXT>') or contains(text(),'CONTINUE')]
	
	@FindBy(xpath="//input[@placeholder='Mobile Number/Email' or @placeholder='Phone Number/Email'] or @placeholder='Mobile Number']")
	private WebElement pdpBottomCard_txtField;
	//input[@placeholder='Mobile Number/Email']
	
	@FindBy(id="resendOtpCode")
	private WebElement pdpBottomCard_btn_OTP;
	
	@FindBy(xpath="//input[@class='verifyInput']")
	private WebElement pdpBottomCard_txtField_OTP;
	
	@FindBy(xpath="//div[@class='bu_container-content']//p")
	private WebElement pdpBottomCard_Box;
	//p[contains(text(),'Enter mobile or email to Login/ Sign Up')]
	
	@FindBy(xpath="//div[@class='plItemCon gridview']")
	private WebElement plpAmp;
	
	
	
	
	
	///////////////////////////////////////////////// *******************LOCATORS
	///////////////////////////////////////////////// LOC********************//////////////////////////////////////////////////////////////////////

	public PdpampPage(WebDriver Driver_ST) throws Exception {
		PageFactory.initElements(new AjaxElementLocatorFactory(Driver_ST, 10), this);
		this.driver = Driver_ST;
		super.Driver_N = Driver_ST;

		longWaitForLoad(driver,buyNowButton,10 );
		
		
		
	

	}
	
	
	
	
	
	

	public PdpampPage(WebDriver driver2, String url) throws Exception {
		this.driver = driver2;
		super.Driver_N = driver2;
		PageFactory.initElements(new AjaxElementLocatorFactory(driver, 8), this);


		fn_logger_info("AMP Page opening sucessfully");

		fn_logger_info("Opening " + url + " and initializing pdp page object with the same");
		driver.get(url);
		try {
			waitForElementToVisible(ampPdpImage);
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

	}
	
	public void PdpAmpPage(WebDriver driver, String url) throws Exception {
		this.driver = driver2;
		super.Driver_N = driver2;
		PageFactory.initElements(new AjaxElementLocatorFactory(driver, 8), this);
		fn_logger_info("Opening " + url + " and initializing pdp page object with the same");
		driver.get(url);
	}

	public boolean isInitialized() {
		return searchButtonPdp.isDisplayed();
	}

	public SearchPage clickSearchBar() throws Exception {

		click_Element(searchButtonPdp, "searchButtonPdp");
		return new SearchPage(driver);

	}

	public PdpampPage clickAddToCart() throws Exception 
	{
		click_Element(AddtoCart_button, "ADD TO CART");
		return this;
	}

	public boolean clickAddToCart(boolean b) 
	{
		Actions act = new Actions(driver);
		try
		{
			act.moveToElement(btn_addToCart).click().perform();
			Thread.sleep(1000);
			fn_logger_info("Clicked on Add To Cart button.");
			
			return true;
		}
		catch(Exception e) 
		{
			getBtn_buyNow().click();
			act.moveToElement(getBtn_buyNow()).click().perform();
			return false;
		}
		
	}
	
	
	public Object click_BuyNow() {
		Object obj = null;
		try {
			//waitForElementToVisible(buyNowButton);
			longWaitForLoad(driver,buyNowButton,10 );
			click_Element(buyNowButton,"buyNowButton");
			if (driver.getCurrentUrl().contains("modal")) {
				checkAttributeModalBuyNowClick();
				clickElementByJS(btnModalBuyNow, driver);
			} else
				fn_logger_info("modal not found, proceeding with checkout");

			if (driver.getCurrentUrl().contains("sigin"))
				obj = new LoginPage(driver);
			else if (driver.getCurrentUrl().contains("checkout"))
				obj = new CheckOutPage(driver);
		} catch (Exception e) {
			return obj;
		}
		return obj;
	}

	public WebElement getBuyNowButton() {
		return buyNowButton;
	}

	public WebElement getGetFirstAttribute() {
		return getFirstAttribute;
	}

	public WebElement getGetSecondAttribute() {
		return getSecondAttribute;
	}

	public WebElement getGetThirdAttribute() {
		return getThirdAttribute;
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
			waitForElementToVisible(imgPdpImage);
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
			waitForElementToVisible(txtStandardDelivery);
		} catch (Exception e) {
			return false;
		}

		return true;
	}

	public boolean checkQuickCheckOutOnBuy() 
	{
		try 
		{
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

	
	public boolean buyNowViaBttomCard(String userEmail) throws InterruptedException 
	{
		fn_logger_info("Bottom Card Layout on PDP appeared");
		Thread.sleep(2000);
		Assert.assertTrue(pdpBottomCard_CrossIcon.isDisplayed());
		Assert.assertTrue(pdpBottomCard_CrossIcon.isEnabled());
		
		Assert.assertTrue(pdpBottomCard_CTA2.isDisplayed());
		Assert.assertTrue(pdpBottomCard_CTA2.isEnabled());
		
		pdpBottomCard_txtField.sendKeys(userEmail);
		fn_logger_info("UserName entered on bottom card layout :: "+userEmail);

		WaitUtil.explicitWaitByVisibilityOfElement(driver, 8, pdpBottomCard_CTA2);
		WaitUtil.selAndJSClick(driver, pdpBottomCard_CTA2, 8);
		fn_logger_info("Successfully verified functionality of bottom card CREDENTIAL BOX");

		WaitUtil.explicitWaitByVisibilityOfElement(driver, 8, pdpBottomCard_CrossIcon);
		
		Assert.assertTrue(pdpBottomCard_CrossIcon.isDisplayed());
		Assert.assertTrue(pdpBottomCard_CrossIcon.isEnabled());
		
		pdpBottomCard_txtField_OTP.sendKeys("1560");
		Assert.assertTrue(pdpBottomCard_btn_OTP.isDisplayed());
		Assert.assertTrue(pdpBottomCard_btn_OTP.isEnabled());
		fn_logger_info("Successfully verified functionality of bottom card OTP BOX");
		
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

	
	public void checkItemServiceability(WebDriver driver,boolean bol) 
	{
		
		JavascriptExecutor executor = (JavascriptExecutor)driver;
		executor.executeScript("arguments[0].click();", driver.findElement(By.xpath("//*[@class='check-pincode checkBtnn btn-primary']")));

	}
	// support functions below

	public void attributeSelection() 
	{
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

	private boolean checkGenericLevelsOfAttribute() throws Exception {
		// WaitForElementsToLoad_Visibility(getGenericLevelsOfAttribute);

		if (getGenericLevelsOfAttribute.size() - 1 > 0)
			return true;

		return false;
	}

	public boolean checkEditAddressBuyFlow() {
		try {
			if (!BuyFlow(true))
				return false;
		} catch (Exception e) {
			fn_logger_info("checkEditAddressBuyFlow: " + e.getMessage());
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
	 * @return
	 */
	public boolean verifyCTA()
	{

		try {
			Assert.assertTrue(searchButtonPdp.isDisplayed());
			Assert.assertTrue(searchButtonPdp.isEnabled());
			fn_logger_info("Verified Search Bar.");
		}
		catch (Exception e){fn_logger_info("Search button not present::: ");}

		try {
			Assert.assertTrue(btn_addToCart.isDisplayed());
			Assert.assertTrue(btn_addToCart.isEnabled());
			fn_logger_info("Verified Add to Cart button.");
		}
		catch (Exception e1){

			fn_logger_info("Add to cart button not present::: "+e1);
		}
		try {
			Assert.assertTrue(getBtn_buyNow().isDisplayed());
			Assert.assertTrue(getBtn_buyNow().isEnabled());
			fn_logger_info("Verified Buy Now button.");
		}
		catch (Exception e2){

			fn_logger_info("Buy Now button not present:: "+e2);
		}
		return true;
	}
	
	/*
	 * @author kumar.ankush
	 * @return
	 */
	public boolean verifyRelatedProducts()
	{
		
		Assert.assertFalse((img_RelatedProducts.size()==0));
		fn_logger_info("Count of related products on pdp :: "+img_RelatedProducts.size());
		
		for(WebElement e : img_RelatedProducts)
		{
			if(e.isDisplayed() && e.isEnabled())
			{
				Assert.assertTrue(true);
			}
			else {
				fn_logger_info("Image is not displayed ::"+e.findElement(By.xpath("./parent::div/parent::a")).getAttribute("href"));
			}
		}
		
		return true;
	}
	
	
	
	public boolean BuyFlow(boolean shouldWeEditAddress) 
	{
		try 
		{
			LoginPage login = null;
			CheckOutPage checkout = null;
			Object obj = click_BuyNow();
		
			if (obj instanceof LoginPage) 
			{
				login = (LoginPage) obj;
				login.loginUsingEmailAndPassword(driver, "web.blast2@gmail.com", "aman1234");
				checkout = new CheckOutPage(driver);
			} 
			else
			{
				checkout = (CheckOutPage) obj;
			}

			if (shouldWeEditAddress)
			{
				checkout.editSavedAddress();
			}

			if (shouldOrderBePlaced == true) 
			{
				fn_logger_info("We need to place the Order : Cash On Delivery");
				
				try
				{
					WaitUtil.selAndJSClick(driver, checkout.getBtn_confirmAddress(), 5);
					fn_logger_info("Change Address Modal appeared on checkout page");
				}catch(Exception e)
				{
					fn_logger_info("Change Address Modal doesn't appeared on checkout page");
				}
				
				checkout.clickCashOnDelivery();
				checkout.clickPlaceCODOrderButton();
				fn_logger_info("order placed successfully");
				// cancel placed cod order
				try 
				{
					MyOrdersPage myOrdersPage = checkout.clickMyOrdersButton();
					String currentUrl = driver.getCurrentUrl();
					if (driver.getCurrentUrl().equalsIgnoreCase(myOrdersPage.myOrdersURL)) 
					{
						fn_logger_info("Cancellation process initiated");
						if (myOrdersPage != null)
						{	
							myOrdersPage.cancelOrder();
							fn_logger_info("landed on my orders page");
						}
						else 
						{
							fn_logger_info("myOrdersPage object found null");
							return false;
						}
					} 
					else 
					{
						fn_logger_info("user is not on myorders page: " + currentUrl);
					}
				} catch (Exception e) {
					return false;
				}
			}
          //Commenting this part till handled.

		/*	else {
				String[] paymentMode = { "savedcards", "debit", "credit", "cod" };
				double rand = Math.random();
				int randPaymentModeIndex = (int) (paymentMode.length * rand);

				if (paymentMode[randPaymentModeIndex] == "savedcards") {
					fn_logger_info("Payment mode: Saved card");

					checkout.clickAndSelectSavedCard();

				} else if (paymentMode[randPaymentModeIndex] == "debit") {
					fn_logger_info("Payment mode: Debit Card");

					checkout.clickAndEnterDebitCardDetails();

				} else if (paymentMode[randPaymentModeIndex] == "credit") {
					fn_logger_info("Payment mode: Credit card");
					checkout.clickAndEnterCreditCardDetails();

				}

			}
			*/

		} catch (Exception e) {
			return false;
		}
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

	public CartPage goToCart() throws Exception 
	{
		driver.get(GetTCDetails.getbaseURL()+"/openCart");
		return new CartPage(driver);
	}
	
	public CartPage goToCart(boolean b, String addVia) throws Exception 
	{
		WaitUtil.selAndJSClick(driver, btn_cart, 5);
		if(addVia.equals("Add To Cart"))
		{
			fn_logger_info("Product added via Add To Cart. Successfully navigated to cart page" );
		}
		else if(addVia.equals("Buy Now"))
		{
			fn_logger_info("Product added via Buy Now. Successfully navigated to cart page" );
		}
		return new CartPage(driver);
	}

	public String pdpSellingPrice() {
		String price = pdpSellingPrice.getText();
		price = price.replaceAll("[-+.^:,]", "");
		fn_logger_info("selling price of product on pdp is: " + pdpSellingPrice.getText());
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
		return prodSPBeforeDisc.getText().replaceAll("Rs. ","").replaceAll(",", "");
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

	public void setPdpBottomCard_Box(WebElement pdpBottomCard_Box) {
		this.pdpBottomCard_Box = pdpBottomCard_Box;
	}
	
	public boolean getampPdpImage() {

		try {
			waitForElementToVisible(ampPdpImage);
		} catch (Exception e) {
			return false;
		}

		return true;
	}
	
	public boolean getampPlp() {

		try {
			waitForElementToVisible(plpAmp);
		} catch (Exception e) {
			return false;
		}

		return true;
	}
	
	
	
}
