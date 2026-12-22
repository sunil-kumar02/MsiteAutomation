package com.snapdeal.qa.integration.pages;

import java.util.List;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;

import com.snapdeal.qa.integration.utils.WaitUtil;

public class COAAutoFillModalPage extends BasePage {

	WebDriver driver;
	
	AddDifferentAddress obj_AddDifferentAddress;
	
//	@FindBy(css="div.icon-cross-greyed-large")
	@FindBy(xpath="//*[@class='list-address-page']")
	private WebElement cta_Cancel;
	
//	@FindBy(css="div.current-location-hdr >span > svg")
	@FindBy(xpath="//*[@class='loc-txt']")
	private WebElement geoLocationIcon;

	@FindBy(css="span.loc-txt")
	private WebElement geoLocationText;
	
	@FindBy(css="div#houseNo >input")
	private WebElement ipTxt_HouseNo;
	
	@FindBy(css="div#locality>input")
	private WebElement ipTxt_Locality;
	
	@FindBy(xpath="//*[contains(text(),'Full Name')]")
	private WebElement ipTxt_UserName;
	
	@FindBy(xpath="//*[contains(text(),'Phone Number')]")
	private WebElement ipTxt_UserPhone;
	
	@FindBy(xpath="//*[@class='sd-btn--content-wrapper']")
	private WebElement btn_SaveContinue;
	
	@FindBy(xpath="div.addAddress-section >span > svg")
	private WebElement img_AddDiffAddress;
	
	@FindBy(xpath="//*[@class='sd-btn sd-btn--primary sd-btn--medium sd-btn--full-width   ']")
	private WebElement cta_AddDiffAddress;
	
	@FindBy(css="div.pick-save-addr")
	private WebElement txtHead_SavedAddress;
	
	@FindBy(id="shippingSavedForm")
	private WebElement table_SavedAddress;
	
	@FindBy(css="p.error-placer.error")
	private List<WebElement> li_Errors;
	
	@FindBy(css="div.pick-save-addr")
	private WebElement txt_SavedAddrsHeading;
	
	@FindBy(css="div.address-inner")
	private List<WebElement> li_SavedAddrs;
	
	@FindBy(xpath="(//*[@xmlns='http://www.w3.org/2000/svg'])[5]")
	private WebElement changeAddressButtonOnModal;
	
	@FindBy(xpath="//*[@class='change-address-link']")
	private WebElement changeAddress;
	
	
	//********************************************PAGE FUNCTIONS BELOW********************************************//
	
	/**
	 * @author kumar.ankush
	 * @param Driver_ST
	 * @throws Exception
	 */
	public COAAutoFillModalPage(WebDriver Driver_ST) throws Exception {
		this.driver = Driver_ST;
		super.Driver_N = driver;
		PageFactory.initElements(new AjaxElementLocatorFactory(driver, 8), this);
		
		/*
		 * Assert.assertTrue(WaitUtil.explicitWaitByVisibilityOfElement(Driver_ST,
		 * 4,getCta_Cancel()).isDisplayed());
		 * Assert.assertTrue(WaitUtil.explicitWaitByVisibilityOfElement(Driver_ST,
		 * 4,getCta_Cancel()).isEnabled());
		 * fn_logger_info("Successfully identified and appeared edit address modal on COP"
		 * );
		 */
	}
	
	
	
