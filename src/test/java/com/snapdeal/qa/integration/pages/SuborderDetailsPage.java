package com.snapdeal.qa.integration.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;

import java.util.List;


public class SuborderDetailsPage extends BasePage {

	WebDriver driver;

	@FindBy(xpath = "//*[@class='suborderIdValue']")
	WebElement suborderId;

	@FindBy(css ="#orders-shell > div >div > div.suborder-tracking-wrap > div.action-btn-wrap > div > div.actionBtn.list > a")
	WebElement cancelBtn;

	@FindBy(css ="#reason")
	WebElement reasons;

	@FindBy(css ="#reason > option")
	List<WebElement> reasonsList;

	@FindBy(css ="#comment")
	WebElement comments;

	@FindBy(css ="#cancelButton")
	WebElement confirmCancelBtn;

	public SuborderDetailsPage(WebDriver driver) {
		PageFactory.initElements(new AjaxElementLocatorFactory(driver, 8), this);
		this.driver = driver;
		super.Driver_N=driver;
		
	}

	public String getCurrentSuborderID() throws Exception {

		waitForElementToVisible(suborderId);
		String str = "";
		if (suborderId != null)
			str = suborderId.getText();
		return str;
	}

	public void cancelSuborder(){

		try{

			//wait for cancel button to be visible on suborder details page
			try{
				WaitForElementToLoad_Visibility(cancelBtn, driver);
				cancelBtn.click();
			} catch(Exception e){
				fn_logger_info("Exception occurred "+ e.getMessage());
				driver.navigate().refresh();
				cancelBtn.click();
			}

			try{
				WaitForElementToLoad_Clickable(reasons);
				reasons.click();
			}catch(Exception e){
				fn_logger_info("Exception occurred "+ e.getMessage());

			}

			if(!reasonsList.isEmpty()){
				reasonsList.get(2).click();
			}

			comments.sendKeys("testing orders");
			confirmCancelBtn.submit();

		}catch (Exception e){
			fn_logger_info("Exception Occurred: " + e.getMessage());
		}

	}

}
