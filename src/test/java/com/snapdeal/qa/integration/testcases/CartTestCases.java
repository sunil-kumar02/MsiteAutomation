package com.snapdeal.qa.integration.testcases;

import static org.testng.Assert.assertTrue;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.snapdeal.qa.integration.pages.CartPage;
import com.snapdeal.qa.integration.pages.HomePage;
import com.snapdeal.qa.integration.pages.LoginPage;
import com.snapdeal.qa.integration.pages.PdpPage;
import com.snapdeal.qa.integration.utils.GetTCDetails;
import com.snapdeal.qa.integration.utils.JavaCoreCall;
import com.snapdeal.qa.integration.utils.WaitUtil;

public class CartTestCases extends BaseTest {

	String thread = null;
	HomePage hp;
	WebDriver driver1 = null;
	PdpPage pdp;
	CartPage cartPage;
	LoginPage lp;

	/**
	 * @author kumar.ankush Basically used to pass current test class name in
	 *         Beforemethod of BaseTest or in configuration
	 */
	@BeforeClass
	public void abc() {
		GetTCDetails.setCurrentClassName2(this.getClass().getSimpleName());
	}

	/**
	 * @param o
	 * @throws Exception
	 * 
	 */
	@Test(enabled = false, description = "Add product in cart. Then increase & decrease the quantity.", priority = 0)
	public void crtCheckCartItemCoutIncreasedOrDecreased() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);

		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "akki4668@gmail.com", "snap@123", false);

		hp = new HomePage(myThreaddriver.get(), baseURL);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		WaitUtil.consolError(myThreaddriver.get());
		pdp = new PdpPage(myThreaddriver.get(), "/stickerskart-shree-ganesha-pvc-wall/653274256756");
		CartPage.makeCartEmptyViaAPi(myThreaddriver.get(), "akki4668@gmail.com");
		WaitUtil.selAndJSClick(myThreaddriver.get(), pdp.getBtn_buyNow(), 3);
		Thread.sleep(4000);
		//WaitUtil.selAndJSClick(myThreaddriver.get(), pdp.getGotoCart_button(), 8);
		WaitUtil.consolError(myThreaddriver.get());

		cartPage = new CartPage(myThreaddriver.get());
		WaitUtil.consolError(myThreaddriver.get());
		assertTrue(cartPage.checkIncreaseOrDecreasedItemCountCart());
	}

	@Test(enabled = false, description = " Break up amount verification.", priority = 1)
	public void crtBreakUpAmountVerification() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "shreya.kapoor@snapdeal.com", "snap@123", false);

		hp = new HomePage(myThreaddriver.get(), baseURL);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		PdpPage pdp;
		pdp = hp.clickFeed(2);
		if (pdp != null) {
			pdp.attributeSelection();
		}
		WaitUtil.selAndJSClick(myThreaddriver.get(), pdp.getBtn_buyNow(), 3);

		myThreaddriver.get().get(baseURL + "openCart");
		CartPage cartPage = new CartPage(myThreaddriver.get());
		assertTrue(cartPage.breakUpAmountVerification());
	}

	/**
	 * @author kumar.ankush
	 * @param o
	 * @throws Exception
	 * 
	 */
	@Test(enabled = false, description = "Verify Cart to PDP and force vendor", priority = 3)
	public void crtCartToPDP() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		pdp = new PdpPage(myThreaddriver.get(), "/anand-handloom-leather-tan-casual/657240765512");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		WaitUtil.selAndJSClick(myThreaddriver.get(), pdp.getAddtoCart_button(), 3);
		fn_logger_info("Successfully clicked on Add to Cart button");

		Assert.assertTrue(pdp.insertCartApiCheck(myThreaddriver.get()));
		WaitUtil.selAndJSClick(myThreaddriver.get(), pdp.getGotoCart_button(), 8);

		cartPage = new CartPage(myThreaddriver.get());
		Assert.assertTrue(cartPage instanceof CartPage);

		List<WebElement> li_CartProd = cartPage.getListOfItemsInCart();
		Assert.assertTrue(cartPage.selectProductFromCart(li_CartProd, 0));
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

	}

	/**
	 * @param o
	 * @throws Exception
	 * @author kumud.01 Updated By: kumar.ankush | Dated : 08-May-2020
	 */
	@Test(enabled = true, description = "verify cart header , SD logo ")
	public void crtHeader() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "8005587158", false);
		pdp = new PdpPage(myThreaddriver.get(), "/stealodeal-dark-brown-business-luxury/632287014439");
		//cartPage = new CartPage(myThreaddriver.get());
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		fn_logger_info("successfully landed on PDP");

		// Make Cart Empty Utility called
