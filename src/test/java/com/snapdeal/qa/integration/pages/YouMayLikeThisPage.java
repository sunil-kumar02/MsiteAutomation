package com.snapdeal.qa.integration.pages;


import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;
import org.testng.Assert;

import com.snapdeal.qa.integration.utils.JavaCoreCall;
import com.snapdeal.qa.integration.utils.WaitUtil;


/**
 * @author kumar.ankush
 * Dated : 19-June-2020
 */
public class YouMayLikeThisPage extends BasePage{

	private String pdpPOGID = null;
	private WebDriver driver = null;
	
	@FindBy(id = "widget-main-header")
	private WebElement txt_header;
	
	@FindBy(css = "div.thumbnail>img")
	private List<WebElement> productImg;

	@FindBy(css = "div.pdItemTopContent>div")
	private List<WebElement> productName;	
	
	@FindBy(css = "div.pdOldPrice")
	private List<WebElement> productOldPrice;
	
	@FindBy(css = "div.pdNewPrice")
	private List<WebElement> productNewPrice;	
	
	@FindBy(css = "a.pdItemOuter")
	private List<WebElement> productURL;	
	
	
	


	public YouMayLikeThisPage(WebDriver driver, String key){
		
		this.driver = driver;
		super.Driver_N = driver2;
		pdpPOGID = key;
		PageFactory.initElements(new AjaxElementLocatorFactory(driver, 8), this);
	}
	
	
	/**
	 * @author kumar.ankush
	 */
	public boolean validateDuplicateProd(String keyHead) {

		Assert.assertTrue(getTxt_header().getText().equalsIgnoreCase(keyHead));
		fn_logger_info(JavaCoreCall.pageLoadTime(driver));
		fn_logger_info("verified page header");
		
		Assert.assertTrue(driver.getCurrentUrl().contains(pdpPOGID));
		Assert.assertTrue(driver.getCurrentUrl().contains("relatedfeeds"));
		
		WaitUtil.multiScroll(driver, 10);
		fn_logger_info("total number of products in ML feed after 10 scroll :: "+productImg.size());
		
		for(int i = 0 ; i < productImg.size() ; i++) {

//			Assert.assertTrue(productImg.get(i).isDisplayed());
			Assert.assertTrue(productImg.get(i).isEnabled());
			
//			Assert.assertTrue(productName.get(i).isDisplayed());
			Assert.assertTrue(productName.get(i).isEnabled());
			
//			Assert.assertTrue(productOldPrice.get(i).isDisplayed());
			Assert.assertTrue(productOldPrice.get(i).isEnabled());
			
//			Assert.assertTrue(productNewPrice.get(i).isDisplayed());
			Assert.assertTrue(productNewPrice.get(i).isEnabled());
			
			fn_logger_info("verified product :: "+getProductURL().get(i).getAttribute("href"));
		}		
		
		return true;
	}
	
	
	
	//**********************************Setter and Getters start from here**********************************//
	public WebElement getTxt_header() {
		return txt_header;
	}


	public void setTxt_header(WebElement txt_header) {
		this.txt_header = txt_header;
	}
	
	public List<WebElement> getProductImg() {
		return productImg;
	}


	public void setProductImg(List<WebElement> productImg) {
		this.productImg = productImg;
	}
	
	public List<WebElement> getProductName() {
		return productName;
	}


	public void setProductName(List<WebElement> productName) {
		this.productName = productName;
	}
	
	public List<WebElement> getProductOldPrice() {
		return productOldPrice;
	}


	public void setProductOldPrice(List<WebElement> productOldPrice) {
		this.productOldPrice = productOldPrice;
	}
	
	public List<WebElement> getProductNewPrice() {
		return productNewPrice;
	}


	public void setProductNewPrice(List<WebElement> productNewPrice) {
		this.productNewPrice = productNewPrice;
	}

	
	public List<WebElement> getProductURL() {
		return productURL;
	}


	public void setProductURL(List<WebElement> productURL) {
		this.productURL = productURL;
	}
}
