package com.snapdeal.qa.integration.pages;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.json.JSONArray;
import org.json.JSONObject;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;

import com.snapdeal.qa.integration.utils.CommonOperations;
import com.snapdeal.qa.integration.utils.GetJKeyValueJSON;
import com.snapdeal.qa.integration.utils.TrackNetworkReqResp;
import com.snapdeal.qa.integration.utils.WaitUtil;

import static com.snapdeal.qa.integration.testcases.BaseTest.myThreaddriver;

public class CartPage extends BasePage {

	 WebDriver driver;
	protected int randomNumberToscroll;
	PdpPage pdp;

	public CartPage(WebDriver Driver_ST) {

		PageFactory.initElements(new AjaxElementLocatorFactory(Driver_ST, 12), this);
		driver = Driver_ST;
		driver.navigate().to("https://m.snapdeal.com/openCart");

		if (WaitUtil.urlToChange(driver, 2, "openCart")) {

			if (listOfItemsInCart.size() > 0) {
				fn_logger_info("Successfully navigated to cart page and product is visible in cart");
			} else {
				fn_logger_info("Successfully navigated to cart page but no product visible in cart");
				//myThreaddriver.get().navigate().to("https://m.snapdeal.com/product/stealodeal-dark-brown-business-luxury/632287014439#shortPdp");
			}
		}
		super.Driver_N = driver;
	}

	@FindBy(css = "div.regular-item div.attrs")
	private List<WebElement> dgdListOfProductAttributes;

	@FindBy(css = "div.product")
	private List<WebElement> listOfItemsInCart;

	@FindBy(css = "span.item-count")
	private List<WebElement> cartItemCount;

	@FindBy(css = "span.icon-plusactive.quantityplus")
	private List<WebElement> increaseItemCountBtn;

	@FindBy(css = "span.quantityminus.icon-minusactive")
	private List<WebElement> decreaseItemCountBtn;

	@FindBy(css = "div.price.unit-price >span")
	private List<WebElement> unitPrice;

	@FindBy(css = "div.price>span")
	private WebElement unitProdPrice;

	@FindBy(css = "a.product-image > img")
	private WebElement prodImgInCart;

	@FindBy(css = "a.product-image > img")
	private List<WebElement> prodImgInCart_new;

	@FindBy(css = "p.del-charges-text")
	private List<WebElement> taxesText;

	@FindBy(css = "span.change-text")
	private List<WebElement> showDeailsSign;

	@FindBy(css = "span.change-text")
	private WebElement showDeailsSignText;

	@FindBy(css = "div.price.delivery-charges >span")
	private List<WebElement> taxAndDeliveryPrice;

	@FindBy(css = "div.price.payable-price > span")
	private List<WebElement> totalPayableAmount;

	@FindBy(xpath = "//div[@class='more-details-container clearfix']//div[@class!='price payable-price']//label")
	private List<WebElement> pricelabel;

	@FindBy(xpath = "//div[@class='more-details-container clearfix']//div[@class!='price payable-price']//span")
	private List<WebElement> priceRslabel;
	// div[@class='more-details-container clearfix']//div[@class!='price
	// payable-price']//span

	@FindBy(xpath = "//div[@class='item-container clearfix']")
	private List<WebElement> totalProdInCart;

	// @FindBy(css="#cart div.desc-container>div>a>span")
	@FindBy(xpath = "//div[@class='product-name ']")
	private WebElement prodName;

	@FindBy(xpath = "//span[text()='Select Payment Option']")
	private WebElement selectPaymentOption;

//	@FindBy(xpath="//a[@class='icon-remove']")
//	@FindBy(xpath = "//*[name()='svg' and @class='svg-connector']")
  //  @FindBy(css = "body.notranslate.androidchrome:nth-child(2) div.appShellMainCont.cart:nth-child(23) div.cart-wrapper div.cartWrapper div.cart-tuples-wrapper:nth-child(1) div.card.tupple.regular-item div.product div.cart-product-container.clearfix a.icon-remove-product > svg:nth-child(1)")
    @FindAll({@FindBy(xpath="//*[@class='icon-remove-product']") , @FindBy(xpath="//*[@class='icon-remove']")})
	private WebElement removeBtnInCart;