//		CartPage.makeCartEmptyViaAPi(myThreaddriver.get(), "shreya.kapoor@snapdeal.com");
//		Assert.assertTrue(pdp.insertCartApiCheck(myThreaddriver.get()));

		cartPage = pdp.click_Add2Cart(true);
		Assert.assertTrue(cartPage instanceof CartPage);
		Assert.assertTrue(cartPage.cartHeader());
	}

	/**
	 * @param o
	 * @throws Exception
	 * @author kumud.01 update by vinay.pawar 24/11/2020
	 */
	@Test(enabled = true, description = "Add/Remove products from cart ")
	public void crtAddRemove() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "8005587158", false);
//		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "web.blast2@gmail.com", "snap@890", false);

		pdp = new PdpPage(myThreaddriver.get(), "/stealodeal-dark-brown-business-luxury/632287014439");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		fn_logger_info("successfully landed on PDP");

		// Make Cart Empty Utility called
	//	CartPage.makeCartEmptyViaAPi(myThreaddriver.get(), "shreya.kapoor@snapdeal.com");
WaitUtil.explicitWaitByVisibilityOfElement(myThreaddriver.get(),3,pdp.getBtn_buyNow());
		//cartPage = pdp.click_Add2Cart(true);
		//cartPage = pdp.getBtn_buyNow().click();
		//pdp.getBtn_buyNow().click();
		//myThreaddriver.get().navigate().to("https://m.snapdeal.com/openCart");
		// The PDP has no Add to Cart button now: Buy Now adds the product to the cart once checkout has loaded,
		// so wait for checkout before opening the cart, otherwise the cart is still empty and there is nothing to remove
		pdp.iconBuyNowFOrBuyFlow();
		WaitUtil.urlToChange(myThreaddriver.get(), 10, "checkout");
		cartPage = new CartPage(myThreaddriver.get());
		//Assert.assertTrue(pdp.insertCartApiCheck(myThreaddriver.get()));
		//Assert.assertTrue(cartPage instanceof CartPage);
		fn_logger_info("your removed item is::"+cartPage.addRemove());

		// Reopen the PDP through the constructor (it waits for the page) instead of navigate().to(..#shortPdp) + an immediate click
		pdp = new PdpPage(myThreaddriver.get(), "/stealodeal-dark-brown-business-luxury/632287014439");
		pdp.iconBuyNowFOrBuyFlow();
		WaitUtil.urlToChange(myThreaddriver.get(), 10, "checkout");
		myThreaddriver.get().navigate().to("https://m.snapdeal.com/openCart");
		Assert.assertTrue(cartPage.addRemove());

		fn_logger_info("Add/Remove for Item has been completed");
	}

	/**
	 * @author vikas.kumar10
	 * @param o
	 * @throws Exception
	 * 
	 *                   GREAT JOB VIKAS, Disabling it
	 */

	@Test(enabled = false, description = "Validation of FMCG product at cart")
	public void crtFmcgProduct() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		String tempDumbVik = "/muuchstac-muuchstac-ocean-blue-face/661870790912";

		pdp = new PdpPage(myThreaddriver.get(), tempDumbVik);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		WaitUtil.selAndJSClick(myThreaddriver.get(), pdp.getAddtoCart_button(), 3);
		fn_logger_info("Successfully clicked on Add to Cart button");

		cartPage = pdp.goToCart();
		Assert.assertTrue(cartPage.fmcgProductCheck(tempDumbVik.split("/")[2]));

	}

	/*
	 * @author kumar.ankush
	 * 
	 * Test case in progress for 23-Dec-2020 Sprint
	 */
	@Test(enabled = false, description = "Mark product to wishlist")
	public void crtVerifyCartData() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "akki4668@gmail.com", "snap@123", false);

		hp = new HomePage(myThreaddriver.get());
	try {	WaitUtil.selAndJSClick(myThreaddriver.get(), hp.getCartIcon(), 4);}
	catch(Exception E) {
		myThreaddriver.get().get("https://m.snapdeal.com/openCart");
	}
		Assert.assertTrue(WaitUtil.urlToChange(myThreaddriver.get(), 3, "openCart"));

		cartPage = new CartPage(myThreaddriver.get());
		int cartSize = cartPage.getListOfItemsInCart().size();

		if (cartSize > 0) {
			HashMap<String, ArrayList<String>> cartProdDetails = cartPage.getUICartData();
			Assert.assertTrue(cartPage.verifyCartData(cartProdDetails));
		}
	}

	@FindBy(xpath = "//*[@data-btntext='Add to Cart']")
	WebElement addtocart;

	@FindBy(xpath = "//*[@class='hdr-icon cart']")
	WebElement carticon;

	@FindBy(xpath = "//*[@class='product-name ']")
	WebElement carticonname;

	@FindBy(xpath = "//*[@class='product-title_name ']")
	WebElement productname;


	@Test(enabled = false  ,description = "Adding item in a cart")
	public void addingintem() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "abhishek.verma05@snapdeal.com", "snap@123", false);
		pdp = new PdpPage(myThreaddriver.get(), "/stealodeal-dark-brown-business-luxury/632287014439");
