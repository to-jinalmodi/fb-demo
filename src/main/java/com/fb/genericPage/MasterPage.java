package com.fb.genericPage;

import java.io.FileInputStream;
import java.util.Properties;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class MasterPage {
	
	public static WebDriver driver;
	
	public Properties pro1;
	public Properties pro2;
	public Properties pro3;
	
	public MasterPage() throws Exception {
		
		//config properties file
		FileInputStream file1 = new FileInputStream(".\\src\\main\\java\\com\\fb\\repository\\config.properties");
		pro1 = new Properties();
		pro1.load(file1);
		
				
		//locactor properties file
		FileInputStream file2 = new FileInputStream(".\\src\\main\\java\\com\\fb\\repository\\locators.properties");
		pro2 = new Properties();
		pro2.load(file2);
						
		//testdata properties file
		FileInputStream file3 = new FileInputStream(".\\src\\main\\java\\com\\fb\\repository\\testdata.properties");
		pro3 = new Properties();
		pro3.load(file3);
		
		
		//Launching browser
		if (pro1.getProperty("Browser").equalsIgnoreCase("edge")) {
			System.setProperty("webdriver.edge.driver", pro1.getProperty("driverPath") + "edgedriver.exe");
			driver = new EdgeDriver();
		} else if (pro1.getProperty("Browser").equalsIgnoreCase("firefox")) {
			System.setProperty("webdriver.firefox.driver", pro1.getProperty("driverPath") + "firefoxdriver.exe");
			driver = new FirefoxDriver();	
//		} else if(pro1.getProperty("Browser").equalsIgnoreCase("chrome")) {
//			System.setProperty("webdriver.chrome.driver", pro1.getProperty("driverPath") + "chromedriver.exe");
//			driver = new ChromeDriver();
			
		} else {
			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver();
		}
		
		pro1.getProperty("maximizeWindow");
		pro1.getProperty("implicitWait");
		driver.get(pro1.getProperty("URL_1"));
	}

}
