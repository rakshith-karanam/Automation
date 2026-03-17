package Practice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class CheckBoxs {

	public static void main(String[] args) {
		WebDriver driver = new EdgeDriver();
		driver.get("https://practicetestautomation.com/practice-test-table/");
		driver.manage().window().maximize();
		List<WebElement> CHK = driver.findElements(By.xpath("//input[@type='checkbox']")); 
		System.out.println(CHK.size());
		for (int index = 2; index < CHK.size(); index ++) 
		{
			CHK.get(index).click();
		}

	}

}