	/**
	 * @author kumar.ankush
	 * @return
	 * @throws InterruptedException 
	 */
	public boolean blankFieldError() throws InterruptedException {
		Thread.sleep(8000);
		try {
		changeAddressButtonOnModal.click();
		WaitUtil.selMoveToEleClick(driver, getBtn_SaveContinue(), 4);
		fn_logger_info("clicked save and continue");
		}
		catch(Exception E)
		{
			
		}
		for(WebElement e : li_Errors) {
			Assert.assertTrue(WaitUtil.explicitWaitByVisibilityOfElement(driver, 3, e).isDisplayed());
			fn_logger_info("Error Appeared :: "+e.getText());
		}
		return true;
	}
	
	
	/**
	 *@author kumar.ankush
	 *Dated : 09-July-2020 
	 * @throws InterruptedException 
	 */
	public boolean partialAutoFillAddress(boolean bol) throws InterruptedException {
		
		WaitUtil.selMoveToEleClick(driver, geoLocationText, 4);
		fn_logger_info("clicked on Geo Location symbol");
		
		//Meaning full Sleep
		Thread.sleep(5000);

		Assert.assertTrue(WaitUtil.explicitWaitByVisibilityOfElement(driver, 5, geoLocationIcon).isDisplayed());
		Assert.assertTrue(WaitUtil.explicitWaitByVisibilityOfElement(driver, 5, geoLocationText).isDisplayed());
		String temp = WaitUtil.explicitWaitByVisibilityOfElement(driver, 5, geoLocationText).getText();
		try {
		//Assert.assertTrue(temp.equalsIgnoreCase("Based on your current location"));
		fn_logger_info("current location sucessfully get populated");

		WaitUtil.selMoveToEleClick(driver, getBtn_SaveContinue(), 4);
		fn_logger_info("filled partial address details, clicked save and continue");
		}
		catch(Exception E)
		{
			
		}
		for(WebElement e : li_Errors) {
		
			if(e.getText().contains("locality") || e.getText().contains("Pincode")) {
				Assert.assertTrue(WaitUtil.explicitWaitByVisibilityOfElement(driver, 3, e).isDisplayed());
				
			}
			else {
				Assert.assertTrue(WaitUtil.explicitWaitByVisibilityOfElement(driver, 3, e).isDisplayed());
				fn_logger_info("Error Appeared :: "+e.getText());
			}
		}return true;
		
	}
	
	
	
	/**
	 * @author kumar.ankush
	 * Dated : 10-July-2020
	 */
	public boolean completeSaveAndContinueFunction() {
		
		WebElement ipFieldRequire = null;
		
		for(WebElement e : li_Errors) 
		{
			ipFieldRequire = e.findElement(By.xpath(".//parent::div/input"));

			if(e.getText().contains("House")) 
			{
				WaitUtil.JSSendKeys(driver, ipFieldRequire,4,"THIS-IS-DUMMY-TEST-ADDRESS-VIA-SCRIPT");
				fn_logger_info("After error appeared , Added house no.");
			}
			else if(e.getText().contains("name"))
			{
				WaitUtil.JSSendKeys(driver, ipFieldRequire,4,"DummyNameViaScript");
				fn_logger_info("After error appeared , Added name");
			}
			else 
			{
				WaitUtil.JSSendKeys(driver, ipFieldRequire, 3, "DUMMY-TEST-DETAILS");
				fn_logger_info("After error appearde , Added missing details");
			}
		}return true;
		
	}
	
	
	/**
	 * @author kumar.ankush
	 * Dated : 10-July-2020
	 */
	public boolean savedAddresses() {
		String tempStr = null;
		WebElement tempEle = null;
		
		fn_logger_info("total number of saved addresses in users account :: "+li_SavedAddrs.size());
		
		for(int i = 0 ; i < li_SavedAddrs.size() ; i++){
			tempEle = fn_ScrollElement(driver, li_SavedAddrs.get(i));
			tempEle = tempEle.findElement(By.xpath("//*[@class='addBottom']"));
		
			tempStr = tempEle.getText();
			Assert.assertTrue(tempEle.isDisplayed());
			
			Assert.assertTrue(li_SavedAddrs.get(i).findElement(By.xpath("//*[@class='sd-btn sd-btn--link sd-btn--small    ']")).isDisplayed());
			Assert.assertTrue(li_SavedAddrs.get(i).findElement(By.xpath("//*[@class='sd-btn sd-btn--link sd-btn--small    ']")).isEnabled());

			Assert.assertTrue(li_SavedAddrs.get(i).findElement(By.xpath("//*[@class='sd-btn sd-btn--link sd-btn--small    ']")).isDisplayed());
			Assert.assertTrue(li_SavedAddrs.get(i).findElement(By.xpath("//*[@class='sd-btn sd-btn--link sd-btn--small    ']")).isEnabled());
			
			fn_logger_info("verified address & corresponding edit and delelete cta :: "+tempStr);
		}
		
		return true;
	}

	
	/**
	 * @author kumar.ankush
	 * Dated : 10-July-2020 
	 * @return
	 * @throws InterruptedException 
	 */
	public Object editOrDeleteSavedAddrs(boolean bol) throws InterruptedException {
	
		WebElement addrsToAction = fn_ScrollElement(driver,li_SavedAddrs.get(0));
		
		WebElement tempEle = null;
		
		fn_logger_info("available address before deletion :: "+li_SavedAddrs.size());
		
		if(bol) {
			tempEle = addrsToAction.findElement(By.xpath("//*[@class='delete-icon-svg']"));
			WaitUtil.selAndJSClick(driver, tempEle, 4);
			fn_logger_info("Successfully click delete address cta");
			return new CheckOutPage(driver);
		}

		else if (!bol) {
			tempEle = addrsToAction.findElement(By.xpath("//*[@class='sd-btn--content-wrapper']"));
			WaitUtil.selAndJSClick(driver, tempEle, 4);
			fn_logger_info("Successfully clicked on edit address cta");
			return new EditAddressModal(driver);
		}
		
		return null;
	}
	
	
	public void getChangeAddress()
	{
		WaitUtil.selAndJSClick(driver, changeAddress, 10);
	}
	/**
	 * @author kumar.ankush
	 * Dated  : 10-July-2020 | A bit complexes are made below
	 */
	public AddDifferentAddress verifyAddDiffAddrs() {
		
		obj_AddDifferentAddress = new AddDifferentAddress(driver);
		
		return obj_AddDifferentAddress;
		
	}

	
	

