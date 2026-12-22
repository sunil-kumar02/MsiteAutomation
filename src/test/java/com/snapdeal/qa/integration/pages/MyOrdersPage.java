package com.snapdeal.qa.integration.pages;

import static org.junit.Assert.assertTrue;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.logging.LogEntry;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;
import org.openqa.selenium.JavascriptExecutor;

import com.snapdeal.qa.integration.utils.CommonOperations;
import com.snapdeal.qa.integration.utils.GetTCDetails;
import com.snapdeal.qa.integration.utils.WaitUtil;

public class MyOrdersPage extends BasePage {

	WebDriver driver;
	HomePage hp;
	HashSet<String> suborderIdHashSet;
	int countSuborderIdForCurrentOrder;
	SuborderDetailsPage suborderDetailsPage;
	String myOrdersURL = "https://m.snapdeal.com/myorders";

	@FindBy(css = "div.myordersContainer>div.orderSingleDiv")
	private List<WebElement> dgdListOfOrders;

	@FindBy(css ="#orders-shell > div > div:nth-child(1) > div")
	private  WebElement mainOrderDiv;

	@FindBy(css ="#orders-shell > div > div:nth-child(1) > div > div.subGroup > div:nth-child(1) > div > div.prodOutrDiv > div.productInfoContainer.clearfix")
	private WebElement productInfoContainer;

	@FindBy(xpath ="//div[@class='orderSingleDiv']")
	private List<WebElement> div_Order;
	
	
	@FindBy(xpath="//div[@class='actionBtn list']")
	private WebElement actionButton;
	
	@FindBy(xpath="//span[@class='cancel-btn']")
	private WebElement cancelPopup;
	
	@FindBy(xpath="//span[@class='ok-btn']")
	private WebElement okayPopup;
	
	@FindBy(xpath="//div[@class='blk reason']")
	private WebElement issueCategoriesDiv;
	
	@FindBy(xpath="//div[@class='productInfoContainer clearfix']//img")
	private List<WebElement> suborderDiv;
	
	
	@FindBy(xpath="//button[@class='cancelButton']")
	private WebElement btn_confirmCancellation;
	
	@FindBy(xpath="//p[@class='cancelRequestType']")
	private WebElement cancellationConfirmedDiv;


	@FindBy(xpath="//select[@id=\'primaryReason\']")
	private WebElement returnIssueCategory;

	@FindBy(css="textarea#commentTxtBox.comments.blk")
	private WebElement comments;

	@FindBy(css="input#uploadImgBtn")
	private WebElement imageUpload;

	@FindBy(xpath="//button[@id='submitReason']")
	private WebElement submitReason;

	@FindBy(xpath="//*[@id='refundBtn']")
	private WebElement returnBtn;

	@FindBy(xpath="//*[@id='continuebutton']")
	private WebElement proceedbtn;

	@FindBy(xpath = "//*[@id='confirmReturnBtn']")
	private WebElement returnButtonfinal;

	@FindBy(xpath="//*[@id=\"replaceBtn\"]")
	private WebElement replaceButtonfinal;

	@FindBy(xpath="//*[@id=\"attribute-select-0\"]")
	private WebElement SelectColor;

	@FindBy(xpath="//*[@id=\"attribute-select-1\"]")
	private WebElement selectSize;

	@FindBy(xpath="//*[@id=\"continuebutton\"]")
	private WebElement confirmReplacement;
	
	@FindBy(xpath="//li[text()='Products For You']")
	private WebElement productsForYouTab;
	
	@FindBy(xpath="//li[text()='Order History']")
	private WebElement ordersHistoryTab;
	
	@FindBy(xpath="//span[@class='icon-back']")
	private WebElement bckBtnMyOrders;
	
	@FindBy(xpath="//i[@id='homeFooter']")
	private WebElement homeFooterOnMyAccntPage;       
	
	@FindBy(xpath=" //span[text()='Products on offer for you']")
	private WebElement homeFeed;
	

	// --------------------------------//locators ends//-------------------------//

	public MyOrdersPage(WebDriver driver)  {
		PageFactory.initElements(new AjaxElementLocatorFactory(driver, 8), this);
		this.driver = driver;
		super.Driver_N = driver;
		suborderIdHashSet = new HashSet<String>();
		countSuborderIdForCurrentOrder = 0;
		longWaitForLoad(driver,mainOrderDiv,4);
	}

