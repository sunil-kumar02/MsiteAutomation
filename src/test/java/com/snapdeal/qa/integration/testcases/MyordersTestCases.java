package com.snapdeal.qa.integration.testcases;

import org.testng.annotations.Test;
import org.testng.Assert;

import static org.testng.Assert.assertTrue;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.BeforeClass;

import com.snapdeal.qa.integration.pages.C2PPage;
import com.snapdeal.qa.integration.pages.HomePage;
import com.snapdeal.qa.integration.pages.LoginPage;
import com.snapdeal.qa.integration.pages.MyAccountPage;
import com.snapdeal.qa.integration.pages.MyOrdersPage;
import com.snapdeal.qa.integration.utils.GetTCDetails;
import com.snapdeal.qa.integration.utils.JavaCoreCall;
import com.snapdeal.qa.integration.utils.WaitUtil;
import com.tdm.createOrders.PostOrderActivity;

public class MyordersTestCases extends BaseTest {

	HomePage hp;
	WebDriver driver1 = null;
	MyOrdersPage op = null;
	LoginPage lp = null;
	MyAccountPage myAccountPage = null;
	C2PPage c2p=null;
	
	
	/**
	 * @author kumar.ankush Basically used to pass current test class name in
	 *         Beforemethod of BaseTest or in configuration
	 */
	@BeforeClass
	public void abc() {
		GetTCDetails.setCurrentClassName2(this.getClass().getSimpleName());
	}

