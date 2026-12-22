package com.snapdeal.qa.integration.pages;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

import com.snapdeal.qa.integration.utils.*;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.snapdeal.qa.integration.testcases.BaseTest;


public class BuyFlow extends BaseTest {
	HomePage hp;
	BuyFlow obj_BuyFlow;
	PdpPage pdp;
	CartPage obj_cartPage;
	WebDriver driver;
	LoginPage lp;

	@FindBy(xpath = "//input[@placeholder='Phone Number/ Email' or @placeholder='Phone Number' or @placeholder='Phone Number/Email']")
	private WebElement txt_userName;

	@FindBy(xpath = "//input[@class='userInputBox mt-20 no-err' or @placeholder='Mobile Number']")
	private WebElement BuyNow_login_email;

	@FindBy(xpath = "//div[text()='Next >' or text()='Continue']")
	private WebElement btn_next;

	@FindBy(xpath = "//input[@placeholder='Password']")
	private WebElement txt_userPswd;

	@FindBy(xpath = "//div[text()='LOGIN WITH PASSWORD' or text()='Login']")
	private WebElement btn_login;
	
	@FindBy(xpath="//*[@data-btntext='Buy Now']")
	private WebElement btnBuyNow;
	
	@FindBy(xpath="(//*[@class='preLoadImg contain img-loaded'])[1]")
	private WebElement searchClick;

	public BuyFlow(WebDriver driver) {
		this.driver = driver;
		super.Driver_N = driver;
		PageFactory.initElements(new AjaxElementLocatorFactory(driver, 8), this);
	}

	public void selectProd() throws InterruptedException {
		WebDriverWait wt = new WebDriverWait(driver, 5);
		WaitUtil.urlToChange(driver, 4, "search");
//		wt.until(ExpectedConditions.visibilityOfAllElements(driver.findElements(By.xpath("//a//*[@class='thumbnail']/img"))));

		ArrayList<WebElement> prodList = (ArrayList<WebElement>) driver
				.findElements(By.xpath("//a//*[contains(@class,'thumbnail')]"));
		log4jclass.fn_logger_info("Total products on Search result page = " + prodList.size());
		Collections.shuffle(prodList);
		Thread.sleep(2000);
		try {
			
		
		WaitUtil.selAndJSClick(driver, prodList.get(0), 5);
		WaitUtil.selAndJSClick(driver, searchClick, 10);
		WaitUtil.selAndJSClick(driver, searchClick, 10);
		
		}catch(Exception E) {
			try {
			WaitUtil.selAndJSClick(driver, searchClick, 10);
			}
		catch(Exception E1) {
		WaitUtil.selAndJSClick(driver, searchClick, 10);
		
		}
		
		}
		
		Assert.assertTrue(WaitUtil.urlToChange(driver, 5, "product"));
	System.out.println("you  selected a product::::::");
	}

	/**
	 * @author kumar.ankush Specifically designed to select first product from PLP
	 * @throws InterruptedException
	 */
	public boolean FORCESelectFirstProd() throws InterruptedException {
		WebDriverWait wt = new WebDriverWait(driver, 5);
		WaitUtil.urlToChange(driver, 4, "search");

		ArrayList<WebElement> prodList = (ArrayList<WebElement>) driver
				.findElements(By.xpath("//a//*[@class='thumbnail']"));
		log4jclass.fn_logger_info("Total products on Search result page = " + prodList.size());
		Thread.sleep(3000);
		WaitUtil.selAndJSClick(driver, prodList.get(0), 8);
		Assert.assertTrue(WaitUtil.urlToChange(driver, 4, "product"));
		return true;
	}

	public boolean loginAtBuyflow(String userName, String userPswd) throws InterruptedException {
		txt_userName.sendKeys(userName);
		//BuyNow_login_email.sendKeys(userName);
		btn_next.click();
		Thread.sleep(1000);
		txt_userPswd.sendKeys(userPswd);
		btn_login.click();

		return true;
	}