	public MyOrdersPage(WebDriver driver, boolean bol)  {
		PageFactory.initElements(new AjaxElementLocatorFactory(driver, 8), this);
		this.driver = driver;
		super.Driver_N = driver;
	}
	
	public MyOrdersPage(WebDriver driver2, String url) {
		this.driver = driver2;
		super.Driver_N = driver2;
		PageFactory.initElements(new AjaxElementLocatorFactory(driver, 8), this);
		
		url = GetTCDetails.getbaseURL()+url;
		fn_logger_info("Redirrecting to :: " + url);
		
		driver.get(url);	}

	public boolean checkOrders() throws Exception {
		try {
			scrollPage(driver);
			WaitForElementsToLoad_Visibility(dgdListOfOrders);
			if (dgdListOfOrders.size() < 0)
				return false;

		} catch (Exception e) {
			return false;
		}
		return true;
	}

	public void comments()

	{ comments.sendKeys("abcdefghijkl"); }

	public WebElement getReturnIssueCategories()

	{ return returnIssueCategory; }
	public void clickSubmitReason()

	{ submitReason.click(); }
	public void setProceedbtn()

	{ proceedbtn.click(); }
	public void returnBtnClick()

	{ returnBtn.click(); }
	public void returnButtonFinal()

	{ returnButtonfinal.click(); }

	public void replaceButtonFinal()

	{ replaceButtonfinal.click(); }

	public void selectColor()
	{
		SelectColor.click();
	}

	public void selectSize()
	{
		selectSize.click();
	}

	public void confirmReplacement()
	{
		//mp.scrollForElementVisibility(WebElement confirmReplacement);
		JavascriptExecutor jse = (JavascriptExecutor)driver;
		jse.executeScript("scroll(0, 250);");

		confirmReplacement.click();
	}

	public boolean checkSubOrders() {
		try {
			List<WebElement> listOfOrders = getListOfAllOrders();
			int sizeofOrders = listOfOrders.size();

			for (int i = 0; i < sizeofOrders&&i<1; i++) {
				WebElement order = listOfOrders.get(i);
				String str = order.findElement(By.className("statesName")).getText();

				if ((!str.contains("REPAY FOR ORDER")) && (!str.contains("ORDER IN PROCESS"))) {
					List<WebElement> listOfSuborders = getListOAllSubOrders(order);
					suborderIdHashSet.clear();
					countSuborderIdForCurrentOrder = 0;
					for (int j = 0; j < listOfSuborders.size(); j++) {
						//scrollForElementVisibility(listOfSuborders.get(j));
						suborderDetailsPage = clickSuborder(listOfSuborders.get(j));

						if (driver.getCurrentUrl().contains("suborder")) {
							String suborderId = suborderDetailsPage.getCurrentSuborderID();
							if (suborderId != "") {
								if (!suborderIdHashSet.contains(suborderId)) {
									suborderIdHashSet.add(suborderId);
									countSuborderIdForCurrentOrder++;
								}
							}
						}
						driver.navigate().to(myOrdersURL);
					}
					if (countSuborderIdForCurrentOrder != listOfSuborders.size())
						return false;
				}
			}

		} catch (Exception e) {
			fn_logger_info(e.getMessage());
			return false;
		}
		return true;
	}

	public List<WebElement> getListOfAllOrders() throws Exception {
		WaitForElementsToLoad_Visibility(dgdListOfOrders);
		return dgdListOfOrders;
	}

	private SuborderDetailsPage clickSuborder(WebElement suborder) throws Exception {
		//clickElementByJS(suborder, driver);
		suborder.click();
		return new SuborderDetailsPage(driver);
	}

	private List<WebElement> getListOAllSubOrders(WebElement order) throws Exception {
		WebElement e=order.findElement(By.className("subGroup"));
		waitForElementToVisible(e);
		
		List<WebElement> e1=e.findElements(By.className("subOrdCardDiv"));
		WaitForElementsToLoad_Visibility(e1);
		
		//List<WebElement> listOfSuborders = order.findElements(By.cssSelector("div.orderSingleDiv div.subGroup div.subOrdCardDiv"));
		return e1;
	}

	public boolean checkMainOrdersExists() throws Exception{
		boolean isMainOrder= false;
		try{
			WaitForElementToLoad_Visibility(mainOrderDiv,driver);
			if(mainOrderDiv.isDisplayed()){
				isMainOrder = true;
			}
			else{
				fn_logger_info("main order not rendered");
			}
		} catch(Exception e){
			fn_logger_info("Exception Occurred "+ e.getMessage());

		}
		return isMainOrder;
	}

