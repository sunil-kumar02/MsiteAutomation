
package com.snapdeal.qa.integration.pages;

import com.jayway.restassured.RestAssured;

import io.restassured.response.Response;
import com.snapdeal.qa.integration.utils.GetJKeyValueJSON;
import com.snapdeal.qa.integration.utils.TrackNetworkReqResp;
import com.snapdeal.qa.integration.utils.WaitUtil;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;
import java.awt.*;
import java.util.List;
import java.util.*;

import static com.snapdeal.qa.integration.testcases.BaseTest.myThreaddriver;

/**
 * @author kumar.ankush
 *
 */
/**
 * @author kumar.ankush
 *
 */
public class NewAddressPage extends BasePage {

	WebDriver driver;

	List<String> li_mandatoryFields = Arrays.asList("Pincode*","City*","State*","Flat / house No. / Floor / Building*",
										"Full Name*","Phone Number*");
	
	
	@FindBy(xpath = "//*[contains(text(),'Cancel')]")
	private WebElement btn_Cancel;
	
	@FindBy(css = "div.shipping-header.header > h2")
	private WebElement newAddressText;

	@FindBy(css = "div.shipping-header.header > span")
	private WebElement btn_back;
	
	@FindBy(xpath = "//*[@class='toast toast-address']//p")
	private WebElement txtMsg_NoSaveAddress;
	
	@FindBy(xpath = "//*[contains(@class, 'sd-btn--main-content') and contains(text(),'Add New')]")

	//*[contains(@class, 'sd-btn--main-content') and contains(text(),'Add New')]
	private WebElement btn_addAddress;
	
	@FindBy(xpath = "//*[@class='sd-btn sd-btn--primary sd-btn--medium sd-btn--full-width   ']")
	private WebElement btn_addAddress1;

	@FindBy(xpath="//*[@class='sd-btn--content-wrapper']")
	private WebElement addressButtonOnModal;
	
	@FindBy(xpath = "//*[contains(text(),'Continue')]")
	private WebElement btn_continue;

	@FindBy(xpath = "//*[@class='addressAction']/*[contains(text(),'EDIT')] | //*[contains(text(),'EDIT')]")
	private WebElement btn_editAddress;

	@FindBy(css = ".edit-icon-svg")
	private List<WebElement> btn_svg_editAddress;
	
	
	@FindBy(xpath = "//*[@class='addressAction']/*[contains(text(),'DELETE')] | //*[contains(text(),'DELETE')]")
	private WebElement btn_deleteAddress;
	
	@FindBy(xpath = "//*[@class='mandatory']")
	private List<WebElement> li_MandatoryField;
	
	@FindBy(xpath = "//*[@class='imsCardLayout']//*[contains(text(),'Continue')]")
	private WebElement btn_AddList_Conitnue;
	
	@FindBy(css = "div.content>p")
	private  WebElement noSavedAddress;

	
	//*[@maxlength='6']
//	@FindBy(xpath ="//*[@class='shippingForm']//input[@type='tel'][@maxlength='6']")
	@FindBy(xpath ="//*[@maxlength='6']")
	private WebElement pincode;

	@FindBy(xpath = "(//*[@type='text'])[1]")
	private WebElement city;

	@FindBy(xpath = "(//*[@type='text'])[2]")
	private WebElement state;

	@FindAll
	({@FindBy(css = "div#locality>input"),@FindBy(xpath = "//input[@class=\"locality sd-textfield typography-bodySemiBold typography-color-title\"]")})
	private WebElement locality;

//	@FindAll({@FindBy(css = "div#houseNo>input"), @FindBy(xpath = "//input[@class=\"house-number sd-textfield typography-bodySemiBold typography-color-title\"]")})
	@FindBy(xpath = "//*[@class='house-number sd-textfield typography-bodySemiBold typography-color-title sd-textArea']")
	private WebElement houseNo;

	@FindBy(css= "input.full-name")
	private WebElement fullname;

	@FindBy(css = "input.phone-number")
	private WebElement phoneNumber;

	@FindBy(xpath = "//*[contains(text(),'Alternate Mobile No')]/parent::div/input")
	private WebElement alternatePhoneNumber;

	@FindBy(css = "div.shippingForm>div:nth-child(8) div>label:nth-child(2)")
	private WebElement addressType;

	@FindAll({@FindBy(xpath = "//*[@class='sd-btn sd-btn--primary sd-btn--medium sd-btn--full-width   ']"),@FindBy(xpath = "//button[@class=\"sd-btn sd-btn--primary sd-btn--medium  w-49  \"]"),@FindBy(xpath = "//*[text()=\"Save & Continue\"]")})
	private WebElement saveAndContinue;
	
