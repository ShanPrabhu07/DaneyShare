package com.runner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
		features="Feature/loginPage.feature",
		glue= {"com.stepDefintion",}, plugin= {"pretty","html:target/report.html",
				"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
				"rerun:target/failed.txt"}
		
		)

public class TestRunner {
	
}

