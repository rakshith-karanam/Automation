package Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class WebTable {

	public static void main(String[] args) {
		WebDriver driver = new EdgeDriver();
		driver.get("https://practicetestautomation.com/practice-test-table/");
		driver.manage().window().maximize();
		
		String webTable = driver.findElement(By.id("col_id")).getText();
		System.out.println(webTable);
		
		System.out.println("       ");
		
		String webTableHead = driver.findElement(By.xpath("//*[@id=\"courses_table\"]/tbody/tr[1]/td[2]")).getText(); 
		System.out.println(webTableHead);

	}

}
