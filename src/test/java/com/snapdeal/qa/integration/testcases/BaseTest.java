package com.snapdeal.qa.integration.testcases;

import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;
import com.snapdeal.qa.integration.config.Config;
import com.snapdeal.qa.integration.driver.WebDriverBootStrap;
import com.snapdeal.qa.integration.driver.WebDriverBootStrap.UserAgent;
import com.snapdeal.qa.integration.pages.BasePage;
import com.snapdeal.qa.integration.utils.GetTCDetails;
import com.snapdeal.qa.integration.utils.JavaCoreCall;
import com.snapdeal.qa.integration.utils.SendEmail;
import com.snapdeal.qa.integration.utils.TabularBifurcatedReport;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.events.EventFiringWebDriver;
import org.testng.ITestContext;
import org.testng.ITestResult;
import org.testng.annotations.*;
import org.testng.annotations.Optional;
import org.testng.internal.IResultListener;

import java.io.IOException;
import java.lang.reflect.Method;
import java.net.URL;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.*;


public class BaseTest extends BasePage implements IResultListener {

	public static EventFiringWebDriver wbdv = null;
	public static Config config;
	public static String browser, environment;
	public static LinkedHashMap<String, LinkedList<String>> resultLHMap;

	//static and public, because need to use it for reporting as well
	public static HashMap<String,String> bsConfig = null;

	public static String vernacLanguageSelectionFromJenkins;

	protected String baseURL;

	public static boolean remoteBSClound;// = false;
	protected static String methodName;
	protected static ThreadLocal<WebDriver> BaseTestThreaddriver = new ThreadLocal<WebDriver>();
	public static ThreadLocal<WebDriver> myThreaddriver = new ThreadLocal<WebDriver>();

	public static ExtentReports reporter = new ExtentReports("./Report/Msite_Regression_Report.html");
	public static ExtentTest testReporter;
	public String exception;
	ITestResult result;

	static boolean realTimePlatform = false;
	public static int passpercentage=0;
	public static int failpercentage=0;


	// Browser Stack Integration
	public static final String USERNAME = "subhankarray_2H3b9r";
	public static final String AUTOMATE_KEY = "nuZRzNauVcpBqiJZ63bo";
	public static final String bsURL = "https://" + USERNAME + ":" + AUTOMATE_KEY
			+ "@hub-cloud.browserstack.com/wd/hub";

	static DesiredCapabilities bsCaps = null;
	public static boolean baseEnableProxy;

	public static List<String> failedTestCases = new ArrayList<>();



	/**
	 * @author kumar.ankush Below method has been used for the purpose of cleaning
	 */
	@BeforeSuite(alwaysRun = true)
	@Parameters({ "remoteBSClound", "BrowserName", "DeviceMake", "DeviceModal", "OSVersion", "LanguageSelection" })
	public void cleanUpTask(@Optional("false") boolean remoteBSClound, @Optional("chrome") String BrowserName,
							@Optional("Samsung") String DeviceMake, @Optional("GalaxyS7") String DeviceModal,   @Optional("6.0") String OSVersion, @Optional("en,hi,bn,ta,te,mr,kn,gu,pa") String LanguageSelection) {


		vernacLanguageSelectionFromJenkins = LanguageSelection;
//		JavaCoreCall.cleanDirectory("Screenshots");
//		JavaCoreCall.cleanDirectory("Report");
//		JavaCoreCall.cleanDirectory("log");

		this.remoteBSClound = remoteBSClound;

		if (remoteBSClound) {

			bsCaps = new DesiredCapabilities();

			DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
			Date date = new Date();

			bsCaps.setCapability("build", "FE-Msite Regression : "+dateFormat.format(date));

			bsConfig = new HashMap<String,String>();
			bsConfig.put("BrowserName", BrowserName);
			bsConfig.put("Device", DeviceMake + " " + DeviceModal);
			bsConfig.put("OSVersion", OSVersion);

			//Revised an old lesson,Always read and try to understand the exception
			bsCaps.setCapability("enablePerformanceLogging", "true");

			bsCaps.setCapability("realMobile", "true");
			bsCaps.setCapability("browserstack.debug", "true");
			bsCaps.setCapability("browserstack.networkLogs", "true");
			bsCaps.setCapability("browserstack.appiumLogs", "false");
			bsCaps.setCapability("browserstack.seleniumLogs", "true");
		}

		if (System.getProperty("user.dir").contains("home/jenkins/.jenkins/workspace/")) {
			realTimePlatform = true;
		}
	}



