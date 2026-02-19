package Internet_app_test;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class KeyboardMouseActionsTest {
	
	private WebDriver driver;
	private WebDriverWait wait;
	
	@BeforeMethod
	public void firstaction() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(6));
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
	}

	@Test
	public void secondaction() {
		
		Actions actions = new Actions(driver);
		driver.get("https://the-internet.herokuapp.com/add_remove_elements/");
		WebElement addbutt = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Add Element']")));
		actions.doubleClick(addbutt).perform();
		
		List<WebElement> del = driver.findElements(By.cssSelector("button.added-manually"));
		Assert.assertTrue(del.size() >= 2 , "Double-Click failed: Expected at least 2 Delete buttons after doubleClick().");
		
		driver.get("https://the-internet.herokuapp.com/hovers");
		WebElement firstimage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".figur:nth-of-type(1) .figcaption a")));
		
		Assert.assertTrue(firstimage.isDisplayed());

	}
	
	
	@AfterMethod
	public void testDown() {
		if (driver != null) {
			
			driver.quit();
		}
		
		
		
		
	}
	
	

}