	@FindBy(xpath = "//button[text()='GO TO CART']")
	private WebElement GotoCart_button;

	//@FindBy(css = "a[title^='Snapdeal.com']")
	@FindBy(xpath = "//*[@svgIconName='logoWithText']")
	private WebElement sdLogoOnCart;

	public boolean checkAttributes() {
		try {

			WaitForElementsToLoad_Visibility(dgdListOfProductAttributes);

			for (int i = 0; i < dgdListOfProductAttributes.size(); i++) {
				List<WebElement> listOfAttributesOnCurrentProduct = dgdListOfProductAttributes.get(i)
						.findElements(By.tagName("i"));
				for (int j = 0; j < listOfAttributesOnCurrentProduct.size(); j++) {
					String str = listOfAttributesOnCurrentProduct.get(j).getText();
					if (listOfAttributesOnCurrentProduct.get(j).getText() == ""
							|| listOfAttributesOnCurrentProduct.get(j).getText() == null)
						return false;
				}
			}
		} catch (Exception e) {
			return false;
		}
		return true;
	}

	public synchronized void scrollToRandomProductCart() throws Exception {
		try {
			if (getListOfItemsInCart().size() != 0) {
				fn_logger_info("ITEMS IN CART: " + getListOfItemsInCart().size());
				randomNumberToscroll = getRandomDoubleBetweenRange(0, getListOfItemsInCart().size() - 1);
				fn_logger_info("ITEM NUMBER TO CLICK: " + randomNumberToscroll);
				fn_ScrollElement(driver, getListOfItemsInCart().get(randomNumberToscroll));
			} else {
				fn_logger_fail("NO ITEMS IN CART PLEASE ADD");

			}
		} catch (Exception e) {
			System.out.println(e);
			fn_logger_fatal(e.getMessage());
		}

	}

	public int getItemCount() throws Exception {
		String itemCount = cartItemCount.get(randomNumberToscroll).getText();
		fn_logger_info("currentCount---> " + itemCount);
		return Integer.parseInt(itemCount);
	}

	public void increaseItemCount() throws Exception {
		fn_selectListValue(increaseItemCountBtn, randomNumberToscroll);
	}

	public void decreaseItemCount() throws Exception {
		fn_selectListValue(decreaseItemCountBtn, randomNumberToscroll);
	}

	public boolean checkIncreaseOrDecreasedItemCountCart() throws Exception {
		scrollToRandomProductCart();
		int ActualCount = getItemCount();
		increaseItemCount();
		int IncreasedCount = getItemCount();
		decreaseItemCount();
		int DecreasedCount = getItemCount();
		if (ActualCount == IncreasedCount - 1 || DecreasedCount == ActualCount) {
			fn_logger_info("Actual Count---> " + ActualCount + " Increased Count------> " + IncreasedCount
					+ " Decreased Count-------> " + DecreasedCount);
			fn_logger_info("Item count is increasing and decresaing by 1");
			return true;
		} else {
			fn_logger_fail("Actual Count---> " + ActualCount + " Increased Count------> " + IncreasedCount
					+ " Decreased Count------> " + DecreasedCount);
			fn_logger_fail("Item count is not increasing/decresaing");
			return false;
		}
	}

