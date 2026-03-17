package Practice;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class Alerts {

	public static void main(String[] args) {
		WebDriver driver = new EdgeDriver();
		driver.get("https://demoqa.com/alerts");
		driver.manage().window().maximize();
		
		// Alert 
		driver.findElement(By.xpath("//*[@id=\"alertButton\"]")).click();
		driver.switchTo().alert();
		
		driver.findElement(By.xpath("//*[@id=\"timerAlertButton\"]")).click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5)); 
		Alert alert = wait.until(ExpectedConditions.alertIsPresent());
		alert.accept();
		
		driver.findElement(By.xpath("//*[@id=\"confirmButton\"]")).click();
		driver.switchTo().alert();
		
		driver.findElement(By.id("promtButton")).click(); 
		Alert promtBTN = driver.switchTo().alert(); 
		promtBTN.sendKeys("Rakshith");
	}
		
		
		
}