	public SuborderDetailsPage productInfoContainerClick(){
		try{
			WaitForElementToLoad_Clickable(productInfoContainer);
			productInfoContainer.click();
		}catch (Exception e){
			fn_logger_info("Exception Occurred: "+ e.getMessage());
			return null;
		}
		return new SuborderDetailsPage(driver);
	}

	public void cancelOrder(){
		try{
			if(checkMainOrdersExists()){
				SuborderDetailsPage suborderDetailsPage= productInfoContainerClick();
				suborderDetailsPage.cancelSuborder();
			}

		} catch(Exception e){
			fn_logger_info("Exception occurred " + e.getMessage());
		}
	}
	
	public HashMap<String, String> apiMyOrdersV2(String apiToTrack) throws InterruptedException
	{
		Thread.sleep(4000);
   		HashMap<String,String> api_ResponseBody = null;
   		
		for (LogEntry entry : driver.manage().logs().get(LogType.PERFORMANCE).getAll()) 
	    {
   			JSONObject jsonObject = new JSONObject(entry.getMessage().toString());
			
   			if(jsonObject.getJSONObject("message").get("method").equals("Network.requestWillBeSent"))
			{
				jsonObject = jsonObject.getJSONObject("message").getJSONObject("params").getJSONObject("request");
				String api_URL = (jsonObject.get("url")).toString();
				
			    	if(api_URL.contains(apiToTrack) && (jsonObject.get("method").equals("POST") || jsonObject.get("method").equals("GET")))
			    	{
			    		HashMap<String, String> api_header = CommonOperations.convertJSON2Map(jsonObject.getJSONObject("headers"));
			    		api_ResponseBody = CommonOperations.getAPI(api_header , null , api_URL);
			    	}
			  }
		}return api_ResponseBody;
	}

	public List<WebElement> getDiv_Order() {
		return div_Order;
	}

	public void setDiv_Order(List<WebElement> div_Order) {
		this.div_Order = div_Order;
	}
	
	public WebElement getActionButton() {
		return actionButton;
		
	}
	
	public WebElement getCancelPopupButton() {
		return cancelPopup;
	}
	

	public WebElement getOkayPopupButton() {
		return okayPopup;
	}
	
	public WebElement getIssueCategories() {
		return issueCategoriesDiv;
	}
	
	public WebElement cancellationConfirmed() {
		return cancellationConfirmedDiv;
	}
	
	public WebElement getbckBtnMyOrders() {
		return bckBtnMyOrders;
	}
	
	public WebElement gethomeFooterOnMyAccntPage() {
		return homeFooterOnMyAccntPage;
	}
	
	public WebElement gethomeFeed() {
		return homeFeed;
	}
	
	public HashMap<String, String> verifyMandatoryFieldsOnUI(WebElement parElement)
	{
		HashMap<String,String> UI_userSingleOrderDetail = new HashMap<String,String>();
		
		//WebElement placedOn = parElement.findElement(By.xpath(".//span[@class='orderPlacedTextInner']"));
		//Assert.assertTrue(placedOn.isDisplayed());
		
//		WebElement placedOnDate = parElement.findElement(By.xpath("//span[@class='orderPlacedDate']"));
//   		Assert.assertTrue(placedOnDate.isDisplayed());
//   		UI_userSingleOrderDetail.put("orderDate", placedOnDate.getText());	

   	//	WebElement orderID = parElement.findElement(By.xpath(".//span[@class='orderId placedOrderId']"));
   	//	Assert.assertTrue(orderID.isDisplayed());
   	//	UI_userSingleOrderDetail.put("orderCode", orderID.getText());
   		
   		WebElement orderIMG = parElement.findElement(By.xpath(".//div[@class='productImg']"));
   		Assert.assertTrue(orderIMG.isDisplayed());
   		
//   		WebElement orderProdName = parElement.findElement(By.xpath(".//span[@class='productName orderProductName']"));
//   		Assert.assertTrue(orderProdName.isDisplayed());
//   		UI_userSingleOrderDetail.put("productName", orderProdName.getText().toUpperCase());
   		
   		WebElement orderStatus = parElement.findElement(By.xpath(".//div[@class='statesName']"));
   		Assert.assertTrue(orderStatus.isDisplayed());
   		
   		WebElement orderActionStatus = parElement.findElement(By.xpath(".//span[@class='deliveryDateText']"));
   		Assert.assertTrue(orderActionStatus.isDisplayed());
   		UI_userSingleOrderDetail.put("status", orderStatus.getText().toUpperCase());
   		
   		WebElement orderActionDate = parElement.findElement(By.xpath(".//span[@class='deliverydateVal']"));
   		Assert.assertTrue(orderActionDate.isDisplayed());
   		UI_userSingleOrderDetail.put("date", orderActionDate.getText());
   		
   		return UI_userSingleOrderDetail;
	}
	
	
	
