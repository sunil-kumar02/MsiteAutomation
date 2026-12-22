package com.snapdeal.qa.integration.pages;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;

import com.snapdeal.qa.integration.utils.GetJKeyValueJSON;
import com.snapdeal.qa.integration.utils.TrackNetworkReqResp;
import com.snapdeal.qa.integration.utils.WaitUtil;

public class FilterPage extends BasePage {

	public FilterPage(WebDriver Driver_ST) {
		PageFactory.initElements(new AjaxElementLocatorFactory(Driver_ST, 8), this);
		this.driver = Driver_ST;
		super.Driver_N = driver;
	}

	@FindBy(xpath = "//ul[@class='filter-list']//a[@role='button']")
	private List<WebElement> ui_filterValueRevamp;
	
	@FindBy(xpath = "//*[contains(text(),'Apply Filters')]")
	private WebElement btn_ApplyFilter;
	
	@FindBy(xpath = "//button[contains(text(),'Clear All')]")
	private WebElement btn_ClearAll;
	
	@FindBy(xpath = "//span[@class='filtersName filterName_h ripplelink']")
	private List<WebElement> availableFilters;

	@FindBy(xpath = "//div[@class='filtersDetail']")
	private List<WebElement> availableFilterDetails;
	
	@FindBy(xpath = "//ul[@class='filter-values']//a/span")
	private List<WebElement> FilterTypes;

	@FindBy(xpath = "//ul[@class='filter-values']//a")
	private List<WebElement> FilterValue;

	@FindBy(css = "div.filters-wrap_hd_selct>a")
 //   @FindBy(xpath = "//body/div[@id='bodyMainWrapper']/div[@id='app-shell']/div[@id='route-container']/div[1]/div[3]/div[3]/div[2]/div[2]/div[2]/div[1]/ul[1]/div[1]/a[1]/span[2]/input[1]")
	private List<WebElement> selectedFilterValue;

	@FindBy(xpath = "//div[@id='hdr-srch-selected-filter']/span")
	private List<WebElement> filterInHeader;

	
	
	///////////////////////////////////////////////// *******************LOCATORS
	///////////////////////////////////////////////// LOC********************//////////////////////////////////////////////////////////////////////

	
		/**
		 * @author kumar.ankush
		 * Below method has been created to validate filter (REVAMP) on API Level
		 * @return
		 * @throws InterruptedException
		 */
		public boolean readFilterRevamp() throws InterruptedException 
		{
				List<String> api_FilterValue = null;
				ArrayList<String> filterValueList =null;
				
				HashMap<String,String> map = new TrackNetworkReqResp(driver).tracking("getDynamicFilters",null,"GET");
				Assert.assertTrue(map.get("RESPONSE CODE").equals("200"));

				if (map.get("RESPONSE CODE").equals("200"))
				{
					api_FilterValue = new GetJKeyValueJSON().GetJKeyValueJSON2(map.get("RESPONSE BODY"),"name");
				}

				for(WebElement e : ui_filterValueRevamp)
				{
					WaitUtil.selAndJSClick(driver, e, 8);
				
					if(e.getText().equalsIgnoreCase("CATEGORY") || e.getText().equalsIgnoreCase("PRICE"))
					{
						Assert.assertTrue(e.isDisplayed());
						Assert.assertTrue(e.isEnabled());
						fn_logger_info("Verified FILTER VALUE (--) :: " +e.getText());				
					}
					else
					{
						filterValueList = new ArrayList<String>();

						for(WebElement value : FilterTypes)
						{
							WaitUtil.urlToChange(driver, 5,"filterDetails");
							filterValueList.add(value.getText());
							Assert.assertTrue(value.isDisplayed());
							Assert.assertTrue(value.isEnabled());
//							Assert.assertTrue(api_FilterValue.contains(value.getText()));
						}
						fn_logger_info("Values against filter "+e.getText()+" :: " +filterValueList);
					}
				}
					return true;	
		}

		
		
		
		/**
		 * @author kumar.ankush
		 * Below method has been created to validate filter (REVAMP) on API Level
		 * @return
		 * @throws InterruptedException
		 */
		public ArrayList<String> selRandomFilter() throws InterruptedException 
		{
			String temp = null;
			String temp2 = null;
			boolean tempBol = false;
			fn_logger_info(String.valueOf(ui_filterValueRevamp.size()));
			for(WebElement e : ui_filterValueRevamp){
				Thread.sleep(1000);
				temp = e.getText();
				
				if(!(temp.equalsIgnoreCase("Category")||temp.equalsIgnoreCase("Price") || temp.equalsIgnoreCase("Brand") || temp.equalsIgnoreCase("Color") ||  temp.equalsIgnoreCase("Discount %") ||  temp.equalsIgnoreCase("Outer Material") ||  temp.equalsIgnoreCase("Closure")) && e.isDisplayed()){
					WaitUtil.selAndJSClick(driver, e, 5);
					fn_logger_info("Clicked on filter name/type :: "+e.getText());

					WaitUtil.explicitWaitByVisibilityOfElement(driver, 5, FilterValue.get(0));
					
					WebElement filterName = null;
					WebElement filterCheckBox = null;
					try {
						filterName = FilterValue.get(0).findElement(By.xpath("./span"));
						filterCheckBox = FilterValue.get(0).findElement(By.xpath(".//input[@type='checkbox' or @type='radio']"));
					} catch (IndexOutOfBoundsException e1) {
						fn_logger_info("No Values against filter selected filter type :: "+temp);

					}
					
					tempBol = filterName.getAttribute("class").contains("disable");
					
					if(!tempBol){
						temp2 = filterName.getText().toUpperCase();
						
						try 
						{
							Thread.sleep(1000);
							WaitUtil.selAndJSClick(driver, filterCheckBox, 5);
//							filterValue.add(temp2);
							fn_logger_info("Selected the filter value :: "+temp2);
						} catch (Exception e1) {
							fn_logger_info("No Values against selected filter type :: "+temp);
							break;
						}
						continue;
					}
				}
			}

			return collectSelectedFilters();
		}

