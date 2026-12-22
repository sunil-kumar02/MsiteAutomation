package com.snapdeal.qa.integration.LinksStatusOnDiscoveryPages;

import com.snapdeal.qa.integration.pages.GrowthPage;
import com.snapdeal.qa.integration.pages.LoginPage;
import com.snapdeal.qa.integration.pages.PdpPage;
import com.snapdeal.qa.integration.testcases.BaseTest;
import com.snapdeal.qa.integration.utils.*;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class FindBrokenLinks extends BaseTest
{

	HelperBrokenLinks obj_helper,obj_helper2;
	GrowthPage gr;
	PdpPage page;
	LoginPage lp;

	
	
	@Test(priority=0,description="This will verify broken links on a given page.")
	public void homePage() 
	{
		GetTCDetails.setsystemDetails(JavaCoreCall.sytemDetails(myThreaddriver.get() , baseURL));
		GetTCDetails.setMethodName(new Object() {}.getClass().getEnclosingMethod().getName(),this.getClass().getSimpleName());
		Assert.assertTrue(obj_helper.brokenLinks("/",new Object() {}.getClass().getEnclosingMethod().getName()));
	}
	
	//SEARCH SAREES
	@Test(priority=1,description="This will verify broken links on a given page.")
	public void srchKeySarees()
	{
		GetTCDetails.setMethodName(new Object() {}.getClass().getEnclosingMethod().getName(),this.getClass().getSimpleName());
		Assert.assertTrue(obj_helper.brokenLinks("search?keyword=saares&categoryXPath=ALL",
												  new Object() {}.getClass().getEnclosingMethod().getName()));
	}
	
	//SEARCH ASTERIK
	@Test(priority=2,description="This will verify broken links on a given page.")
	public void srchKeyAsterik()
	{
		GetTCDetails.setMethodName(new Object() {}.getClass().getEnclosingMethod().getName(),this.getClass().getSimpleName());
		Assert.assertTrue(obj_helper.brokenLinks("search?keyword=*&categoryXPath=ALL",
												  new Object() {}.getClass().getEnclosingMethod().getName()));
	}
	
	//SEARCH BAGS
	@Test(priority=3,description="This will verify broken links on a given page.")
	public void srchKeyBags()
	{
		GetTCDetails.setMethodName(new Object() {}.getClass().getEnclosingMethod().getName(),this.getClass().getSimpleName());
		Assert.assertTrue(obj_helper.brokenLinks("search?keyword=bags&categoryXPath=ALL",
												  new Object() {}.getClass().getEnclosingMethod().getName()));
	}
	
	//SEARCH MOBILES
	@Test(priority=4,description="This will verify broken links on a given page.")
	public void srchKeyMobiles()
	{
		GetTCDetails.setMethodName(new Object() {}.getClass().getEnclosingMethod().getName(),this.getClass().getSimpleName());
		Assert.assertTrue(obj_helper.brokenLinks("search?keyword=mobiles&categoryXPath=ALL",
												  new Object() {}.getClass().getEnclosingMethod().getName()));
	}
	
	//BRAND PAGE
	@Test(priority=5,description="This will verify broken links on a given page.")
	public void brandPage()
	{
		GetTCDetails.setMethodName(new Object() {}.getClass().getEnclosingMethod().getName(),this.getClass().getSimpleName());
		Assert.assertTrue(obj_helper.brokenLinks("brand/all",
												  new Object() {}.getClass().getEnclosingMethod().getName()));
	}
	
	//OFFERS PAGE
	@Test(priority=6,description="This will verify broken links on a given page.")
	public void offerPage()
	{
		GetTCDetails.setMethodName(new Object() {}.getClass().getEnclosingMethod().getName(),this.getClass().getSimpleName());
		Assert.assertTrue(obj_helper.brokenLinks("offers/top_trending_deals",
												  new Object() {}.getClass().getEnclosingMethod().getName()));
	}
	
	//SEARCH SMART WATCH
	@Test(priority=7,description="This will verify broken links on a given page.")
	public void srchKeySmartWatch()
	{
		GetTCDetails.setMethodName(new Object() {}.getClass().getEnclosingMethod().getName(),this.getClass().getSimpleName());
		Assert.assertTrue(obj_helper.brokenLinks("search?keyword=smartwatch&categoryId=0",
												  new Object() {}.getClass().getEnclosingMethod().getName()));
	}
	
	
	//CATEGORIES ALL PAGE
	@Test(priority=8,description="This will verify broken links on a given page.")
	public void allCategoriesPage()
	{
		GetTCDetails.setMethodName(new Object() {}.getClass().getEnclosingMethod().getName(),this.getClass().getSimpleName());
		Assert.assertTrue(obj_helper.brokenLinks("categories/all",
												  new Object() {}.getClass().getEnclosingMethod().getName()));
	}
	//Broken Links for Homepage Tabs
	//Popular tab
	@Test(priority=9,description="This will verify broken links on a Popular Tab Page.")
	public void hpPopularTab()
	{
		GetTCDetails.setMethodName(new Object() {}.getClass().getEnclosingMethod().getName(),this.getClass().getSimpleName());

		Assert.assertTrue(obj_helper.brokenLinks("",
				new Object() {}.getClass().getEnclosingMethod().getName()));
	}
//Men Tab Homepage
	@Test(priority=10,description="This will verify broken links on a Men Tab Page.")
	public void hpMenTab()
	{
		GetTCDetails.setMethodName(new Object() {}.getClass().getEnclosingMethod().getName(),this.getClass().getSimpleName());

		Assert.assertTrue(obj_helper.brokenLinks("?tabid=2000",
				new Object() {}.getClass().getEnclosingMethod().getName()));
	}

//Women Tab
@Test(priority=11,description="This will verify broken links on a Men Tab Page.")
public void hpWomenTab()
{
	GetTCDetails.setMethodName(new Object() {}.getClass().getEnclosingMethod().getName(),this.getClass().getSimpleName());

	Assert.assertTrue(obj_helper.brokenLinks("?tabid=3000",
			new Object() {}.getClass().getEnclosingMethod().getName()));
}

//Baby And Kids Tab Page
	@Test(priority=12,description="This will verify broken links on a Baby And Kids Tab Page.")
	public void hpBabyAndKidsTab()
	{
		GetTCDetails.setMethodName(new Object() {}.getClass().getEnclosingMethod().getName(),this.getClass().getSimpleName());

		Assert.assertTrue(obj_helper.brokenLinks("?tabid=7000",
				new Object() {}.getClass().getEnclosingMethod().getName()));
	}
//HealthAndBeautyTab

	@Test(priority=13,description="This will verify broken links on a Health And Beauty Tab Page.")
	public void hpHealthAndBeautyTab()
	{
		GetTCDetails.setMethodName(new Object() {}.getClass().getEnclosingMethod().getName(),this.getClass().getSimpleName());

		Assert.assertTrue(obj_helper.brokenLinks("?tabid=7000",
				new Object() {}.getClass().getEnclosingMethod().getName()));
	}
//Home And Living Tabs

	@Test(priority=14,description="This will verify broken links on a Home And Living Tab Page.")
	public void hpHomeAndLivingTab()
	{
		GetTCDetails.setMethodName(new Object() {}.getClass().getEnclosingMethod().getName(),this.getClass().getSimpleName());

		Assert.assertTrue(obj_helper.brokenLinks("?tabid=5000",
				new Object() {}.getClass().getEnclosingMethod().getName()));
	}

	//Electronic Tab Page

	@Test(priority=15,description="This will verify broken links on a Electronics Tab Page.")
	public void hpElectronics()
	{
		GetTCDetails.setMethodName(new Object() {}.getClass().getEnclosingMethod().getName(),this.getClass().getSimpleName());

		Assert.assertTrue(obj_helper.brokenLinks("?tabid=4000",
				new Object() {}.getClass().getEnclosingMethod().getName()));
	}
//Funky Products Tab
	@Test(priority=16,description="This will verify broken links on a Funky Products Tab Page.")
	public void hpFunkyProductsTab()
	{
		GetTCDetails.setMethodName(new Object() {}.getClass().getEnclosingMethod().getName(),this.getClass().getSimpleName());

		Assert.assertTrue(obj_helper.brokenLinks("?tabid=8000",
				new Object() {}.getClass().getEnclosingMethod().getName()));
	}
	//For You tab Page
	@Test(priority=17,description="This will verify broken links on a For You Tab Page.")
	public void hpForYouTab()
	{
		GetTCDetails.setMethodName(new Object() {}.getClass().getEnclosingMethod().getName(),this.getClass().getSimpleName());

		Assert.assertTrue(obj_helper.brokenLinks("?tabid=1500",
				new Object() {}.getClass().getEnclosingMethod().getName()));
	}

	@BeforeMethod
	public void setCssonfig()
	{
		obj_helper = new HelperBrokenLinks(myThreaddriver.get(),baseURL);
	}
	
	@AfterClass
	public void createCustomTable()
	{
		GetTCDetails.setReportSubject("Msite Broken Links ");
		new TabularBifurcatedReport().createTableForBrokenLinks(HelperBrokenLinks.brokenLinkCaseDetail);
		//new TabularBifurcatedReport();
		System.out.println("STATUS OF BROKEN LINKS >> MAP >> FROM TEST CASE >> "+HelperBrokenLinks.brokenLinkCaseDetail);

	}
	

	/*
	 * @author vikas.kumar10
	 * @updated By: ashuvendra.patwa
	 */
	@Test(priority=8,description="This Testcase will give all the .js,.css,.png,.ico and requests for userSession")
	public void userSessionTrack() throws Exception
	{
	   GetTCDetails.setMethodName(new Object() {}.getClass().getEnclosingMethod().getName(),this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
	    gr=new GrowthPage(myThreaddriver.get());
		gr.loginFlow("rohanjoom448@gmail.com", "qt@143");
		
		fn_logger_info("****************************All the links on HomePage******************************");
		Assert.assertTrue(obj_helper.brokenLinksForSession(new Object() {}.getClass().getEnclosingMethod().getName()));
		VerifyURLRespCode.tracking(myThreaddriver.get());
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		obj_helper.getDataFromNetworkRequest();
		
		fn_logger_info("****************************All the links on Pdp page******************************");
		page=new PdpPage(myThreaddriver.get(),"/sambhav-deals-pu-tan-formal/670993774775");
		VerifyURLRespCode.tracking(myThreaddriver.get());
		Assert.assertTrue(obj_helper.brokenLinksForSession(new Object() {}.getClass().getEnclosingMethod().getName()));
		obj_helper.getDataFromNetworkRequest();
		
		
		fn_logger_info("****************************All the links on checkoutPage******************************");
	    page=new PdpPage(myThreaddriver.get());
	    WaitUtil.selAndJSClick(myThreaddriver.get(), page.getBtn_buyNow(),2);
		VerifyURLRespCode.tracking(myThreaddriver.get());
	    Assert.assertTrue(obj_helper.brokenLinksForSession(new Object() {}.getClass().getEnclosingMethod().getName()));
	    obj_helper.getDataFromNetworkRequest();
	    
	    fn_logger_info("****************************All the links on ThankYouPage******************************");
	    myThreaddriver.get().get(baseURL+"purchaseMobileComplete?order=35311392046&amount=70&code=3008e8cb64fc251649b479772e81bb0b&amf=70");
		VerifyURLRespCode.tracking(myThreaddriver.get());
	    Assert.assertTrue(obj_helper.brokenLinksForSession(new Object() {}.getClass().getEnclosingMethod().getName()));
	    obj_helper.getDataFromNetworkRequest();
	    
		
	}
	
}
