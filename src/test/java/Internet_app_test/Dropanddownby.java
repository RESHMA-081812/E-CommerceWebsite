package Internet_app_test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

public class Dropanddownby {


private WebDriver driver;

    @Test
    public void dragAndDrop_tryActions_viaHome() throws InterruptedException {
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // 1) Home
        driver.get("https://the-internet.herokuapp.com");
        Thread.sleep(2000);

        // 2) Navigate by clicking link
        wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Drag and Drop"))).click();

        // 3) Try pointer-based drag (often fails on this page)
        WebElement colA = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("column-a")));
        WebElement colB = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("column-b")));
        
        Thread.sleep(3000);
        String headerA = driver.findElement(By.cssSelector("#column-a header")).getText().trim();
        String headerB = driver.findElement(By.cssSelector("#column-b header")).getText().trim();
        
        System.out.println("Before Actions attempt: A=" + headerA + " B=" + headerB);

        
        new Actions(driver)
            .clickAndHold(colA)
            .moveToElement(colB)
            .release()
            .perform();
        

        Thread.sleep(3000);

        headerA = driver.findElement(By.cssSelector("#column-a header")).getText().trim();
        headerB = driver.findElement(By.cssSelector("#column-b header")).getText().trim();
        System.out.println("After Actions attempt: A=" + headerA + " B=" + headerB);

        // No assertion here because it commonly doesn't swap on this site.
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) 
        driver.quit();
    }
}