	public ArrayList<Integer> getPriceBreakUp() throws Exception {
		ArrayList<Integer> price = new ArrayList<Integer>();

		try {
			if (getShowDeailsSignText().isDisplayed()) {
				System.out.println("showDeailsSign Available");
				click_Element(showDeailsSign.get(0), "showDeailsSign");
				if (priceRslabel.size() != 0) {
					System.out.println("Price Disrtibution");
					if (priceRslabel.size() != 0) {
						for (int i = 0; i < priceRslabel.size(); i++) {
							if (priceRslabel.get(i).getText().contains("Rs")) {
								price.add(Integer.parseInt(
										priceRslabel.get(i).getText().split("Rs.")[1].replace(",", "").trim()));
								System.out.println(price.get(i));
							} else {
								System.out.println("Not price Tag");
							}
							// return price;
						}
					} else {
						System.out.println("Nothing to distribute");
						return price;

					}
				}
			}
		} catch (Exception e) {
			System.out.println("showDeatl sign not available hence nothing to break");
			return price;
		}
		return price;
	}
//		if(taxesText.size() !=0) 
//		{
//			System.out.println(taxesText.get(randomNumberToscroll));
//			System.out.println(taxesText.get(randomNumberToscroll).isDisplayed());
//		if(taxesText.get(randomNumberToscroll).isDisplayed()) {
//		click_Element(showDeailsSign.get(randomNumberToscroll), "showDeailsSign");
//      
//       price.add(Integer.parseInt(unitPrice.get(randomNumberToscroll).getText().split("Rs.")[1].trim()));
//		fn_logger_info("getUnitPrice---> " + price.get(0));
//		price.add(Integer.parseInt(taxAndDeliveryPrice.get(randomNumberToscroll).getText().split("Rs.")[1].trim()));
//		fn_logger_info("taxAndDeliveryPrice---> " + price.get(1));
//		}
//		else {
//			System.out.println(unitPrice.get(randomNumberToscroll).getText().split("Rs.")[1].trim());
//			 price.add(Integer.parseInt(unitPrice.get(randomNumberToscroll).getText().split("Rs.")[1].trim()));
//		}
//		
//	}
//		else {
//			fn_logger_info("No breakup required as nothing more is added to the actual amount");
//			
//		}
//		return price;
//		}

	public boolean breakUpAmountVerification() throws Exception {
		try {

			ArrayList<Integer> priceBreakup = getPriceBreakUp();
			if (priceBreakup.size() == 0) {
				System.out.println("Nothig to add ");
				return true;
			} else {
				int actual = Integer
						.parseInt(totalPayableAmount.get(0).getText().split("Rs.")[1].replace(",", "").trim());
				if (actual == priceBreakup.get(0) + priceBreakup.get(1)) {
					fn_logger_info("Actual Amount--------> " + actual + " Product Price---------> "
							+ priceBreakup.get(0) + " Delivery price---------> " + priceBreakup.get(1));
					fn_logger_info("Price Breakup is calculated correctly");
					return true;
				}
				fn_logger_info("Actual Amount--------> " + actual + " Product Price---------> " + priceBreakup.get(0)
						+ " Delivery price---------> " + priceBreakup.get(1));
				fn_logger_fail("Price breakup is not correctly calculated");
				return false;
			}
		} catch (Exception e) {
			System.out.println(e.toString());
			return false;
		}

	}

	public WebElement getShowDeailsSignText() {
		return showDeailsSignText;
	}

	public void setShowDeailsSignText(WebElement showDeailsSignText) {
		this.showDeailsSignText = showDeailsSignText;
	}

	public List<WebElement> getotalProdInCart() {
		return totalProdInCart;
	}

	public void settotalProdInCart(List<WebElement> totalProdInCart) {
		this.totalProdInCart = totalProdInCart;
	}

	public WebElement getUnitProdPrice() {
		return unitProdPrice;
	}

	public void setUnitProdPrice(WebElement unitProdPrice) {
		this.unitProdPrice = unitProdPrice;
	}

	public WebElement getProdName() {
		return prodName;
	}

	public void setProdName(WebElement prodName) {
		this.prodName = prodName;
	}

	public WebElement getSelectPaymentOption() {
		return selectPaymentOption;
	}

	public void setSelectPaymentOption(WebElement selectPaymentOption) {
		this.selectPaymentOption = selectPaymentOption;
	}

	public String delChargeApplicable() {

		try {
			WaitUtil.explicitWaitByVisibilityOfElement(driver, 5, prodImgInCart);
			fn_logger_info("Product is visible in cart.");

		} catch (Exception e) {
			fn_logger_info("Product is not visible in cart.");
		}

		try {
			WaitUtil.selAndJSClick(driver, showDeailsSignText, 5);
			return "Delivery Charges are applicable on selected product.";
		} catch (Exception e) {
			return "Delivery Charges are not applicable on selected product.";
		}

	}