	@FindBy(xpath = "//*[@class='save-btn']")
	private WebElement saveAndContinue1;

	@FindBy(xpath = "//*[@class='sd-btn--content-wrapper']")
	private WebElement addNewAddressBtn;

	@FindBy(css = "div.shipping_Address_main_ims>form>div.shipping_address")
	private List<WebElement> shippingAddressList;

	@FindBy(css = "#shippingSavedForm > div> div > span.deleteImsAddress")
	private List<WebElement> deleteAddressBtnList;
	
//	@FindBy(xpath="//*[@class='sd-btn sd-btn--secondary sd-btn--medium sd-btn--full-width change-address-cta   ' or //*[@class='change-address-link']]")
    @FindBy(xpath="//span[text()='Change']")
	private WebElement changeAddressButton;
	
//	@FindBy(xpath="//*[@class='location-picker']")
	@FindBy(xpath="//*[@class=' typography-bodySmallBold typography-color-whiteColor']")
	private WebElement geolocationButton;
	
	@FindBy(xpath="//*[@class='msg-block']")
	private WebElement errorMessageTextOnUI;
	
	@FindBy(xpath="//*[@class='add-tick-icon icon-select-checked']")
	private WebElement otherRadioButton;
	
	@FindBy(xpath = "//*[contains(text(),'Get a call')]")
	private WebElement getACall;
	
	@FindBy(xpath = "//*[@class='btn react-cta ripplelink opera-btn btn-primary enq-primary-cta']")
	private WebElement confirmNumber;
	
	@FindBy(xpath = "//*[contains(text(),'Thank You')]")
	private WebElement ThankYouScreen;
	
	@FindBy(xpath = "//*[contains(text(),'Call Us')]")
	private WebElement callUS;
	
	@FindBy(xpath="(//*[@class='ellipses-cls'])")
	private WebElement buynowForGeoLocationCase;

	@FindBy(xpath="(//*[@class='sd-btn--content-wrapper'])[1]")
	private WebElement confirmAddressButton;

	public static boolean useWrongPincode = false;
	final static private String wrongTxtPincode = "682555";
	final static private String txtPincode = "110018";
	final static private String txtCity = "delhi";
	final static private String txtState = "delhi";
	final static private String txtLocality = "xyz";

	final static private String txtFullName = "AutoMaAnkush";
	final static private String txtPhoneNumber = "9910506296";
	final static private String txtAlternatePhoneNumber = "9910506296";
	final static private String invalidData="hdsgeshhfhfdcjhjxdhhmjhghfvhfmhvmhvmhc";

	static Random rand = new Random();
	final static int houseNumber = rand.nextInt(1000);
	final static String txtHouseNo = "Flat no. " + houseNumber + " shree awas apartment";

	public NewAddressPage(WebDriver Driver) {
		PageFactory.initElements(new AjaxElementLocatorFactory(Driver, 8), this);
		driver = Driver;
		super.Driver_N = driver;
	}

	public void createNewAddress() throws Exception
	{
		if (useWrongPincode == false)
			enterPincode(txtPincode);
//		else
//			enterPincode(wrongTxtPincode);
//
//		if (getCityText().equals(null) || getCityText().equals("")) {
//			enterCity(txtCity);
//		}
//
//		if (getStateText().equals(null) || getStateText().equals("")) {
//			enterState(txtState);
//		}
try {
		WaitUtil.JSSendKeys(driver, locality, 5, txtLocality);
		WaitUtil.JSSendKeys(driver, houseNo, 5, txtHouseNo);
//		WaitUtil.JSSendKeys(driver, fullname, 5, txtFullName);
		WaitUtil.JSSendKeys(driver, phoneNumber, 5, txtPhoneNumber);
	
		Thread.sleep(2000);
	
		clickSaveAndContinue();
} catch(Exception E) {}	
}

	public void editDeliveryAddress() throws Exception {
		enterLocality(txtLocality);
		enterHouseNo(txtHouseNo);
		enterFullName(txtFullName);
		enterAlternatePhoneNumber(txtAlternatePhoneNumber);
		clickSaveAndContinue();
	}

	private void clickSaveAndContinue() throws Exception {
		//clickElementByJS(saveAndContinue, driver);
	saveAndContinue.click();
	}

	private void selectAddressType() throws Exception {
		clickElementByJS(addressType, driver);
	}

	private void enterAlternatePhoneNumber(String txtAlternatePhoneNumber) throws Exception {
		enter_Data(this.alternatePhoneNumber, txtAlternatePhoneNumber);
	}

	private void enterPhoneNumber(String txtPhoneNumber) throws Exception {
		enter_Data(phoneNumber, txtPhoneNumber);
	}

