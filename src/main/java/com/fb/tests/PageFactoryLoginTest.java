package com.fb.tests;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import com.fb.Pages.PageFactoryLoginPage;
import com.fb.genericPage.CommonMethods;

public class PageFactoryLoginTest extends CommonMethods {

	public PageFactoryLoginTest() throws Exception {
		super();
		// TODO Auto-generated constructor stub
	}

	@Test
	public void loginTest() {
		PageFactoryLoginPage pfc = PageFactory.initElements(driver, PageFactoryLoginPage.class);
		pfc.enterEmail(pro3.getProperty("TestData1"));
		pfc.enterPassword(pro3.getProperty("TestData1"));

	}
	
	
	
	
	
}
