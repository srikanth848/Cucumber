package stepDefinitions;

import java.time.Duration;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefintions {
	
	public WebDriver driver;
	
	  @Given("User is on OpenCart Application Login Page")
	  public void openCart_login_page() {
	      driver = new ChromeDriver();
	      driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	      driver.get("https://tutorialsninja.com/demo/index.php?route=account/login");
	      driver.manage().window().maximize();
	  }
	  
	  @When("User enters valid username and password \\(UserName={string}, Password={string})")
	  public void enters_valid_credentials(String username, String password) {
	      driver.findElement(By.id("input-email")).sendKeys(username);
	      driver.findElement(By.id("input-password")).sendKeys(password);
	  }
	  
	  @And("User clicks on the Login button")
	  public void clicks_login_button() {
		  driver.findElement(By.xpath("//input[@value='Login']")).click();
	  }
	      
	  @Then("User is redirected to My Account Page")
	  public void myAccount_page() {
	      Assert.assertTrue(driver.findElement(By.linkText("My Account")).isDisplayed());
	      driver.quit();
	  }

}
