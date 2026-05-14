package com.nopcommerce.uitilities;

import java.io.FileInputStream;
import java.util.Properties;

public class ReadConfig {
	
	Properties properties;
	
	String path = "C:\\Users\\amitr\\OneDrive\\Desktop\\Demo\\Nop_Commerce\\Configuration\\config.properties";
	//constructor
	public ReadConfig()
	{
		try {
		properties = new Properties();
		
		FileInputStream fis = new FileInputStream(path);
		properties.load(fis);
		} 
		catch (Exception e) 
		{
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	// read the config file
	
	public String getBaseUrl()
	{
		String value = properties.getProperty("baseUrl");
		
		if(value!=null)
			return value;
		else
			throw new RuntimeException("url not specified in config file");
	}
	
	public String getBrowser()
	{
		String value = properties.getProperty("browser");
		
		if(value!=null)
			return value;
		else
			throw new RuntimeException("url not specified in config file");
	}

}
