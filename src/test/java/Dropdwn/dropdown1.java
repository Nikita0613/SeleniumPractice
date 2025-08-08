package Dropdwn;

import java.lang.foreign.Linker.Option;
import java.time.Duration;
import java.util.List;

//import org.aspectj.weaver.loadtime.Options;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class dropdown1 {
	
	public static void main(String[] args) {
		
		 WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		driver.findElement(By.id("autosuggest")).sendKeys("Ind");
		
		List<WebElement> options = driver.findElements(By.xpath("//li[@class='ui-menu-item']//a"));
		
		for(WebElement Option:options)
		{
			if(Option.getText().equalsIgnoreCase("Ind"))
				System.out.println(Option.getText());
			{
				
				Option.click();
			}
		}
		
	driver.quit();
	
	
	
	
	
		
	}

}