	public CheckOutPage commonCheckOutSteps(String baseURL, String userEmail, String userPassword,
											String buyKeyIndentifier, String key2Search) throws Exception {

		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		log4jclass.fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "8005587158", false);
		log4jclass.fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		obj_BuyFlow = new BuyFlow(driver);


		hp = new HomePage(driver, baseURL);

		List<String> keyword = FileUtil.readDataFromFile("keywordfile");
		SearchPage sp = hp.clickSearchBar();
		log4jclass.fn_logger_info("clicked on searched bar");
		SRPPage srppage = sp.enter_SearchKeyword(key2Search);
		log4jclass.fn_logger_info("searching for keyword :: "+key2Search);

		obj_BuyFlow.selectProd();
		log4jclass.fn_logger_info("searching completed successfully selected product from PLP :: "+driver.getCurrentUrl());


		if(driver.getCurrentUrl().contains("product")) {
			pdp = new PdpPage(driver);

			String prodTitleOnPDP = pdp.getTxtProductTitle();
			String prodPriceOnPDP = pdp.getTxtProductPrice();
			log4jclass.fn_logger_info("Product title on PDP :: " + prodTitleOnPDP);
			log4jclass.fn_logger_info("Product price on PDP :: " + prodPriceOnPDP);
			WaitUtil.selAndJSClick(driver, obj_BuyFlow.getBtnBuyNow(), 5);
			pdp.attributeclick();
			WaitUtil.selAndJSClick(driver, obj_BuyFlow.getBtnBuyNow(), 5);

		}
		boolean prodInCart = pdp.clickAddToCart(true, buyKeyIndentifier);
		Thread.sleep(3000);
System.out.println("Buy Key identifier::"+buyKeyIndentifier);
		if (prodInCart) {
			Thread.sleep(2000); // THIS SLEEP IS IMPLEMENTED DUE TO ADD TO CART API IS TAKING LONGER TIME
			log4jclass.fn_logger_info("2 MINIUTE SLEEP HAS BEEN APPLIED");

			pdp.goToCart(true, "addToCart");
			obj_cartPage = new CartPage(driver);

			String delChargeStatus = obj_cartPage.delChargeApplicable();
			log4jclass.fn_logger_info("Delivery charges for product in cart :: " + delChargeStatus);

		//	String prodTitleOnCartPage = obj_cartPage.getProdName().getText();
		//	fn_logger_info("Product title in cart :: " + prodTitleOnCartPage);

			String prodPriceOnCartPage = obj_cartPage.getUnitProdPrice().getText().replaceAll("Rs.", "");
			log4jclass.fn_logger_info("Product price in cart :: " + prodPriceOnCartPage);

			WaitUtil.selAndJSClick(driver, obj_cartPage.getSelectPaymentOption(), 5);
			Assert.assertTrue(WaitUtil.urlToChange(driver, 5, "signin"));

			boolean loginStatus = obj_BuyFlow.loginAtBuyflow(userEmail, userPassword);
	//		Assert.assertTrue(WaitUtil.urlToChange(driver, 5, "checkout/review"));

			log4jclass.fn_logger_info("Logged in the application :: " + loginStatus);
			log4jclass.fn_logger_info("User successfully navigated to the checkout page.");
			log4jclass.fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

			return new CheckOutPage(driver);
		}

