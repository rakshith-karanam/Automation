package Practice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class RadioButtons {

	public static void main(String[] args) {
		WebDriver driver = new EdgeDriver();
		driver.get("https://practicetestautomation.com/practice-test-table/");
		driver.manage().window().maximize();
		List<WebElement> RB = driver.findElements(By.xpath("//input[@type='radio']"));
		System.out.println(RB.size());
		for (int eachButton = 2; eachButton < RB.size(); eachButton ++) {
			RB.get(eachButton).click();
		}

	}

}
