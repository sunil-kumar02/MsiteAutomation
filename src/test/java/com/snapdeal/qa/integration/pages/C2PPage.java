package com.snapdeal.qa.integration.pages;

import java.util.List;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;

import com.snapdeal.qa.integration.utils.WaitUtil;

/*
 * @author - kumar.ankush 
 * Dated - 14-December-2020 @10:37pm
 */
public class C2PPage extends BasePage {

	
	@FindBy(xpath ="//*[@svgIconName='back']")
	private WebElement icon_back;
	
	@FindBy(xpath ="//*[@svgIconName='sdLogo']")
	private WebElement logoSD;
	
	@FindBy(css ="div.c2p-tool-tip")
	private WebElement txt_toolTip_CODCharge;
	
	@FindBy(css ="div.paid-price.space-below")
	private WebElement codPayPrice;
	
	@FindBy(css ="div.pay-price")
	private WebElement prepaidPayPrice;
	
	@FindBy(css =".prod_img")
	private WebElement prod_img;
	
	@FindBy(css =".orderId")
	private WebElement orderID;
	
	@FindBy(css =".prod_name")
	private WebElement prod_Name;
	
	@FindBy(css =".pm-heading")
	private WebElement payModeHeading;
	
	@FindBy(css ="div.c2p_pay-method")
	private List<WebElement> payMode;
	
	@FindBy(id ="finalPayBtnCont")
	private WebElement cta_finalPay;
	
	
	
	
	
	public C2PPage(WebDriver Driver_ST) throws Exception {
		this.driver = Driver_ST;
		super.Driver_N = driver;
		PageFactory.initElements(new AjaxElementLocatorFactory(driver, 8), this);
	}
	
	/*
	 * @author kumar.ankush
	 * Dated - 14-December-2020 @10:41pm
	 */
	public boolean staticContent(boolean bol) {
		Assert.assertTrue(WaitUtil.selMoveToEle(driver, icon_back,4).isDisplayed());
		Assert.assertTrue(WaitUtil.selMoveToEle(driver, icon_back,4).isEnabled());
		fn_logger_info("Verified back CTA");

		Assert.assertTrue(WaitUtil.selMoveToEle(driver, logoSD,4).isDisplayed());
		fn_logger_info("Verified Snapdeal Logo");

		Assert.assertTrue(WaitUtil.selMoveToEle(driver, txt_toolTip_CODCharge,4).isDisplayed());
		fn_logger_info("Verified Tool Tip Text Logo :: "+txt_toolTip_CODCharge.getText());

		Assert.assertTrue(WaitUtil.selMoveToEle(driver, codPayPrice,4).isDisplayed());
		fn_logger_info("Verified COD Price :: "+codPayPrice.getText());

		Assert.assertTrue(WaitUtil.selMoveToEle(driver, prepaidPayPrice,4).isDisplayed());
		fn_logger_info("Verified Prepaid Price :: "+prepaidPayPrice.getText());

		Assert.assertTrue(WaitUtil.selMoveToEle(driver, prod_img,4).isDisplayed());
		fn_logger_info("Verified Product Image");

		Assert.assertTrue(WaitUtil.selMoveToEle(driver, orderID,4).isDisplayed());
		fn_logger_info("Verified Order ID :: "+orderID.getText());

		Assert.assertTrue(WaitUtil.selMoveToEle(driver, prod_Name,4).isDisplayed());
		fn_logger_info("Verified Product Image :: "+prod_Name.getText());

		Assert.assertTrue(WaitUtil.selMoveToEle(driver, payModeHeading,4).isDisplayed());
		fn_logger_info("Verified Paymode Heading :: "+payModeHeading.getText() );

		Assert.assertTrue(WaitUtil.selMoveToEle(driver, cta_finalPay,4).isDisplayed());
		fn_logger_info("Verified Pay CTA");

		fn_logger_info("Total Available Payment modes :: "+payMode.size());
		for(WebElement e: payMode) {
			Assert.assertTrue(WaitUtil.selMoveToEle(driver, e,4).isDisplayed());
			Assert.assertTrue(WaitUtil.selMoveToEle(driver, e,4).isDisplayed());
			fn_logger_info("available pay mode :: "+e.getText());
		}
		
		return true;
	}
	
	
	/*
	 * @author kumar.ankush
	 * Dated - 14-December-2020 @11:06pm
	 */
	public boolean verifyCODCharges() {
		
		String tmp = txt_toolTip_CODCharge.getText();
		

		return true;
	}
	
}
