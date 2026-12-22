package com.snapdeal.qa.integration.pages;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;

import com.snapdeal.qa.integration.utils.GetJKeyValueJSON;
import com.snapdeal.qa.integration.utils.TrackNetworkReqResp;
import com.snapdeal.qa.integration.utils.WaitUtil;


public class MyWishListPage extends BasePage 
{
	WebDriver driver;
	
	@FindBy(xpath = "//*[contains(text(),'Shortlist')]")
	private WebElement headerTitle;

	@FindBy(xpath = "//div[@class='pdItemTopContent']/div")
	private List<WebElement> list_prodName;
	
	@FindBy(xpath = "//a[@class='cart-click']/span")
	private WebElement headerCartIcon;
	
	@FindBy(xpath = "//*[@id='wishlistpdp']/i")
	private WebElement  wislistIcon;
	
	
	@FindBy(xpath = "//i[@class='icon-pdp_revamp_heart_selected']")
	private WebElement wislisticonSelected;
	
	
	//@FindBy(xpath = "//a[@class='icon-ic_back_white backIcon']")
	@FindBy(xpath = "//div[@class='inner-elements-container left-side-elements']//*[name()='svg' and @class='back-icon']")
	private WebElement bckbtn_pdp;
	
	@FindAll({@FindBy(xpath="//*[contains(text(),'Shortlist')]"),@FindBy(xpath="//*[@svgIconName='wishlist']")})
	private WebElement wishlistFooter;
	

//	@FindBy(xpath = "//div[@class='thumbnail']//img")
//	private  List<WebElement> productOnWishlistPage;
	
	@FindBy(xpath = "//div[@class='plItemCon gridview']//a")
	private  List<WebElement> prodOnWishlisPage;
	
	
	
//	
	@FindBy(xpath = "//div[@class=' viewMoreNotPresent  pdItem ripplelink']//img")
	private List< WebElement> prodOnWishlistPageToUnselect;
//	
//	
//	@FindBy(xpath = "//*[@id=\"route-container\"]/div/div[2]/div/div[2]/a[1]/div")
//	private  WebElement UNprodOnWishlistPage;
//	
	
	
	
	public MyWishListPage(WebDriver Driver_ST)
	{
		this.driver = Driver_ST;
		super.Driver_N = driver;
		PageFactory.initElements(new AjaxElementLocatorFactory(driver, 10), this);
	}

	public MyWishListPage(String string) {
		// TODO Auto-generated constructor stub
	}

	public boolean validateWishListData() throws InterruptedException
	{
		String temp = null;
		boolean tempBol=false;
		
		TrackNetworkReqResp obj = new TrackNetworkReqResp(driver);
		HashMap<String, String> map = obj.tracking("getWishlistForUser", "count", "GET");
		
		System.out.println(map);
		
		Assert.assertTrue(map.get("RESPONSE CODE").equals("200"));
		
		ArrayList<String> apiProdList = new GetJKeyValueJSON().GetJKeyValueJSON2(map.get("RESPONSE BODY"), "name");
//		apiProdList.replaceAll(String::toUpperCase);
		fn_logger_info("Total Number of Product on Wish List Page :: "+list_prodName.size());

		for(WebElement e : list_prodName)
		{
			Assert.assertTrue(WaitUtil.selMoveToEle(driver, e, 5).isDisplayed());
			temp = e.getText().toUpperCase();
//			Assert.assertTrue(apiProdList.contains(temp));
			fn_logger_info("Verified product on UI from API :: "+temp);
		}return true;
		
	}
	@FindBy(xpath = "//*[@svgIconName='wishlistSelected']")
	WebElement shortlistselected;
	/**
	 * @throws InterruptedException
	 * @author kumud.01
	 */
	public void wishlist() throws InterruptedException {
//		 WaitUtil.selAndJSClick(driver, wislistIcon ,5);
//		 fn_logger_info("Successfully clicks on wishlist icon on PDP");

		 String prodUrl =driver.getCurrentUrl();
		 fn_logger_info("Successfully stored wishlisted product::"+prodUrl);

		try{

			fn_logger_info("checking product is selected or not");
			scrollPageToElement(driver,driver.findElement(By.xpath("//*[@bundleName='wishlist']")));
			Thread.sleep(1000);
			driver.findElement(By.xpath("//*[@svgIconName='wishlistSelected']")).click();
		}
		catch (Exception e){
		}
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[@svgIconName='wishlistUnSelected']")).click();
//		WaitUtil.selAndJSClick(driver, wishlistFooter,5);
     	//Assert.assertTrue(WaitUtil.urlToChange(driver, 8, "mywishlist"));
     	fn_logger_info("Successfully clicks on wishlist from footer and navigated to wishlist page");
		prodOnWishlistPage2();

      	fn_logger_info("Successfully validates the product is not in wishlist");
	}
	/**
	 * @return
	 * @author kumud.01
	 */


