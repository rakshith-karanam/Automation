package Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.edge.EdgeDriver;

public class TextBox {

	public static void main(String[] args) {
		WebDriver driver = new EdgeDriver();
		driver.get("https://demoqa.com/text-box");
		driver.manage().window().maximize();
		//Name 
		driver.findElement(By.id("userName")).sendKeys("Prasad");
		// Email 
		driver.findElement(By.id("userEmail")).sendKeys("prasad@gmail.com"); 
		//Current Address 
		driver.findElement(By.id("currentAddress")).sendKeys("Hyderabad");
		// Permanent Address 
		driver.findElement(By.id("permanentAddress")).sendKeys("Kurnool"); 
		// Button 
		driver.findElement(By.id("submit")).click();

	}

}