	@Test(enabled = false, description = "Need to update test case description.", priority = 0)
	public void mocheckMyOrders() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		hp = new HomePage(myThreaddriver.get(), baseURL);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		LoginPage login = null;
		Object obj = hp.clickMyAccount();
		if (obj instanceof LoginPage) {
			login = (LoginPage) obj;
			MyAccountPage myAccountPage = login.loginUsingEmailAndPassword(myThreaddriver.get(), "akki4668@gmail.com", "snap@123", false);
			op = myAccountPage.clickMyorders();
			myThreaddriver.get().navigate().refresh();
			Assert.assertTrue(op.checkOrders());
		} else {
			System.out.println("object not instance of login type");
			Assert.assertTrue(false);
		}
	}

	@Test(enabled = false, description = "Need to update test case description.", priority = 1)
	public void srpButtonExists() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		hp = new HomePage(myThreaddriver.get(), baseURL);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		LoginPage login = null;

		Object obj = hp.clickMyAccount();
		if (obj instanceof LoginPage) {
			login = (LoginPage) obj;
			MyAccountPage myAccountPage = login.loginUsingEmailAndPassword(myThreaddriver.get(),
					"akki4668@gmail.com", "snap@123", false);
			op = myAccountPage.clickMyorders();
			myThreaddriver.get().navigate().refresh();
			Assert.assertTrue(op.checkSubOrders());
		} else {
			System.out.println("object not instance of login type");
			Assert.assertTrue(false);
		}
	}

	/**
	 * @puneet.kapoor Below case is environment specific (i.e STAGE) for POST ORDER
	 *                ACTIVITIES
	 * @throws Exception
	 */
	@Test(enabled = true, description = "Validate orders on my orders page by comparing api and UI output", priority = 2)
	public void moOrderOnMyOrderPage() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		hp = new HomePage(myThreaddriver.get(), baseURL);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		LoginPage login = null;
		Object obj = hp.clickMyAccount();

		login = (LoginPage) obj;
		MyAccountPage myAccountPage = login.loginUsingEmailAndPassword(myThreaddriver.get(),
				"anurag.kumar@snapdeal.com", "snap@123", false);
		op = myAccountPage.clickMyorders();
		myThreaddriver.get().navigate().refresh();

		List<WebElement> totalOrder = op.getDiv_Order();

		HashMap<String, HashMap<String, String>> UI_userFirst3OrderDetail = new HashMap<String, HashMap<String, String>>();

		for (int i = 0; i < op.getDiv_Order().size(); i++) {
			HashMap<String, String> userSingleOrderDetail = op.verifyMandatoryFieldsOnUI(totalOrder.get(i));
			//UI_userFirst3OrderDetail.put(userSingleOrderDetail.get("status").toString(), userSingleOrderDetail);
			UI_userFirst3OrderDetail.put("Order Detail".toString(), userSingleOrderDetail);
		}

		HashMap<String, String> api_ResponseBody = op.apiMyOrdersV2("myorders?");
		Assert.assertTrue((api_ResponseBody.get("RESPONSE CODE")).toString().equals("200"));

		HashMap<String, HashMap<String, String>> API_userFirst3OrderDetails = op
				.fetchOrderDetailsAPI(api_ResponseBody.get("RESPONSE BODY").toString());

		fn_logger_info("Last 3 Order Details on UI response :: " + UI_userFirst3OrderDetail);
		fn_logger_info("Last 3 Order Details in API response ::" + API_userFirst3OrderDetails);

		Assert.assertTrue(UI_userFirst3OrderDetail.equals(API_userFirst3OrderDetails));
	}

	/**
	 * @puneet.kapoor Below case is environment specific (i.e STAGE) for POST ORDER
	 *                ACTIVITIES
	 * @throws Exception
	 */
	@Test(enabled = true, description = "Validate Post Ship Cancellation", priority = 3)
	public void moPostShipCancellation() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		GetTCDetails.setReportSubject("Msite Order Cancellation ");

		PostOrderActivity obj_PostOrderActivity = new PostOrderActivity();

		// This will create order and will return order code along with its respective
		// sub-order id
		HashMap<String, String> orderDetailsMap = obj_PostOrderActivity.createOrder("cc", "SDL568968184", "00ee8f",
				"anamika.taneja@snapdeal.com", "QA TestUser", "110020", "pg", "ICIB");
		fn_logger_info("Order successfully placed and order details :: " + orderDetailsMap);

		// This will verify all the order codes
		for (String orderCode : orderDetailsMap.keySet()) {
			// Assert.assertEquals(obj_PostOrderActivity.verifyOrder(orderCode),"Order
			// verified successfully!");
			fn_logger_info("Order successfully verified.");

			Assert.assertEquals(obj_PostOrderActivity.stateChangeFromCTDtoMFG(orderDetailsMap.get(orderCode)),
					"successfully MANIFESTED (MFG)");
			fn_logger_info("Order stated successfully changed from Created to Manifested(CTD to MFG)");

			obj_PostOrderActivity.stateChangeFromMFGtoSHP(orderDetailsMap.get(orderCode));
			fn_logger_info("Order stated successfully changed from Manifested to Shipped(MFG to SHP)");

		}

		hp = new HomePage(myThreaddriver.get(), baseURL);
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		GetTCDetails.setsystemDetails(JavaCoreCall.sytemDetails(myThreaddriver.get(), baseURL));

		LoginPage login = null;
		Object obj = hp.clickMyAccount();
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		login = (LoginPage) obj;
		MyAccountPage myAccountPage = login.loginUsingEmailAndPassword(myThreaddriver.get(),
				"anamika.taneja@snapdeal.com", "testing123", true);
		op = myAccountPage.clickMyorders();
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		op = new MyOrdersPage(myThreaddriver.get());
		WaitUtil.selAndJSClick(myThreaddriver.get(), op.getSuborderDiv().get(0), 20);
		op.getActionButton().click();

		op.getCancelPopupButton().click();
		fn_logger_info("Cancellaiton process initiated");

		op.getOkayPopupButton().click();
		op.getIssueCategories().click();
		Select resonToCancel = new Select(myThreaddriver.get().findElement(By.id("reason")));
		resonToCancel.selectByIndex(1);
		op.getBtn_confirmCancellation().click();
		Assert.assertTrue(op.cancellationConfirmed().isDisplayed());
		fn_logger_info("Order successfully cancelled");

	}

	/**
	 * @kriti.sharma Below case is environment specific (i.e STAGE) for POST ORDER
	 *               ACTIVITIES
	 * @throws Exception
	 */
	@Test(enabled = true, description = "Validate Pre-Ship Order Cancellation.Also this test case will only work on stage environment.", priority = 4)
	public void moPreShipCancellation() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		PostOrderActivity obj_PostOrderActivity = new PostOrderActivity();

		// This will create order and will return order code along with its respective
		// sub-order id
		HashMap<String, String> orderDetailsMap = obj_PostOrderActivity.createOrder("cod", "SDL358599789", "0cac8d",
				"anamika.taneja@snapdeal.com", "QA TestUser", "110020", "cod", "cc");
		fn_logger_info("Order successfully placed and order details :: " + orderDetailsMap);

		// This will verify all the order codes
		for (String orderCode : orderDetailsMap.keySet()) {
			Assert.assertEquals(obj_PostOrderActivity.verifyOrder(orderCode), "Order verified successfully!");
			fn_logger_info("Order successfully verified.");
		}

		hp = new HomePage(myThreaddriver.get(), baseURL);
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		LoginPage login = null;
		Object obj = hp.clickMyAccount();
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		login = (LoginPage) obj;
		MyAccountPage myAccountPage = login.loginUsingEmailAndPassword(myThreaddriver.get(),
				"anamika.taneja@snapdeal.com", "testing123", false);
		op = myAccountPage.clickMyorders();

		op = new MyOrdersPage(myThreaddriver.get());
		WaitUtil.selAndJSClick(myThreaddriver.get(), op.getSuborderDiv().get(0), 20);
		op.getActionButton().click();
		fn_logger_info("Cancellaiton process initiated");

		// op.getCancelPopupButton().click();
		// op.getOkayPopupButton().click();
		op.getIssueCategories().click();
		Select resonToCancel = new Select(myThreaddriver.get().findElement(By.id("reason")));
		resonToCancel.selectByIndex(1);
		op.getBtn_confirmCancellation().click();
		Assert.assertTrue(op.cancellationConfirmed().isDisplayed());
		fn_logger_info("Order successfully cancelled");

	}

	/**
	 * @author kriti.sharma 
	 * Below case is environment specific (i.e STAGE)
	 * @throws Exception
	 */
	@Test(enabled = true, description = "Validate Return Flow from Myorders Page for a delivered order", priority = 5)
	public void moPostDelivered() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		PostOrderActivity obj_PostOrderActivity = new PostOrderActivity();
		HashMap<String, String> orderDetailsMap = obj_PostOrderActivity.createOrder("cc", "SDL358599789", "0cac8d",
				"anamika.taneja@snapdeal.com", "QA TestUser", "110020", "pg", "ICIB");
		fn_logger_info("Order successfully placed and order details :: " + orderDetailsMap);
		// This will verify all the order codes
		for (String orderCode : orderDetailsMap.keySet()) {
			// Assert.assertEquals(obj_PostOrderActivity.verifyOrder(orderCode),"Order
			// verified successfully!");
			fn_logger_info("Order successfully verified.");

			Assert.assertEquals(obj_PostOrderActivity.stateChangeFromCTDtoMFG(orderDetailsMap.get(orderCode)),
					"successfully MANIFESTED (MFG)");
			fn_logger_info("Order stated successfully changed from Created to Manifested(CTD to MFG)");

			obj_PostOrderActivity.stateChangeFromMFGtoSHP(orderDetailsMap.get(orderCode));
			fn_logger_info("Order stated successfully changed from Manifested to Shipped(MFG to SHP)");

			obj_PostOrderActivity.stateChangeFromSHPtoDEL(orderDetailsMap.get(orderCode));
			fn_logger_info("Order stated successfully changed from Shipped to Delivered(SHP to DEL)");

		}

		hp = new HomePage(myThreaddriver.get(), baseURL);
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		// GetTCDetails.setMethodName(methodName);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		LoginPage login = null;
		Object obj = hp.clickMyAccount();

		login = (LoginPage) obj;
		MyAccountPage myAccountPage = login.loginUsingEmailAndPassword(myThreaddriver.get(),
				"anamika.taneja@snapdeal.com", "snapdeal2104", true);
		MyOrdersPage myOrdersPage = myAccountPage.clickMyorders();

		op = new MyOrdersPage(myThreaddriver.get());
		WaitUtil.selAndJSClick(myThreaddriver.get(), op.getSuborderDiv().get(0), 20);
		op.getActionButton().click();
