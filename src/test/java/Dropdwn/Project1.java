package Dropdwn;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Project1 {
	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		 driver.get("https://www.flipkart.com/");
		 driver.findElement(By.cssSelector("input[title='Search for Products, Brands and More']")).sendKeys("mobile");
		 
		 
		 
	}

}