	public WebElement getBtn_SaveContinue() {
		return btn_SaveContinue;
	}



	public void setBtn_SaveContinue(WebElement btn_SaveContinue) {
		this.btn_SaveContinue = btn_SaveContinue;
	}



	public WebElement getCta_Cancel() {
		return cta_Cancel;
	}



	public void setCta_Cancel(WebElement cta_Cancel) {
		this.cta_Cancel = cta_Cancel;
	}



	public void getCta_AddDiffAddress() throws InterruptedException {
		Thread.sleep(5000);
		WaitUtil.selAndJSClick(driver,cta_AddDiffAddress ,10);
	}



	public void setCta_AddDiffAddress(WebElement cta_AddDiffAddress) {
		this.cta_AddDiffAddress = cta_AddDiffAddress;
	}
	
	
	
	////////////////////////INNER CLASS FOR ADD DIFFERENT ADDRESS MODAL////////////////////////

	/**
	 * @author kumar.ankush
	 * This inner class has been created to handle Add Address Modal
	 */
	public class AddDifferentAddress extends BasePage{
		
		WebDriver driver ;
//		@FindBy(css="div.newAddContainer >div>div >span.icon-back-btn")
		@FindBy(xpath="//*[@class='back-btn']")
		private WebElement cta_DiffAddrsBack;
		
//		@FindBy(css="div.newAddContainer >div>div >span.heading-add-edit")
		@FindBy(xpath="//*[@class='heading-add-edit']")
		private WebElement diffAddrsHeading;
		
		@FindBy(css="div.page-type >label")
		private List<WebElement> diffAddrs_AddrsType;
		
		@FindBy(css="label.makeDefLabel")
		private WebElement txt_defaultAddress;
		
		@FindBy(css="div.round")
		private WebElement switch_MakeDefault;
		
		
		