//op.getCancelPopupButton().click();
//op.getOkayPopupButton().click();
		op.getReturnIssueCategories();
		Select oSelect = new Select(myThreaddriver.get().findElement(By.id("primaryReason")));
		System.out.println(oSelect.getOptions().toString());
// oSelect.selectByIndex(3);
		oSelect.selectByValue("75");
		System.out.println("selected value printing " + oSelect.getFirstSelectedOption().getText());

//System.out.println("The Item selected from dropdown:" + );
		op.comments();

//JavascriptExecutor jse = (JavascriptExecutor)driver1;

//jse.executeScript("window.scrollBy(250, 497)");
		Thread.sleep(3000);
		op.clickSubmitReason();

		Thread.sleep(3000);

		op.returnBtnClick();

//JavascriptExecutor jse = (JavascriptExecutor)driver1;

//jse.executeScript("window.scrollBy(250, 497)");

		Thread.sleep(3000);
//bp.scrollPageBottom(driver1);
		op.setProceedbtn();
		op.returnButtonFinal();

	}

	@Test(enabled = true, description = "Validate Replacement Flow from Myorders Page for a delivered order", priority = 6)
	public void moReplacementPostDelivered() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		PostOrderActivity obj_PostOrderActivity = new PostOrderActivity();
		HashMap<String, String> orderDetailsMap = obj_PostOrderActivity.createOrder("cc", "SDL358599789", "0cac8d",
				"anamika.taneja@snapdeal.com", "QA TestUser", "110020", "pg", "ICIB");
		fn_logger_info("Order successfully placed and order details :: " + orderDetailsMap);
		// This will verify all the order codes
		for (String orderCode : orderDetailsMap.keySet()) {
			// Assert.assertEquals(obj_PostOrderActivity.verifyOrder(orderCode), "Order
			// verified successfully!");
			fn_logger_info("Order successfully verified.");

			Assert.assertEquals(obj_PostOrderActivity.stateChangeFromCTDtoMFG(orderDetailsMap.get(orderCode)),
					"successfully MANIFESTED (MFG)");
			fn_logger_info("Order stated successfully changed from Created to Manifested(CTD to MFG)");

			obj_PostOrderActivity.stateChangeFromMFGtoSHP(orderDetailsMap.get(orderCode));
			fn_logger_info("Order stated successfully changed from Manifested to Shipped(MFG to SHP)");

			obj_PostOrderActivity.stateChangeFromSHPtoDEL(orderDetailsMap.get(orderCode));
			fn_logger_info("Order stated successfully changed from Shipped to Delivered(SHP to DEL)");

		}
		hp = new HomePage(myThreaddriver.get(), baseURL);
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		// GetTCDetails.setMethodName(methodName);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		LoginPage login = null;
		Object obj = hp.clickMyAccount();

		login = (LoginPage) obj;
		MyAccountPage myAccountPage = login.loginUsingEmailAndPassword(myThreaddriver.get(),
				"anamika.taneja@snapdeal.com", "snapdeal2104", true);
		MyOrdersPage myOrdersPage = myAccountPage.clickMyorders();

		op = new MyOrdersPage(myThreaddriver.get());
		WaitUtil.selAndJSClick(myThreaddriver.get(), op.getSuborderDiv().get(0), 20);
		op.getActionButton().click();
		op.getReturnIssueCategories();
		Select oSelect = new Select(myThreaddriver.get().findElement(By.id("primaryReason")));
		System.out.println(oSelect.getOptions().toString());