	@BeforeMethod(alwaysRun = true)
	@Parameters({ "environmentPlatform", "BrowserName","enableProxy"})
	public void setup(@Optional("Production") String environmentPlatform,@Optional("chrome") String BrowserName ,@Optional("false") boolean enableProxy, Method method) throws Exception{

		String currentTestClassName = GetTCDetails.getCurrentClassName2();
		String currentTestMethodName = method.getName();
		this.baseEnableProxy=enableProxy;

		environment=environmentPlatform;
		Config config = Config.getInstance();

		baseURL = config.getConfig("baseURL" , environment , true);
		GetTCDetails.setbaseURL(baseURL);

		if(!remoteBSClound){
			myThreaddriver.set(new WebDriverBootStrap(BrowserName,currentTestClassName,currentTestMethodName,enableProxy).withUserAgent(UserAgent.CHROME_ANDROID).start());
			BaseTest.BaseTestThreaddriver.set(myThreaddriver.get());
		}

		if (remoteBSClound) {
			System.out.println("TEST CLASS NAME :: "+currentTestClassName+" \n"+"TEST CASE NAME :: "+currentTestMethodName);

			bsCaps.setCapability("name", currentTestMethodName);
			bsCaps.setCapability("browserName", bsConfig.get("BrowserName"));
			bsCaps.setCapability("device", bsConfig.get("Device"));
			bsCaps.setCapability("os_version", bsConfig.get("OSVersion"));

			myThreaddriver.set(new RemoteWebDriver(new URL(bsURL), bsCaps));
			BaseTest.BaseTestThreaddriver.set(myThreaddriver.get());
		}
	}

//	/**
//	 * Below method will setup BS Cloud configuration based upon the given object
//	 *
//	 * @param o
//	 * @throws Exception
//	 */
//	public void setupBSCloud(Object o, String tcName) throws Exception {
//		if (remoteBSClound) {
//			List li = (List) o;
//
//			bsCaps.setCapability("name", tcName);
//			bsCaps.setCapability("browserName", li.get(0));
//			bsCaps.setCapability("device", li.get(1));
//			bsCaps.setCapability("os_version", li.get(2));
//
//			bsCaps.setCapability("enablePerformanceLogging", "true");
//
//			bsCaps.setCapability("realMobile", "true");
//			bsCaps.setCapability("browserstack.debug", "true");
//			bsCaps.setCapability("browserstack.networkLogs", "true");
//			bsCaps.setCapability("browserstack.appiumLogs", "false");
//			bsCaps.setCapability("browserstack.seleniumLogs", "true");
//
//			myThreaddriver.set(new RemoteWebDriver(new URL(bsURL), bsCaps));
//			BaseTest.BaseTestThreaddriver.set(myThreaddriver.get());
//		}
//	}

	@AfterMethod(alwaysRun = true)
	public void FailureScreenshot(ITestResult result) {
		BaseTestThreaddriver.get().quit();
		myThreaddriver.get().quit();

		if (!(myThreaddriver.get().equals(null))) {
			myThreaddriver.get().quit();
		}

		fn_logger_info("Browser Closed.");
	}

	public synchronized void onTestStart(ITestResult result) {
		testReporter = reporter.startTest(result.getTestClass().getXmlTest().getName()+"_"+result.getMethod().getMethodName(), result.getMethod().getDescription());
	}

