package com.pages;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.reusable.ReusableMethods;

public class LoginPage extends ReusableMethods{
	
	WebDriver driver;

	public LoginPage(WebDriver driver) {
		
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	By btn = By.xpath("//div[text()='Log in with Paratext']");
	
	@FindBy(xpath="//a[text()='Log In']")
	WebElement loginBtn;
	
	@FindBy(xpath="//div[text()='Log in with Paratext']")
	WebElement loginWithParatext;
	
	@FindBy(tagName="h1")
	WebElement registryPageHeading;
	
	@FindBy(id="email")
	WebElement emailField;
	
	@FindBy(css="#password-group button[type='submit']")
	WebElement emailNxtBtn;
	
	@FindBy(xpath="//span[text()='Next']")
	WebElement nextBtnEmail;
	
	@FindBy(css="input[type='password']")
	WebElement pwdField;
	
	@FindBy(xpath="//span[text()='Next']")
	WebElement nextBtnPwd;
	
	@FindBy(tagName="h1")
	WebElement MyProjectsHeading;

	
	
	public void loginBtnClick() {
		loginBtn.click();
	}
	
	public void loginWithParatextClick() {
	
		loginWithParatext.click();
	}
	
	public void paratextClickWait() {
		//waitForPageLoad(driver);
		//VisiblityWaitByEle(driver, btn);
		
		VisiblityWait(driver,loginWithParatext);
	}
	
	public void nextEmailBtnWait() {
		
		VisiblityWait(driver, nextBtnEmail);
	}
	
	public void pwdFieldWait() {
		
		VisiblityWait(driver,pwdField);
	}
		
	public void registryWait() {
		VisiblityWait(driver,registryPageHeading);
	}
	
	public void myProjWait() {
		VisiblityWait(driver,MyProjectsHeading);
	}
	public String registryPageHeadingTitle() {
		
		String heading = registryPageHeading.getText();
		return heading;
	}
	
	public void emailFieldWait() {
		VisiblityWait(driver,emailField);
	}
	
	public void emailFill(String email) {
		
		emailField.sendKeys(email);
	}
	
	public void emailNextBtnClick() {
		
		emailNxtBtn.click();
	}
	
	public void nextBtnEmailClick() {
		
		nextBtnEmail.click();
	}
	
	public void pwdFill() throws IOException {
		
		String pwd = getPwd();
		pwdField.sendKeys(pwd);
	}
	
	public void nxtBtnPwdClick() {
		nextBtnPwd.click();

	}
	
	public String myProjectTitle() {
		
		String title = MyProjectsHeading.getText();
		return title;
	}
}
