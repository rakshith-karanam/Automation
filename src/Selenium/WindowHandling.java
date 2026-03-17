package Selenium;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class WindowHandling {

	public static void main(String[] args) {
		WebDriver driver = new EdgeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		String parentWindowHandle = driver.getWindowHandle();
		
		driver.findElement(By.id("Wikipedia1_wikipedia-search-input")).sendKeys("Selenium");
		driver.findElement(By.xpath("//*[@id=\"Wikipedia1_wikipedia-search-form\"]/div/span[2]/span[2]/input")).click();
		
		driver.findElement(By.linkText("Selenium")).click();
		driver.findElement(By.linkText("Selenium in biology")).click();
		
		Set<String> WINID = driver.getWindowHandles(); 
		for (String WIN: WINID )
		{
			String Title = driver.switchTo().window(WIN).getTitle();
			if (Title.equals("Selenium - Wikipedia"))
			{
				driver.findElement(By.id("p-lang-btn-checkbox")).click();
				driver.findElement(By.xpath("/html/body/div[1]/div[2]/div[1]/div/ul[2]/li[5]/a")).click();
			}
			if (Title.equals("Selenium in biology - Wikipedia"))
			{
				driver.findElement(By.xpath("//*[@id=\"ca-edit\"]/a/span")).click();
				driver.findElement(By.xpath("//*[@id=\"mw-teleport-target\"]/div/div/div[1]/div[2]/div[3]/div/span[2]/a/span[2]")).click();
			}
		}
		
		driver.switchTo().window(parentWindowHandle);
		// Continue actions on the parent window
		System.out.println("Parent Window Title: " + driver.getTitle());
			
		
		

	}

}