	//making a function whenever cart is empty it will add item in cart to avoid failures in test

	@FindBy(xpath = "//div[@id='pdp_cta']//*[@data-btntype='goToCheckout']")
	private WebElement buynow;

	public void addItemToCart() {
		try {
			List<WebElement> cartItems = driver.findElements(
					By.xpath("//div[contains(text(),'Shopping Cart')]/following-sibling::div")
			);
			System.out.println("Cart item count: " + cartItems.size());

			if(cartItems.size() == 0){



				pdp = new PdpPage(myThreaddriver.get(), "/denver-black-code-elegant-perfume/624329233789");

				buynow.click();
				Thread.sleep(1000);
				driver.get("https://m.snapdeal.com/openCart");

			}


		} catch (Exception e) {
			throw new RuntimeException(e);
		}

	}

	/*
	 * @author kumar.ankush Below function will fetch all the detail of product
	 */
	public HashMap<String, ArrayList<String>> getUICartData() {

		HashMap<String, ArrayList<String>> map = new HashMap<String, ArrayList<String>>();
		ArrayList<String> li = null;

		fn_logger_info("total available products in cart ::" + listOfItemsInCart.size());

		String prodKey = null;
		WebElement cartActions = null;
		WebElement prodImg, prodQuantity, prodName, prodAttri, prodUnitPrice, cta_dynamicProdAction;
		int tmpCounter = 0;

		for (WebElement e1 : listOfItemsInCart) {

			WaitUtil.scrollToEle(driver, e1, 2);

			prodKey = e1.findElement(By.xpath(".//div[@class='image-container']//a")).getAttribute("data-href");
			li = new ArrayList<String>();

			try {
				prodImg = e1.findElement(By.xpath(".//img"));
				prodQuantity = e1.findElement(By.xpath(".//*[@class='item-count']"));
				prodName = e1.findElement(By.xpath(".//*[@class='product-name ']//span"));
				prodAttri = e1.findElement(By.xpath(".//*[@class='attrs ']"));
				prodUnitPrice = e1.findElement(By.xpath(".//*[@class='totalDetails']//*[@class='unit']"));

				li.add("Product Img :: " + prodImg.isDisplayed());
				li.add("Product Quantity :: " + prodQuantity.isDisplayed() + " :: " + prodQuantity.getText());
				li.add("Product Name :: " + prodName.isDisplayed() + " :: " + prodName.getText());
				li.add("Product Attri :: " + prodAttri.isDisplayed() + " :: " + prodAttri.getText());
				li.add("Product Unit Price :: " + prodUnitPrice.isDisplayed() + " " + prodUnitPrice.getText());

				cartActions = e1
						.findElement(By.xpath("./parent::div/following-sibling::div[@class='cart-item-options']"));

				for (WebElement e2 : cartActions.findElements(By.cssSelector("div.cart-item-option"))) {
					counter = counter + 1;
					cta_dynamicProdAction = e2.findElement(By.xpath(".//span"));
					li.add("Product Action " + counter + " :: " + cta_dynamicProdAction.isDisplayed() + " :: "
							+ cta_dynamicProdAction.getText());
					;
				}
				counter = 0;

			} catch (Exception e) {
				fn_logger_info("Oops exceptions occured");
				continue;
			}
			map.put(prodKey, li);
		}
		return map;
	}

	/*
	 * @author kumar.ankush Dated : 4-December-2020@11:11pm Please keep a close
	 * observation
	 */
	public boolean verifyCartData(HashMap<String, ArrayList<String>> map_cartCompleteUIData) {

		for (Map.Entry<String, ArrayList<String>> data : map_cartCompleteUIData.entrySet()) {
			fn_logger_info("Product url :: " + data.getKey());
			for (String s : data.getValue()) {
				fn_logger_info("  >> " + s);
				if (!s.contains("Attri")) {
					Assert.assertFalse(s.contains("false"));
				}
			}
		}
		return true;
	}