	private void enterFullName(String txtFullName) throws Exception {
		enter_Data(fullname, txtFullName);
	}

	private void enterHouseNo(String txtHouseNo) throws Exception {
		enter_Data(houseNo, txtHouseNo);
	}

	private void enterLocality(String txtLocality) throws Exception {
		enter_Data(locality, txtLocality);
	}

	private void enterState(String txtState) throws Exception {
		enter_Data(state, txtState);
	}

	private void enterCity(String txtCity) throws Exception {
		WaitUtil.explicitWaitByVisibilityOfElement(driver, 10,city);
		enter_Data(city, txtCity);
	}

	private void enterPincode(String txtPincode) throws Exception
	{
		enter_Data(pincode, txtPincode);
		Thread.sleep(1000);
	}

	private String getCityText() throws Exception {
		String str = "";
		try {
			waitForElementToVisible(city);
			str = city.getAttribute("value");
			fn_logger_info("city is: "+ str);
		}

		catch (Exception e) {
			System.out.println("city element not visible");
		}

		return str;
	}
	
	

	private String getStateText() throws Exception {
		String str = "";
		try {
			waitForElementToVisible(state);
			str = state.getAttribute("value");
			fn_logger_info("state is: " + str);
		}

		catch (Exception e) {
			fn_logger_info("Exception occurred: " + e.getMessage());
		}
		return str;
	}
	
	/**
	 * @author kumar.ankush
	 * @return
	 */
	public boolean staticButtons() {
		Assert.assertTrue(btn_Cancel.isDisplayed());
		Assert.assertTrue(btn_Cancel.isEnabled());		
		fn_logger_info("Verified Cancel Button on New Address Page");

		Assert.assertTrue(getBtn_continue().isDisplayed());
		Assert.assertTrue(getBtn_continue().isEnabled());
		fn_logger_info("Verified Continue and Save Button on New Address Page");
		
		return true;
	}
	
	

	public String getNewAddress() throws Exception {
		String str = "";
		try{
			waitForElementToVisible(noSavedAddress);
			str = noSavedAddress.getText();
		} catch(Exception e) {
			fn_logger_info("Exception occurred: " + e.getMessage());
		}
		return str;

	}

	public Object addNewAddress() throws Exception 
	{
		fn_logger_info("adding a new address");
		/*try {
			WaitUtil.selAndJSClick(driver, driver.findElement(By.xpath("/*//*[contains(text(),'Change Delivery Address')]")), 10);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}*/
		clickAddAddress();
		createNewAddress();
		return new CheckOutPage(driver);
	}

