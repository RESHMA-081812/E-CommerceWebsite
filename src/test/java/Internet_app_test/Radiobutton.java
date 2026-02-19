package Internet_app_test;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test; 

public class Radiobutton { 
	@Test
	public void Radiobutton() throws InterruptedException {
		

		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(6));
		driver.get("https://www.chabadpotomac.com/templates/articlecco_cdo/aid/1083290/jewish/Membership-5786.htm");
		
		Thread.sleep(5000);
		
		List<WebElement> radios =driver.findElements(By.name("x_amount"));
		System.out.println("total radio buttons :" + radios.size());
		System.out.println(radios.get(0).getAttribute("checked"));
		System.out.println(radios.get(1).getAttribute("checked"));
		
		radios.get(0).click();
		System.out.println("Aftyre the click of 1st button");
		System.out.println(radios.get(0).getAttribute("checked"));
		System.out.println(radios.get(1).getAttribute("checked"));
		
		driver.quit();		
	}
}
