package com.snapdeal.qa.integration.pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;

public class DODPage extends BasePage {

	WebDriver driver;

	@FindBy(css = "div.in-house-main__header-banner>picture>img")
	private WebElement imgHeaderBanner;

	@FindBy(css = "div.bg--gradient-orange-to-red>h3")
	private WebElement txtSuperDeals;

	@FindBy(css = "div.bg--gradient-green-to-blue>h3")
	private WebElement txtDealOfTheDay;

	//@FindBy(css = "div.container--rel li")
	
	@FindBy(css = "div.container--rel li>div>a")
	private List<WebElement> listOfSuperDealsOffer;

	@FindBy(css = "div.infinite-content__container li>a")
	private List<WebElement> listOfDealsOfTheDayOffer;

	public DODPage(WebDriver Driver_ST) {
		this.driver = Driver_ST;
		PageFactory.initElements(new AjaxElementLocatorFactory(Driver_ST, 8), this);
		super.Driver_N = driver;
		longWaitForLoad(driver, txtDealOfTheDay,8 );

	}

	public boolean checkMainHeaderBanner() {

		try {
			waitForElementToVisible(imgHeaderBanner);
			if (!imgHeaderBanner.isDisplayed())
				return false;
		} catch (Exception e) {
			fn_logger_info("checkMainHeaderBanner:" + e.getMessage());
			return false;
		}
		return true;
	}

	public boolean checkSuperDealsHeader() {
		try {
			waitForElementToVisible(txtSuperDeals);
			if (!txtSuperDeals.isDisplayed())
				return false;
		} catch (Exception e) {
			fn_logger_info("checkSuperDealsHeader:" + e.getMessage());
			return false;
		}
		return true;
	}

	public boolean checkDealsOfTheDayHeader() {
		try {
			waitForElementToVisible(txtDealOfTheDay);
			if (!txtDealOfTheDay.isDisplayed())
				return false;
		} catch (Exception e) {
			fn_logger_info("checkDealsOfTheDayHeader: " + e.getMessage());
			return false;
		}
		return true;
	}


	public boolean superDealsExist() {
		try {
			poolingWaitForEltList(driver,listOfSuperDealsOffer,4 );
			
		if (listOfSuperDealsOffer.size() < 1)
				return false;
			
             String offerLink=listOfSuperDealsOffer.get(0).getAttribute("href");
             driver.get(offerLink);
			
			if(Driver_N.getCurrentUrl().contains("deal-of-the-day"))
				return false;
			
		} catch (Exception e) {
			fn_logger_info("checkSuperDealsOfferCount:" + e.getMessage());
			return false;
		}

		return true;
	}

	public boolean normalDealsExist() {
		int initialcount = 15;
		try {
			poolingWaitForEltList(driver,listOfDealsOfTheDayOffer,4);
			int size=LoadOffersOnDODPage(initialcount);
			if (listOfDealsOfTheDayOffer.size() < size)
				return false;
			
			 String offerLink=listOfDealsOfTheDayOffer.get(0).getAttribute("href");
             driver.get(offerLink);
			
			if(Driver_N.getCurrentUrl().contains("deal-of-the-day"))
				return false;
			
			
		} catch (Exception e) {
			fn_logger_info("checkDealsOfTheDayOfferCount:" + e.getMessage());
			return false;
		}
		return true;
	}
	
	public int LoadOffersOnDODPage(int initialCount) {
		
		int size = 0;
		try {
			do {
				scrollPage(driver);
				WaitForElementsToLoad_Visibility(listOfDealsOfTheDayOffer);
				size = listOfDealsOfTheDayOffer.size();
			} while (size <= initialCount);
			
		} catch (Exception e) {
			
			fn_logger_info("LoadOffersOnDODPage:" + e.getMessage());
		}
		
		return size;
	}
}
