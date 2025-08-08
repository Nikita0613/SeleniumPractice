package TextPresent;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetLinkText {

	public static void main(String[] args) {
		
		
		WebDriver driver = new ChromeDriver();
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		   
		 driver.get(" https://www.google.co.in/");
		List<WebElement> elements=  driver.findElements(By.tagName("a"));
		   
		for(WebElement List:elements)
		{
			System.out.println(List.getText());
			//y6gggggggggggggggggc                                                                                                                                                                                                                                                                                                                                                                               System.out.println(List.getSize());
			System.out.println(List.getAttribute("href"));
		}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
}
