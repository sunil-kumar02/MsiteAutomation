package com.snapdeal.qa.integration.pages;

import static org.testng.Assert.assertTrue;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;

public class ListingPage extends BasePage {

	WebDriver driver;

	public ListingPage(WebDriver Driver_ST) throws Exception {
		PageFactory.initElements(new AjaxElementLocatorFactory(Driver_ST, 8), this);
		super.Driver_N = Driver_ST;
		driver = Driver_ST;
		
		try {
			waitForElementToVisible(product);
		} catch (Exception e) {
			fn_logger_fail("User should be on Listing page with few pdp results, however it does not seem the case here. Pls refer screenshot.");
			e.printStackTrace();
			driver.quit();
			throw e;
		}
	}

	public ListingPage(WebDriver driver, String url) throws Exception {
		
		PageFactory.initElements(new AjaxElementLocatorFactory(driver, 8), this);
		super.Driver_N = driver;
		try {
			driver.navigate().to("https://m.snapdeal.com/brand/ads/make-up-compact-powder/amp");
		} catch (Exception e) {
			fn_logger_fail("User should be on Listing page with few pdp results, however it does not seem the case here. Pls refer screenshot.");
			e.printStackTrace();
			driver.quit();
			throw e;
		}
	}

@FindAll({@FindBy(css = " div.product-image-container > div.tuple-top-left-nudge >div"),@FindBy(css = "div.plpContainer>div.plItemCon>a")})

	private WebElement product;

	@FindBy(css = "div.plItemCon a")
	private List<WebElement> dgdListOfSearchedProduct;

	@FindBy(xpath = "i.icon-cart_white")
	private WebElement goToCart;

	@FindBy(xpath="//div[@class=\"tb-text primary ad\"]")
	//@FindBy(css = "div.ad")
	private List<WebElement> dgdListOfProductsWithAd;
	
	@FindBy(css = "div.plItemCon a")
	private List<WebElement> listOfProducts;
	
	

	///////////////////////////////////////////////// *******************LOCATORS
	///////////////////////////////////////////////// LOC********************//////////////////////////////////////////////////////////////////////


	public void getBannerProduct() throws Exception {
		waitForElementToVisible(product);
		click_Element(product, "Banner Products");
	}

	public PdpPage selectFirstProduct() throws Exception {
		try {
				WaitForElementsToLoad_Visibility(dgdListOfSearchedProduct);
				PdpPage pdp = clickProduct(dgdListOfSearchedProduct.get(0));
				return pdp;
		} catch (Exception e) {
			throw e;
		}

	}

	private PdpPage clickProduct(WebElement product) throws Exception {

		click_Element(product, "product");
		return new PdpPage(driver);
	}

	public CartPage goToCart() throws Exception {
		// click_Attribute(goToCart, driver);//(goToCart, "go to cart");
		driver.get("https://m.snapdeal.com/openCart");
		return new CartPage(driver);
	}

	public boolean checkIfAdExists() 
	{
		//WaitUtil.sleep(3000);
		try
		{
			WaitForElementsToLoad_Visibility(dgdListOfProductsWithAd);
			for (int i = 0; i < dgdListOfProductsWithAd.size(); i++) 
			{
                   if(dgdListOfProductsWithAd.get(i).getText()==""||dgdListOfProductsWithAd.get(i).getText()==null)
                	   return false;
			}
		} catch (Exception e) {
			return false;
		}
		return true;
	}
	
	public boolean checkListOfProducts() {
		try {
			WaitForElementsToLoad_Visibility(listOfProducts);
			if(listOfProducts.size()<=0)
				return false;
		} catch (Exception e) {
			return false;
		}
		return true;
	}

}
