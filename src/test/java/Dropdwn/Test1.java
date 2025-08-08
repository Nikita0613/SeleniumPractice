package Dropdwn;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Test1 {
	public static void main(String[] args) {
		
	
		
		ChromeOptions co= new ChromeOptions();
		co.addArguments("--remote-allow-origins");
		WebDriver driver = new ChromeDriver(co);
		driver.get("https://www.google.com/");
		driver.findElement(By.xpath("//textarea[@type='search']")).sendKeys("mobile");
		List<WebElement> list= driver.findElements(By.xpath("//ul[@role='listbox']//li"));
		System.out.println(list.size());
		for(int i=0;i<list.size();i++)
		
			
			if(list.get(i).getText().contains("mobile express"))
			{
		       list.get(i).click();
		       break;
			}
		}
		
	}

