package com.snapdeal.qa.integration.config;


	import java.io.File;
	import java.net.MalformedURLException;
	import java.net.URL;
	import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.remote.DesiredCapabilities;
	import io.appium.java_client.android.AndroidDriver;

	public class android_invoke 
	{

			public static void main(String args[]) throws MalformedURLException, InterruptedException
			{
				File app= new File("apps");
				File fs= new File(app,"Snapdeal Online Shopping App for Quality Products_v6.5.5_apkpure.com.apk");
		    	DesiredCapabilities capabilities= new DesiredCapabilities();
		    	
		    	capabilities.setCapability("deviceName", "BhartiDevice");
			//	capabilities.setCapability("platformName", "Android");
			//	capabilities.setCapability("platformVersion","7.1.1");
				capabilities.setCapability("app", fs.getAbsolutePath());
				@SuppressWarnings("rawtypes")
				AndroidDriver driver= new AndroidDriver(new URL("http://127.0.0.1:4723/wd/hub"), capabilities);
				driver.manage().timeouts().implicitlyWait(15, TimeUnit.SECONDS);
				driver.findElement
				(By.xpath("//hierarchy/android.widget.FrameLayout[1]/android.widget.LinearLayout[1]/android.widget.FrameLayout[1]/android.widget.LinearLayout[1]/android.widget.FrameLayout[1]/android.widget.FrameLayout[1]/android.support.v4.widget.DrawerLayout[1]/android.widget.FrameLayout[1]/android.widget.FrameLayout[1]/android.widget.FrameLayout[1]/android.widget.FrameLayout[1]/android.widget.FrameLayout[2]/android.widget.LinearLayout[1]/android.widget.LinearLayout[1]/android.view.ViewGroup[1]/android.widget.ImageButton[1]"))
			.click();
	//			driver.findElement(By.id("com.snapdeal.main:id/firstEmailEditText")).sendKeys("amandeep.singh04.in@snapdeal.com");
	//			driver.findElement(By.id("com.snapdeal.main:id/bucketImage")).click();
	//			driver.findElement(By.id("com.snapdeal.main:id/thirdEditText")).sendKeys("aman5159");
	//			
				// driver.findElementByAndroidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(text(\"Rs. 433\"));");

			}
		}
			
			
			
			
			
			

		




