package com.nopcommerce.pageobject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	//create object of webdriver
	
	WebDriver ldriver;
	
	public HomePage(WebDriver rdriver)
	{
		ldriver = rdriver;
		
		PageFactory.initElements(rdriver, this);
	}
	
	//Identify the webelements
	
	@FindBy(xpath="//a[@href='/login']")
	WebElement login;
	
	//Identify action of webelement
	
	public void clickOnSignup()
	{
		login.click();
	}
	

}
