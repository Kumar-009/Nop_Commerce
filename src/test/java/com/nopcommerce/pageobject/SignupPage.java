package com.nopcommerce.pageobject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SignupPage {
WebDriver ldriver;
	
	public SignupPage(WebDriver rdriver)
	{
		ldriver = rdriver;
		
		PageFactory.initElements(rdriver, this);
	}
	
	//Identify the webelements
	
	@FindBy(name="name")
	WebElement Name;
	
	@FindBy(xpath="//input[@data-qa='signup-email']")
	WebElement Email;
	
	@FindBy(xpath="//button[@data-qa='signup-button']")
	WebElement signup;
	
	//Identify Action of webelement
	
	public void enterName(String name)
	{
		Name.sendKeys(name);
	}
	public void enterEmail(String emailAdd )
	{
		Email.sendKeys(emailAdd);
	}
	public void clickOnSignup()
	{
		signup.click();
	}

}
