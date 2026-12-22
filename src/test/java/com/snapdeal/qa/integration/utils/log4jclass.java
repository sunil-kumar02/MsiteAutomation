package com.snapdeal.qa.integration.utils;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.Reporter;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.relevantcodes.extentreports.LogStatus;
import com.snapdeal.qa.integration.driver.WebDriverBootStrap;
import com.snapdeal.qa.integration.testcases.BaseTest;



public class log4jclass {

	String methodName;

	// Functions for logging tracking starts here
	public static void fn_logger_trace(String message) {
		Logger logger1 = Logger.getLogger("Generic_Methods");
		PropertyConfigurator.configure("Log4j.properties");
		logger1.info(message);
	}

	public static void fn_logger_debug(String message) {
		Logger logger1 = Logger.getLogger("Generic_Methods");
		PropertyConfigurator.configure("Log4j.properties");
		logger1.debug(message);
		// test.log(Status.INFO, message);
	}

	public static void fn_logger_info(String message) {
		Logger logger1 = Logger.getLogger("Generic_Methods");
		PropertyConfigurator.configure("Log4j.properties");
		logger1.info(message);

		updateTestStepsInExtentReport(message, "INFO");
		// test.log(Status.INFO, message);
		// SDMS_Driver.extent.flush();
	}

	public static void fn_logger_pass(String message) {
		Logger logger1 = Logger.getLogger("Generic_Methods");
		PropertyConfigurator.configure("Log4j.properties");
		logger1.info(message);

		// test.log(Status.PASS, message);
		// SDMS_Driver.extent.flush();
	}

	public static void fn_logger_fail(String message) {
		Logger logger1 = Logger.getLogger("Generic_Methods");
		PropertyConfigurator.configure("Log4j.properties");
		logger1.info(message);
		try {
			createScreenshot(WebDriverBootStrap.myThreadLocaldriver.get());

		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		// SDMS_Driver.extent.flush();
	}

	public static void fn_logger_warn(ExtentTest test, String message) {
		Logger logger1 = Logger.getLogger("Generic_Methods");
		PropertyConfigurator.configure("Log4j.properties");
		logger1.info(message);

		test.warning("warning " + message);
		// SDMS_Driver.extent.flush();
	}

	public static void fn_logger_error(ExtentTest test, String message) {
		Logger logger1 = Logger.getLogger("Generic_Methods");
		PropertyConfigurator.configure("Log4j.properties");
		logger1.info(message);
		test.log(Status.ERROR, message);
		// SDMS_Driver.extent.flush();
	}

	public static void fn_logger_fatal(String message) {
		Logger logger1 = Logger.getLogger("Generic_Methods");
		PropertyConfigurator.configure("Log4j.properties");

		message = message.replace("<br/>", "\n");
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		logger1.fatal(message);
		try {
			createScreenshot(WebDriverBootStrap.myThreadLocaldriver.get());

		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	// Functions for logging tracking ends here
	public static String createScreenshot(WebDriver driver) {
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
			System.out.println(path);
			System.setProperty("org.uncommons.reportng.escape-output", "false");

			Reporter.log("<br>  <img src='" + Jenkinspath + "'height='300' width='200' /><br> <p>" + destFile + "</p>");
			// Reporter.log("<a href="+path+"></a>");

			// Reporter.log("<a href=screenshots" + destFile + "><img src=screenshots" +
			// destFile + " style=width:100px;height:100px;/>" + destFile + "</a><br/>");
		}

		catch (Exception e) {
			System.out.println("Error while generating screenshot:\n" + e.toString());
		}
		return path;
	}

	
	
	public static void updateTestStepsInExtentReport(String testStepMsg, String msgType)
	{
		if(msgType=="INFO")
			BaseTest.testReporter.log(LogStatus.INFO, testStepMsg);
		
	}

}
