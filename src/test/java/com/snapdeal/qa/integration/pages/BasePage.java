package com.snapdeal.qa.integration.pages;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.StringTokenizer;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestContext;
import org.testng.ITestResult;
import org.testng.Reporter;
import org.testng.internal.IResultListener;

import com.snapdeal.qa.integration.config.Config;
import com.snapdeal.qa.integration.utils.ExcelReader;
import com.snapdeal.qa.integration.utils.FileUtil;
import com.snapdeal.qa.integration.utils.log4jclass;

public class BasePage extends log4jclass {

	public WebDriver Driver_N;

	public static ExcelReader excel = new ExcelReader("./TestData/TestData.xlsx");
	
	String cookieFilePath = System.getProperty("user.dir") + FileUtil.separator
			+ FileUtil.getConstantValue("cookieFile");

	public static ThreadLocal<WebDriver> Driver_TL = new ThreadLocal<WebDriver>();

	Connection connection;
	String sql;
	ResultSet resultSet;

	String cellVal = "";
	int counter = 0;
	String PageID;
	boolean passFail_Flag;

	static boolean flag = false;

	String result;
	String thread = null;
	String Final_Result;
	WebDriver driver = null;
	WebDriver driver1 = null;
	WebDriver driver2 = null;
	WebDriver driver3 = null;
	private String baseURL;

	Cookie ck;

	public void navigateTohomepage(WebDriver Driver_ST) throws Exception
	{
		try 
		{
			Driver_ST.manage().deleteAllCookies();
			Driver_ST.navigate().refresh();
			Config config = Config.getInstance();
			baseURL = config.getConfig("baseURL");
			Driver_ST.navigate().to(baseURL);
			fn_logger_info("HOMEPAGE OPENED");
			Driver_TL.set(Driver_ST);
		} catch (Exception e) {
			fn_logger_fatal("HOMEPAGE NOT AVAILABLE");
		}
	}

	public void navigateToPdpPage(WebDriver Driver_ST) throws Exception {

		Driver_ST.manage().deleteAllCookies();
		Driver_ST.navigate().refresh();
		Driver_ST.navigate().to("https://m.snapdeal.com/product/connect-type-c-female-to/5764608147111042173");
		fn_logger_info("PDP Page OPENED");
		Driver_TL.set(Driver_ST);

	}

	public void enter_Data(WebElement element, String text_tobeEnetered) throws Exception {
		poolingWaitForElt(Driver_N, element, 8);
		element.clear();
		element.sendKeys(text_tobeEnetered);
		fn_logger_info("Text to be entered--->" + text_tobeEnetered);
		if (text_tobeEnetered.equals(""))
			text_tobeEnetered = "Nothing";

	}

	public void enter_Data(WebElement element, String text_tobeEnetered, boolean isLoginPage) throws Exception {
		// poolingWaitForElt(Driver_N, element, 15 );
		poolingWaitForEltVisibility(Driver_N, element, 10, isLoginPage);
		element.clear();
		// Thread.sleep(10000);
		element.sendKeys(text_tobeEnetered);
		fn_logger_info("Text to be entered--->" + text_tobeEnetered);
		if (text_tobeEnetered.equals(""))
			text_tobeEnetered = "Nothing";

	}

	public void enter_Data_Chars(WebElement element, String text_tobeEnetered) throws Exception {
		WaitForElementToLoad_Clickable(element);
		Thread.sleep(2000);
		// element.clear();

		for (int i = 0; i < text_tobeEnetered.length(); i++) {
			char c = text_tobeEnetered.charAt(i);
			String s = new StringBuilder().append(c).toString();
			Thread.sleep(1000);
			Driver_N.findElement(By.cssSelector("input.srch.srch-box.js-search-string")).sendKeys(s);
		}
		fn_logger_info("Text to be entered--->" + text_tobeEnetered);
		if (text_tobeEnetered.equals(""))
			text_tobeEnetered = "Nothing";

	}

	public void click_Element(WebElement element, String Button_Name) throws Exception 
	{
		fn_WaitForElementToLoad_Clickable(element);
		try 
		{
			element.click();

		} catch (Exception e) 
		{
			try 
			{
				clickElementByJS(element, Driver_N);
			} 
			catch (Exception e2) 
			{
				fn_logger_info("Element could not be found:" + element.getText());
				throw e2;
			}
		}

	}

	public void sendkeys(WebElement ele, String val) throws InterruptedException {
		ele.clear();
		while (true) {
			ele.sendKeys(val);
			if (ele.getAttribute("value").equals(val))
				break;
			else {
				ele.clear();
				Thread.currentThread();
				Thread.sleep(3000);
			}
		}

		Thread.currentThread();
		Thread.sleep(2000);
	}

