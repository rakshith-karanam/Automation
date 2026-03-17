package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class FileUpload {

	public static void main(String[] args) {
		WebDriver driver = new EdgeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		WebElement SingleFileInput = driver.findElement(By.id("singleFileInput"));
		String filepath = "C:\\Users\\karan\\OneDrive\\Pictures\\Saved Pictures\\Hanuman Ji.jpg";
		SingleFileInput.sendKeys(filepath);
		
		WebElement MultipleFileInput = driver.findElement(By.id("multipleFilesInput"));
		String filepath1 = "C:\\\\Users\\\\karan\\\\OneDrive\\\\Pictures\\\\Saved Pictures\\\\Hanuman Ji.jpg";
		String filepath2 = "C:\\Users\\karan\\OneDrive\\Pictures\\Saved Pictures\\Virat.jpg";
		MultipleFileInput.sendKeys(filepath1);
		MultipleFileInput.sendKeys(filepath2);
		

	}

}
