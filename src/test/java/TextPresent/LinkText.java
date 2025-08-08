package TextPresent;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class LinkText {
	public static void main(String[] args) {
		ChromeOptions co= new ChromeOptions();
		co.addArguments("--allow-remote-origins");
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		 driver.get("https://www.google.co.in/");
		 WebElement element=  driver.findElement(By.xpath("//textarea[@class='gLFyf']")); 
		 
		 element.sendKeys("Mobile");
		
		List<WebElement> elements=driver.findElements(By.xpath("//ul[@role='listbox']//li//div[@id='YjTQcc']"));
		
		//List <WebElement> elemnts=driver.findElements(" ")
		for(WebElement Elements:elements)
		{
			System.out.println(Elements );
		}
		
		
		
		driver.quit();
		
		
		
	}
	
	
}
