package com.snapdeal.qa.integration.config;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Date;
import java.util.Properties;

import org.testng.Assert;

import com.snapdeal.qa.integration.utils.FileUtil;
import com.snapdeal.qa.integration.config.Config;

public class Config {

	private static Config instance = null;
	private Properties globalConfigs;
	private Properties domainConfigs;
	private Properties staticConfigs;
	private String domain = "debug";
	private String browser = "";
	public static String ext = ".cfg";

	private static void loadConfigFile(String configLocation) 
	{
		String globalConfigFile = configLocation + FileUtil.getConstantValue("TestEnvironment");
		instance = new Config();
		instance.globalConfigs = new Properties();
		instance.staticConfigs = new Properties();
		try 
		{
			instance.globalConfigs.load(new FileInputStream(globalConfigFile));
			if (instance.globalConfigs.get("environment") != null)
				instance.domain = instance.globalConfigs.get("environment").toString();
			String domainConfigFile = configLocation + instance.domain + ext;
			String staticConfigFile = configLocation + "StaticReference" + ext;
			instance.domainConfigs = new Properties();
			instance.domainConfigs.load(new FileInputStream(domainConfigFile));
			instance.staticConfigs.load(new FileInputStream(staticConfigFile));
		} catch (Exception e) {
			e.printStackTrace();
			Assert.fail("Failure in loading config file");
		}
	}

	public static Config getInstance()
	{
		Config conf = null;
		try 
		{
			conf = getInstance(getConfigLocation());
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		return conf;
	}

	
	
	public static Config getInstance(String configLocation) throws Exception 
	{
		if (instance == null) 
		{
			loadConfigFile(configLocation);
		}
		return instance;
	}

	public String getConfig(String key) 
	{
		if (instance == null)
			throw new RuntimeException("Initialize AppConfig");
		
		Object value = null;
		value = domainConfigs.get(key);

		if (value == null) 
		{
			value = globalConfigs.get(key);
		}
		
		if (value != null)
		{
			return value.toString();
		}
		else
		{
			return null;
		}
	}

	
	public String getConfig(String key, String environment, boolean bol) 
	{
		Object value = null;
		String environmentURL = key+"_"+environment; 
		
		value = domainConfigs.get(environmentURL);
		
		if (value == null) 
		{
			value = globalConfigs.get(key);
		}
		
		if (value != null)
		{
			return value.toString();
		}
		else
		{
			return null;
		}
	}

	
	
	
	
	public String getDomain() {
		return domain;
	}

	public String getBrowser() {
		return browser;
	}

	public String getValueInStaticReference(String key) {
		return instance.staticConfigs.getProperty(key);
	}

	public void saveValueInStaticReference(String key, String value) {
		instance.staticConfigs.put(key, value);
	}

	public void updateStaticReferece() throws FileNotFoundException, IOException {
		String staticConfigFile = getConfigLocation() + "StaticReference" + ext;
		instance.staticConfigs.store(new FileOutputStream(staticConfigFile), "updated");
	}

	public static String getConfigLocation() 
	{
		String path = System.getProperty("user.dir");
		path = path  
				+ FileUtil.getConstantValue("ConfigPath") + FileUtil.separator;
		File f = new File(path);
		if (f.exists()) {
			return path;

		} else {

			path = System.getProperty("user.dir") + FileUtil.separator + FileUtil.getConstantValue("ConfigPath")
					+ FileUtil.separator;
			return path;
		}

	}

}
