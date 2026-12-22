package com.snapdeal.qa.integration.utils;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.events.WebDriverEventListener;
//WebDriver Event Listeners
public class EventCapture implements WebDriverEventListener{


public void afterChangeValueOf(WebElement arg0, WebDriver arg1) {

System.out.println("In afterChangeValueOf");
}

@Override
public void beforeAlertAccept(WebDriver driver) {
	
	System.out.println("Before Alert Accept Event fired");
}

@Override
public void afterAlertAccept(WebDriver driver) {
	
	System.out.println("After Alert Accept Event fired");
	System.out.println("Alert has been accepted");
}

@Override
public void afterAlertDismiss(WebDriver driver) {
	
	
	System.out.println("Alert has been dismissed successfully");
}

@Override
public void beforeAlertDismiss(WebDriver driver) {
	
	System.out.println("before Alert Dismmiss event has been fired");
	
}

@Override
public void beforeNavigateTo(String url, WebDriver driver) {
	
	System.out.println("Navigation to page is in progress");
}

@Override
public void afterNavigateTo(String url, WebDriver driver) {
	
	System.out.println("Navigation to page is finished");
}

@Override
public void beforeNavigateBack(WebDriver driver) {
	
	System.out.println("Before navigation back process is in progress");
	
}

@Override
public void afterNavigateBack(WebDriver driver) {
	
	System.out.println("After Navigation back process is finished");
	
}

@Override
public void beforeNavigateForward(WebDriver driver) {
	
	System.out.println("Before Navigate forward process is in progress");
	
}

@Override
public void afterNavigateForward(WebDriver driver) {
	
	System.out.println("After Navigation Forward process has been finished");
	
}

@Override
public void beforeNavigateRefresh(WebDriver driver) {
	
	System.out.println("Before Navigate Refresh Event Fired");
}

@Override
public void afterNavigateRefresh(WebDriver driver) {
	
	System.out.println("After Naviagate Refresh Event fired");
}

@Override
public void beforeFindBy(By by, WebElement element, WebDriver driver) {
	
	System.out.println("Event fired successfulyy before finding the element");
}

@Override
public void afterFindBy(By by, WebElement element, WebDriver driver) {
	
	System.out.println("Event fired successfulyy after finding the element");
}

@Override
public void beforeClickOn(WebElement element, WebDriver driver) {
	
	System.out.println("Event fired successfulyy before clicking on the element");
}

@Override
public void afterClickOn(WebElement element, WebDriver driver) {
	System.out.println("Event fired successfulyy after clicking on the element");
	
}

@Override
public void beforeChangeValueOf(WebElement element, WebDriver driver, CharSequence[] keysToSend) {
	
	System.out.println("Event fired successfulyy beforeChangeValueOf clicking on the element");
}

@Override
public void afterChangeValueOf(WebElement element, WebDriver driver, CharSequence[] keysToSend) {
	
	System.out.println("Event fired successfulyy afterChangeValueOf clicking on the element");
}

@Override
public void beforeScript(String script, WebDriver driver) {
	
	System.out.println("Testcase is running");
}

@Override
public void afterScript(String script, WebDriver driver) {
	
	System.out.println("Testcase exceution finished");
}

@Override
public void beforeSwitchToWindow(String windowName, WebDriver driver) {
	
	System.out.println("Event fired before Switching to window");
}

@Override
public void afterSwitchToWindow(String windowName, WebDriver driver) {
	System.out.println("Event fired after Switching to window");
	
}

@Override
public void onException(Throwable throwable, WebDriver driver) {
	
	System.out.println("Event fired on exception encountered");
}

@Override
public <X> void beforeGetScreenshotAs(OutputType<X> target) {
	
	System.out.println("Event fired beforeGetScreenshotAs method");
}

@Override
public <X> void afterGetScreenshotAs(OutputType<X> target, X screenshot) {
	System.out.println("Event fired afterGetScreenshotAs method");
}

@Override
public void beforeGetText(WebElement element, WebDriver driver) {
	System.out.println("Event fired before getText method processed");
}

@Override
public void afterGetText(WebElement element, WebDriver driver, String text) {
	System.out.println("Event fired after getText method processed");
}


}