	public void clickAddAddress() throws Exception {
		try {
			WaitUtil.selAndJSClick(driver, addNewAddressBtn, 5);
			} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			throw e;
		}
	}

	public int shippingAddressList() throws Exception {
		fn_logger_info("check shipping address list size");
		return shippingAddressList.size();
	}

	public boolean deleteAddress() {
		boolean isDeleted = false;
		fn_logger_info("delete an address from address list");
		try {
			WaitForElementsToLoad_Visibility(deleteAddressBtnList);
			clickElementByJS(deleteAddressBtnList.get(1), driver);
			isDeleted = true;
		} catch (Exception e) 
		{
			fn_logger_info("Exception occurred" + e.getMessage());
			isDeleted = false;
		}

		return isDeleted;

	}

	
	/**
	 * @author kumar.ankush
	 * @return
	 */
	public boolean coutMandatoryField() {
		String temp=null;
		fn_logger_info("total number of mandatory fields on new address page :: "+li_MandatoryField.size());
		
		Assert.assertTrue(li_MandatoryField.size()==6);
		fn_logger_info("Mandatory Fields available on New Address Page are as follow ");
		
		for(WebElement  e : li_MandatoryField) {
			temp = e.findElement(By.xpath(".//parent::label")).getText();
			fn_logger_info(">> "+temp);
			Assert.assertTrue(li_mandatoryFields.contains(temp));
		}
		
		fn_logger_info("Verified availability of all the mandatory fields on New Address Page ");
		return true;
	}
	
	/**
	 * @author kumar.ankush
	 * @return
	 */
	public boolean errorAgainstMandatoryField() {
		String temp=null;
		WebElement tempEle=null;
		
		for(WebElement  e : li_MandatoryField) {
			temp = e.findElement(By.xpath(".//parent::label")).getText();
			tempEle = e.findElement(By.xpath(".//parent::label/parent::div//p"));

			if(!(temp.equals("City*") || temp.equals("State*"))) {
				fn_logger_info("Error Messsage Against Mandatry Field :: " +temp);
				fn_logger_info(">> " +tempEle.getText());
				Assert.assertTrue(tempEle.isDisplayed());
			}
		}
		fn_logger_info("Verified all the Error Messages against all the mandatory fields on New Address Page ");
		return true;
	}
	
	
	
	public boolean staticContentAddAddress() throws InterruptedException
	{
		Assert.assertTrue(WaitUtil.urlToChange(driver, "checkout", 5));
		
		Assert.assertTrue(btn_addAddress.isDisplayed());;
		Assert.assertTrue(btn_addAddress.isEnabled());
		
		Assert.assertTrue(getBtn_continue().isDisplayed());
		Assert.assertTrue(getBtn_continue().isEnabled());
		
		Assert.assertTrue(btn_editAddress.isDisplayed());
		Assert.assertTrue(btn_editAddress.isEnabled());
		
		Assert.assertTrue(btn_deleteAddress.isDisplayed());
		Assert.assertTrue(btn_deleteAddress.isEnabled());
		
		return true;
	}
	
	
	List<WebElement> getShippingAddressList() throws Exception {
		fn_logger_info("get shipping address list ");
		WaitForElementsToLoad_Visibility(shippingAddressList);
		return shippingAddressList;
	}

	public void setUseWrongPincode(boolean b) {
		useWrongPincode = b;
	}

	public boolean getUseWrongPincode() {
		return useWrongPincode;
	}

	public WebElement getNewAddressText() {
		return newAddressText;
	}

	public void setNewAddressText(WebElement newAddressText) {
		this.newAddressText = newAddressText;
	}

	public WebElement getBtn_back() {
		return btn_back;
	}

	public void setBtn_back(WebElement btn_back) {
		this.btn_back = btn_back;
	}

	public WebElement getTxtMsg_NoSaveAddress() {
		return txtMsg_NoSaveAddress;
	}

	public void setTxtMsg_NoSaveAddress(WebElement txtMsg_NoSaveAddress) {
		this.txtMsg_NoSaveAddress = txtMsg_NoSaveAddress;
	}

	public WebElement getBtn_continue() {
		return btn_continue;
	}

	public void setBtn_continue(WebElement btn_continue) {
		this.btn_continue = btn_continue;
	}
	
	/**
	 * Updated by : kumar.ankush | Dated : 08-July-2020
	 * @param bol
	 * @return
	 * @throws InterruptedException 
	 */
	public boolean ChangeaddressFlow(boolean bol) throws InterruptedException
	{
		if(bol)
		{
			WaitUtil.selAndJSClick(driver, buynowForGeoLocationCase, 5);
			WaitUtil.selAndJSClick(driver, changeAddressButton, 2);
			WaitUtil.explicitWaitByVisibilityOfElement(driver, 5, btn_addAddress);
			WaitUtil.selAndJSClick(driver, btn_addAddress, 5);


			//WaitUtil.selAndJSClick(driver, btn_addAddress1, 2);
		}else{
			WaitUtil.selAndJSClick(driver, buynowForGeoLocationCase, 5);
			Thread.sleep(10000);
			WaitUtil.selAndJSClick(driver, confirmAddressButton, 5);
			try {
			WaitUtil.selAndJSClick(driver, driver.findElement(By.xpath("//*[@class='change-address-link']")), 10);
			} catch(Exception E) {}
			fn_logger_info("change address button clicked successfully");
			Thread.sleep(2000);
			WaitUtil.selAndJSClick(driver, driver.findElement(By.xpath("(//*[@class='sd-btn--content-wrapper'])[2]")), 10);
			WaitUtil.selAndJSClick(driver, geolocationButton, 2);
			
		}
		return true;
	
	}

	public boolean ChangeaddressFlow2() throws InterruptedException
	{
		//WebElement buynoww =  driver.findElement(By.xpath("//span[@class='secondry-text typography-heading2']"));
		//buynoww.click();
			WaitUtil.selAndJSClick(driver, changeAddressButton, 2);
			WaitUtil.explicitWaitByVisibilityOfElement(driver, 5, btn_addAddress);
			WaitUtil.selAndJSClick(driver, btn_addAddress, 5);
		return true;

	}

	@FindBy(xpath = "//*[@class='headerCrossIcon']")
	WebElement crossicon_unicommerse;

	@FindBy(xpath = "//input[@class='locality sd-textfield typography-bodySemiBold typography-color-title']")
	WebElement geoloc;


	public boolean changeAddressFlow() throws InterruptedException
	{

		WebElement buynow =  driver.findElement(By.xpath("//span[@class='icon-buynow']"));

		WaitUtil.selAndJSClick(driver,buynow , 2);
		WaitUtil.selAndJSClick(driver, changeAddressButton, 2);
		WaitUtil.selAndJSClick(driver, btn_addAddress,2);
		try{
			Thread.sleep(3000);
			crossicon_unicommerse.click();
		}
		catch(Exception e){

		}
		geolocationButton.click();
		Thread.sleep(3000);

		//WaitUtil.selAndJSClick(driver, geolocationButton, 5);
		houseNo.sendKeys("209 TO 232, Block A, Sanwal Nagar, Sadiq Nagar");
		//WaitUtil.JSSendKeys(driver, houseNo, 3, "209 TO 232, Block A, Sanwal Nagar, Sadiq Nagar");
		fullname.sendKeys("vikas auto");
		//WaitUtil.JSSendKeys(driver, fullname, 3, "vikas auto");
		phoneNumber.sendKeys("8447232897");
		//WaitUtil.JSSendKeys(driver, phoneNumber, 3, "8447232897");
		saveAndContinue.click();
		//WaitUtil.selAndJSClick(driver, saveAndContinue, 4);
		return true;
	}

	@FindBy(xpath = "//*[@class='pm-heading ']")
	WebElement payment;

	@FindBy(xpath = "//*[@class='address-inner']//span[text()='DELETE']")
	WebElement firstaddressdelete;

	public boolean changeAddressFlow2(String response) throws InterruptedException
	{

//		WebElement buynow =  driver.findElement(By.xpath("//span[@class='icon-buynow']"));

		WebElement buynow =  driver.findElement(By.xpath("//span[@class='icon-buynow']"));
		WaitUtil.selAndJSClick(driver,buynow , 2);


		Thread.sleep(2000);


		WaitUtil.selAndJSClick(driver, changeAddressButton, 2);
		firstaddressdelete.click();
		WaitUtil.selAndJSClick(driver, changeAddressButton, 2);
		WaitUtil.selAndJSClick(driver, btn_addAddress,2);

		try{
			Thread.sleep(3000);
			crossicon_unicommerse.click();
		}
		catch(Exception e){

		}
		geolocationButton.click();
		Thread.sleep(4000);
		response = geoloc.getText();

		Thread.sleep(2000);
		System.out.println(geoloc);

		fn_logger_info(geoloc.getText());
		fn_logger_info(" geolocation click successfully"+response);

		//WaitUtil.selAndJSClick(driver, geolocationButton, 5);
		houseNo.sendKeys("209 TO 232, Block A, Sanwal Nagar, Sadiq Nagar");
		//WaitUtil.JSSendKeys(driver, houseNo, 3, "209 TO 232, Block A, Sanwal Nagar, Sadiq Nagar");
//		fullname.clear();
		fn_logger_info("Entering Name phone no. and address");
//		fullname.sendKeys("vikas auto");
		//WaitUtil.JSSendKeys(driver, fullname, 3, "vikas auto");
//		phoneNumber.clear();
//		phoneNumber.sendKeys("8447232897");
		//WaitUtil.JSSendKeys(driver, phoneNumber, 3, "8447232897");
		saveAndContinue.click();
		//WaitUtil.selAndJSClick(driver, saveAndContinue, 4);

		fn_logger_info("Landed on Checkout");
		Assert.assertTrue(payment.isDisplayed());


		driver.navigate().to("https://m.snapdeal.com/product/digiway-multi-plug/664593561693");

		return true;
	}


	/**
	 * Call after Buy Now. Saves a new address and verifies it on checkout.
	 * No saved address: checkout opens the Add address form, so the new address is added there.
	 * Address already saved: tap Change, delete every saved address, then Add New and add the new address.
	 */
	public boolean add200address(String response) throws Exception
	{
		CheckOutPage checkOutPage = new CheckOutPage(driver);

		if (checkOutPage.checkNewAddressEditAddress().contains("New Address")) {
			fn_logger_info("No saved address, adding a new address");
		} else {
			fn_logger_info("Address already saved, deleting all saved addresses");
			deleteAllSavedAddresses(checkOutPage);
			WaitUtil.explicitWaitByVisibilityOfElement(driver, 5, btn_addAddress);
			WaitUtil.selAndJSClick(driver, btn_addAddress, 5);
		}

		fn_logger_info("Entering pincode, locality and house no. and saving the address");
		createNewAddress();

		WaitUtil.explicitWaitByVisibilityOfElement(driver, 15, payment);
		fn_logger_info("Landed on Checkout");
		String shownAddress = checkOutPage.getDeliveryAddress().getText();
		fn_logger_info("Address on checkout: " + shownAddress);
		Assert.assertTrue("Checkout shows '" + shownAddress + "' instead of the new address",
				shownAddress.contains(txtHouseNo) && shownAddress.contains(txtPincode));
		fn_logger_info("Address addedd successfully ");
		return true;
	}

	// Deletes the saved addresses one by one. While an address is left, the site goes back to checkout after a
	// delete, so Change opens the list again; after the last one the list shows "You have no saved addresses".
	private void deleteAllSavedAddresses(CheckOutPage checkOutPage) throws Exception
	{
		for (int i = 1; i <= 10; i++) {
			if (checkOutPage.checkNewAddressEditAddress().contains("My Address")) {
				WaitUtil.selAndJSClick(driver, changeAddressButton, 5);
			}
			firstaddressdelete.click();
			fn_logger_info("Deleted saved address " + i);
			if (getNewAddress().contains("no saved addresses")) {
				return;
			}
		}
		Assert.fail("Saved addresses are still listed after deleting 10 of them");
	}



	public boolean sandehvalidation(String response) throws InterruptedException
	{

//		WebElement buynow =  driver.findElement(By.xpath("//span[@class='icon-buynow']"));
//		WaitUtil.selAndJSClick(driver,buynow , 2);
		Thread.sleep(2000);

		fn_logger_info("Deleting default address");
		WaitUtil.selAndJSClick(driver, changeAddressButton, 2);
		firstaddressdelete.click();
		fn_logger_info("Address is delete successful");
		fn_logger_info("Adding new address : ");
		WaitUtil.selAndJSClick(driver, changeAddressButton, 2);
		WaitUtil.selAndJSClick(driver, btn_addAddress,2);

		Thread.sleep(2000);

		fn_logger_info("Entering Name phone no. and address");
		houseNo.sendKeys("sdgf");

		Thread.sleep(1000);

		saveAndContinue.click();

		Thread.sleep(1000);

		fn_logger_info("validate sandeh error");

		//WebElement errorMsg = myThreaddriver.get().findElement(By.xpath("//*[contains(text(), 'Address entered is incorrect')]"));
		try {
			WebElement errorMsg = myThreaddriver.get().findElement(By.xpath("//*[contains(text(), 'Address entered is incorrect') or contains(text(), 'Address is incomplete')]"));
			String actualError = errorMsg.getText();
			String normalizedActual = actualError.trim().replaceAll("\\s+", " ");
			String expectedError = "Address is incomplete, please enter a valid address.";

			System.out.println("Actual Error: [" + actualError + "]");

			Assert.assertEquals( normalizedActual, expectedError);

		} catch (NoSuchElementException e) {
			Assert.fail("Error message not displayed on the page.");
		}
		return true;



	}





	@FindBy(xpath = "//*[@class='change-address-link']")
	private WebElement changeAddress;
	@FindBy(xpath = "//*[@class='sd-btn--start-icon']")
	private WebElement editAddress;
	@FindBy(xpath ="//*[@class='house-number sd-textfield typography-bodySemiBold typography-color-title']")
	private WebElement addField;
	@FindBy(xpath ="//*[contains(@class, 'sd-btn--main-content') and contains(text(), 'Save & Continue')]")
	private WebElement saveaddress;
	public boolean editaddress() throws InterruptedException {
		//WaitUtil.selAndJSClick(driver, changeAddressButton, 2);

		fn_logger_info("address page open");
		changeAddress.click();
		Thread.sleep(2000);
		fn_logger_info("edit address open");
		editAddress.click();
		fn_logger_info("validate edit address");
		Thread.sleep(2000);
		addField.clear();
		fn_logger_info("address field is clear");
		Thread.sleep(2000);
		addField.sendKeys("98,snapdeal,gurugram ");
		fn_logger_info("address field updated ");
		saveaddress.click();
		fn_logger_info("Address is updated");
		return true;
	}


	
	/**
	 * @author Vinay.Pawar
	 */
	public boolean getACallFlow() throws InterruptedException
	{
		
		  WaitUtil.selAndJSClick(driver, btn_addAddress,2);
		  saveAndContinue.click();
		  fn_logger_info("SaveAndContinue button clicked");
		  WaitUtil.selAndJSClick(driver, getACall,5);
		  fn_logger_info("Get a call link clicked");
		  Thread.sleep(2000);
		  WaitUtil.selAndJSClick(driver, confirmNumber,5);
		  fn_logger_info("Get a call confirm number clicked");
		  //Thread.sleep(5000);
		 // Assert.assertTrue(ThankYouScreen.isDisplayed());
		 // fn_logger_info("Get a call confirm number>Thank you screen validate");
		  Thread.sleep(2000);
		return true;
	}
	
	/**
	 * @author Vinay.Pawar
	 */
	public boolean callUSFlow() throws InterruptedException
	{
		  WaitUtil.selAndJSClick(driver, btn_addAddress1, 2);
		  fn_logger_info("Add Address clicked");
		  try {
		  saveAndContinue1.click();
		  fn_logger_info("SaveAndContinue button clicked");
		  Assert.assertTrue(callUS.isDisplayed());
		  fn_logger_info("call US CTA checked");
		  Thread.sleep(2000);
		  }
		  catch(Exception E) {}
		return true;
	}

	
