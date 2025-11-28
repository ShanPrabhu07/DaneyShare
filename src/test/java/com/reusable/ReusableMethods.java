package com.reusable;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.function.Function;

import org.apache.poi.sl.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ReusableMethods {
	
	public static WebDriver driver;
	static Properties prop;
	
	public WebDriver driverSetup() throws IOException {
	
		
		 prop = new Properties();
		FileInputStream src = new FileInputStream("C:\\Users\\Prabhu\\eclipse-project\\SFAutomation\\config.properties");

		prop.load(src);
		
		String browser = prop.getProperty("browserName");
		System.out.println(browser);
		
		if(browser.equals("Chrome")) {
			
			 driver = new ChromeDriver();
			
		}else {
			
			System.out.println("Invalid Browser");
		}
		
		return driver;
		
	}
	
	public void loadURL() {
		
		String url = prop.getProperty("URL");
		driver.get(url);
	}
	
	public void maximizeWindow() {
		
		driver.manage().window().maximize();

	}
	
	public String getName() throws IOException {
		
		
		FileInputStream file = new FileInputStream("C:\\Users\\Prabhu\\Documents\\credentials.xlsx");
		
		XSSFWorkbook wk = new XSSFWorkbook(file);
	
		XSSFSheet st =wk.getSheet("Sheet1");
		
		 XSSFRow row = st.getRow(1);
		
		XSSFCell userName = row.getCell(0);
		
		String name = userName.toString();
		
		return name;
	}
	
	public String getPwd() throws IOException {
		
		FileInputStream file = new FileInputStream("C:\\Users\\Prabhu\\Documents\\credentials.xlsx");
		
		XSSFWorkbook wk = new XSSFWorkbook(file);
		XSSFSheet st =wk.getSheet("Sheet1");
		
		XSSFRow row = st.getRow(1);
		
		XSSFCell passwd = row.getCell(1);
		
		String pwd = passwd.toString();
		
		return pwd;

	}
	
	public void VisiblityWait(WebDriver driver, WebElement ele) {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(90));
		wait.until(ExpectedConditions.visibilityOf(ele));

	}
		 
	 public static void driverInstance(WebDriver driverInstance) {
		
	 driver=driverInstance;   // In the stepDef class we are using this method after the driver setup. so that the driver value is assigned here. In the below return method we are returning the driver so that its globally accessible
		 
	 }
	 
	 public static WebDriver setDriver() {
			
		return driver; // This method is global for all the packages used to g
			 
		 }



}
