package stepDefinitions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class stepslogoverify
{
	WebDriver driver;
	@Given("Open the browser")
	public void openBrowser()
	{
		driver=new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	
	@When("click on login in homepage")
	public void clickOnLogin()
	{
		driver.findElement(By.xpath("//a[text()='Log in']")).click();
		
	}
	@And("Enter valid name")
	public void enterValidName()
	{
		driver.findElement(By.id("Email")).sendKeys("padmag@gmail.com");
	}
	
	@And("Enter valid password")
	public void enterValidPwd()
	{
		driver.findElement(By.id("Password")).sendKeys("password123");
	}
	@And("click on login")
	public void clickLogin()
	{
		driver.findElement(By.xpath("(//input[@type='submit'])[2]")).click();
	}
	
	@Then("welcome page should appear")
	public void verify()
	{
		boolean status=driver.findElement(By.xpath("//h2[contains(text(),'Welcome')]")).isDisplayed();
		Assert.assertTrue(status);
	}
	
	@And("close the browser")
	public void close()
	{
		driver.findElement(By.xpath("//a[text()='Log out']")).click();
		driver.quit();
	}
	

}
