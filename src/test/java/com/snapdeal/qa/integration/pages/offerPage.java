package com.snapdeal.qa.integration.pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;

public class offerPage extends BasePage {

	WebDriver driver;
	public offerPage(WebDriver Driver_ST) {
		PageFactory.initElements(new AjaxElementLocatorFactory(Driver_ST, 8), this);
		driver=Driver_ST;
		super.Driver_N=driver;
	}

	@FindBy(css = "div.bannerTupple_Wrapper>div>div>a")
	private WebElement bannerOffers;
	
	@FindBy(css = "div>img")
	private List<WebElement> bannerOffers1;
	

	///////////////////////////////////////////////// *******************LOCATORS
	///////////////////////////////////////////////// LOC********************//////////////////////////////////////////////////////////////////////

	
	public void getBannerOffer() throws Exception {
		scrollForElementVisibility(bannerOffers);
		//WaitForElementToLoad_Visibility(bannerOffers);
		click_Element(bannerOffers, "Banner ");
	}
	
	public void getBannerOffer1() throws Exception {
		//scrollPage(driver);
		//WaitForElementsToLoad_Visibility(bannerOffers1);
		scrollForElementVisibility(bannerOffers1.get(14));
		click_Element(bannerOffers1.get(14), "Banner ");
	}

}
