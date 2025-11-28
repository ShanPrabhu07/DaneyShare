package com.stepDefintion;

import io.cucumber.java.en.*;
import junit.framework.Assert;

import java.io.IOException;
import java.lang.System.Logger;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import com.pages.LoginPage;
import com.reusable.ReusableMethods;

public class LoginPageStepDef extends ReusableMethods{
	
	
	WebDriver driver;

	LoginPage lp;

	
	public LoginPageStepDef(Hooks hooks) throws IOException {
		
	this.driver = hooks.getDriver();
	lp = new LoginPage(driver);
	}
	
	@Given("User is on the login page")
	public void user_is_on_the_login_page() throws IOException{
		
		
		loadURL();
		maximizeWindow();
		
		
	}

	@Then("User clicks on the login button")
	public void user_clicks_on_the_login_button() {
	  
		lp.loginBtnClick();
	}

	@Then("User clicks login with paratext button on the Autho page")
	public void user_clicks_login_with_paratext_button_on_the_autho_page() {
	   
		lp.paratextClickWait();
		lp.loginWithParatextClick();
	}

	@Then("User enters {string} on the registry page")
	public void user_enters_on_the_registry_page(String userName) throws InterruptedException {
	   
		lp.registryWait();
		
		String registryPageTitle = lp.registryPageHeadingTitle();
		
		Assert.assertEquals(registryPageTitle, "Authorise Application");
		
		lp.emailFieldWait();

		lp.emailFill(userName);
		
		lp.emailNextBtnClick();
		
	}

	@Then("User performs login on the email page")
	public void user_performs_login_on_the_email_page() throws IOException {
		
		lp.nextEmailBtnWait();
		lp.nextBtnEmailClick();
		
		lp.pwdFieldWait();
		lp.pwdFill();
		lp.nxtBtnPwdClick();
		
	    
	}

	@Then("User lands on the My projects Page")
	public void user_lands_on_the_my_projects_page() throws InterruptedException {
	    
//		lp.myProjWait();
//		String myProjectTitle = lp.myProjectTitle();
//		Assert.assertEquals(myProjectTitle, "My projects");
		
		System.out.println("landed on the mY project page");
	}
}