		else if (!prodInCart) {
			Object tempObj = pdp.click_BuyNow(false);
			Assert.assertTrue(tempObj instanceof CheckOutPage);
			return (CheckOutPage) tempObj;
		}
		return null;

	}

	public CheckOutPage commonCheckOutSteps2(String baseURL, String userEmail, String userPassword,
											String buyKeyIndentifier, String key2Search) throws Exception {

		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		log4jclass.fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		lp.loginUsingEmailAndPassword(myThreaddriver.get(), userEmail, userPassword,false);
		log4jclass.fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		obj_BuyFlow = new BuyFlow(driver);


		hp = new HomePage(driver, baseURL);

		List<String> keyword = FileUtil.readDataFromFile("keywordfile");
		SearchPage sp = hp.clickSearchBar();
		log4jclass.fn_logger_info("clicked on searched bar");
		SRPPage srppage = sp.enter_SearchKeyword(key2Search);
		log4jclass.fn_logger_info("searching for keyword :: "+key2Search);

		obj_BuyFlow.selectProd();
		log4jclass.fn_logger_info("searching completed successfully selected product from PLP :: "+driver.getCurrentUrl());


		if(driver.getCurrentUrl().contains("product")) {
			pdp = new PdpPage(driver);

			String prodTitleOnPDP = pdp.getTxtProductTitle();
			String prodPriceOnPDP = pdp.getTxtProductPrice();
			log4jclass.fn_logger_info("Product title on PDP :: " + prodTitleOnPDP);
			log4jclass.fn_logger_info("Product price on PDP :: " + prodPriceOnPDP);
			WaitUtil.selAndJSClick(driver, obj_BuyFlow.getBtnBuyNow(), 5);


		}
		boolean prodInCart = pdp.clickAddToCart(true, buyKeyIndentifier);
		Thread.sleep(3000);
		System.out.println("Buy Key identifier::"+buyKeyIndentifier);
		if (prodInCart) {
			Thread.sleep(2000); // THIS SLEEP IS IMPLEMENTED DUE TO ADD TO CART API IS TAKING LONGER TIME
			log4jclass.fn_logger_info("2 MINIUTE SLEEP HAS BEEN APPLIED");

			pdp.goToCart(true, "addToCart");
			obj_cartPage = new CartPage(driver);

			String delChargeStatus = obj_cartPage.delChargeApplicable();
			log4jclass.fn_logger_info("Delivery charges for product in cart :: " + delChargeStatus);

			//	String prodTitleOnCartPage = obj_cartPage.getProdName().getText();
			//	fn_logger_info("Product title in cart :: " + prodTitleOnCartPage);

			String prodPriceOnCartPage = obj_cartPage.getUnitProdPrice().getText().replaceAll("Rs.", "");
			log4jclass.fn_logger_info("Product price in cart :: " + prodPriceOnCartPage);

			WaitUtil.selAndJSClick(driver, obj_cartPage.getSelectPaymentOption(), 5);
			Assert.assertTrue(WaitUtil.urlToChange(driver, 5, "signin"));

			boolean loginStatus = obj_BuyFlow.loginAtBuyflow(userEmail, userPassword);
			//		Assert.assertTrue(WaitUtil.urlToChange(driver, 5, "checkout/review"));

			log4jclass.fn_logger_info("Logged in the application :: " + loginStatus);
			log4jclass.fn_logger_info("User successfully navigated to the checkout page.");
			log4jclass.fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

			return new CheckOutPage(driver);
		}

		else if (!prodInCart) {
			Object tempObj = pdp.click_BuyNow(false);
			Assert.assertTrue(tempObj instanceof CheckOutPage);
			return (CheckOutPage) tempObj;
		}
		return null;

	}

	public HashMap<String, Integer> commonCheckOutSteps(String baseURL, boolean bol, String userEmail,
			String userPassword, String buyKeyIndentifier) throws Exception {

		hp = new HomePage(driver, baseURL);

		SearchPage sp = hp.clickSearchBar();
		SRPPage srppage = sp.enter_SearchKeyword("bags");

		obj_BuyFlow = new BuyFlow(driver);
		obj_BuyFlow.selectProd();
		
		if(driver.getCurrentUrl().contains("#productQuickview"))
			WaitUtil.selAndJSClick(driver,obj_BuyFlow.getBtnBuyNow(),5);

		pdp = new PdpPage(driver);
		String prodTitleOnPDP = pdp.getTxtProductTitle();
		String prodPriceOnPDP = pdp.getTxtProductPrice().replaceAll(",", "");
		String prodSPBeforeDisc = pdp.getprodSPBeforeDisc();

		log4jclass.fn_logger_info("Product title on PDP :: " + prodTitleOnPDP);
		log4jclass.fn_logger_info("Product price on PDP :: " + prodPriceOnPDP);
		log4jclass.fn_logger_info("Product SP before discount on PDP :: " + prodSPBeforeDisc);

		HashMap<String, Integer> map = new HashMap<String, Integer>();
		map.put(prodTitleOnPDP, 1);
		map.put("prodPriceOnPDP2", Integer.parseInt(prodPriceOnPDP.replaceAll("[^0-9]","")));
		map.put("prodSPBeforeDisc2", Integer.parseInt(prodSPBeforeDisc.replaceAll("[^0-9]","")));
		map.put("totalSavingAmnt", (Integer.parseInt(prodSPBeforeDisc.replaceAll("[^0-9]","")) - Integer.parseInt(prodPriceOnPDP.replaceAll("[^0-9]",""))));

		boolean prodInCart = pdp.clickAddToCart(true, buyKeyIndentifier);
		log4jclass.fn_logger_info("Product successfully added to the cart.:::"+prodInCart);

		if (prodInCart) {
			pdp.goToCart(true, "Add To Cart");
			obj_cartPage = new CartPage(driver);

//			WaitUtil.selAndJSClick(driver, obj_cartPage.getShowDeailsSignText(), 10);

			try {
				obj_cartPage.getShowDeailsSignText().click();
				log4jclass.fn_logger_info("Delivery charges are applicable on selected product.");
			} catch (NoSuchElementException e) {
				log4jclass.fn_logger_info("Delivery charges are not applicable on selected product.");
			}

			String prodTitleOnCartPage = obj_cartPage.getProdName().getText();
			String prodPriceOnCartPage = obj_cartPage.getUnitProdPrice().getText().replaceAll("Rs.", "");

			log4jclass.fn_logger_info("Product title in cart :: " + prodTitleOnCartPage);
			log4jclass.fn_logger_info("Product price in cart :: " + prodPriceOnCartPage);

			WaitUtil.selAndJSClick(driver, obj_cartPage.getSelectPaymentOption(), 5);

			boolean loginStatus = obj_BuyFlow.loginAtBuyflow(userEmail, userPassword);
			log4jclass.fn_logger_info("Logged in the application :: " + loginStatus);
		}

		else if (!prodInCart) {
			pdp.click_BuyNow(false);

			System.out.println("Cookies >>>>> " + driver.manage().getCookies());

//			boolean loginStatus = obj_BuyFlow.loginAtBuyflow(userEmail , userPassword);
//			fn_logger_info("Logged in the application :: "+ loginStatus);
//			fn_logger_info("Product added via Buy Now. Successfully navigated to cart page" );
		}

		return map;
	}

	public HashMap<String, Integer> FORCEPlaceOrder(String baseURL, boolean bol, String userEmail, String userPassword)
			throws Exception {
		hp = new HomePage(driver, baseURL);

		SearchPage sp = hp.clickSearchBar();
		SRPPage srppage = sp.enter_SearchKeyword("toys");

		Assert.assertTrue(FORCESelectFirstProd());

		pdp = new PdpPage(driver);
		String prodTitleOnPDP = pdp.getTxtProductTitle();
		String prodPriceOnPDP = pdp.getTxtProductPrice().replaceAll(",", "");
		String prodSPBeforeDisc = pdp.getprodSPBeforeDisc();

		log4jclass.fn_logger_info("Product title on PDP :: " + prodTitleOnPDP);
		log4jclass.fn_logger_info("Product price on PDP :: " + prodPriceOnPDP);
		log4jclass.fn_logger_info("Product SP before discount on PDP :: " + prodSPBeforeDisc);

		HashMap<String, Integer> map = new HashMap<String, Integer>();
		map.put(prodTitleOnPDP, 1);
		map.put("prodPriceOnPDP2", Integer.parseInt(prodPriceOnPDP));
		map.put("prodSPBeforeDisc2", Integer.parseInt(prodSPBeforeDisc));
		map.put("totalSavingAmnt", (Integer.parseInt(prodSPBeforeDisc) - Integer.parseInt(prodPriceOnPDP)));

		if (bol) {
			pdp.click_BuyNow(true);
		}

		return map;
	}
	
	public WebElement getBtnBuyNow() {
		return btnBuyNow;
	}
}
