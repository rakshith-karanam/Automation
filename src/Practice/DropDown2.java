package Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;



public class DropDown2 {

	public static void main(String[] args) {
		WebDriver driver = new EdgeDriver();
		driver.get("https://demo.guru99.com/insurance/v1/register.php");
		driver.manage().window().maximize();
		// Title
		Select Title = new Select(driver.findElement(By.name("title")));
		Title.selectByIndex(0);
		// First Name
		driver.findElement(By.id("user_firstname")).sendKeys("Suresh");
		// Surname
		driver.findElement(By.name("lastname")).sendKeys("Kumar");
		// Phone
		driver.findElement(By.name("phone")).sendKeys("9856213459");
		// Year 
		Select Year = new Select(driver.findElement(By.name("year")));
		Year.selectByIndex(9);
		// Month 
		Select Month = new Select(driver.findElement(By.name("month")));
		Month.selectByIndex(9);
		// Date 
		Select Date = new Select(driver.findElement(By.name("date")));
		Date.selectByIndex(3);
		// Licence Period
		Select LicencePeriod = new Select(driver.findElement(By.name("licenceperiod")));
		LicencePeriod.selectByIndex(3);
		// Occupation
		Select Occupation = new Select(driver.findElement(By.name("occupation")));
		Occupation.selectByIndex(8);
		// Address Street 
		driver.findElement(By.name("street")).sendKeys("Kurnool");
		// City 
		driver.findElement(By.name("city")).sendKeys("Kurnool");
		// Country
		driver.findElement(By.name("county")).sendKeys("India");
		// Post code 
		driver.findElement(By.name("post_code")).sendKeys("123456");
		// Email 
		driver.findElement(By.name("email")).sendKeys("sureshkumar@gmail.com");
		// Password
		driver.findElement(By.name("password")).sendKeys("Suresh@555");
		// Confirm password
		driver.findElement(By.name("c_password")).sendKeys("Suresh@555");
		// Create
		driver.findElement(By.name("submit")).click();
		// Login Email 
		driver.findElement(By.name("email")).sendKeys("sureshkumar@gmail.com");
		// Login Password 
		driver.findElement(By.name("password")).sendKeys("Suresh@555");
		// Login Button
		driver.findElement(By.name("submit")).click();
		
		

		
		
		
		
		

	}

}
