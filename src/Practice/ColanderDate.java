package Practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ColanderDate {

	public static void main(String[] args) {
		WebDriver driver = new EdgeDriver();
		driver.get("https://www.hyrtutorials.com/p/calendar-practice.html");
		driver.manage().window().maximize();
		
		driver.findElement(By.id("first_date_picker")).click();
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10)); 
		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.id("ui-datepicker-div")));
		
		String eMonth = driver.findElement(By.className("ui-datepicker-month")).getText();
		String eYear = driver.findElement(By.className("ui-datepicker-year")).getText(); 
		
		while (!(eMonth.equals("August") && eYear.equals("2028"))) {
			driver.findElement(By.xpath("//a[@data-handler = 'next']")).click();
			
			eMonth = driver.findElement(By.className("ui-datepicker-month")).getText();
			eYear = driver.findElement(By.className("ui-datepicker-year")).getText(); 
		}
		
		driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/table/tbody/tr[5]/td[3]/a")).click();
		
	}

}