	public void WaitForElementToLoad_Clickable(WebElement element) throws Exception {
		try {
			WebDriverWait wt = new WebDriverWait(Driver_N, 8);
			wt.until(ExpectedConditions.elementToBeClickable(element));
			fn_logger_info("Element FOUND - " + element);
		} catch (Exception e) {
			fn_logger_info(e.getMessage());
			throw e;
		}
	}

	public void fn_WaitForElementToLoad_Clickable(final WebElement element) throws Exception 
	{
		try 
		{
			WebDriverWait wt = new WebDriverWait(Driver_N, 5);
			wt.until(ExpectedConditions.elementToBeClickable(element));
		} 
		catch (Exception e) 
		{
			fn_logger_fatal(e.getMessage());
			throw e;
		}
	}
	
	public void moveMouseToElementSendKey(WebElement element, String keyword) throws Exception {
		Actions actions = new Actions(Driver_N);
		actions.moveToElement(element);
		actions.sendKeys(keyword);
		actions.build().perform();

	}


	public void click_enter(WebElement element) throws Exception {
		element.sendKeys(Keys.RETURN);

	}

	public void fn_selectListValue(List<WebElement> traverseList, int pogValue) throws Exception {
		try {
			fn_logger_info("Size Of list---------->" + traverseList.size());
			if (traverseList.size() != 0) {
				fn_logger_info("Value to traverese---------->" + pogValue);
				traverseList.get(pogValue).click();
				Thread.sleep(2000);
			} else {
				fn_logger_info("Traverse List is empty");
				fn_logger_fail("Traverse List is empty");

			}
		} catch (Exception e) {
			fn_logger_fatal("Exception while traversing list" + e.getMessage());
		}

	}

	public void waitForElementToVisible(WebElement element) throws Exception {
		try {
			WebDriverWait wt = new WebDriverWait(Driver_N, 5);
			wt.until(ExpectedConditions.visibilityOf(element));
			int count = 0;

			while (count < 2 && !isVisibletrue(element)) {
				askDriverRoWait(2000);
				count++;
			}
			fn_logger_info("Element FOUND - " + element.getText());
		} catch (Exception e) {
			fn_logger_info("Element NOT FOUND - " + element);
			throw e;
		}
	}

	
	public void waitForElementToVisible(WebElement element, int waitTime) throws Exception {
		try {
			WebDriverWait wt = new WebDriverWait(Driver_N, waitTime);
			wt.until(ExpectedConditions.visibilityOf(element));
			int count = 0;

			while (count < 5 && !isVisibletrue(element)) {
				askDriverRoWait(2000);
				count++;
			}
			fn_logger_info("Element FOUND - " + element.getText());
		} catch (Exception e) {
			fn_logger_info("Element NOT FOUND - " + element);
			throw e;
		}
	}

	public boolean isVisibletrue(WebElement element) {
		try {
			if (element.isDisplayed())
				return true;
		} catch (NoSuchElementException ex) {
			return false;
		}
		return false;
	}

	public void WaitForElementToLoad_Visibility(WebElement element, WebDriver driver) throws Exception {
		WebDriverWait wait = new WebDriverWait(driver, 8);
		wait.until(ExpectedConditions.visibilityOf(element));

	}

	public static WebElement fn_ScrollElement(WebDriver Driver, WebElement Element) {
		((JavascriptExecutor) Driver).executeScript("arguments[0].scrollIntoView(true);", Element);
		return Element;
	}

	public boolean fun_selectListValues(List<WebElement> traverseList, String dataVal) throws Exception {
		boolean fnselectlistFlag = false;
		try {
			if (traverseList.size() != 0)
				for (int i = 0; i < traverseList.size(); i++) {
					if (dataVal.trim().equalsIgnoreCase(traverseList.get(i).getText())) {
						((JavascriptExecutor) BasePage.Driver_TL.get())
								.executeScript("arguments[0].scrollIntoView(true);", traverseList.get(i));
						Thread.sleep(1000);
						traverseList.get(i).click();
						fnselectlistFlag = true;
						break;
					}
				}
		} catch (Exception e) {
		}

		return fnselectlistFlag;
	}

	public void fnSetCookie() {
		try {
			File file = new File(cookieFilePath);
			FileReader fileReader = new FileReader(file);
			BufferedReader bufReader = new BufferedReader(fileReader);
			String strline;
			while ((strline = bufReader.readLine()) != null) {
				StringTokenizer token = new StringTokenizer(strline, ",");
				while (token.hasMoreTokens()) {
					String name = token.nextToken();
					String value = token.nextToken();
					String domain = token.nextToken();
					Cookie ck = new Cookie(name, value, domain);
					System.out.println(ck);
					driver.manage().addCookie(ck);
				}

			}

		} catch (Exception e) {
			System.out.println(e);
		}

	}

	public void fnSetPinCodeCookie(WebDriver driver, String name, String value) {
		Cookie ck = new Cookie(name, value);
		driver.manage().addCookie(ck);
	}