	public synchronized void onTestSuccess(ITestResult result) {
		new GetTCDetails().updateCaseStateInMap("PASS");
		testReporter.log(LogStatus.PASS, "Test Case Pass." );
	}

	public synchronized void onTestFailure(ITestResult result) {
		new GetTCDetails().updateCaseStateInMap("FAIL");
		testReporter.log(LogStatus.FAIL, result.getThrowable() );

		String failedTestCaseName = result.getTestClass().getXmlTest().getName() + "_" + result.getMethod().getMethodName();
		failedTestCases.add(failedTestCaseName);

		String useraname = "automationqa@snapdeal.com";
		String pass = System.getenv("MAIL_APP_PASSWORD");

		String exceptionMessage = Arrays.toString(result.getThrowable().getStackTrace());
		String exceptionMessageFormatted = exceptionMessage.replaceAll(",", "\n");
		String screenshot = JavaCoreCall.takeScreenShot(myThreaddriver.get(), GetTCDetails.getMethodName(), false);
		// new SendEmail().sendEmailReport(useraname,pass, "christ.kansal@snapdeal.com",
		// result.getMethod().getDescription(), exceptionMessageFormatted,screenshot);
	}

	public synchronized void onTestSkipped(ITestResult result) {
		testReporter.log(LogStatus.SKIP, result.getThrowable() );
	}

	public synchronized void onTestFailedButWithinSuccessPercentage(ITestResult result) {
	}

	public void onConfigurationSuccess(ITestResult itr) {
		// TODO Auto-generated method stub
	}

	public void onConfigurationFailure(ITestResult itr) {
		// TODO Auto-generated method stub
//		System.out.println( new SimpleDateFormat("yyyy_MM_dd_HH_mm_ss").format(Calendar.getInstance().getTime()) );
	}

	public void onConfigurationSkip(ITestResult itr) {
		// TODO Auto-generated method stub
	}

	public synchronized void onStart(ITestContext context) {
//		testReporter = reporter.startTest(result.getMethod().getMethodName(), "Test Case Started.");
	}

	public synchronized void onFinish(ITestContext context) {
		reporter.flush();
	}
	public static void setpasspercentage(int percentage) {
		passpercentage=percentage;
	}

	public static void setfailpercentage(int fpercentage) {
		failpercentage=fpercentage;
	}

	/**
	 * @author kumar.ankush
	 * Below function will be used to trigger suite execution report. Modify if required
	 */
	@AfterSuite()
	@Parameters({ "reportRecipientList" })
	public void sendHtmlReport(@Optional("automationqa@snapdeal.com") String reportRecipientList) throws IOException{
		TabularBifurcatedReport.createCustomReportTable(GetTCDetails.testSuiteResult);
		System.out.println("Fail size : "+failedTestCases.size());
		System.out.println("REPORT RECIPIENT LIST :: " + reportRecipientList);

	    String senderUserName = "automationqa@snapdeal.com";
		String senderPassword = System.getenv("MAIL_APP_PASSWORD");

		System.out.println("Current Pass Percentage"+passpercentage);
		System.out.println("Current Fail Percentage"+failpercentage);

		String recipientList = "";
		if(passpercentage>0 && reportRecipientList.contains("engg.serv@snapdeal.com")) {
			recipientList = "tech.qa@snapdeal.com,tech.mobileqa@snapdeal.com,sd.engg.serv@snapdeal.com";
		} else {
			recipientList = reportRecipientList;
		}



		System.out.println("ACTUAL REPORT RECIPIENT LIST :: " + recipientList);
		String reportSubject = new SendEmail().setMailSubject(environment,GetTCDetails.getReportSubject()+" "+baseEnableProxy);
		fn_logger_info("your subject is:::"+reportSubject);
		String extentReportPathHTML="/Report/Msite_Regression_Report.html";
		new SendEmail().sendEmailReport(senderUserName, senderPassword,recipientList, reportSubject, extentReportPathHTML);
	}


}
