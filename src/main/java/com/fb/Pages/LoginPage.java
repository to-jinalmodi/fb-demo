package com.fb.Pages;

import com.fb.genericPage.CommonMethods;

public class LoginPage extends CommonMethods{

	public LoginPage() throws Exception {
		super();
		// TODO Auto-generated constructor stub
	}

	//click on email field
	public void clickEmail() {
		clickWebElement("Email");
		handleLogger("LoginPage","Clicked Email Field");
	}
	
	//Enter email
	public void enterEmail() {
		enterData("Email", "TestData1");
		handleLogger("LoginPage","Entered Email");
	}
	
	//clear email
	public void clearEmail() {
		clearWebElement("Email");
		handleLogger("LoginPage","Cleared Email Field");
	}
	
	//click on password field
	public void clickPassword() {
		clickWebElement("Password");
		handleLogger("LoginPage","Clicked Password Field");
	}
	
	//Enter Password
	public void enterPassword() {
		enterData("Password", "TestData2");
		handleLogger("LoginPage","Entered Password");
	}
	
	//clear Password
	public void clearPassword() {
		clearWebElement("Password");
		handleLogger("LoginPage","Cleared Password Field");
	}
	
	//Get Facebook Text
	public void getFacebookText() {
		getTextOfWebElement("FacebookText");
		handleLogger("LoginPage","Fetching Facebook text");
	}
	
	//click on login button
	public void clickLoginButton () {
		clickWebElement("LoginButton");
		handleLogger("LoginPage","Clicked Login Button");
	}
}
