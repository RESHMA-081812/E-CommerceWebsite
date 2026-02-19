package Internet_app_test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
public class JavaScriptExecutorClass {
	
		@Test
		public void jstest() throws InterruptedException {
			WebDriver driver = new ChromeDriver();
			   driver.manage().window().maximize();
			   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			   
			   driver.get("https://the-internet.herokuapp.com");
			   
			   JavascriptExecutor js = (JavascriptExecutor) driver;
			   
			   String title = (String) js.executeScript("return document.title");
			   String url =(String) js.executeScript("return document.URL");
			   
			   System.out.println("Title using js: "+ title);
			   System.out.println("url using js: "+ url);
			   Thread.sleep(5000);
			   
			   WebElement inputlink = driver.findElement(By.linkText("Inputs"));
			   js.executeScript("arguments[0].scrollIntoView(true);", inputlink);
			   Thread.sleep(5000);
			   
			   js.executeScript("arguments[0].style.border='4px solid red'", inputlink);
			   Thread.sleep(5000);
			   
			   
			   js.executeScript("arguments[0].click();", inputlink);
			   Thread.sleep(5000);
			   
			   WebElement inputbox = driver.findElement(By.tagName("input"));
			   
			   js.executeScript("arguments[0].value='234';", inputbox);
			   Thread.sleep(1500);
			   
			   for(int i=0;i<3;i++) {
				   js.executeScript("arguments[0].style.backgroundColor='yellow';", inputbox);
				   Thread.sleep(1500);
				   js.executeScript("arguments[0].style.backgroundColor='white';", inputbox);
				   Thread.sleep(1500);
				   js.executeScript("arguments[0].style.backgroundColor='green';", inputbox);
				   Thread.sleep(1500);
			   }
			   
			   driver.quit();
		}
	}
	 
	 