package Internet_app_test;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;


public class TestLinks {
	
	@Test
	
	public void captureAllLinksAndPrintText() {
		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		String url="https://www.flipkart.com/";
		driver.get(url);
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("a")));
		
		List<WebElement> links = driver.findElements(By.tagName("a"));
		
		System.out.println("=================");
		System.out.println("Page: " + url);
		System.out.println("Total <a> links found:" + links.size());
		System.out.println("=================");
		
		
		for(int i=0; i<links.size(); i++) {
			WebElement link = links.get(i);
			
			String text = link.getText().trim();
			String href = link.getAttribute("href");
			
			//System.out.println("Link Text is -> :" + text);
			//System.out.println("Href is -> :" + href);
			
			if(text.isEmpty()) {
				String title = link.getAttribute("title");
				String aria = link.getAttribute("aria-label");
				
				if(title != null && !title.trim().isEmpty()) text = "[title] " + title.trim();
				else if(aria !=null && !aria.trim().isEmpty()) text = "[aria-label]" + aria.trim();
				
				else text = "(no visible text)";
				
			}
			System.out.printf("%02d) TEXT : %-40s | HREF : %s%n",(i+1),text,href);
			
		}
		
	}

}