	public HashMap<String,HashMap<String,String>> fetchOrderDetailsAPI(String str)
	{
		JSONObject jsonObject = new JSONObject(str);
		JSONArray arr = jsonObject.getJSONObject("payload").getJSONArray("orders");
		
		HashMap<String,HashMap<String,String>> API_orderDetails = new HashMap<String,HashMap<String,String>>();
		
		for(int i = 0 ; i < arr.length() ; i++)
		{
			HashMap<String,String> temp_Map = new HashMap<String,String>();
			
			//temp_Map.put("orderDate",arr.getJSONObject(i).get("orderDate").toString());
		//	temp_Map.put("orderCode",arr.getJSONObject(i).get("orderCode").toString());
			//temp_Map.put("productName",arr.getJSONObject(i).getJSONArray("suborderGroups").getJSONObject(0).getJSONArray("suborders").getJSONObject(0).getJSONObject("suborderProductDetails").getString("productName").toUpperCase());
			temp_Map.put("status",arr.getJSONObject(i).getJSONArray("suborderGroups").getJSONObject(0).getJSONObject("currentStatusDetails").getString("status").toUpperCase());
			temp_Map.put("date",arr.getJSONObject(i).getJSONArray("suborderGroups").getJSONObject(0).getJSONArray("datesInfo").getJSONObject(0).getString("date"));
			
		//	API_orderDetails.put(arr.getJSONObject(i).get("orderCode").toString(),temp_Map);
			API_orderDetails.put("Order Detail".toString(),temp_Map);

		}return API_orderDetails;
		
	}

	public List<WebElement> getSuborderDiv() {
		return suborderDiv;
	}

	public void setSuborderDiv(List<WebElement> suborderDiv) {
		this.suborderDiv = suborderDiv;
	}

	public WebElement getBtn_confirmCancellation() {
		return btn_confirmCancellation;
	}

	public void setBtn_confirmCancellation(WebElement btn_confirmCancellation) {
		this.btn_confirmCancellation = btn_confirmCancellation;
	}
	
	
	
	
	/**
	 * @author kumud.01
	 * @throws InterruptedException 
	 */
	public void myOrderPageTabs () throws InterruptedException { 
	
		WaitUtil.urlToChange(driver,"myorders", 5);
		WaitUtil.explicitWaitByVisibilityOfElement(driver, 5, ordersHistoryTab);
		Assert.assertTrue(ordersHistoryTab.isDisplayed());
		Assert.assertTrue(ordersHistoryTab.isEnabled());
		fn_logger_info("successfully verified order history tab on my order page");
		Assert.assertTrue(getProductsForYouTab().isDisplayed());
		Assert.assertTrue(getProductsForYouTab().isEnabled());                       
		fn_logger_info("successfully verified recommended products tab on my order page");
	}
    
	
	/**
	 * @author kumud.01
	 */
	public ArrayList<String> recommProdTabs() {
	      ArrayList<String> lis = new ArrayList<String>();
	      for(WebElement e : driver.findElements(By.xpath("//div[@class='tuple-container']/a")))
	      {
	    	  lis.add(e.getAttribute("href"));
	      }
	      return lis;
	}
	       
	      
	       
	  public ArrayList<String> homePageFeedProds() {
		  ArrayList<String> lis_home = new ArrayList<String>();
	      for(WebElement e : driver.findElements(By.xpath("//div[@class='widget-wrap clearfix mb-20 homeFeedsCt']//a")))
	      {
	    	  lis_home.add(e.getAttribute("href"));
	      }return lis_home;
	}
	  
	
	public WebElement getProductsForYouTab() {
		return productsForYouTab;
	}

	public void setProductsForYouTab(WebElement productsForYouTab) {
		this.productsForYouTab = productsForYouTab;
	}
}