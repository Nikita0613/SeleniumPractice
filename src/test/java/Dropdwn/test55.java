package Dropdwn;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class test55 {
public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.google.co.in/");
	WebElement ele = driver.findElement(By.name("q"));
	if(ele.isDisplayed())
	{
		System.out.println("PASS: ele is displayed");
		ele.sendKeys("facebook");
	}
	else
	{
		System.out.println("Fail: Not dispalyed");
	}
	driver.close();
}
}
