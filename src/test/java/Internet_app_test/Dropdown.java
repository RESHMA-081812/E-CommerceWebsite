package Internet_app_test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.util.List;
public class Dropdown {
	@Test
	
	public void getButtonText() {

	

		ChromeDriver driver = new ChromeDriver();
		driver.get("https://practice.expandtesting.com/dropdown");
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		driver.manage().window().maximize();
		
		WebElement simpledropdown = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("dropdown")));
		Select select = new Select(simpledropdown);
		
		List<WebElement> options = select.getOptions();
		
		System.out.println("Total items :" + options.size());
		
		for (int i=0; i<options.size(); i++) {
			System.out.println((i +1 ) + " -> " + options.get(i).getText().trim());
			
		}
		
		
		
	    
}
}
