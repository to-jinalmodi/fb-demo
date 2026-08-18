package com.fb.genericPage;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.List;
import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;

public class CommonMethods extends MasterPage{

	public CommonMethods() throws Exception {
		super();
		// TODO Auto-generated constructor stub
	}

	//get text of element
	public void getTextOfWebElement(String WebElementKey) {
		String getTextOfWebElement = driver.findElement(By.xpath(pro2.getProperty(WebElementKey))).getText(); 
		System.out.println(getTextOfWebElement);
	}
		
	//click web element
	public void clickWebElement(String WebElementKey) {
		driver.findElement(By.xpath(pro2.getProperty(WebElementKey))).click();
	}
	
	public void clickListOfWebElement(String webElementKey, String testData) {
		List<WebElement> listOfElement = driver.findElements(By.xpath(pro2.getProperty(webElementKey)));
		for(int i = 0; i < listOfElement.size() ; i++) {
			if (listOfElement.get(i).getText().equalsIgnoreCase(pro3.getProperty(testData))) {
				listOfElement.get(i).click();
			}
		}
	}

	//clear data
	public void clearWebElement(String WebElementKey) {
		driver.findElement(By.xpath(pro2.getProperty(WebElementKey))).click(); 
	}
	
	//enter data
	public void enterData(String WebElementKey, String testData) {
		driver.findElement(By.xpath(pro2.getProperty(WebElementKey))).sendKeys(pro3.getProperty(testData));
	}
	
	//Mouse Hover
	public void moveToElement(String webElemntKey) { 
		Actions act = new Actions(driver);
		act.moveToElement(driver.findElement(By.xpath(pro2.getProperty(webElemntKey)))).build().perform();
	}
	
	//select dropdown value using visible text
	public void selectDropDownValue(String webElementKey, String testdata) {
		WebElement ele = driver.findElement(By.xpath(pro2.getProperty(webElementKey)));
		Select webElem = new Select(ele);
		webElem.deselectByVisibleText(pro3.getProperty(testdata));
	}
	
	// Read Excel sheet
	public void readExcelData(String WebElementKey, int rowno, int columnno, String excelSheetName) throws IOException {
		File src = new File(".\\src\\main\\java\\com\\fb\\resources\\TestData.xlsx");
		FileInputStream fis = new FileInputStream(src);
		XSSFWorkbook wb = new XSSFWorkbook(fis);
		XSSFSheet sh = wb.getSheet(pro1.getProperty(excelSheetName));
		if (sh == null) {
		    throw new RuntimeException("Sheet not found: " + excelSheetName);
		}		
		String a = sh.getRow(rowno).getCell(columnno).getStringCellValue();
		driver.findElement(By.xpath(pro2.getProperty(WebElementKey))).sendKeys(a);
	}
	
	//Handle explicit wait
	public void handleExplicitWait_elemetToBeClickable(String webElementKey) {
		WebDriverWait wt = new WebDriverWait(driver, Duration.ofSeconds(30));
		wt.until(ExpectedConditions.elementToBeClickable(By.xpath(webElementKey))).click();
	}

	//handle log file
	public void handleLogger(String logClassName, String loggerText) {
	    Logger logger = LogManager.getLogger("log4JPropertiesFileLoc");
	    logger.info(loggerText);
	}
	
	//Capture Screenshot
	public void caputeScreenshot(ITestResult result) throws Exception {
		if(ITestResult.FAILURE == result.getStatus()) {
			TakesScreenshot ts = (TakesScreenshot) driver;
			
			//Use getScreenshotAs() to capture screenshot in file format
			File sourceFile = ts.getScreenshotAs(OutputType.FILE);
			
			//copy the file to specific location
			File destFile = new File("./screenshot/" + result.getName() + ".png");
			FileUtils.copyFile(sourceFile, destFile);
			System.out.println(result.getName() + "method failed(). Screenshot captured.");
		}
	}
}