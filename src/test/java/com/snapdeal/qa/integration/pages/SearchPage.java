package com.snapdeal.qa.integration.pages;

import java.util.ArrayList;
import java.util.List;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.snapdeal.qa.integration.utils.WaitUtil;

public class SearchPage extends BasePage {

	private WebDriver driver;

	public SearchPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		super.Driver_N = driver;
	}
	
	@FindBy(css="#searchModal > div.srcCont.srcCon-ex > div.input-container.srch-ex > input")
	private WebElement searchBarHead;
	
	@FindBy(css = "div.suggestion-dropbox > div.srcContsrcCon-ex")
	private WebElement txtSearchPage;

	@FindBy(xpath = "//span[@class='clear-block']")
	private WebElement txt_SryMsg;
	
	//@FindBy(css = "span.feed-txt")
	@FindBy(xpath = "//span[contains(text(),'You May Also Like')]")
	private WebElement txt_Feed;
	
	@FindAll
	({@FindBy(xpath = "//a//*[@class='thumbnail ']/img"),@FindBy(xpath = "//img[@class=\"preLoadImg contain img-loaded\"]")})
	private List<WebElement> feedProducts;
	
//	@FindBy(xpath = "//div[@class='hdr-srch-wrpr']//div[@class='hdr-srch']//input[@class='width-100 srch js-focus-search']")
//	private WebElement Search_box;

	@FindBy(xpath = "div.hdr-srch-wrpr > div > div")
	private WebElement  Search_box ;
	
	
	@FindBy(xpath = "//div[@id='trend-search-block']")
	private WebElement divTrendingSearchText;

	@FindBy(css = "li.ripplelink.active.pos-relative.trend-results")
	private List<WebElement> trendingSearchResult;

//	@FindBy(xpath="//div[@class='recentSearches']")
	@FindBy(xpath="//*[contains(text(),'Recent Searches')]")
	private WebElement divRecentSearchText;

	@FindBy(css = "ul.mar-5 > a:nth-child(1) > li> span.iconTapText")
	private List<WebElement> firstRecentSearchResult;

	@FindBy(xpath = "//*[@id=\"searchModal\"]/div[1]/input[1]")
	private List<WebElement> Enter;

	@FindBy(xpath = "//*[@id=\"autoSuggest\"]//ul[@class='mar-5']//a//li")
	private List<WebElement> autoSuggestions;
	
	
	@FindBy(xpath = "//div[@id='searchModal']//div[@class='srcCont srcCon-ex']//input[@class='srch srch-box js-search-string srch-ex']")
	private List<WebElement> SearchTextField;
	
	
	@FindBy(xpath = "//div[@class='input-container srch-ex']/input")
	private WebElement new_SearchTextField;
	
	
//	@FindBy(xpath="//span[@class='pincodeVal']")
//	private WebElement pincodeField;

