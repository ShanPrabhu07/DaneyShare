package com.stepDefintion;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import com.reusable.ReusableMethods;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks  {
	
	WebDriver driver;
	
	@Before
	public void driverIntialize() throws IOException {
		
		ReusableMethods rm = new ReusableMethods();
		this.driver = rm.driverSetup();
		
		
	}
	
	public WebDriver getDriver() {
		return driver;
	}
	
//	@After
//	public void driverClose() {
//		
//		WebDriver driver = ReusableMethods.setDriver();
//		driver.quit();
//	}

	@AfterStep
	public void addScreenshot(Scenario scenario) throws IOException {
	
	if(scenario.isFailed()) {
		
		File screenshotAs = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		byte[] fileToByteArray = FileUtils.readFileToByteArray(screenshotAs);
		scenario.attach(fileToByteArray, "image/png", "screenshot");
	}
	}
	
}

