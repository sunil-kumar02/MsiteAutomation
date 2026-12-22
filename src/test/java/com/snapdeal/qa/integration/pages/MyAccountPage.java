package com.snapdeal.qa.integration.pages;

import java.util.List;

import com.snapdeal.qa.integration.utils.JavaCoreCall;
import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;
import org.testng.Assert;

import com.snapdeal.qa.integration.utils.WaitUtil;

public class MyAccountPage extends BasePage {

	WebDriver driver;
	LoginPage login;

	@FindBy(xpath = "//div[@class=' typography-heading2 typography-color-title' and text() = 'My Orders']")
	private WebElement myOrders;
	
	@FindBy(xpath = "//*[contains(text(),'Reset Password')]")
	private WebElement lnk_resetPassword;
	
	@FindBy(xpath = "//div[@class='logout']")
	private WebElement btnSignOut;
	
	//span[contains(text(),'My Address')]
	//div[@class='accountDetailText savedAddressIcon bucketClass']/a
	@FindBy(css = "//*[@id='route-container']/div/div[3]/div[2]/div[1]/div/div/div[1]/div")
	private WebElement lnk_myAddress;
	@FindBy(xpath = "//*[text()='Account Settings']")
	private WebElement Account_Setting;

	@FindBy(xpath = "//div[@class=' typography-heading2 typography-color-title'][1]")
	private WebElement change_address;
	
	@FindBy(id = "myaccountFooter")
	private WebElement lnk_myAccount;
	
	@FindBy(xpath = "//div[@class='shipping_address']")
	private List<WebElement> savedAddersses;
	
	@FindBy(xpath = "//div[@class='shipping_address']//span[contains(text(),'Set as primary address')]")
	private WebElement txt_defaultAddress;
	
	@FindBy(xpath = ".//span[@name='name']")
	private WebElement address_UserName;
	
    @FindBy(xpath="//input[@id='newPassword']")
	private WebElement divNewPwd;
	
    
    @FindBy(xpath="//button[@id='button']")
    private WebElement btnSubmit;
    
    
    @FindBy(xpath="//div[@class='go-back-btn opera-btn']")
    private WebElement btnGoBack;

    
    @FindBy(xpath="//span[@class='resendOTP ripplelink opera-btn']")
  	private WebElement btnResendOtp;
  	
    @FindBy(xpath="//div[@class='ftr-link width-100 lfloat']")
    private WebElement divFooter;


	// --------------------------------//locators ends//-------------------------//

	public MyAccountPage(WebDriver driver)  
	{
		PageFactory.initElements(new AjaxElementLocatorFactory(driver, 8), this);
		this.driver = driver;
		super.Driver_N = driver;
	}


	public MyOrdersPage clickMyorders() throws Exception {
		WaitUtil.selAndJSClick(driver, myOrders, 5);
//		click_Element(myOrders, "Myorders");
		return new MyOrdersPage(driver);
	}
	
	public boolean checkLogin() 
	{
		try 
		{
			if (!driver.getCurrentUrl().contains("myaccount"))
				return false;
		} catch (Exception e)
		{
			fn_logger_info(e.getMessage());
			return false;
		}
		return true;
	}
	
	public boolean checkLogin(WebDriver driver) 
	{
		try 
		{
			if (!driver.getCurrentUrl().contains("myaccount"))
				return false;
		} catch (Exception e)
		{
			System.out.println(e.getMessage());
			return false;
		}
		return true;
	}
	
	
public HomePage doLogout() throws Exception 
{driver.navigate().refresh();
		try {
			waitForElementToVisible(btnSignOut);
			JavascriptExecutor js = ((JavascriptExecutor) driver);
			js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
			btnSignOut.click();
			fn_logger_info("Logged out successfully.");
		}
		catch (Exception e) {
			fn_logger_info(e.getMessage());
			JavaCoreCall j=new JavaCoreCall();
			j.takeScreenShot(driver,"ss",true);
			return null;
		}
		
		
		return new HomePage(driver);
	}


	public void myAddress()
	{
		getLnk_myAddress().click();
	}

	public WebElement getLnk_myAddress() {
		return lnk_myAddress;
	}
	public WebElement Account_Settings() {
		return Account_Setting;
	}
	public WebElement Change_Address() {
		return change_address;
	}

	public void setLnk_myAddress(WebElement lnk_myAddress) {
		this.lnk_myAddress = lnk_myAddress;
	}


	public WebElement getLnk_myAccount() {
		return lnk_myAccount;
	}


	public void setLnk_myAccount(WebElement lnk_myAccount) {
		this.lnk_myAccount = lnk_myAccount;
	}


	public List<WebElement> getSavedAddersses() {
		return savedAddersses;
	}


	public void setSavedAddersses(List<WebElement> savedAddersses) {
		this.savedAddersses = savedAddersses;
	}


	public WebElement getTxt_defaultAddress() {
		return txt_defaultAddress;
	}


	public void setTxt_defaultAddress(WebElement txt_defaultAddress) {
		this.txt_defaultAddress = txt_defaultAddress;
	}


	public WebElement getAddress_UserName() {
		return address_UserName;
	}


