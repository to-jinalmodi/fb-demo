package com.fb.Pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.fb.genericPage.CommonMethods;

public class PageFactoryLoginPage extends CommonMethods{
	

	public PageFactoryLoginPage() throws Exception {
		super();
	}

	@FindBy(xpath = "//input[@name='email']")
	WebElement Email;
	
	@FindBy(xpath = "//input[@name='passowrd']")
	WebElement Password;
	
	public void enterEmail(String testData) {
		Email.sendKeys(testData);
	}
	
	public void enterPassword(String testData) {
		Password.sendKeys(testData);
	}
}
