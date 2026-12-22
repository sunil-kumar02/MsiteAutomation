package com.snapdeal.qa.integration.pages;

import java.util.ArrayList;
import java.util.List;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;

public class RecentlyViewedPage  extends BasePage {

	WebDriver driver;
	String baseURL;

	@FindBy(xpath = "//*[@class='header-container']//*[contains(@class,'backIcon')]")
	private WebElement icon_BackCTA;
	
	@FindBy(xpath = "//*[@class='header-container']//*[contains(@class,'myList')]")
	private WebElement txt_HeaderTitle;
	
	@FindBy(xpath = "//*[@class='header-container']//*[contains(@class,'icon-search')]")
	private WebElement icon_Search;
	
	@FindBy(xpath = "//*[@class='header-container']//*[@class='cart-div ']")
	private WebElement icon_Cart;
	
	@FindBy(xpath = "//*[contains(@class,'rvd_containe')]//a")
	private List<WebElement> li_RecentProducts;
	
	
	public RecentlyViewedPage(WebDriver Driver_ST) 
	{
		this.driver = Driver_ST;
		super.Driver_N = driver;
		PageFactory.initElements(new AjaxElementLocatorFactory(driver, 8), this);
		
		Assert.assertTrue(icon_BackCTA.isDisplayed());
		Assert.assertTrue(icon_BackCTA.isEnabled());
		fn_logger_info("verified recently viewed page :: "+"back cta");

		
		Assert.assertTrue(txt_HeaderTitle.isDisplayed());
		Assert.assertTrue(txt_HeaderTitle.isEnabled());
		fn_logger_info("verified recently viewed page"+" header :: "+txt_HeaderTitle.getText());
		
		Assert.assertTrue(icon_Search.isDisplayed());
		Assert.assertTrue(icon_Search.isEnabled());
		fn_logger_info("verified recently viewed page :: "+"search icon");
		
		Assert.assertTrue(icon_Cart.isDisplayed());
		Assert.assertTrue(icon_Cart.isEnabled());
		fn_logger_info("verified recently viewed page :: "+"cart icon");
	}
	
	
	public ArrayList<String> recentProd() {
		ArrayList<String> li = new ArrayList<String>();
		for(WebElement e : li_RecentProducts) {
			li.add(e.getAttribute("href"));
		}
		return li;
	}
	
}
