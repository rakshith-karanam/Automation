package Practice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class RadioButtons2 {

	public static void main(String[] args) {
		WebDriver driver = new EdgeDriver();
		driver.get("https://demo.guru99.com/test/radio.html");
		driver.manage().window().maximize();
		List<WebElement> BTN = driver.findElements(By.xpath("// input[@type='radio']"));
		System.out.println(BTN.size());
		int i = 0;
		while (i <= BTN.size())
		{
			BTN.get(i).click();
			i ++;
			if (i == 2)
			{
				break;
			}
			
		}
		

	}

}
