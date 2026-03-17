package Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

public class Buttons {

	public static void main(String[] args) {
		WebDriver driver = new EdgeDriver();
		driver.get("https://demoqa.com/buttons");
		driver.manage().window().maximize();
		
		// Actions 
		Actions ACT = new Actions(driver);
		// Double Click
		WebElement doubleClick = driver.findElement(By.id("doubleClickBtn"));
		ACT.doubleClick(doubleClick).perform();
		// Right Click
		WebElement rightClick = driver.findElement(By.id("rightClickBtn"));
		ACT.contextClick(rightClick).perform();
		//Click 
		WebElement clickBTN = driver.findElement(By.xpath("//button[text()='Click Me']"));
		clickBTN.click();
		
		
		

	}

}
