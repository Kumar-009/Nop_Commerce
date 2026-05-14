package com.nopcommerce.pageobject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterUser {
	
	WebDriver ldriver;
	
	public RegisterUser(WebDriver rdriver)
	{
		ldriver = rdriver;
		PageFactory.initElements(rdriver,this);
	}
	
	//Identify webelements
	
	@FindBy(id="id_gender1")
	WebElement Title;
	
	@FindBy(id="password")
	WebElement Pwd;
	
	@FindBy(id="first_name")
	WebElement Fname;
	
	@FindBy(id="last_name")
	WebElement Lname;
	
	@FindBy(id="address1")
	WebElement Add1;
	
	@FindBy(id="country")
	WebElement Country;
	
	@FindBy(id="state")
	WebElement State;
	
	@FindBy(id="city")
	WebElement City;
	
	@FindBy(id="zipcode")
	WebElement Zipcode;
	
	@FindBy(id="mobile_number")
	WebElement MobileNo;
	
	@FindBy(xpath="//button[@data-qa='create-account']")
	WebElement CreateAccount;
	
	@FindBy(xpath="//a[@data-qa='continue-button']")
	WebElement Continue;
	
	//Verify the Page
	@FindBy(xpath ="//header[@id='header']//div//div//div//div//div//ul//li//a//b")
	WebElement userName;
	
	//Identify the action on webelements
	
	public void ClickOnTitle()
	{
		Title.click();
	}
	public void enterPassword(String pwd)
	{
		Pwd.sendKeys(pwd);
	}
	public void enterFname(String fname)
	{
		Fname.sendKeys(fname);
	}
	public void enterLname(String lname)
	{
		Lname.sendKeys(lname);
	}
	public void enterAdd(String add1)
	{
		Add1.sendKeys(add1);
	}
	
	public void SelectCountry(String country)
	{
		Country.sendKeys(country);
	}
	public void enterState(String state)
	{
		State.sendKeys(state);
	}
	public void enterCity(String city)
	{
		City.sendKeys(city);
	}
	public void enterZipCode(String zipcode)
	{
		Zipcode.sendKeys(zipcode);
	}
	public void enterMobile(String mobNo)
	{
		MobileNo.sendKeys(mobNo);
	}
	public void ClickOnCreateAccount()
	{
		CreateAccount.click();
	}
	public void ClickOnContinue()
	{
		Continue.click();
	}
	//verify name
	public String getUserName()
	{
		String text=userName.getText();
		return text;
	}

}
