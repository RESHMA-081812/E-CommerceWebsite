package Internet_app_test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;
import org.openqa.selenium.chrome.ChromeDriver;

public class Search {
	
	
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com");
		
		Thread.sleep(4000);
		
		WebElement searchbox = driver.findElement(By.name("q"));
		
		String defaulttext = searchbox.getAttribute("placeholder");
		System.out.println("The Default text box is -> " + defaulttext );
		
		searchbox.clear();
		searchbox.sendKeys("Mobiles");
		searchbox.submit();
		WebElement ele=driver.findElement(By.xpath("//div[normalize-space()='MOTOROLA g06 power (Pantone Laurel Oak, 64 GB)']"));
		
		String proname = ele.getText();
		System.out.println("First product name is: " + proname);
		
		

}
}