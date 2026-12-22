package com.snapdeal.qa.integration.pages;

import java.util.HashMap;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;

import com.snapdeal.qa.integration.utils.TrackNetworkReqResp;

import junit.framework.Assert;

public class ThankyouPage extends BasePage {

	WebDriver driver;
	
	@FindBy(xpath = "//div[@class='order-details-container']")
	private WebElement divTyOrderTrustpay;
	
	
	
	@FindBy(xpath = "//div[@class='order-text']")
	private WebElement divTyOrderDetails;

	@FindBy(xpath="//div[@class='timeline-section ']")
	private WebElement divTimeline;
	
	@FindBy(xpath="//div[@class='mdt-total-paid blk']")
	private WebElement divAmount;
	
	@FindBy(xpath="//div[@class='ceeWidget']")
	private WebElement divTyFeed;

	@FindBy(xpath="//div[@class='button-section mb-10 col-24']")
	private WebElement btnMyOrders;
	
	@FindBy(xpath="//article[@class='cust-info mt10 mdt-card clearfix']")
	private WebElement addressTuple;
	
	@FindBy(xpath="//article[@class='cust-info mt10 mdt-card']")
	private WebElement infoTuple;
	
	@FindBy(xpath="//div[@class='order-details-div pad-10']")
	private WebElement btnOrderDetails;
	
	@FindBy(xpath="//div[@class='footer test ']")
	private WebElement divFooter;
	
	
	
	
	
	
	public ThankyouPage(WebDriver driver) {
		this.driver = driver2;
		super.Driver_N = driver;
		PageFactory.initElements(new AjaxElementLocatorFactory(driver, 8), this);
	}
	
	
	
	public ThankyouPage validatePurchaseComplete(WebDriver driver) throws Exception
	{
			
			TrackNetworkReqResp obj = new TrackNetworkReqResp(driver);
			HashMap<String, String> map = obj.tracking("purchaseMobileComplete", null, "GET");
			
			Assert.assertTrue(map.get("RESPONSE CODE").equalsIgnoreCase("200"));
			//Assert.assertTrue(map.get("RESPONSE BODY").contains("A Snapdeal account with this email/mobile number already exists"));
			
//			ArrayList<String> li = new GetJKeyValueJSON().GetJKeyValueJSON2(map.get("RESPONSE BODY"),"message");
//			Assert.assertTrue(map.get("RESPONSE BOBY").contains("Login is successful"));
			
			fn_logger_info("Purchase complete API Response :: "+map.get("RESPONSE BODY"));
			return new ThankyouPage(driver);
			

	
	}


	public WebElement getDivTyOrderDetails() {
		return divTyOrderDetails;
	}

	
	public WebElement getDivTyOrderTrustpay() {
		return divTyOrderTrustpay;
	}
	
	public WebElement getdivTimeline() {
		return divTimeline;
	}
	public WebElement getdivAmount() {
		return divAmount;
	}
	public WebElement getdivTyFeed() {
		return divTyFeed;
	}
	public WebElement getbtnMyOrders() {
		return btnMyOrders;
	}
	public WebElement getaddressTuple() {
		return addressTuple;
	}
	public WebElement getinfoTuple() {
		return infoTuple;
	}
	public WebElement getbtnOrderDetails() {
		return btnOrderDetails;
	}
	public WebElement getdivFooter() {
		return divFooter;
	}


}
