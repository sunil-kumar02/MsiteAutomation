package integration.driver;

import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;
import org.apache.commons.lang3.SystemUtils;
import org.openqa.selenium.Proxy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxProfile;
//import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.remote.CapabilityType;
import org.openqa.selenium.remote.DesiredCapabilities;

import com.snapdeal.qa.integration.utils.FileUtil;


public class WebDriverBootStrap {

	private String browser = null;
	private DesiredCapabilities dc = null;
	private WebDriver driver = null;
	private ChromeOptions cO = null;
	private FirefoxProfile fP = null;

	public enum UserAgent {
		CHROME_ANDROID, CHROME_IOS, UCBROWSER_ANDROID, OPERAMINI_ANDROID, SAFARI
	}


		public WebDriverBootStrap(String browser) {
	        this.browser = browser;
	        dc = new DesiredCapabilities();
	        if (browser.equals("chrome")) {
	            cO = new ChromeOptions();
	            String chromeBinaryPath = System.getProperty("user.dir") + FileUtil.separator +
	                    FileUtil.getConstantValue("MacChromeDriver");
	          //String chromeBinaryPath = "C:\\\\Users\\\\yash.singla\\\\Downloads\\\\Selenium\\\\chromedriver_win32\\\\chromedriver.exe";
	            if (SystemUtils.IS_OS_WINDOWS_7) {
	                File f = new File(chromeBinaryPath);
	                if (f.exists()) System.setProperty("webdriver.chrome.driver",
	                        chromeBinaryPath);
	                else {
	                    System.setProperty("webdriver.chrome.driver", System.getProperty("user.dir") +
	                            FileUtil.separator + FileUtil.getConstantValue("WindowsChromeDriver"));
	                }
	            }
	            else if(SystemUtils.IS_OS_MAC){
	                File f = new File(chromeBinaryPath);
	                if(f.exists()) System.setProperty("webdriver.chrome.driver",chromeBinaryPath);
	                else {
	                    System.setProperty("webdriver.chrome.driver", System.getProperty("user.dir") + FileUtil.separator + FileUtil.getConstantValue("MacChromeDriver"));
	                }

	            }
	        } else if (browser.equals("firefox")) {
	        	System.setProperty("webdriver.gecko.driver",System.getProperty("user.dir")+ "/resources/drivers/geckodriver");
	        	 fP = new FirefoxProfile();
	        }
		}
	

	public WebDriverBootStrap withProxy(String addr, String port) {
		Proxy proxy = new Proxy();
		proxy.setHttpProxy(addr + ":" + port);
		proxy.setSslProxy(addr + ":" + port);
		dc.setCapability("proxy", proxy);
		return this;
	}

	public WebDriverBootStrap withUserAgent(String userAgent) {
		if (browser.equals("chrome")) {
			cO.addArguments("--user-agent=" + userAgent);
		}
		return this;
	}

	public WebDriverBootStrap withUserAgent(UserAgent userAgent) {
		String uAgent = "";
		switch (userAgent) {
		case CHROME_ANDROID:
			uAgent = "Mozilla/5.0 (Linux; Android 6.0; Nexus 5 Build/MRA58N) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/48.0.2564.23 Mobile Safari/537.36";
			break;
		case CHROME_IOS:
			uAgent = "Mozilla/5.0 (Linux; Android 6.0; Nexus 5 Build/MRA58N) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/48.0.2564.23 Mobile Safari/537.36";
			break;
		case UCBROWSER_ANDROID:
			uAgent = "UCWEB/2.0 (MIDP-2.0; U; Adr 4.4.4; en-US; XT1022) U2/1.0.0 UCBrowser/10.6.0.706 U2/1.0.0 Mobile";
			break;
		case OPERAMINI_ANDROID:
			uAgent = "Opera/9.80 (iPhone; Opera Mini/5.0.0176/764; U; en) Presto/2.4.15";
			break;
		case SAFARI:
			uAgent = "";
			break;
		}
		if (browser.equals("chrome")) {
			cO.addArguments("--user-agent=" + uAgent);
		} else if (browser.equals("firefox")) {
		fP.setPreference("general.useragent.override", "iphone");
	}
		return this;
	}

	public WebDriverBootStrap withMobileEmulation(String deviceName) {
		if (!SystemUtils.IS_OS_WINDOWS)
			return this;
		if (browser.equals("chrome")) {
			Map<String, String> mobileEmulation = new HashMap<String, String>();
			mobileEmulation.put("deviceName", deviceName);
			cO.setExperimentalOption("mobileEmulation", mobileEmulation);
		}
		return this;
	}

	public WebDriverBootStrap enableExperimentalFeatures() {
		if (!SystemUtils.IS_OS_WINDOWS)
			return this;
		if (browser.equals("chrome")) {
			cO.addArguments("--enable-experimental-web-platform-features");
		}
		return this;
	}

	public WebDriverBootStrap withAdditionalArgs(String... args) {
		if (!SystemUtils.IS_OS_WINDOWS)
			return this;
		if (browser.equals("chrome")) {
			cO.addArguments(args);
		}
		return this;
	}

	public WebDriver start() {

		if (browser.equals("chrome")) {
			cO.addArguments("--disable-popup-blocking");
			cO.addArguments("--start-maximized");
			LoggingPreferences loggingprefs = new LoggingPreferences();
		//	loggingprefs.enable(LogType.BROWSER, Level.ALL);
			dc.setCapability(CapabilityType.LOGGING_PREFS, loggingprefs);
			dc.setCapability(ChromeOptions.CAPABILITY, cO);
			driver = new ChromeDriver(dc);
		} else if (browser.equals("firefox")) {
			dc.setCapability(CapabilityType.ACCEPT_SSL_CERTS, true);
			fP.setPreference("extensions.checkCompatibility", false);
			fP.setAcceptUntrustedCertificates(true);
			fP.setAssumeUntrustedCertificateIssuer(false);
			dc.setCapability(FirefoxDriver.PROFILE, fP);
			driver =  new FirefoxDriver(dc);
			
		
		}
		return this.driver;

	}

}
