package Internet_app_test;
import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.util.List;

public class HandlingAlertspopups {
	@Test
	public void getButtonText() throws InterruptedException {

		

		ChromeDriver driver = new ChromeDriver();
		driver.get("https://mail.rediff.com/cgi-bin/login.cgi");
	
		driver.manage().window().maximize();
		Thread.sleep(5000);
		driver.findElement(By.name("proceed")).click();
		Thread.sleep(5000);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		wait.until(ExpectedConditions.alertIsPresent());
		
		Alert alert = driver.switchTo().alert();
		
		System.out.println("The Alert text is: " + alert.getText());
		alert.accept();
		
		//alert.dismiss();
		driver.switchTo().defaultContent();
		
		driver.quit();
		
	}
	

}
