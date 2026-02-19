package Internet_app_test;


import org.openqa.selenium.By;
import org.testng.annotations.Test;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebTest {
	
	@Test
	public void verifyText() throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com");
		Thread.sleep(4000);
		String productsearch = driver.findElement(By.name("q")).getAttribute("placeholder");
		System.out.println("The Search text box is -> " +  productsearch);
		
		String title = driver.getTitle();
		System.out.println("Page Title: " + title);
		
		String currentUrl = driver.getCurrentUrl();
		System.out.println("Current URL: " + currentUrl);
		
		driver.navigate().to("https://the-internet.herokuapp.com/checkboxes");
		
		System.out.println("After navigate().to()");
		System.out.println("Title: " + driver.getTitle());
		System.out.println("URL : "+ driver.getCurrentUrl());
		
		
		
		
		driver.close();
		
	
	
	
	}

}


