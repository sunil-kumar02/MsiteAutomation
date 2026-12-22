package com.snapdeal.qa.integration.pages;

import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;

import com.snapdeal.qa.integration.utils.WaitUtil;

public class ExpressCheckoutFrame extends BasePage{

	NewAddressPage obj_newAddressPage = null;
	
	@FindBy(xpath="//*[@class='express-cta']")
	private List<WebElement> changeAddress;
	
	@FindBy(xpath="//*[@class=\"payment-type\"]//parent::div//*[@class=\"express-cta\"]")
	private WebElement btn_changePayMode;
	
	@FindBy(xpath="//*[contains(@class,'address-section ')]//parent::div//*[@class='express-cta']")
	private WebElement btn_changeAddress;
	
	///////////////////////
	@FindBy(xpath = "//*[@class='express-checkout ']//*[contains(@class,'product-desc')]//*[@class='product-name ellip']")
	private WebElement prodName;
	
	@FindBy(xpath="//*[@class=\"express-checkout \"]//*[@class=\"attr-item\"]")
	private WebElement prodQuantity;
	
	@FindBy(xpath="//*[@class=\"express-checkout \"]//*[@class=\"ellip capitalize\"]")
	private WebElement deliveryAddress;
	
	@FindBy(xpath="//*[@class=\"express-checkout \"]//*[@class=\"delivery-date\"]")
	private WebElement deliveryDate;
	
	@FindBy(xpath="//*[@class=\"express-checkout \"]//*[@class=\"payment-type\"]//p[2]")
	private WebElement codCharge;
	
	@FindBy(xpath="//*[@class='express-checkout ']//*[@class='flex total-amount']")
	private WebElement deliveryAndTaxCharge;
	
	
	
	
	
	
	
	 
	
	
	
	
	
	
	
	
	
	
	
	
	
	public ExpressCheckoutFrame(WebDriver Driver_ST) throws Exception {
		this.driver = Driver_ST;
		super.Driver_N = driver;
		PageFactory.initElements(new AjaxElementLocatorFactory(driver, 8), this);
	}
	

	/*
	 * @author vikas.kumar10
	 * updated by: kumar.ankush | dated: 14-May-2020
	 */
	public CheckOutPage expChangePayMode() throws InterruptedException
	{
		try {
				driver.switchTo().frame("checkoutView");
		}catch(Exception e){
			e.fillInStackTrace();
		}
		WaitUtil.selAndJSClick(driver, btn_changePayMode, 5);
		fn_logger_info("Sucessfully clicked on change payment mode");
		return new CheckOutPage(driver);
	}

	/*
	 * @author kumar.ankush 
	 */
	public NewAddressPage expChangeAddress() 
	{
		try {
				driver.switchTo().frame("checkoutView");
		}catch(Exception e){
			e.fillInStackTrace();
		}
		WaitUtil.selAndJSClick(driver, btn_changeAddress, 5);
		fn_logger_info("Sucessfully clicked on change address");
		return new NewAddressPage(driver);
	}
	
	
	/**
	 * @author kumar.ankush
	 * @return
	 */
	public HashMap<String,String> fetchFEExp(){
			try {
				driver.switchTo().frame("checkoutView");
			}catch(Exception e){
				e.fillInStackTrace();
			}
		
		 HashMap<String,String> map = new  HashMap<String,String>();

		 String tempProdName = WaitUtil.explicitWaitByVisibilityOfElement(driver, 3, prodName).getText();
		 map.put("productName",tempProdName);
		 map.put("prodQuantity",WaitUtil.explicitWaitByVisibilityOfElement(driver, 3, prodQuantity).getText());
		 map.put("deliveryAddress",WaitUtil.explicitWaitByVisibilityOfElement(driver, 3, deliveryAddress).getText());
		 map.put("deliveryDate",WaitUtil.explicitWaitByVisibilityOfElement(driver, 3, deliveryDate).getText());
		 map.put("codCharges",WaitUtil.explicitWaitByVisibilityOfElement(driver, 3, codCharge).getText());
		 map.put("deliveryChargeAndTax",WaitUtil.explicitWaitByVisibilityOfElement(driver, 3, deliveryAndTaxCharge).getText());
	 
		 return map;
	}
	
	
	
	
}
