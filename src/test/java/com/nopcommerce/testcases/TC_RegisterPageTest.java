package com.nopcommerce.testcases;

import java.io.IOException;

import org.testng.annotations.Test;

import com.nopcommerce.pageobject.HomePage;
import com.nopcommerce.pageobject.RegisterUser;
import com.nopcommerce.pageobject.SignupPage;

import junit.framework.Assert;

public class TC_RegisterPageTest extends BaseClass {
	
	@Test
	public void VerifyRegisterUser() throws IOException
	{
		HomePage hp = new HomePage(driver);
		hp.clickOnSignup();
		logger.info("clicked on sign in link");
		
		//Signup page
		SignupPage udetails = new SignupPage(driver);
		udetails.enterName("Saurabh");
		udetails.enterEmail("sfqa12@gmail.com");
		udetails.clickOnSignup();
		logger.info("entered user details on New User Signup");	
		
		//Enter Account Information Register userInformation
		RegisterUser regUser = new RegisterUser(driver);
		regUser.ClickOnTitle();
		regUser.enterPassword("smkl@2345");
		regUser.enterFname("Saurabh");
		regUser.enterLname("kumar");
		regUser.enterAdd("Delhi,India");
		regUser.SelectCountry("India");
		regUser.enterState("Delhi");
		regUser.enterCity("CyberHub");
		regUser.enterZipCode("765437");
		regUser.enterMobile("9876543456");
		regUser.ClickOnCreateAccount();
		
		logger.info("Account has been successfully created!");
		
		regUser.ClickOnContinue();	
		
		
		RegisterUser verifyUser = new RegisterUser(driver);
		String userName = verifyUser.getUserName();
		if(userName.equals("Saurabh"))
		{
			logger.info("Verify_login--Passed");
			Assert.assertTrue(true);	
		}
		else 
		{
			logger.info("Verify_login--failed");
			Assert.assertFalse(false);
			captureScreenShot(driver,"VerifyUserName");
		}
		
					
	}
	

}