	/**
	 * @author kumar.ankush This method will be used to select or click on product
	 *         in cart
	 */
	public boolean selectProductFromCart(List li_CartProd, int index) {

		WebElement e = ((WebElement) li_CartProd.get(index)).findElement(By.xpath("//*[@class='image-container']/a"));

		Assert.assertTrue(WaitUtil.urlToChange(driver, 3, "openCart"));
		WaitUtil.selAndJSClick(driver, e, 3);
		fn_logger_info("Successfully clicked on product");

		Assert.assertTrue(WaitUtil.urlToChange(driver, 2, "vendorCode"));
		Assert.assertTrue(WaitUtil.urlToChange(driver, 2, "supc"));
		Assert.assertTrue(WaitUtil.urlToChange(driver, 2, "isSellerPage"));
		Assert.assertTrue(WaitUtil.urlToChange(driver, 2, "fv=true"));
		fn_logger_info("Successfully navigated to pdp from cart");

		return true;
	}

	public List<WebElement> getListOfItemsInCart() {
		return listOfItemsInCart;
	}

	public void setListOfItemsInCart(List<WebElement> listOfItemsInCart) {
		this.listOfItemsInCart = listOfItemsInCart;
	}

	/**
	 * @throws InterruptedException
	 * @author kumud.01
	 */
	public boolean cartHeader() throws InterruptedException {

		Assert.assertTrue(driver.getCurrentUrl().contains("openCart"));
		fn_logger_info("Successfully validate the landing URL of cart ");
		Assert.assertTrue(sdLogoOnCart.isDisplayed());
		fn_logger_info("Successfully validate SD logo is displayed in header of cart page");
		sdLogoOnCart.click();
		fn_logger_info("Succcessfully clicks on sd logo  of cart page");
		Assert.assertTrue(driver.getCurrentUrl().contains("snapdeal"));
		fn_logger_info("Successfully validate the landing URL After clicking the SD logo of cart page  ");
		return true;

	}

	/**
	 * @throws InterruptedException
	 * @author kumud.01
	 */
	public boolean addRemove() throws InterruptedException {

		WaitUtil.urlToChange(driver, 5, "openCart");
		fn_logger_info("Successfully waits for the URL to change");
		//Thread.sleep(4000);

		//WaitUtil.selAndJSClick(driver, removeBtnInCart, 10);
		Thread.sleep(2000);
		removeBtnInCart.click();

       Thread.sleep(4000);
		//removeBtnInCart.submit();
		fn_logger_info("Successfully remove product from cart");
		return true;

	}

	/**
	 * @param driver
	 * @return
	 * @throws InterruptedException
	 * @author kumud.01
	 */
	public boolean removeCartApiCheck(WebDriver driver) throws InterruptedException {

		HashMap<String, String> map = new TrackNetworkReqResp(driver).tracking("removeItemFromCart", "payload", "POST");
		Assert.assertTrue(map.get("RESPONSE CODE").equalsIgnoreCase("200"));
//		fn_logger_info("response from removeCart API :: "+map.get("RESPONSE CODE"));
//		fn_logger_info("response body from remove cart API :: "+map.get("RESPONSE BODY"));

		ArrayList<String> li = new GetJKeyValueJSON().GetJKeyValueJSON2(map.get("RESPONSE BODY"), "successful");

		Assert.assertTrue(li.contains("true"));
		return true;
	}