//		pdp.iconBuyNowFOrBuyFlow();
		Thread.sleep(2000);

		fn_logger_info("Adding item in a cart");
		addtocart.click();
		Thread.sleep(3000);
		carticon.click();
		String s2 = carticonname.getText();
//		prdname.equals(carticonname);
		fn_logger_info("Product added sucessfully");
	}

	//inc quantity
	@Test(enabled = true, description = "Increase quantity")
	public void increasing_Quantity() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "8005587158", false);
		cartPage = new CartPage(myThreaddriver.get());
		cartPage.addItemToCart();
		Assert.assertTrue(cartPage.incQty());

	}

	//dec quantity
	@Test(enabled = true, description = "decrease quantity")
	public void decreasing_Quantity() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "8005587158", false);

		cartPage = new CartPage(myThreaddriver.get());

		cartPage.addItemToCart();
//     cartPage.changeQty();
		Assert.assertTrue(cartPage.decQty());

	}

	//price summary
	@Test(enabled = true, description = " validate price summary")
	public void price_summary () throws Exception{
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "8005587158", false);
		cartPage = new CartPage(myThreaddriver.get());
		cartPage.addItemToCart();
		Assert.assertTrue(cartPage.pricesummary());
	}

	//product name
	@Test(enabled = true, description = " validate product name")
	public void productsection() throws Exception{
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "8005587158", false);
		cartPage = new CartPage(myThreaddriver.get());

		cartPage.addItemToCart();
		Assert.assertTrue(cartPage.product_name());
	}

	//attributes
	@Test(enabled = true, description = " validate attributes")
	public void attributes_Cart() throws Exception{
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "8005587158", false);
		cartPage = new CartPage(myThreaddriver.get());
		cartPage.addItemToCart();
		Assert.assertTrue(cartPage.attributes());
	}

	//price
	@Test(enabled = true, description = " validate price")
	public void price() throws Exception{
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "8005587158", false);
		cartPage = new CartPage(myThreaddriver.get());
		cartPage.addItemToCart();
		Assert.assertTrue(cartPage.final_price());
	}

	@Test(enabled = true, description = "Verifying cart to checkout")
	public void cartcheckout() throws Exception{
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "8005587158", false);
		cartPage = new CartPage(myThreaddriver.get());

		cartPage.addItemToCart();

		//cartPage = new CartPage(myThreaddriver.get());





//		Assert.assertTrue(cartPage.final_price());
		fn_logger_info("Clicking on buynow btn on cart ");
		//myThreaddriver.get().findElement(By.xpath("//*[@class='mainText']")).click();
		myThreaddriver.get().findElement(By.xpath("//*[@class='large-btn cart-proceed']")).click();

		fn_logger_info("Landed on checkout");
	}

	//  non selective cart flow
	@Test(enabled = true, description = "Verifying Item Price on cart ")
	public void cartprice() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "8005587158", false);
		cartPage = new CartPage(myThreaddriver.get());
		cartPage.addItemToCart();
		Assert.assertTrue(cartPage.CartItemprice());
	}

}

//  non selective cart flow



