package Practice;

import java.util.List;


import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class AutomationTestingPractice {

	public static void main(String[] args) {
		WebDriver driver = new EdgeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		// Name 
		driver.findElement(By.id("name")).sendKeys("Prasad");
		// Email
		driver.findElement(By.id("email")).sendKeys("prasadkumar@gmail.com");
		// Phone 
		driver.findElement(By.id("phone")).sendKeys("9885621342");
		// Address 
		driver.findElement(By.id("textarea")).sendKeys("87/247, Madhavi Nagar, B camp, Kurnool");
		// Gender 
		driver.findElement(By.id("male")).click();
		// Days 
		List<WebElement> DAY = driver.findElements(By.xpath("//input[@type='checkbox' and @class='form-check-input']"));
		for (int index = 1; index < DAY.size(); index ++)
		{
			DAY.get(index).click();
		}
		// Country
		Select Country = new Select(driver.findElement(By.id("country")));
		// By Index 
		Country.selectByIndex(9);
		// Colors 
		Select Color = new Select(driver.findElement(By.id("colors")));
		// By index 
		Color.selectByIndex(1);
		// Sorted List 
		Select Animal = new Select(driver.findElement(By.id("animals")));
		// Sorted List 
		Animal.selectByIndex(7);
		// Simple Alert
		driver.findElement(By.xpath("//*[@id=\"alertBtn\"]")).click();
		driver.switchTo().alert().accept();
		// Confirmation Alert 
		driver.findElement(By.xpath("//*[@id=\"confirmBtn\"]")).click();
		driver.switchTo().alert().accept();
		// Prompt Alert 
		driver.findElement(By.xpath("//*[@id=\"promptBtn\"]")).click();
		driver.switchTo().alert().accept();
		Alert PROMPTBTN = driver.switchTo().alert();
		PROMPTBTN.sendKeys("Rakshith");
		PROMPTBTN.accept();
		// Context 
		WebElement PoinMe = driver.findElement(By.xpath("//*[@id=\"HTML3\"]/div[1]/div/button"));
		Actions ACT = new Actions(driver);
		ACT.contextClick(PoinMe).perform();
		// Double Click 
		Actions Act = new Actions(driver);
		WebElement copyTextBtn = driver.findElement(By.xpath("//*[@id=\"HTML10\"]/div[1]/button"));
		//WebElement field1 = driver.findElement(By.id("field1"));
		//WebElement field2 = driver.findElement(By.id("field2"));
		
		Act.doubleClick(copyTextBtn).perform();
		
		//field1.getAttribute("Hello World!");
		//field2.getAttribute("Hello World!");
		
		
		
		
		
		
		
		
		

		
		
		
		
		
		
		

	}

}
