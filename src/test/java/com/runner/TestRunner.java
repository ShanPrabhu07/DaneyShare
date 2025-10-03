package com.runner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
		features="C:\\Users\\Prabhu\\eclipse-project\\SFAutomation\\Feature\\loginPage.feature",
		glue= {"com.stepDefintion"}
		)

public class TestRunner {
	
}

