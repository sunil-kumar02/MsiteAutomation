package com.snapdeal.qa.integration.driver;

import com.snapdeal.qa.integration.utils.ProxyServerUtil;
import io.github.bonigarcia.wdm.WebDriverManager;
import net.lightbody.bmp.BrowserMobProxy;
import org.apache.commons.lang3.SystemUtils;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Proxy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.firefox.FirefoxProfile;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.remote.CapabilityType;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;

public class WebDriverBootStrap {

	private String browser = null;
	private DesiredCapabilities dc = null;
	private WebDriver driver = null;
	private ChromeOptions cO = null;
	private FirefoxProfile fP = null;
	
	public BrowserMobProxy proxyByAnkush ;
	public Proxy seleniumProxyByAnkush;
	
	FirefoxOptions opt = new FirefoxOptions();
	public static ThreadLocal<WebDriver> myThreadLocaldriver = new ThreadLocal<WebDriver>();

	public enum UserAgent {
		CHROME_ANDROID, CHROME_IOS, UCBROWSER_ANDROID, OPERAMINI_ANDROID, SAFARI
	}


	public WebDriverBootStrap(String browser, String currentTestClassName , String currentTestMethodName,boolean enableProxy) throws InstantiationException, IllegalAccessException, ClassNotFoundException 	{
		if(enableProxy){
			System.out.println(">>>>>>>>>>>>>>>>>>>>>>>>>>>>Proxy Server is ENABLED = "+enableProxy+">>>>>>>>>>>>>>>>>>>>>>>>>>>>");
			proxyByAnkush = ProxyServerUtil.getProxyServer(); //getting browsermob proxy		
			seleniumProxyByAnkush = ProxyServerUtil.getSeleniumProxy(proxyByAnkush);
			ProxyServerUtil.alterMyResponse(proxyByAnkush,currentTestClassName,currentTestMethodName);
		}
		else if(!enableProxy){
			System.out.println(">>>>>>>>>>>>>>>>>>>>>>>>>>>>Proxy Server is DISABLED = "+enableProxy+">>>>>>>>>>>>>>>>>>>>>>>>>>>>");
		}
		
		System.out.println("TEST CLASS NAME :: "+currentTestClassName+" \n"+"TEST CASE NAME :: "+currentTestMethodName);

		this.browser = browser;
        dc = new DesiredCapabilities();
    
        if (browser.equals("chrome")) {
            cO = new ChromeOptions();
            cO.setCapability(CapabilityType.PROXY, seleniumProxyByAnkush);
			cO.addArguments("--disable-infobars");
			cO.addArguments("--disable-dev-shm-usage"); // overcome limited resource problems
			cO.addArguments("--no-sandbox"); // Bypass OS security model

            DesiredCapabilities cap = DesiredCapabilities.chrome();
            cap.setCapability(ChromeOptions.CAPABILITY, cO);
            
            LoggingPreferences logPrefs = new LoggingPreferences();
            logPrefs.enable(LogType.BROWSER, Level.ALL);
            logPrefs.enable(LogType.CLIENT, Level.ALL);
            logPrefs.enable(LogType.DRIVER, Level.ALL);
            logPrefs.enable(LogType.SERVER, Level.ALL);
            logPrefs.enable(LogType.PERFORMANCE, Level.ALL);
            cO.setCapability( "goog:loggingPrefs", logPrefs );
            cap.setCapability(CapabilityType.LOGGING_PREFS, logPrefs);
            
            if (SystemUtils.IS_OS_WINDOWS_7) {
            	WebDriverManager.chromedriver().setup();
            }
            else if(SystemUtils.IS_OS_MAC){
                WebDriverManager.chromedriver().setup();
            }
            else if(SystemUtils.IS_OS_LINUX){
                WebDriverManager.chromedriver().setup();
            }
           else {
                
                WebDriverManager.chromedriver().setup();
            }
        } else if (browser.equals("firefox")) {
        	System.setProperty("webdriver.gecko.driver",System.getProperty("user.dir")+ "/resources/drivers/geckodriverLinux");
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
			uAgent = "Mozilla/5.0 (Linux; Android 10) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/97.0.4692.98 Mobile Safari/537.36";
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
			fP.setPreference("general.useragent.override", uAgent);
		}
		return this;
	}

	public WebDriverBootStrap withMobileEmulation() {
		String deviceName = "Pixel 2 XL";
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

	@SuppressWarnings("deprecation")
	public WebDriver start() {

		if (browser.equals("chrome")) {
		//	cO.addArguments("headless");
			cO.addArguments("--disable-popup-blocking");
			cO.addArguments("disable-infobars");
			//cO.addArguments("--start-maximized");
			LoggingPreferences loggingprefs = new LoggingPreferences();
			loggingprefs.enable(LogType.BROWSER, Level.ALL);
			loggingprefs.enable(LogType.PERFORMANCE, Level.INFO);
			
			dc.setCapability(CapabilityType.LOGGING_PREFS, loggingprefs);
			dc.setCapability(ChromeOptions.CAPABILITY, cO);
			
			cO.merge(dc);
			
			driver = new ChromeDriver(cO);

			driver.manage().window().getPosition();
			driver.manage().window().setSize(new Dimension(370,830));           //maximize();//.setSize(new Dimension(410,780));
			myThreadLocaldriver.set(driver);
			
		} else if (browser.equals("firefox")) {
			//System.setProperty(FirefoxDriver.SystemProperty.DRIVER_USE_MARIONETTE,"true");
		//	System.setProperty(FirefoxDriver.SystemProperty.BROWSER_LOGFILE,"/dev/null");
//			LoggingPreferences loggingprefs = new LoggingPreferences();
//			loggingprefs.enable(LogType.BROWSER, Level.ALL);
			dc.setCapability(CapabilityType.ACCEPT_SSL_CERTS, true);
			fP.setPreference("extensions.checkCompatibility", false);
		    fP.setAcceptUntrustedCertificates(true);
			fP.setAssumeUntrustedCertificateIssuer(false);
			dc.setCapability(FirefoxDriver.PROFILE, fP);
		
			opt.setProfile(fP);
			driver = new FirefoxDriver(opt);
			driver.manage().window().setSize(new Dimension(410,780));
		}
		return myThreadLocaldriver.get();

	}

}