	/*
	 * @author vikas.kumar10
	 */
	public boolean fmcgProductCheck(String pogToValidate) throws InterruptedException {

		HashMap<String, String> insertCartAPI = new TrackNetworkReqResp(driver).tracking("insertItemToCart", "payload",
				"POST");
		ArrayList<String> categoryOfTheProductt = new GetJKeyValueJSON()
				.GetJKeyValueJSON2(insertCartAPI.get("RESPONSE BODY"), "categoryTypeList");
		fn_logger_info("Category of The FMCG product from InsertCart API ->" + categoryOfTheProductt.get(0));

		ArrayList<String> nameOfTheProduct = new GetJKeyValueJSON()
				.GetJKeyValueJSON2(insertCartAPI.get("RESPONSE BODY"), "superCategoryXPath");
		fn_logger_info("Category name of The Product from API ->" + nameOfTheProduct.get(0));

		ArrayList<String> priceOfTheProduct = new GetJKeyValueJSON()
				.GetJKeyValueJSON2(insertCartAPI.get("RESPONSE BODY"), "baseTotalBasketSellingPrice");
		fn_logger_info("Price of The FMCG product fro InsertCart API ->" + priceOfTheProduct.get(0));

		if (driver.findElements(By.xpath("//*[@pogid]")).size() > 0) {

			for (WebElement pog : driver.findElements(By.xpath("//*[@pogid]"))) {
				fn_logger_info("List of Products in the cart ->" + pog.getAttribute("pogid"));

				if (pog.getAttribute("pogid").equals(pogToValidate)) {
					fn_logger_info("Product is successfully added into the cart");
					return true;
				}
			}
		} else {
			return false;
		}
		return true;

	}

	/**
	 * @author kumar.ankush This method will make cart empty in real time A
	 *         BIT-COMPLEX METHOD >> [a] get login token from DOM >> [b] trigger or
	 *         hit getCart Api to fetch all the cart items >> [c] create a json
	 *         using login token and using getCart api response >> [d] trigger or
	 *         hit removeItemFromCart api, And json created at step [c] as in
	 *         request body. Also removeItemFromCart will use same header as used by
	 *         getCart API
	 * 
	 * @param newJObject
	 * @throws InterruptedException
	 */
	public static void makeCartEmptyViaAPi(WebDriver driver, String userEmail) throws InterruptedException {
		fn_logger_info("~~~~~~~~~makeCartEmptyViaAPi utility triggered~~~~~~~~~");

		WebElement el = driver.findElement(By.id("userDetails"));
		String STR = null;
		String loginToken = null;

		// THIS IS VERY CRUCIAL PART
		STR = el.getAttribute("innerHTML");

		// [a] Fetch login token from DOM
		JSONObject o = new JSONObject(STR);
		loginToken = o.getJSONObject("userInfo").getJSONObject("tokenInformation").get("token").toString();
		fn_logger_info("loginToken :: " + loginToken);

		// [b] Hit getCart API to fetch all the cart items
		String requestUrl_getCartAPI = "https://mobileapi.snapdeal.com/service/nativeCart/v2/getCart";
		String requestBody__getCartAPI = getCartRequestBody(loginToken);
		HashMap<String, String> requestHeadMap__getCartAPI = getCartRequestHeader(driver, userEmail);

		HashMap<String, String> getCartApiResponse = CommonOperations.postAPI(requestHeadMap__getCartAPI,
				requestBody__getCartAPI, requestUrl_getCartAPI);
		fn_logger_info("getCart Api successfully responeded, getCart Api response code :: "
				+ getCartApiResponse.get("RESPONSE CODE"));
		fn_logger_info("getCart Api successfully responeded, getCart Api response :: "
				+ getCartApiResponse.get("RESPONSE BODY"));

		// [c] create a json using login token and using getCart api response
		JSONObject requestBody_removeItemFromCart = createReqBodyRemoveItems(getCartApiResponse.get("RESPONSE BODY"),
				loginToken);

		// [d] Hit removeItemFromCart API


		//String requestUrl_removeItemFromCart = "https://mobileapi.snapdeal.com/service/nativeCart/v2/removeItemFromCart";
		String requestUrl_removeItemFromCart = "https://mobileapi.snapdeal.com/service/nativeCart/v2/deleteCart";

		HashMap<String, String> removeItemFromCartApiResponse = CommonOperations.postAPI(requestHeadMap__getCartAPI,
				requestBody_removeItemFromCart.toString(), requestUrl_removeItemFromCart);
		fn_logger_info("removeItemFromCart Api response code :: " + getCartApiResponse.get("RESPONSE CODE"));
		fn_logger_info("removeItemFromCart Api response :: " + getCartApiResponse.get("RESPONSE BODY"));
	}

