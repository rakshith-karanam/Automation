package Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class ModalDialogs {

	public static void main(String[] args) {
		WebDriver driver = new EdgeDriver();
		driver.get("https://demoqa.com/modal-dialogs");
		driver.manage().window().maximize();
		
		driver.findElement(By.id("showSmallModal")).click(); 
		
		String showSmallModalText = driver.findElement(By.xpath("/html/body/div[5]/div/div/div[2]")).getText();
		
		System.out.println(showSmallModalText);
		
		driver.findElement(By.id("closeSmallModal")).click();
		
		// Show LargelModal
		System.out.println("          ");
		
        driver.findElement(By.id("showLargeModal")).click(); 
		
		String showLargelModalText = driver.findElement(By.className("modal-body")).getText();
		
		System.out.println(showLargelModalText);
		
		driver.findElement(By.id("closeLargeModal")).click(); 

	}

}
