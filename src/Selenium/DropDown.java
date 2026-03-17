package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDown {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new EdgeDriver();
		driver.get("https://demo.guru99.com/insurance/v1/register.php");
		driver.manage().window().maximize();
		// Title 
		Select Title = new Select(driver.findElement(By.name("title")));
		Thread.sleep(2000);
		// By Index 
		Title.selectByIndex(8);
		Thread.sleep(2000);
		// By Value 
		Title.selectByValue("Doctor");
		Thread.sleep(2000);
		// By Visible Text 
		Title.selectByVisibleText("Mrs");
		Thread.sleep(2000);
		// By Contains Visible Text
		Title.selectByContainsVisibleText("Squadron");
		
		
		

	}

}