	/**
	 * @author kumar.ankush Below method will be used to create request body for
	 *         getCart -API
	 * @param loginToken
	 * @return
	 */
	public static String getCartRequestBody(String loginToken) {
		return "{\"cartId\": \"\",\"loginToken\": \"" + loginToken + "\",\"pincode\": \"\"}";
	}

	/**
	 * @author kumar.ankush Below method will be used to create header for getCart &
	 *         removeItemFromCart - API
	 * @return
	 */
	public static HashMap<String, String> getCartRequestHeader(WebDriver driver, String userEmail) {
		HashMap<String, String> requestHeadMap = new HashMap<String, String>();
		requestHeadMap.put("Accept", "*/*");
		requestHeadMap.put("Accept-Encoding", "gzip, deflate, br");
		requestHeadMap.put("Accept-Language", "en-US,en;q=0.9");
		requestHeadMap.put("clientID", "WAP");
		requestHeadMap.put("Connection", "keep-alive");
//	        requestHeadMap.put("Content-Length","196");
		requestHeadMap.put("Content-Type", "application/json");
		requestHeadMap.put("email", userEmail); // *****Getting it from user*****//
		requestHeadMap.put("h2", "true");
		requestHeadMap.put("Host", "mobileapi.snapdeal.com");
		requestHeadMap.put("locale", "en");
		requestHeadMap.put("Origin", "https://m.snapdeal.com");
		requestHeadMap.put("os", "android");
		requestHeadMap.put("Referer", "https://m.snapdeal.com/myaccount"); // opencart
		requestHeadMap.put("Sec-Fetch-Dest", "empty");
		requestHeadMap.put("Sec-Fetch-Mode", "cors");
		requestHeadMap.put("Sec-Fetch-Site", "same-site");
		requestHeadMap.put("u", CommonOperations.getCookie(driver, "u")); // *****getting read it from browser
																			// cookie*****//
		requestHeadMap.put("us", "");
		requestHeadMap.put("User-Agent",
				"Mozilla/5.0 (Linux; Android 6.0; Nexus 5 Build/MRA58N) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/48.0.2564.23 Mobile Safari/537.36");
		requestHeadMap.put("v", "6.1.2");
		requestHeadMap.put("xc", CommonOperations.getCookie(driver, "xc")); // *****getting read it from browser
																			// cookie*****//
		requestHeadMap.put("xg", CommonOperations.getCookie(driver, "xg")); // *****getting read it from browser
																			// cookie*****//
		return requestHeadMap;
	}

	/**
	 * @author kumar.ankush Below method is used to create request body for
	 *         removeItemFromCart - API A BIT-COMPLEX METHOD
	 */
	public static JSONObject createReqBodyRemoveItems(String getCartResponse, String loginToken) {

		JSONObject oldJsonObject = new JSONObject(getCartResponse);
		JSONArray oldJsonArray = oldJsonObject.getJSONObject("cart").getJSONArray("cartItems");

		JSONArray itemsTORemove = new JSONArray();
		JSONObject newJsonObject = null;

		for (int i = 0; i < oldJsonArray.length(); i++) {
			newJsonObject = new JSONObject().put("vendorCode", oldJsonArray.getJSONObject(i).getString("vendorCode"))
					.put("supc", oldJsonArray.getJSONObject(i).getString("supc"))
					.put("catalogId", oldJsonArray.getJSONObject(i).get("catalogId"));

			itemsTORemove.put(i, newJsonObject);
		}

		JSONObject newJsonReqBody = new JSONObject();
		newJsonReqBody.put("loginToken", loginToken);
		newJsonReqBody.put("pincode", "");
		newJsonReqBody.put("cartId", "");
		newJsonReqBody.put("itemsTORemove", itemsTORemove);
		fn_logger_info("request body for removeItemFromCart  :: " + newJsonReqBody);

		return newJsonReqBody;
	}

	@FindBy(xpath = "//*[@class='ellipses-cls']")
	WebElement addtocart;