//	@FindBy(xpath = "//input[@id='editedPin']")
	@FindBy(xpath = "//div[@id='serviceability']")
	WebElement editpincode_searchpage;
	

	@FindBy(xpath="//div[@class='autoSuggest']//a")
	private List< WebElement> autosugglist;
	
	@FindBy(id="trend-search-block")
	private WebElement trending_RenoZeroPage;
	
	
	
	
	///////////////////////////////////////////////// *******************LOCATORS
	///////////////////////////////////////////////// LOC********************//////////////////////////////////////////////////////////////////////

	//// INITIALIZATION//////////
	public boolean isInitialized() {
		return txtSearchPage.isDisplayed();
	}

	

	public void select_POG() throws Exception {
		click_Element(Search_box, "Search_box");
	}

	public SRPPage enter_SearchKeyword(String keyword) throws Exception 
	{
		WaitUtil.explicitWaitByVisibilityOfElement(driver, 15, searchBarHead);

		WebElement txtField_searchBox = driver.findElement(By.cssSelector("#searchModal > div.srcCont.srcCon-ex > div.input-container.srch-ex > input")); 
		waitForElementToVisible(txtField_searchBox);
	
		WaitUtil.JSSendKeys(driver, txtField_searchBox, 25, keyword+(Keys.ENTER));
		WaitUtil.sleep(4000);
//		txtField_searchBox.sendKeys(keyword+(Keys.ENTER));
		Assert.assertTrue(WaitUtil.urlToChange(driver, 20,"search"));

		return new SRPPage(driver);

	}

	public SRPPage enter_Keyword(String keyword) throws Exception {
		sendkeys(Search_box, keyword);
		click_enter(Enter.get(0));
		return new SRPPage(driver);

	}
	
	
	public Boolean clickSearchBar() throws Exception {
		try {
			click_Element(Search_box, "Search_box");
			return true;
		} catch (Exception e) {
			fn_logger_fatal(e.getMessage());
			return false;
		}

	}

	public Boolean clickSearchBar(boolean bol) throws Exception 
	{
		if(driver.findElement(By.cssSelector("div.hdr-srch-wrpr > div > div")).isDisplayed())
		{
			Search_box.click();
//			WaitUtil.selMoveToEleClick(driver, Search_box, 5);
//			click_Element(Search_box, "Search_box");
//			Actions act = new Actions(driver);
//			act.moveToElement(driver.findElement(By.cssSelector("div.hdr-srch-wrpr > div > input"))).click().perform();
//			selAndJSClick(driver,driver.findElement(By.cssSelector("#siteHeader > div.hdr-con.pos-relative.header.homeHeader.tabbed-home-header > div.hdr-srch-wrpr > div > input")),10);
			fn_logger_info("Clicked on search bar.");
			return bol;
		}else {
			return false;
		}
	}
	
	
	public Boolean checktrendingSearchesExist(int position) 
	{
		
		
		WaitUtil.explicitWaitByVisibilityOfElement(driver, 5, divTrendingSearchText);
		
		
			//if (divTrendingSearchText.findElement(By.xpath(".//span[@class='srch-head fnt-18']")).getText().contains("Trending")
				//	&& divTrendingSearchText.findElements(By.xpath(".//a")).size() != 0) 
		if (divTrendingSearchText.findElement(By.xpath(".//span[@class='srch-head fnt-18']")).getText().contains("Popular")
				&& divTrendingSearchText.findElements(By.xpath(".//a")).size() != 0) 
			{
				fn_logger_info("TRENDING SEARCHES EXIST");
				return true;

			} 
			else 
			{
				fn_logger_fail("TRENDING SEARCHES DONT EXIST");
				return false;

			}

	}

	public Boolean checkRecentSearchesExist(String keyword) 
	{
		/*WaitUtil.explicitWaitByVisibilityOfElement(driver, 4, divRecentSearchText);
		if (divRecentSearchText.findElement(By.xpath(".//span[@class='srch-head fnt-18']")).getText().contains("Recent Searches")
					&& divRecentSearchText.findElements(By.xpath(".//div[@class='iconTapText']/span")).size()!=0) 
		{
				fn_logger_info("RECENT SEARCH EXIST & Total Keywords :: " +divRecentSearchText.findElements(By.xpath(".//div[@class='iconTapText']/span")).size());
				return true;

		} */
		if (WaitUtil.explicitWaitByVisibilityOfElement(driver, 4, divRecentSearchText).isDisplayed()) {
			fn_logger_info("RECENT SEARCH EXIST & Total Keywords :: " +driver.findElements(By.xpath("//*[@class='recently-searched-item-name']")).size());
			return true;
		}
		else 
		{
				fn_logger_fail("RECENT SEARCH DONT EXIST");
				return false;
		}
	}

	public Boolean checkAutoSuggestions(String keyword) throws Exception {

		String letter[] = keyword.split("");
		
		for (int i = 0; i <= letter.length; i++) 
		{
			String word = letter[i].concat(letter[i + 1]);

			Search_box.sendKeys(keyword);
			// for(int j=0;j<=letter.length;j++)

			Thread.sleep(2000);
			fn_logger_info("Auto Suggestion for " + letter[i] + letter[i + 1]);
			if (autoSuggestions.size() != 0) 
			{
				fn_logger_info("Auto Suggestion Exist " + autoSuggestions.get(i).getText());
			} 
			else
			{
				return false;
			}
		}
		click_enter(Enter.get(0));
		return true;

	}
	
	
	
	
	
	/**
	 * @author kumar.ankush
	 * @param keyword
	 * @return
	 * @throws Exception
	 * @updated by kumud
	 */
	public boolean checkAutoSuggest(String keyword) throws Exception 
	{ 
		
		WaitUtil.explicitWaitByVisibilityOfElement(driver, 5, new_SearchTextField);
		new_SearchTextField.sendKeys(keyword);
		WaitUtil.explicitWaitByVisibilityOfList(driver, 4, autosugglist);
        for (int i = 0; i < autosugglist.size(); i++) {
		System.out.println("Auto Suggestion Exist " +autosugglist.get(i).getText());
		}
	
	return true;
	}

	
	/**
	 * @author kumar.ankush
	 * Dated : 24-July-2020
	 * @throws InterruptedException 
	 */
	public ArrayList<String> trendingWidget(ArrayList<String> tempLi) throws InterruptedException {

//		Assert.assertTrue(trending_RenoZeroPage.findElement(By.cssSelector("div>span.srch-head")).isDisplayed());
		fn_logger_info("Title of Trending widget :: "+trending_RenoZeroPage.findElement(By.cssSelector("div>span.srch-head")).getText());

		List<WebElement> li = trending_RenoZeroPage.findElements(By.cssSelector((" div > a")));
		ArrayList<String> li_trendKeyword = new ArrayList<String>();
		
		fn_logger_info("total keywords available :: "+ li.size());
		
		for(int i = 0 ; i < li.size() ; i++) {
			Assert.assertTrue(li.get(i).isDisplayed());
			Assert.assertTrue(li.get(i).isEnabled());
			li_trendKeyword.add(li.get(i).getText());
			fn_logger_info("verified keyword :: "+ li.get(i).getText());
		}

		//Below it will check that after refresh trending keywords should change
//		Assert.assertFalse(tempLi.retainAll(li_trendKeyword));
		WaitUtil.selAndJSClick(driver,driver.findElement(By.id("refresh-clearall-div")),3);
		fn_logger_info("clicked on referesh trending searches cta and after refresh successfully got new keywords");
		Thread.sleep(1000);
		
		return li_trendKeyword;
	}
	
	
	
	public boolean verifySorryMsg()
	{
		WaitUtil.explicitWaitByVisibilityOfElement(driver, 3, txt_SryMsg);
		return txt_SryMsg.isDisplayed();
	}
	
	public boolean feedAvailablity() throws InterruptedException
	{
		
		WaitUtil.explicitWaitByVisibilityOfElement(driver, 6, txt_Feed);
		return txt_Feed.isDisplayed();
	}
	
	public Integer feedProductsAvailability()
	{
		return feedProducts.size();
	}
	
	
	public WebElement getPincodeDiv() 
	{
		return editpincode_searchpage;
	}
	
}