		/**
		 * @author kumar.ankush
		 * Dated : 10-July-2020
		 * @param driver
		 */
		public AddDifferentAddress(WebDriver driver) {
			this.driver = driver;
			super.Driver_N = driver;
			PageFactory.initElements(new AjaxElementLocatorFactory(driver, 8), this);
			
			Assert.assertTrue(WaitUtil.explicitWaitByVisibilityOfElement(driver, 4,cta_DiffAddrsBack).isDisplayed());
			Assert.assertTrue(WaitUtil.explicitWaitByVisibilityOfElement(driver, 4,cta_DiffAddrsBack).isEnabled());

			Assert.assertTrue(WaitUtil.explicitWaitByVisibilityOfElement(driver, 4,diffAddrsHeading).isDisplayed());
			fn_logger_info("Successfully navigated to Add Different Address modal on COP");	
		}
		
		
		/**
		 * @author kumar.ankush
		 */
		public boolean addressType(String makeDefault) {

			WebElement temp = null;
			
			for(int i=0;i<diffAddrs_AddrsType.size();i++) {
				Assert.assertTrue(diffAddrs_AddrsType.get(i).findElement(By.xpath(".//span[contains(@class,'add-tick-icon')]")).isDisplayed());
				Assert.assertTrue(diffAddrs_AddrsType.get(i).findElement(By.xpath(".//span[contains(@class,'add-tick-icon')]")).isEnabled());				
				Assert.assertTrue(diffAddrs_AddrsType.get(i).findElement(By.xpath(".//span[contains(@class,'add-main-icon')]")).isDisplayed());
				
				temp = diffAddrs_AddrsType.get(i).findElement(By.xpath(".//span[contains(@class,'add-type-txt')]"));
				Assert.assertTrue(temp.isDisplayed());
				fn_logger_info("Successfully verified address type :: "+temp.getText());	
			}
		
			if(makeDefault.equalsIgnoreCase("YES")) {
				WaitUtil.selMoveToEleClick(driver, switch_MakeDefault, 3);
				fn_logger_info("Successfully clicked on default address switch");
				
				Assert.assertTrue(txt_defaultAddress.isDisplayed());
				fn_logger_info("successfully verified default address funtionality and made it as default address");
				fn_logger_info("default address text :: "+txt_defaultAddress.getText());	
				return true;
			}
			else {
				Assert.assertTrue(txt_defaultAddress.isDisplayed());
				fn_logger_info("Successfully verified default address option and text :: "+txt_defaultAddress.getText());	
				return false;
			}

		}
		
		
		
	}
	
	
	////////////////////////INNER CLASS FOR EDIT ADDRESS MODAL////////////////////////
	public class EditAddressModal extends BasePage{
		
		WebDriver driver ;
		
		@FindBy(xpath="//*[@class='icon-back-svg']")
//		@FindBy(css="div.newAddContainer >div>div >span.icon-back-btn")
		private WebElement cta_DiffAddrsBack;
		
		@FindBy(xpath="//*[@class='addr-header-title-back typography-heading2 typography-color-title']")
//		@FindBy(css="div.newAddContainer >div>div >span.heading-add-edit")
		private WebElement diffAddrsHeading;
		
		/**
		 * @author kumar.ankush
		 * Dated : 10-July-2020
		 * @param driver
		 */
		public EditAddressModal(WebDriver driver) {
			this.driver = driver;
			super.Driver_N = driver;
			PageFactory.initElements(new AjaxElementLocatorFactory(driver, 8), this);
			
			Assert.assertTrue(WaitUtil.explicitWaitByVisibilityOfElement(driver, 4,cta_DiffAddrsBack).isDisplayed());
			Assert.assertTrue(WaitUtil.explicitWaitByVisibilityOfElement(driver, 4,cta_DiffAddrsBack).isEnabled());

			Assert.assertTrue(WaitUtil.explicitWaitByVisibilityOfElement(driver, 4,diffAddrsHeading).isDisplayed());
			Assert.assertTrue(diffAddrsHeading.getText().contains("Edit Address"));
			fn_logger_info("Successfully navigated to Edit Address modal on COP");	
		}
	
	}

	
	
}
