package com.snapdeal.qa.integration.testcases;

import com.snapdeal.qa.integration.pages.HomePage;
import com.snapdeal.qa.integration.pages.LoginPage;
import com.snapdeal.qa.integration.pages.MyWishListPage;
import com.snapdeal.qa.integration.pages.PdpPage;
import com.snapdeal.qa.integration.utils.GetTCDetails;
import com.snapdeal.qa.integration.utils.JavaCoreCall;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;


public class WishlistTestCases extends BaseTest { 

	LoginPage lp;
	PdpPage pdp;
	MyWishListPage wp;
	HomePage hp;
	
	
	
	/**
	 * @author kumar.ankush
	 * Basically used to pass current test class name in Beforemethod  of BaseTest or in configuration
	 */
	@BeforeClass
	public void abc() {
		GetTCDetails.setCurrentClassName2(this.getClass().getSimpleName());
	}
	
	/**
	 * @param o
	 * @throws Exception
	 * @author kumud.01
	 */
	@Test( enabled = false,description="Add/remove product to wishlist verification")
	public void validateWishlist()  throws Exception {
		methodName = new Object() {}.getClass().getEnclosingMethod().getName();		
    	
		GetTCDetails.setMethodName(methodName,this.getClass().getSimpleName());

		hp = new HomePage(myThreaddriver.get());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "9560434732", false);
		scrollPage(myThreaddriver.get());
		pdp = hp.clickHomePageFeedProduct(0);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		
		wp = new  MyWishListPage(myThreaddriver.get());
	    wp.wishlist();
	}

	@Test( enabled = true,description="Add/remove product to wishlist verification")
	public void validateWishlist2()  throws Exception {
		methodName = new Object() {}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName,this.getClass().getSimpleName());

		hp = new HomePage(myThreaddriver.get());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "9560434732", false);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		pdp = new PdpPage(myThreaddriver.get(), "/stealodeal-dark-brown-business-luxury/632287014439");
		wp = new  MyWishListPage(myThreaddriver.get());
		wp.wishlist();
	}

	@Test(enabled = true)
	public void validatewishlist_Testcase() throws Exception{
		methodName = new Object() {}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName,this.getClass().getSimpleName());

		hp = new HomePage(myThreaddriver.get());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "9560434732", false);
		scrollPage(myThreaddriver.get());
		pdp = hp.clickHomePageFeedProduct(0);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		wp = new  MyWishListPage(myThreaddriver.get());
		wp.wishlist();
	}

	@Test(enabled = true)
	public void validatewishlisticonPDP() throws Exception{
		methodName = new Object() {}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName,this.getClass().getSimpleName());

		hp = new HomePage(myThreaddriver.get());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "9560434732", false);
		pdp = new PdpPage(myThreaddriver.get(), "/stealodeal-dark-brown-business-luxury/632287014439");
		fn_logger_info("Verfying Wishlist icon on PDP ");
		WebElement wishkisticon = myThreaddriver.get().findElement(By.xpath("//*[@id='wishlistpdp']"));
		Assert.assertTrue(wishkisticon.isDisplayed());
		fn_logger_info("wishlist icon is displayed");
		Assert.assertTrue(wishkisticon.isEnabled());
		fn_logger_info("wishlist icon is enabled to click");
	}

	/**
	 * @param o
	 * @throws Exception
	 * @author kumud.01
	 * Updated by : kumar.ankush | Dated : 21-July-2020
	 */
	@Test( enabled = false,description="Add/remove product to wishlist verification")
	public void validateWishlistApi()  throws Exception {
		methodName = new Object() {}.getClass().getEnclosingMethod().getName();		
    	GetTCDetails.setMethodName(methodName,this.getClass().getSimpleName());

		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "9560434732", false);
		hp = new HomePage(myThreaddriver.get());
		pdp = hp.clickHomePageFeedProduct(0);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

//		String pdpUrl = myThreaddriver.get().getCurrentUrl();
		fn_logger_info(myThreaddriver.get().getCurrentUrl());
		//myThreaddriver.get().findElement(By.xpath("//a[@class='view-detail-cta']")).click();
		String pdpUrl = myThreaddriver.get().getCurrentUrl();
		wp = new  MyWishListPage(myThreaddriver.get());
		Assert.assertTrue(wp.addToWishList(pdpUrl));
		Assert.assertTrue(wp.removeFromWishlistApi(pdpUrl));
	}

}