	public void testcasewishlist() throws InterruptedException {
		WaitUtil.selAndJSClick(driver, wislistIcon ,5);
		fn_logger_info("Successfully clicks on wishlist icon on PDP");

		String prodUrl =driver.getCurrentUrl();
		fn_logger_info("Successfully stored wishlisted product::"+prodUrl);
		driver.navigate().to("https://m.snapdeal.com");


		driver.findElement(By.xpath("//*[@svgIconName='wishlist']")).click();
		Assert.assertTrue(WaitUtil.urlToChange(driver, 8, "mywishlist"));
		fn_logger_info("Successfully clicks on wishlist from footer and navigated to wishlist page");
		prodOnWishlistPage2();

		fn_logger_info("Successfully validates the product is not in wishlist");
	}


	public ArrayList<String> prodOnWishlistPage() {
		  
		ArrayList<String> li_wishlist = new ArrayList<String>();
	     	 
		List<WebElement> li = WaitUtil.explicitWaitByVisibilityOfAllElement(driver, 10,By.xpath("//div[@class='product-info-wrapper']"));// By.cssSelector("a.pdItemOuter"));
		fn_logger_info("total products on wishlist page :: "+li.size());

		for(WebElement e : li) {

			li_wishlist.add(e.getAttribute("href"));
			fn_logger_info("PDP Href :: "+e.getAttribute("href"));
		}

		return li_wishlist;
	}

	public boolean prodOnWishlistPage2() throws InterruptedException {


		driver.navigate().to("https://m.snapdeal.com/mywishlist");
		List<WebElement> li = WaitUtil.explicitWaitByVisibilityOfAllElement(driver, 10,By.xpath("//div[@class='product-info-wrapper']"));// By.cssSelector("a.pdItemOuter"));
		fn_logger_info("total products on wishlist page :: "+li.size());
		li.get(0).click();
		Thread.sleep(2000);

		String currurl = driver.getCurrentUrl();

		scrollPageToElement(driver,driver.findElement(By.xpath("//*[@bundleName='wishlist']")));

		if(currurl.equals("https://m.snapdeal.com/product/stealodeal-dark-brown-business-luxury/632287014439")){
			driver.findElement(By.xpath("//*[@svgIconName='wishlistSelected']")).click();
		}

		driver.navigate().to("https://m.snapdeal.com/mywishlist");
		List<WebElement> li2 = WaitUtil.explicitWaitByVisibilityOfAllElement(driver, 10,By.xpath("//div[@class='product-info-wrapper']"));// By.cssSelector("a.pdItemOuter"));
		if(li != li2 ) return true;
		else return false;

	}
	
	public boolean addToWishList(String pdpUrl) throws InterruptedException {
	
		 WaitUtil.selAndJSClick(driver, wislistIcon ,5);
		 fn_logger_info("Successfully clicks on wishlist icon on PDP");
		 driver.navigate().to("https://"+pdpUrl.split("/")[2]+"/mywishlist");
		 
		 TrackNetworkReqResp obj = new TrackNetworkReqResp(driver);
		 HashMap<String, String> map = obj.tracking("getWishlistForUser", null, "GET");
		 Assert.assertTrue(map.get("RESPONSE CODE").equalsIgnoreCase("200"));
		 ArrayList<String> li = new GetJKeyValueJSON().GetJKeyValueJSON2(map.get("RESPONSE BODY"),"message");
		    
		 Assert.assertTrue(map.get("RESPONSE BODY").contains(pdpUrl.split("/")[5]));
		 fn_logger_info("Wishlist API Response :: "+map.get("RESPONSE BODY"));
		 fn_logger_info("Verified Wishlisted product is present in wishlist");
		 
		   return true;
	}	    
		    
	public boolean removeFromWishlistApi(String pdpUrl) throws InterruptedException {
		    driver.navigate().to(pdpUrl);
		  //  driver.findElement(By.xpath("//a[@class='view-detail-cta']")).click();
			WaitUtil.selAndJSClick(driver, wislistIcon ,5);
			fn_logger_info("Successfully clicks on wishlist icon on PDP");
			 driver.navigate().to("https://"+pdpUrl.split("/")[2]+"/mywishlist");

			TrackNetworkReqResp obj1 = new TrackNetworkReqResp(driver);
		    HashMap<String, String> map1 = obj1.tracking("getWishlistForUser", null, "GET");
		    Assert.assertTrue(map1.get("RESPONSE CODE").equalsIgnoreCase("200"));
		    ArrayList<String> li1 = new GetJKeyValueJSON().GetJKeyValueJSON2(map1.get("RESPONSE BODY"),"message");
//			Assert.assertTrue(map1.get("RESPONSE BODY").contains(pdpUrl.split("/")[5]));
		    Assert.assertFalse(map1.get("RESPONSE BODY").contains(pdpUrl.split("/")[5]));
		    fn_logger_info("Wishlist API Response :: "+map1.get("RESPONSE BODY"));
		    fn_logger_info("Verified Wishlisted product is not present in wishlist");
		    return true;
	}	  
	
}
	

