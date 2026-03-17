package Practice;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class AutomationTestingAlerts {

	public static void main(String[] args) {
		WebDriver driver = new EdgeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		// Simple Alert
		driver.findElement(By.xpath("//*[@id=\"alertBtn\"]")).click();
		driver.switchTo().alert();
		// Confirmation Alert 
		driver.findElement(By.xpath("//*[@id=\"confirmBtn\"]")).click();
		driver.switchTo().alert();
		// Prompt Alert 
		driver.findElement(By.xpath("//*[@id=\"promptBtn\"]")).click();
		driver.switchTo().alert();
		Alert PROMPTBTN = driver.switchTo().alert();
		PROMPTBTN.sendKeys("Rakshith");
		PROMPTBTN.accept();

	}

}
