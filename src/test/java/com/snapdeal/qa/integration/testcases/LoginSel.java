package com.snapdeal.qa.integration.testcases;

import static org.testng.Assert.assertTrue;

import java.util.List;

import com.github.yunusmete.stf.api.STFService;
import com.github.yunusmete.stf.api.ServiceGenerator;
import com.github.yunusmete.stf.model.Device;
import com.github.yunusmete.stf.rest.DeviceResponse;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Optional;
import org.testng.annotations.Test;

import com.snapdeal.qa.integration.dataProvider.BSDataProvider;
import com.snapdeal.qa.integration.pages.HomePage;
import com.snapdeal.qa.integration.pages.LoginPage;
import com.snapdeal.qa.integration.pages.MyAccountPage;
import com.snapdeal.qa.integration.pages.MyOrdersPage;
import com.snapdeal.qa.integration.pages.MyWishListPage;
import com.snapdeal.qa.integration.utils.GetTCDetails;


public class LoginSel  {
//extends BaseTest
	
	
	HomePage hp;
	WebDriver driver1 = null;
	LoginPage login = null;
	MyAccountPage obj_myAccount=null;
	MyOrdersPage obj_MyOrdersPage=null;
	MyWishListPage obj_MyWishListPage=null;
	
	private static final String ACCESS_TOKEN = System.getenv("LOGIN_ACCESS_TOKEN");

	
	/**
	 * @author kumar.ankush
	 * Basically used to pass current test class name in Beforemethod  of BaseTest or in configuration
	 */
	@BeforeClass
	public void abc() {
		GetTCDetails.setCurrentClassName2(this.getClass().getSimpleName());
	}
	
	/**
	 * @author kumar.ankush
	 * Dated : 1-October-2019
	 * @throws Exception
	 */
	@Test(dataProvider = "bsData", dataProviderClass = BSDataProvider.class,
			enabled = true, description = "Validate Errors on login page with valid registered mobile and invalid OTP", priority=3)
	public void lpErrorValidMobileAndInvalidOTP(@Optional("") Object o) throws Exception {
//		methodName = new Object() {}.getClass().getEnclosingMethod().getName();
//		setupBSCloud(o,methodName);
//		GetTCDetails.setMethodName(methodName,this.getClass().getSimpleName());
//
//		login = new LoginPage(myThreaddriver.get(), baseURL+"signin");
//		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
//		Assert.assertTrue(login.validateStaticContent(false));
//
//		WaitUtil.JSSendKeys(myThreaddriver.get(), login.getUserIdFieldNew(), 5,"9643777233");
//		WaitUtil.selAndJSClick(myThreaddriver.get(), login.getContinueButton1(), 5);
//		WaitUtil.selAndJSClick(myThreaddriver.get(), login.getBtn_loginWithOutPass(), 5);
//		
//		Assert.assertTrue(login.getTxt_OTPTime().isDisplayed());
//		Assert.assertTrue(login.getLnk_otpGoBack().isDisplayed());
//		Assert.assertTrue(login.getLnk_otpGoBack().isEnabled());
//		Assert.assertTrue(login.getTxt_MobNumber().isDisplayed());
//		Assert.assertTrue(login.getTxt_MobNumber().getText().contains("9643777233"));
//		
//		WaitUtil.JSSendKeys(myThreaddriver.get(), login.getTxt_ipOTP(), 5, "0000");
		
		
		
		
		
		
	
//		String expectedErrorValue = "\""+"Incorrect verification code"+"\"";
//		boolean bol = login.validateErrors("error", true).contains(expectedErrorValue);
//		Assert.assertTrue(bol);
//		Assert.assertTrue(login.validateStaticContent(true));

	}
	
	
	
	   public static void main(String[] args) 
	   {
		  System.out.println("STARTED ");
		   
	      STFService service = ServiceGenerator.createService(STFService.class, "http://stf.snapdeal.io/api/v1", ACCESS_TOKEN);
	      DeviceResponse devices = service.getDevices();
	    	
	      
	      
	      List<Device> deviceList = devices.getDevices();
	      
	      System.out.println(">>>>>>>>>>>> "+deviceList.size());
	      for (Device device : deviceList) 
	      {
	    	  if(device.getSerial().equalsIgnoreCase("00c309d93dbba1b2"))
	    	  {
	    		  System.out.println(device.getOperator() + " <> "+ device.isPresent() +" <> "+device.getNetwork() +" <> "+device.getSerial());
	    		  
	    	  }
	    	  
	      }
	      
	      System.out.println("STOPPED ");


	      
	   }
	
	
	
}