package com.snapdeal.qa.integration.utils;

//import io.netty.handler.codec.http.FullHttpMessage;
//import io.netty.handler.codec.http.HttpRequest;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.jayway.restassured.RestAssured;
import com.jayway.restassured.response.Headers;
import com.jayway.restassured.response.Response;
import com.jayway.restassured.specification.RequestSpecification;

public class CommonOperations {

	public boolean isServiceWorkerInstalled(WebDriver driver) {
		Boolean valu = (Boolean) ((JavascriptExecutor) driver)
				.executeScript("return SD.isServiceWorkerRegistered==undefined");
		return !valu;
	}

	public void testForAnyErrorsInCurrentUrl(WebDriver givenDriver, String hasUrl) {
		String currentUrl = givenDriver.getCurrentUrl();
		Assert.assertFalse(currentUrl.toLowerCase().contains("systemcode"),
				hasUrl + " has failed to open. Its redirecting to this url - " + currentUrl);
	}

	public String convert_to_cssValue(String rgb) {
		String rgb1[] = rgb.replaceAll("(rgba)|(rgb)|(\\()|(\\s)|(\\))", "").split(",");
		String hex = String.format("#%s%s%s", toBrowserHexValue(Integer.parseInt(rgb1[0])),
				toBrowserHexValue(Integer.parseInt(rgb1[1])), toBrowserHexValue(Integer.parseInt(rgb1[2])));
		return hex;
	}

	private static String toBrowserHexValue(int number) {
		StringBuilder builder = new StringBuilder(Integer.toHexString(number & 0xff));
		while (builder.length() < 2) {
			builder.append("0");
		}
		return builder.toString();
	}

//	public static String getContent(HttpRequest request) {
//		String body = "";
//		if (request instanceof FullHttpMessage) {
//			body = ((FullHttpMessage) request).content().toString(Charset.defaultCharset());
//		}
//
//		return body;
//	}

	public static HashMap<String, String> parseURLForParameters(String url) {
		HashMap<String, String> urlParams = new HashMap<String, String>();

		// to check if its url encoded
		if (url.contains("%2F")) {
			try {
				url = URLDecoder.decode(url, "UTF-8");
			} catch (UnsupportedEncodingException e) {
				e.printStackTrace();
			}
		}

		if (url.indexOf("?") == -1) {
			return null;
		}

		String[] params = url.split("\\?")[1].split("&");
		for (String param : params) {
			String[] keyVal = param.split("=");
			if (keyVal.length == 2) {
				urlParams.put(keyVal[0], keyVal[1]);
			} else {
				urlParams.put(keyVal[0], null);
			}
		}

		return urlParams;
	}

	public static HashMap<String, String> parseURLForParametersEx(String url) {
		HashMap<String, String> urlParams = new HashMap<String, String>();

		// to check if its url encoded
		if (url.contains("%2F")) {
			try {
				url = URLDecoder.decode(url, "UTF-8");
			} catch (UnsupportedEncodingException e) {
				e.printStackTrace();
			}
		}

		if (url.indexOf("?") == -1) {
			return null;
		}

		String[] params = url.split(";");
		for (String param : params) {
			String[] keyVal = param.split("=");
			if (keyVal.length == 2) {
				urlParams.put(keyVal[0], keyVal[1]);
			} else {
				urlParams.put(keyVal[0], null);
			}
		}

		return urlParams;
	}

	// public boolean brokenImageCheck(WebElement ele) {
	// boolean imagePresent = (Boolean) ((JavascriptExecutor) baseDriverRef)
	// .executeScript(
	// "return arguments[0].complete && typeof arguments[0].naturalWidth !=
	// \"undefined\" && arguments[0].naturalWidth > 0",
	// ele);
	// return imagePresent;
	// }
	//
	// public void implicitWaitTillSeconds(int i) {
	// baseDriverRef.manage().timeouts().implicitlyWait(i, TimeUnit.SECONDS);
	// }

	// /

	public ArrayList<String> listadd(int len, List<WebElement> element) {
		ArrayList<String> myarr = new ArrayList<String>();

		for (int i = 0; i < len; i++) {
			try {
				myarr.add(element.get(i).getText().substring(0, 27));
			} catch (Exception e) {
				myarr.add(element.get(i).getText());
			}

		}
		return myarr;
	}

	public void selectByValue(WebElement element, String value) {
		Select sel = new Select(element);
		sel.selectByValue(value);
	}

	public void printContentsOfList(WebDriver driver, List<String> l) throws IOException {
		for (String js : l) {
			System.out.println(js);
		}
	}

	public String getPogId(String url) {
		String[] url_array = url.substring(0, url.lastIndexOf('?')).split("/");
		int size_array = url_array.length;
		String pogID = url_array[size_array - 1];
		return pogID;
	}