// oSelect.selectByIndex(3);
		oSelect.selectByValue("75");
		System.out.println("selected value printing " + oSelect.getFirstSelectedOption().getText());

//System.out.println("The Item selected from dropdown:" + );
		op.comments();
		Thread.sleep(3000);
		op.clickSubmitReason();
		Thread.sleep(3000);
//bp.scrollPageBottom(driver1);
		op.replaceButtonFinal();
		op.selectColor();
		Select selectColor = new Select(myThreaddriver.get().findElement(By.id("attribute-select-0")));
		selectColor.selectByIndex(1);
		op.selectSize();
		Select selectSize = new Select(myThreaddriver.get().findElement(By.id("attribute-select-1")));
		selectSize.selectByIndex(1);
		op.confirmReplacement();

	}

	/**
	 * @throws Exception
	 * @author kumud.01
	 */
	@Test(enabled = false, description = "Show recommended tab on my order page", priority = 7)
	public void myOrderRecommProdTab() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		lp = new LoginPage(myThreaddriver.get(), baseURL + "myorders");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		myAccountPage = lp.loginUsingEmailAndPassword(myThreaddriver.get(), "anurag.kumar@snapdeal.com", "snap@123",
				false);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		op = new MyOrdersPage(myThreaddriver.get(), false);

		op.myOrderPageTabs();
		fn_logger_info("sucessfully verified my orders tab name and tab fuctionality");

		WaitUtil.selAndJSClick(myThreaddriver.get(), op.getProductsForYouTab(), 5);
		ArrayList<String> li_recommProd = op.recommProdTabs();

		fn_logger_info("Products on My Order Page :: " + li_recommProd);
		WaitUtil.selAndJSClick(myThreaddriver.get(), op.getbckBtnMyOrders(), 5);
		WaitUtil.selAndJSClick(myThreaddriver.get(), op.gethomeFooterOnMyAccntPage(), 5);

		ArrayList<String> li_hpFeedProd = op.homePageFeedProds();
		fn_logger_info("Products on HomePage feed :: " + li_hpFeedProd);

		Assert.assertTrue(li_hpFeedProd.containsAll(li_recommProd));
		fn_logger_info("sucessfully validates the products on home feed and on products for you tab are same ");
	}

	/**
	 * @author puneet.kapoor
	 * @throws Exception
	 */

	@Test(enabled = true, description = "Validate Reset Password Functionality", priority = 7)
	public void moResetPassword() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		LoginPage login = new LoginPage(myThreaddriver.get(), baseURL + "myaccount");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		myAccountPage = login.loginUsingEmailAndPassword(myThreaddriver.get(), "web.blast2@gmail.com", "snap@890",
				false);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		scrollPageBottom(myThreaddriver.get());
        myThreaddriver.get().findElement(By.xpath("//div[@class='myAccountEle']//div[text()='Account Settings']")).click();
		scrollPageToElement(myThreaddriver.get(), myAccountPage.getLnk_resetPassword());
		myAccountPage.getLnk_resetPassword().click();
		myAccountPage.getPwdField().sendKeys("snap@123");
		myAccountPage.getSubmitBtn().click();

		Assert.assertTrue(myAccountPage.getFooterDiv().isDisplayed());
		fn_logger_info("Verified Footer links");