	public void WaitForElementsToLoad_Visibility(List<WebElement> elements) throws Exception {
		try {
			WebDriverWait wt = new WebDriverWait(Driver_N, 5);
			wt.until(ExpectedConditions.visibilityOfAllElements(elements));
		} catch (Exception e) {
			fn_logger_fatal("Element(s) NOT FOUND :: " + elements);
			throw e;
		}
	}

	public static int getRandomDoubleBetweenRange(int min, int max) {
		double x = (Math.random() * ((max - min) + 1)) + min;
		int value = (int) x;
		return value;
	}

	public void scrollPage(WebDriver driver) {
		try {
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("window.scrollBy(0,500)", "");
		} catch (Exception e) {
			// throw e;
		}
	}

	public void scrollPage(WebDriver driver, int vScroll) {
		try {
			fn_logger_info("Scrolling the page vertically down by " + vScroll + " pixels");
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("window.scrollBy(0," + vScroll + ")");
		} catch (Exception e) {
			fn_logger_info(e.getMessage());
			// throw e;
		}
	}

	public static void scrollDown(WebDriver driver, int pixels) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0, arguments[0]);", pixels);
	}

	public void scrollPageToElement(WebDriver driver, WebElement element) {
		Point classname = element.getLocation();
		int xcordi = classname.getX();
		int vScroll = classname.getY();
		try {
			JavascriptExecutor js = (JavascriptExecutor) driver;
//			js.executeScript("window.scrollBy(0," + (vScroll - 30) + ")");
			js.executeScript("window.scrollBy(0," + (vScroll) + ")");
		} catch (Exception e) {
			fn_logger_info(e.getMessage());
			// throw e;
		}
	}

	public ArrayList<String> covertWebElementListToArrayList(List<WebElement> element) throws Exception {

		ArrayList<String> Arraylist = new ArrayList<String>();
		for (WebElement e : element) {
			Arraylist.add(e.getText());
		}
		return Arraylist;

	}

	public void askDriverRoWait(long ms) throws InterruptedException {
		Thread.sleep(ms);
	}

	public void click_Attribute(WebElement element, WebDriver driver) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click()", element);
	}

	public boolean checksortedArray(List<Integer> arrayValues) {
		int n = arrayValues.size();
		if (n == 1 || n == 0)
			return false;

		for (int i = 0; i < arrayValues.size() - 1; i++) {
			fn_logger_info(arrayValues.get(i) + "<" + arrayValues.get(i + 1));
			if (arrayValues.get(i) > arrayValues.get(i + 1)) {
				fn_logger_fail("WRONG SORTING ORDER" + arrayValues.get(i) + ">" + arrayValues.get(i + 1));
				return false;
			}
		}
		fn_logger_info("CORRECT SORTING ORDER");
		return true;

	}

	public void clickElementByJS(WebElement element, WebDriver driver) throws Exception {

		fn_WaitForElementToLoad_Clickable(element);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click()", element);

	}

	public void scrollForElementVisibility(WebElement element) throws Exception {
		boolean flag = true;
		int i = 5;
		while (flag && i > 0) {
			try {
				waitForElementToVisible(element);
				flag = false;
			} catch (Exception e) {
				scrollPage(Driver_N);
				flag = true;
				i--;
			}
		}

		if (flag == true && i <= 0) {
			fn_logger_info("Element not visible after scrolling:" + element);
			throw new Exception();
		}
	}

	public static String ScreenshotOnFailure(WebDriver driver, String methodName) 
	{
		System.out.println("METHOD NAME @ 418 :: "+methodName);
		Date dNow = new Date();
		SimpleDateFormat ft = new SimpleDateFormat("yyyyMMddhhmmss");

		System.out.println("Current Date: " + ft.format(dNow));
		String path = System.getProperty("user.dir") + File.separator + "log" + File.separator + ft.format(dNow)
				+ "_screenshot.png";

		fn_logger_info("Path : " + path);

		// generate screenshot as a file object
		File scrFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		try {

			File f = new File(path);
			if (f.exists())
				f.delete();
			// copy file object to designated location
			FileUtils.copyFile(scrFile, new File(path));
			String destDir = "log";
			String destFile = ft.format(dNow) + "_screenshot.png";
			;
			FileUtils.copyFile(scrFile, new File(destDir + "/" + destFile));

			String Jenkinspath = "http://10.42.50.70:8080/job/TIP_Suite/ws/log/" + destFile;
			System.out.println(Jenkinspath);
			System.setProperty("org.uncommons.reportng.escape-output", "false");

			Reporter.log("<br>  <img src='" + Jenkinspath + "'height='300' width='200' /><br> <p>" + methodName + "_"
					+ destFile + "</p>");
			// Reporter.log("<a href="+path+"></a>");
			// Reporter.log("<a href=screenshots" + destFile + "><img src=screenshots" +
			// destFile + " style=width:100px;height:100px;/>" + destFile + "</a><br/>");
		}

		catch (Exception e) {
			System.out.println("Error while generating screenshot:\n" + e.toString());
		}
		return path;
	}

	public void getPageSource(String methodName) {
		String pageSource = driver.getPageSource();
		Date dNow = new Date();
		SimpleDateFormat ft = new SimpleDateFormat("yyyyMMddhhmmss");
		FileWriter fw;
		try {
			fw = new FileWriter(System.getProperty("user.dir") + File.separator + "log" + File.separator
					+ ft.format(dNow) + methodName + "_fullpage.html");
			fw.write(pageSource);
			fw.close();
		} catch (IOException e) {
			fn_logger_fatal("Unable to write html file" + e);

		}

	}

	public static WebElement poolingWaitForElt(WebDriver driver, WebElement element, int maxWaitInSec)
			throws Exception {
		WebElement elt = null;
		boolean eltFound = false;
		for (int i = 0; i < maxWaitInSec; i++) {
			try {
				if (element.isDisplayed()) {
					eltFound = true;
					break;
				}
			} catch (Exception e) {
				Thread.sleep(1000);
			}
		}

		if (eltFound == false)
			// throw new ElementNotFoundException;
			throw new ElementNotVisibleException("Element Not Found within " + maxWaitInSec + "secs");

		//

		return elt;
	}

	/**
	 * To find element untill it's displayed till the max time. If the element is
	 * not found within given time, it will throw Exception
	 *
	 * @param driver
	 * @param by
	 * @param maxWaitInSec
	 * @return
	 * @throws ElementNotFoundException
	 */
	public static WebElement poolingWaitForEltVisibility(WebDriver driver, WebElement element, int maxWaitInSec,
			boolean isLoginPage) throws Exception {
		WebElement elt = null;
		boolean eltFound = false;
		for (int i = 0; i < maxWaitInSec; i++) {
			try {
				if (element.isDisplayed()) {
					eltFound = true;
					break;
				}
			} catch (Exception e) {
				Thread.sleep(1000);
				if (!isLoginPage) {
					fn_logger_info("refreshing the page");
					driver.navigate().refresh();
				} else
					fn_logger_info("don't refresh the page");
			}
		}

		if (eltFound == false)
			// throw new ElementNotFoundException;
			throw new ElementNotVisibleException("Element Not Found within " + maxWaitInSec + "secs");

		//

		return elt;
	}

	/**
	 * Long wait for load.
	 *
	 * @Anurag Kumar
	 */
	public static void longWaitForLoad(WebDriver driver, WebElement element, int timeInSec) {
		fn_logger_info("Waiting for page elements to load. " + timeInSec +" seconds set time.");
		boolean realCondition = false;
		int count = 0;
		while ((!realCondition) && timeInSec >= 0) {
			boolean pageLoadCondition = ((JavascriptExecutor) driver).executeScript("return document.readyState")
					.equals("complete");
			boolean isLocatorAppeared = false;
			try {
				element.isDisplayed();
				isLocatorAppeared = true;
			} catch (Exception e) {
				isLocatorAppeared = false;
				driver.navigate().refresh();
			}
			realCondition = pageLoadCondition && isLocatorAppeared;
			timeInSec--;
			count++;
			fn_logger_info("Waited for " + count+" seconds.");

		}
	}

	public static List<WebElement> poolingWaitForEltList(WebDriver driver, List<WebElement> listElement,
			int maxWaitInSec) throws Exception {
		fn_logger_info("waiting for list to appear, list size is: " + listElement.size());
		boolean eltFound = false;
		for (int i = 0; i < maxWaitInSec; i++) {
			try {
				if (!listElement.isEmpty()) {
					eltFound = true;
					break;
				}
			} catch (Exception e) {
				Thread.sleep(1000);
				driver.navigate().refresh();
			}
		}

		if (eltFound == false)
			// throw new ElementNotFoundException;
			throw new ElementNotVisibleException("Element Not Found within " + maxWaitInSec + "secs");

		//

		return listElement;
	}

	
	/**
	 * @author kumar.ankush
	 * Will scroll to bottom of present or visible page
	 * @param driver
	 */
	public void scrollPageBottom(WebDriver driver)
	{
		JavascriptExecutor js = ((JavascriptExecutor) driver);
		js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
	}
	
	/**
	 * @author kumar.ankush
	 * Will scroll to top of present or visible page
	 * @param driver
	 */
	public void scrollPageUp(WebDriver driver)
	{
		JavascriptExecutor js = ((JavascriptExecutor) driver);
		js.executeScript("window.scrollBy(0,-250)");
		js.executeScript("scroll(0, -250);");
	}
	
}

