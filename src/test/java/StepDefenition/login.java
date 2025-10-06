package StepDefenition;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;

public class login {
	
	WebDriver driver;
	
	@Given("I open the browser")
	public void i_open_the_browser() {
	  //WebDriverManager.chromedriver().setup();
	  driver = new ChromeDriver();
	  driver.manage().window().maximize();
	}

	@When("I navigate to {string}")
	public void i_navigate_to(String string) {
	    driver.get(string);
	}

	@When("I search for {string}")
	public void i_search_for(String text) {
	   WebElement searchBox = driver.findElement(By.xpath("//div[@id='prompt-textarea']"));
	   searchBox.sendKeys(text);
	   searchBox.submit();
	}

	@Then("the page title should contain {string}")
	public void the_page_title_should_contain(String string) {
	   
	}

}
