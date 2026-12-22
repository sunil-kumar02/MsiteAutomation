package com.snapdeal.qa.integration.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;

public class CategoryListPage extends BasePage {

	
	WebDriver driver;

	@FindBy(css = "div.plpContainer>div.plItemCon>a")
	private WebElement product;
	
	public CategoryListPage(WebDriver Driver_ST)  {
		PageFactory.initElements(new AjaxElementLocatorFactory(Driver_ST, 8), this);
		super.Driver_N = Driver_ST;
		driver = Driver_ST;
		
		try {
			waitForElementToVisible(product);
		} catch (Exception e) {
			fn_logger_fail("User should be on Listing page with few pdp results, however it does not seem the case here. Pls refer screenshot.");
			e.printStackTrace();
			driver.quit();
		}
	}
	
}
