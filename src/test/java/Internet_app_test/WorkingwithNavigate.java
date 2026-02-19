package Internet_app_test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class WorkingwithNavigate {
	@Test
	
	public void Navigate() throws InterruptedException {

		

		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(6));
		driver.get("https://www.amazon.com/");
		Thread.sleep(5000);
		driver.findElement(By.xpath("//span[@class='nav-cart-icon nav-sprite']")).click();
		driver.navigate().back();
		Thread.sleep(5000);
		System.out.println("back");
		driver.navigate().forward();
		Thread.sleep(5000);
		driver.navigate().refresh();
		System.out.println("Refreshed");	
		
	}
		

}
