package Internet_app_test;



import java.time.Duration;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
 
public class WebButton {
	@Test
	
public void getButtonText() throws InterruptedException {

		   ChromeDriver driver = new ChromeDriver();
		   WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		    driver.manage().window().maximize();
		    driver.get("https://the-internet.herokuapp.com/login");
		    Thread.sleep(2000);
		  
		    WebElement TextBut = driver.findElement(By.xpath("//*[@id='content']/div/h4"));
		    String helperText = TextBut.getText();
		    System.out.println("Helper text -> " + helperText);

		   
		    WebElement username = driver.findElement(By.id("username")); 
		    username.clear();
		    username.sendKeys("tomsmith");

		
		    WebElement password = driver.findElement(By.id("password")); 
		    password.clear();
		    password.sendKeys("SuperSecretPassword!");

		    
		    WebElement loginButton = driver.findElement(By.cssSelector("button[type='submit']"));
		    loginButton.click();

		   
		    WebElement flash = driver.findElement(By.id("flash"));
		    System.out.println("Flash message -> " + flash.getText());

	
	
		    driver.navigate().to("https://the-internet.herokuapp.com/checkboxes");

           
		    List<WebElement> checkbox=driver.findElements(By.cssSelector("#checkboxes input[type='checkbox']"));
            System.out.println("Number of checkboxes -> " + checkbox.size());
            
            

            WebElement checkbox1 = driver.findElement(By.xpath("//*[@id=\"checkboxes\"]/input[1]"));
            WebElement checkbox2 = driver.findElement(By.xpath("//*[@id=\"checkboxes\"]/input[2]"));

            System.out.println("Checkbox 1 selected? → " + checkbox1.isSelected());
            System.out.println("Checkbox 2 selected? → " + checkbox2.isSelected());
            
            
            driver.navigate().to("https://the-internet.herokuapp.com/context_menu");
            WebElement popup = driver.findElement(By.xpath("//*[@id=\"content\"]/div/p[2]/text()"));
            System.out.println("The text message is : " + popup.getText());
            
            WebElement alert = driver.findElement(By.xpath("//*[@id=\"hot-spot\"]"));
            new Actions(driver).contextClick(alert).perform();
            

            Alert mess = wait.until(ExpectedConditions.alertIsPresent());

            String alertText = mess.getText();
            System.out.println("Alert text: " + alertText);

                       
           mess.accept();



            
            
            
            

		  
		    
		}


	
}