	public String[] getSupcVendor(String href) {
		String[] supc_vendor = new String[2];
		String[] array1 = href.split("supc=");
		String[] array2 = array1[1].split("&");
		supc_vendor[0] = array2[0];
		supc_vendor[1] = array2[1].replace("vendorCode=", "");
		return supc_vendor;
	}

	public String getPogIdEx(String url) {
		String[] url_array = url.split("/");
		int size_array = url_array.length;
		String pogID = url_array[size_array - 1];
		return pogID;
	}

	public static String convertEpochTimeToStandard(double timeStamp) {
		java.util.Date time = new java.util.Date((long) timeStamp);
		SimpleDateFormat sdf = new SimpleDateFormat("dd MMM, yyyy");
		String fdate = sdf.format(time);
		return fdate;
	}

	// Logger logger = LoggerFactory.getLogger(CommonOperations.class);

	/**
	 * converts price to Int
	 * 
	 * @param price
	 * @return
	 */
	public Integer convertPriceToInt(String price) {
		/*
		 * int a = Integer.valueOf(price.replaceAll( "[^\\d]", ""));
		 */
		// String m=price.replaceAll("[+-Rs, ]", "");
		String m = price.replaceAll("[-+.^:,]", "");
		String u = m.replaceAll("[^0-9]", "");
		Integer a = null;
		try {
			a = Integer.parseInt(u);
		} catch (NumberFormatException e) {
			// logger.error("Not able to covert it to number");
			a = null;
		}

		return a;
	}

	public boolean existsElement(WebElement ele) {
		try {
			return ele.isDisplayed();
		} catch (NoSuchElementException e) {
			return false;
		}
	}

	public boolean existsElement(WebElement ele, By locator) {

		try {
			return ele.findElement(locator).isDisplayed();
		} catch (NoSuchElementException e) {
			return false;
		}
	}

	/**
	 * @author kumar.ankush Below method will be used to convert JSON Object into
	 *         HashMap
	 * @param temp_jsonString : JSON Object need to be converted to String first
	 * @return HashMap<Stringl,String> : Convert JSON Object into HashMap
	 */
	public static HashMap<String, String> convertJSON2Map(Object temp_jsonString) {
		return new Gson().fromJson(temp_jsonString.toString(), new TypeToken<HashMap<String, String>>() {
		}.getType());
	}

	/**
	 * @author kumar.ankush Below method will be used to make XHR Post request using
	 *         REST-ASSURED
	 * @param requestHeader
	 * @param requestBody
	 * @param requestURI
	 */
	public static HashMap<String, String> postAPI(HashMap requestHeader, String requestBody, String requestURI) {
		RequestSpecification request = RestAssured.given();
		request.headers(requestHeader).body(requestBody).post(requestURI);

		Response resp = request.post(requestURI);

		HashMap<String, String> response_Content = new HashMap<String, String>();
		response_Content.put("RESPONSE CODE", Integer.toString(resp.getStatusCode()));
		response_Content.put("RESPONSE BODY", resp.getBody().asString());
		response_Content.put("REQUEST PARAM", requestBody);

		return response_Content;
	}

	/**
	 * @author kumar.ankush Below method will be used to make XHR Get request using
	 *         REST-ASSURED
	 * @param requestHeader
	 * @param requestBody
	 * @param requestURI
	 */
	public static HashMap<String, String> getAPI(HashMap requestHeader, String requestBody, String requestURI) {
		RequestSpecification request = RestAssured.given();
		request.headers(requestHeader).get(requestURI);

		Response resp = request.get(requestURI);

		HashMap<String, String> response_Content = new HashMap<String, String>();
		response_Content.put("RESPONSE CODE", Integer.toString(resp.getStatusCode()));
		response_Content.put("RESPONSE BODY", resp.getBody().asString());

		return response_Content;

	}

	/**
	 * @author kumar.ankush
	 * @param a
	 * @param b
	 * @return
	 */
	public int calculatePercent(int a, int b) {
		try {
			b = a + b;
			a = a * 100;
			return a / b;
		} catch (ArithmeticException e) {
			return 0;
		}

	}

	/**
	 * @author kumar.ankush Below method will be used to fetch Cookie from browser
	 *         based upon cookie_key.
	 * @return
	 */
	public static String getCookie(WebDriver driver, String cookie_key) {

		try {
			String cookie_Value = driver.manage().getCookieNamed(cookie_key).getValue();
			return cookie_Value;
		} catch (Exception e) {
			return null;
		}
	}

}

// public <T> boolean isSorted(List<T> list) {
//
// return Ordering.natural().isOrdered(
// (Iterable<? extends Comparable>) list);
// }

// @Override
// public boolean retry(ITestResult result) {
// // TODO Auto-generated method stub
// if(result.getStatus()==ITestResult.FAILURE && retryCount<1){
// retryCount++;
// return true;
// }
// return false;
// }
//
// public int generateRandomNumber(int minimum, int maximum){
// Random randomObj = new Random();
// return randomObj.nextInt((maximum - minimum)) + minimum;
// }
//
//
// }