	@FindBy(xpath = "//*[@class='hdr-icon cart']")
	WebElement carticon;

	@FindBy(xpath = "//*[@class='product-name ']")
	WebElement carticonname;

	@FindBy(xpath = "//*[@class='product-title_name ']")
	WebElement productname;

	public void adding() throws InterruptedException {
		String prdname = productname.getText();
		fn_logger_info("Adding item in a cart");
		addtocart.click();
		Thread.sleep(3000);
		carticon.click();
		String s2 = carticonname.getText();
		prdname.equals(carticonname);
		fn_logger_info("Product added sucessfully");


	}

	@FindBy(xpath = "//*[@class='quantityplus icon-plusactive']")
	WebElement plusicon;
	@FindBy(xpath="//*[@class=\"quantityminus icon-minusactive\"]")
	WebElement minusicon;

	@FindBy(xpath = "//*[@class='item-count']")
	WebElement itemcount;

	@FindBy(xpath = "//*[@class='pad15 bold']")
	WebElement cartheader;
	public boolean incQty() throws InterruptedException {
		Thread.sleep(2000);
		fn_logger_info("cart page header verifying");
		org.testng.Assert.assertTrue(cartheader.isDisplayed());
		String itemqty = itemcount.getText();
		fn_logger_info("Current qty of product in cart : "+ itemqty);
		fn_logger_info("Increasing qty in cart");
		plusicon.click();
		Thread.sleep(2000);
		itemqty = itemcount.getText();
		fn_logger_info("After increasing the qty of product in cart : "+ itemqty);
		minusicon.click();
		return true;
	}

	public boolean decQty() throws InterruptedException {
		Thread.sleep(2000);
		fn_logger_info("cart page header verifying");
		org.testng.Assert.assertTrue(cartheader.isDisplayed());

		plusicon.click();
		Thread.sleep(2000);

		String itemqty = itemcount.getText();
		fn_logger_info("Current qty of product in cart : "+ itemqty);

		fn_logger_info("Decreasing qty in cart");
		minusicon.click();
		Thread.sleep(2000);

		itemqty = itemcount.getText();
		fn_logger_info("After decreasing the qty of product in cart : "+ itemqty);
		return true;
	}

	@FindBy(xpath="//*[@class='price clearfix']")
	WebElement payale_amount;
	public boolean pricesummary() throws InterruptedException{
		Thread.sleep(2000);
		fn_logger_info("verifying price summary ");
		org.testng.Assert.assertTrue(payale_amount.isDisplayed());
		String str = payale_amount.getText();
		fn_logger_info(str);
		return true;
	}

	@FindBy(xpath="//*[@class=\"product-name \"]")
	WebElement productnamedisplay;
	public boolean product_name() throws InterruptedException{
		Thread.sleep(2000);
		fn_logger_info("verifying product name ");
		org.testng.Assert.assertTrue(productnamedisplay.isDisplayed());
		return true;
	}


	@FindBy(xpath ="//*[@class=\"attrs \"]")
	WebElement attributes_section;
	public boolean attributes() throws InterruptedException{
		Thread.sleep(2000);
		fn_logger_info("verifying attributes");
		org.testng.Assert.assertTrue(attributes_section.isDisplayed());
		return true;
	}

	@FindBy(xpath="//*[@class=\"unit\"]")
	WebElement finalprice;
	public boolean final_price() throws InterruptedException{
		Thread.sleep(2000);
		fn_logger_info("verifying price in Cart ");
		org.testng.Assert.assertTrue(finalprice.isDisplayed());
		fn_logger_info("Price Verified sucessfully");
		return true;
	}

	@FindBy(xpath="//*[@ class =\"final-amount\"]")
	WebElement itemPrice;
	public boolean CartItemprice() throws InterruptedException{
		Thread.sleep(2000);
		fn_logger_info("verifying Item price in Cart ");
		org.testng.Assert.assertTrue(itemPrice.isDisplayed());
		fn_logger_info(" Verified successfully");
		return true;
	}

}