	public void setAddress_UserName(WebElement address_UserName) {
		this.address_UserName = address_UserName;
	}


	public boolean myAccountPageValidate()
	{
		Assert.assertTrue(WaitUtil.selMoveToEle(driver, myOrders, 5).isDisplayed());
		Assert.assertTrue(WaitUtil.selMoveToEle(driver, myOrders, 5).isEnabled());
		fn_logger_info("Verified My Order link");

		
		Assert.assertTrue(WaitUtil.selMoveToEle(driver, btnSignOut, 5).isDisplayed());
		Assert.assertTrue(WaitUtil.selMoveToEle(driver, btnSignOut, 5).isEnabled());
		fn_logger_info("Verified Sign Out link");
		
//		Assert.assertTrue(WaitUtil.selMoveToEle(driver, lnk_myAddress, 5).isDisplayed());
//		Assert.assertTrue(WaitUtil.selMoveToEle(driver, lnk_myAddress, 5).isEnabled());
//		fn_logger_info("Verified My Address link");
//		
//		Assert.assertTrue(WaitUtil.selMoveToEle(driver, lnk_myAddress, 5).isDisplayed());
//		Assert.assertTrue(WaitUtil.selMoveToEle(driver, lnk_myAddress, 5).isEnabled());
//		fn_logger_info("Verified Reset Password link");
		
		return true;
	}
	
	
	public void verifyMandatoryAddressField(WebElement parentEle, int i)
	{
		WebElement userName = parentEle.findElement(By.xpath(".//span[@name='name']"));
		Assert.assertFalse(userName.getText().equals(null));
		Assert.assertTrue(WaitUtil.selMoveToEle(driver,userName,1).isDisplayed());
		
		WebElement address_deleteOption=parentEle.findElement(By.xpath(".//span[@class='deleteImsAddress']"));
		Assert.assertTrue(WaitUtil.selMoveToEle(driver,address_deleteOption,1).isDisplayed());
		
		WebElement userAddressLine1=parentEle.findElement(By.xpath(".//span[@name='address1']"));
		Assert.assertFalse(userAddressLine1.getText().equals(null));
		Assert.assertTrue(WaitUtil.selMoveToEle(driver,userAddressLine1,1).isDisplayed());
		
//		WebElement userAddressLine2=parentEle.findElement(By.xpath(".//span[@name='addrss2']"));
//		Assert.assertFalse(userAddressLine2.getText().equals(null));
//		Assert.assertTrue(WaitUtil.selMoveToEle(driver,userAddressLine2,1).isDisplayed());
		
 		WebElement userAddressCity=parentEle.findElement(By.xpath(".//span[@name='city']"));
		Assert.assertFalse(userAddressCity.getText().equals(null));
		Assert.assertTrue(WaitUtil.selMoveToEle(driver,userAddressCity,1).isDisplayed());

		WebElement userAddressState=parentEle.findElement(By.xpath(".//span[@name='state']"));
		Assert.assertFalse(userAddressState.getText().equals(null));
		Assert.assertTrue(WaitUtil.selMoveToEle(driver,userAddressState,1).isDisplayed());
		
		WebElement userAddressZipCode=parentEle.findElement(By.xpath(".//span[@name='zip']"));
		Assert.assertFalse(userAddressZipCode.getText().equals(null));
 		Assert.assertTrue(WaitUtil.selMoveToEle(driver,userAddressZipCode,1).isDisplayed());

		WebElement userAddressMobile=parentEle.findElement(By.xpath(".//span[@name='mobile']"));
		Assert.assertFalse(userAddressMobile.getText().equals(null));
   		Assert.assertTrue(WaitUtil.selMoveToEle(driver,userAddressMobile,1).isDisplayed());
   	    		
		WebElement userAddressMobNumb=parentEle.findElement(By.xpath(".//span[@class='aMobile inline']"));
		Assert.assertFalse(userAddressMobNumb.getText().equals(null));
		Assert.assertTrue(WaitUtil.selMoveToEle(driver,userAddressMobNumb,1).isDisplayed());

		WebElement userAddressEditOption=parentEle.findElement(By.xpath(".//span[@class='editImsAddress']"));
		Assert.assertFalse(userAddressEditOption.getText().equals(null));
		Assert.assertTrue(WaitUtil.selMoveToEle(driver,userAddressEditOption,1).isDisplayed());
		
		fn_logger_info("User Adderss at index "+i+" :: "+ 
						userName.getText()+","+userAddressLine1.getText()+","+
						//userAddressLine2.getText()+","+userAddressCity.getText()+","+userAddressState.getText()+","+
						userAddressZipCode.getText()+","+userAddressMobile.getText()+":"+userAddressMobNumb.getText());
	}
	
	public WebElement getPwdField() {
		return divNewPwd;
	}
	
	public WebElement getLnk_resetPassword() {
		return lnk_resetPassword;
		
	}
	
	public WebElement getSubmitBtn() {
		return btnSubmit;
		
	}
	
	public WebElement getBackBtn() {
		return btnGoBack;
		
	}
	
	public WebElement getResendBtn() {
		return btnResendOtp;
		
	}
	
	public WebElement getFooterDiv() {
		return divFooter;
		
	}

	
}