		@FindBy(xpath = "//ul[@class='filter-list']//a")
		WebElement filterlist;

	public ArrayList<String> selRandomFilter2() throws InterruptedException
	{
		List<WebElement> filters = driver.findElements(By.xpath("//ul[@class='filter-list']//a"));

		for(int i=1;i<filters.size();i++){
			filters.get(i).click();
			List<WebElement> subfilters = driver.findElements(By.xpath("//*[@class='align-right']"));
			subfilters.get(0).click();
		}



		return collectSelectedFilters();
	}

		
		
		public ArrayList<String> collectSelectedFilters()
		{
			ArrayList<String> filterValue = new ArrayList<String>();
			
			StringBuilder str = null;
			String temp = null;
			
			for(int i = 0 ; i < selectedFilterValue.size() ; i=i+1)
			{
				temp = selectedFilterValue.get(i).getText().toUpperCase();
				str = new StringBuilder(temp);
				str = str.deleteCharAt(str.length()-1);
				
				filterValue.add(str.toString());
				fn_logger_info("Selected Filter value "+ temp +" verified on filter page.");
			}	
			return filterValue;
		}
		
		
		
		
		
		
		
		
		
		
		
		
		public boolean validateSelectedHeaderFilter(ArrayList<String> lis, WebDriver driver)
		{
			SRPPage obj_srpPage = new SRPPage(driver);

			Assert.assertTrue(obj_srpPage.verifySorryMsg());

			for(int i = 0 ; i < filterInHeader.size() ; i=i+2)
			{
				Assert.assertTrue(lis.contains(filterInHeader.get(i).getText()));
//				fn_logger_info("Filter value is visible in search header "+ temp +" verified on filter page.");
			}	
			return true;
		}


		/**
		 * @author kumar.ankush
		 * @param lis
		 * @param bol
		 * @return
		 */
		public boolean validateSelectedFilterOnFP(ArrayList<String> lis, boolean bol)
		{
			
			if(!bol){
				bol = selectedFilterValue.size() == 0 ;
				Assert.assertTrue(bol);
				fn_logger_info("Applied filters removed successfully");
				return bol;
			}
			
			
			StringBuilder str = null;
			String temp = null;

			if(bol) {
				fn_logger_info("you list size is:: "+lis.size()+" your selectedFileter value is:: "+selectedFilterValue.size());
				Assert.assertTrue(lis.size()==selectedFilterValue.size());
			}
			
			for(int i = 0 ; i < selectedFilterValue.size() && bol ; i=i++)
			{
				temp = selectedFilterValue.get(i).getText().toUpperCase();
				str = new StringBuilder(temp);
				str = str.deleteCharAt(str.length()-1);
				temp.replace("✕","");
				Assert.assertTrue(lis.contains(str.toString()));
				fn_logger_info("Selected Filter value "+ temp +" verified on filter page.");
			}	
			
			return bol;
		}

	public boolean validateSelectedFilterOnFP2(ArrayList<String> lis, boolean bol)
	{

		if(bol){
			bol = selectedFilterValue.size() == 0 ;
			fn_logger_info("Applied filters removed successfully");
			return bol;
		}
		fn_logger_info("Applied filters removed not successfully");
		return !bol;
	}


		public WebElement getBtn_ApplyFilter() {
			return btn_ApplyFilter;
		}




		public void setBtn_ApplyFilter(WebElement btn_ApplyFilter) {
			this.btn_ApplyFilter = btn_ApplyFilter;
		}




		public WebElement getBtn_ClearAll() {
			return btn_ClearAll;
		}




		public void setBtn_ClearAll(WebElement btn_ClearAll) {
			this.btn_ClearAll = btn_ClearAll;
		}
		
		
}