//		TrackNetworkReqResp obj = new TrackNetworkReqResp(myThreaddriver.get());
//		
//		HashMap<String, String> map=new HashMap<String, String>();
//		map = obj.tracking("sendOTP","payload", "POST");
//		System.out.println(map.get("RESPONSE BODY"));
//		
//		Assert.assertTrue(map.get("RESPONSE BODY").contains("72xxxxxx80"));
//		fn_logger_info("Verified Associated mobile number");

		WaitUtil.selAndJSClick(myThreaddriver.get(), myAccountPage.getResendBtn(), 40);
		Assert.assertTrue(myAccountPage.getResendBtn().isDisplayed());
		fn_logger_info("Verified Resend Button");

	}

	/**
	 * @author kumar.ankush
	 * Dated - 10-December-2020 @ 11:37pm
	 * @throws Exception
	 */
	@Test(enabled = false, description = "Validate C2P Functionality ", priority = 5)
	public void moC2P() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());

		myThreaddriver.get().get("https://buyerfront-msitepreprod.stg.snapdeal.com/checkout/c2p?orderCode=68811643&suborderCode=1266530332");
		Assert.assertTrue(WaitUtil.urlToChange(myThreaddriver.get(),4, "signin"));
		
		lp = new LoginPage(myThreaddriver.get());
		lp.stgLoginViaOTP(myThreaddriver.get(),"kumar.ankush@snapdeal.com", "1234");
		
		c2p = new C2PPage(myThreaddriver.get());
		Assert.assertTrue(c2p.staticContent(false));

	}

}