//	public boolean geolocationValidation() throws InterruptedException
//	{  try {
//		JavascriptExecutor js=(JavascriptExecutor) driver;
//		HashMap<String, String> geolocationResponse = new TrackNetworkReqResp(driver).tracking("address", null, "GET");
//		fn_logger_info("Geolocation API response -> "+geolocationResponse);
//
//		Assert.assertTrue(geolocationResponse.get("RESPONSE CODE").toString().equalsIgnoreCase("200"));
//
//		String cityFromFrontend=(String) js.executeScript("return arguments[0].value;", city);
//	    fn_logger_info("City Text from Frontend ->"+cityFromFrontend);
//		ArrayList<String> cityFromAPI  = new GetJKeyValueJSON().GetJKeyValueJSON2(geolocationResponse.get("RESPONSE BODY"), "city");
//
//		Assert.assertTrue(cityFromAPI.get(0).contains(cityFromFrontend));
//
//		ArrayList<String> stateFromAPI  = new GetJKeyValueJSON().GetJKeyValueJSON2(geolocationResponse.get("RESPONSE BODY"), "state");
//        fn_logger_info("state Text from Frontend ->"+stateFromAPI);
//        String stateFromFrontend=(String) js.executeScript("return arguments[0].value;", state);
//
//        Assert.assertTrue(stateFromAPI.get(0).contains(stateFromFrontend));
//
//        ArrayList<String> localityFromAPI  = new GetJKeyValueJSON().GetJKeyValueJSON2(geolocationResponse.get("RESPONSE BODY"), "formattedAddress");
//        String localityFromFrontend=(String) js.executeScript("return arguments[0].value;", locality);
//        fn_logger_info("state Text from Frontend ->"+localityFromFrontend);
//
//        Assert.assertTrue(localityFromAPI.get(0).contains(localityFromFrontend));
//	}
//	catch(Exception E) {
//
//	}
//
//       return true;
//
//	}

	public boolean geolocationValidation() throws InterruptedException{

		// Use RestAssured to make an API request
		Response response = (Response) RestAssured.given().when().get("https://mobileapi.snapdeal.com/service/get/geocode/address?lat=28.6053153&lng=76.9881232");

		// Print the API response
		System.out.println("API Response:");
		String responseBody = response.getBody().asString();
		System.out.println(responseBody);

		return true;
	}
	
	public boolean sandehErrorValidation() throws InterruptedException, AWTException
	{
		geolocationValidation();
		try {
			WaitUtil.selAndJSClick(driver, changeAddressButton, 2);
			WaitUtil.explicitWaitByVisibilityOfElement(driver, 5, btn_addAddress);
			WaitUtil.selAndJSClick(driver, btn_addAddress, 5);

			WaitUtil.selAndJSClick(driver, btn_addAddress1, 2);
			
		}catch(Exception E) {}
		houseNo.sendKeys(invalidData);
	    fullname.sendKeys("vikas");
	    phoneNumber.sendKeys("9910506296");
	    try {
		saveAndContinue.click();
	    }catch(Exception E) {}
	    try {
	    WaitUtil.selAndJSClick(driver, saveAndContinue, 10);
	    }catch(Exception E) {}
	    try {
			saveAndContinue.click();
		}
		catch(Exception E) {}
		HashMap<String, String> updateReviewDetailResponse = new TrackNetworkReqResp(driver).tracking("updateReviewDetails", null, "POST");
		fn_logger_info("Update Review Details API response -> "+updateReviewDetailResponse);
		try {
		ArrayList<String> errorResponseFromAPI  = new GetJKeyValueJSON().GetJKeyValueJSON2(updateReviewDetailResponse.get("RESPONSE BODY"), "R306");
		fn_logger_info("Error Message from API -> "+errorResponseFromAPI);
		
		String errorMessageFromFrontend=WaitUtil.selAndJSClick(driver, errorMessageTextOnUI,2).getText().toString();
		fn_logger_info("Error message from Frontend -> "+errorMessageFromFrontend);

		ArrayList<String> ErrorReason  = new GetJKeyValueJSON().GetJKeyValueJSON2(updateReviewDetailResponse.get("RESPONSE BODY"), "expressCheckReason");
		fn_logger_info("Reason for getting Error Message on Frontend -> "+ErrorReason);
		Assert.assertTrue(errorResponseFromAPI.get(0).contains(errorMessageFromFrontend));
		}
		catch(Exception E)
		{
			fn_logger_info("update review details api not firing on FE on error message");
		}
		
		return true;
	}

	public boolean sandehErrorValidation2() throws InterruptedException, AWTException
	{
		geolocationValidation();

		fullname.clear();
		fullname.sendKeys("vikas");
		phoneNumber.clear();
		phoneNumber.sendKeys("9910506296");
		houseNo.sendKeys(invalidData);
		try {
			saveAndContinue.click();
		}catch(Exception E) {}
		try {
			WaitUtil.selAndJSClick(driver, saveAndContinue, 10);
		}catch(Exception E) {}
		try {
			saveAndContinue.click();
		}
		catch(Exception E) {}
		HashMap<String, String> updateReviewDetailResponse = new TrackNetworkReqResp(driver).tracking("updateReviewDetails", null, "POST");
		//fn_logger_info("Update Review Details API response -> "+updateReviewDetailResponse);
		try {
			ArrayList<String> errorResponseFromAPI  = new GetJKeyValueJSON().GetJKeyValueJSON2(updateReviewDetailResponse.get("RESPONSE BODY"), "R306");
			fn_logger_info("Error Message from API -> "+errorResponseFromAPI);

			String errorMessageFromFrontend=WaitUtil.selAndJSClick(driver, errorMessageTextOnUI,2).getText().toString();
			fn_logger_info("Error message from Frontend -> "+errorMessageFromFrontend);

			ArrayList<String> ErrorReason  = new GetJKeyValueJSON().GetJKeyValueJSON2(updateReviewDetailResponse.get("RESPONSE BODY"), "expressCheckReason");
			fn_logger_info("Reason for getting Error Message on Frontend -> "+ErrorReason);
			Assert.assertTrue(errorResponseFromAPI.get(0).contains(errorMessageFromFrontend));
		}
		catch(Exception E)
		{
			fn_logger_info("update review details api not firing on FE on error message");
		}

		return true;
	}

	public boolean sandehErrorValidation3() throws InterruptedException, AWTException
	{
		//span[@class='icon-buynow']

		fullname.clear();
		fullname.sendKeys("vikas");
		phoneNumber.clear();
		phoneNumber.sendKeys("9910506296");
		houseNo.sendKeys(invalidData);

		saveAndContinue.click();
		WaitUtil.sleep(4000);
		WebElement sandeh = driver.findElement(By.xpath("//div[@class='msg-block']"));
		if(sandeh.isDisplayed() ) return true;

		return false;
	}

	public boolean sandehErrorValidation4() throws InterruptedException, AWTException
	{
		fullname.clear();
		fullname.sendKeys("vikas");
		phoneNumber.clear();
		phoneNumber.sendKeys("9910506296");
		houseNo.sendKeys(invalidData);

		saveAndContinue.click();
		WaitUtil.sleep(4000);
		WebElement sandeh = driver.findElement(By.xpath("//div[@class='msg-block']"));
		if(sandeh.isDisplayed() ) return true;

		return false;
	}
	
	
	/**
	 * @author kumar.ankush
	 * @throws Exception 
	 */
	public void changeDeliveryAddressFromAddressList(boolean bol) throws Exception{
		
		int savedAddressNumber = shippingAddressList();
		//savedAddressNumber>1
		//savedAddressNumber == 0
		
		if(bol) {
			WaitUtil.selAndJSClick(driver, driver.findElement(By.xpath("//*[@class='selAdd icon-add-unchecked']")), 5);
			fn_logger_info("user is having more then 1 saved address, sucessfully changed delivery address");

		}else if (!bol) {

			WaitUtil.selAndJSClick(driver, getAddNewAddressBtn(), 3);
			createNewAddress();
			fn_logger_info("user is only having 1 saved address, sucessfully added one address");
		}
			
	}

	public WebElement getAddNewAddressBtn() {
		return addNewAddressBtn;
	}

	public void setAddNewAddressBtn(WebElement addNewAddressBtn) {
		this.addNewAddressBtn = addNewAddressBtn;
	}

	public WebElement getBtn_AddList_Conitnue() {
		return btn_AddList_Conitnue;
	}

	public void setBtn_AddList_Conitnue(WebElement btn_AddList_Conitnue) {
		this.btn_AddList_Conitnue = btn_AddList_Conitnue;
	}
	
	public List<WebElement> getBtn_svg_editAddress() {
		return btn_svg_editAddress;
	}

	public void setBtn_svg_editAddress(List<WebElement> btn_svg_editAddress) {
		this.btn_svg_editAddress = btn_svg_editAddress;
	}


}