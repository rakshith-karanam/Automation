package Practice;



import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;



public class Sortable {

	public static void main(String[] args) {
		WebDriver driver = new EdgeDriver();
		driver.get("https://demoqa.com/sortable");
		driver.manage().window().maximize();
		
		
		driver.findElement(By.id("demo-tab-grid")).click();
		
		List<WebElement> Items = driver.findElements(By.cssSelector(".list-container .grid-container .list-group-item, .sortable-container .grid-container .list-group-item"));
		
		WebElement source = Items.get(0); 
		WebElement target = Items.get(8); 
		
		Actions ACT = new Actions(driver); 
		
		ACT.clickAndHold(source).moveToElement(target).release().build().perform(); 
		
	}

}
