package Internet_app_test;


import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.util.List; 

public class AssertVerifyTest {
	
	private WebDriver driver;
	
	@BeforeMethod
	public void setup() {
		
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	}
	
	@Test
	
	public void demo_Assert() {
		
		driver.get("https://the-internet.herokuapp.com/login");
		String pagehead= driver.findElement(By.tagName("h2")).getText();
		Assert.assertEquals(pagehead, "Login Page", "Hard Assert Failed: Login Page heading mismatch -> Stop test!");
		
		
		WebElement username = driver.findElement(By.id("username")); 
	    username.clear();
	    username.sendKeys("tomsmith");

	
	    WebElement password = driver.findElement(By.id("password")); 
	    password.clear();
	    password.sendKeys("SuperSecretPassword!");

	    
	    WebElement loginButton = driver.findElement(By.cssSelector("button[type='submit']"));
	    loginButton.click();
	    
	    SoftAssert soft = new SoftAssert();
	    soft.assertTrue(driver.getCurrentUrl().contains("/secure"), "Verify Failed: URL does not contain secure");
	    
	    
	    String flash = driver.findElement(By.id("flash")).getText();
	    
	    soft.assertTrue(flash.contains("You logged into a secure area!"), "Verify FAILED: Success message mismatch");
	    
	    WebElement logout = driver.findElement(By.cssSelector("a.button.secondary.radius"));
	    soft.assertTrue(logout.isDisplayed(), "Verify not disabled");
	    System.out.println("Successfull login");
	    soft.assertAll();
	}
	
	
	@Test
	
	public void wornguser() {
		
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		
		WebElement username = driver.findElement(By.id("username")); 
	    username.clear();
	    username.sendKeys("smith");

	
	    WebElement password = driver.findElement(By.id("password")); 
	    password.clear();
	    password.sendKeys("SuperSecretPassword!");

	    
	    WebElement loginButton = driver.findElement(By.cssSelector("button[type='submit']"));
	    loginButton.click();
	    
	    SoftAssert soft = new SoftAssert();
	    soft.assertTrue(driver.getCurrentUrl().contains("/secure"));
	    
	    
	    
	    
	  
			
		
	}
	
	@AfterMethod
	public void testDown() {
		if (driver != null) {
			
			driver.quit();
		}
		
		
		
		
	}
	
	

	

}
