package TitleGet;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class GetTitle {
	
	public static void main(String[] args) {
		
		 WebDriverManager.chromedriver().setup();
		 ChromeOptions co= new ChromeOptions();
		 co.addArguments("--remote-allow-origins");
		 WebDriver driver = new ChromeDriver();
		 
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		 
		 driver.get("https://www.google.com/");
		String title= driver.getTitle();
		 System.out.println(driver.getTitle());
		 
		 if(title.equalsIgnoreCase("Google"))
		 {
			 System.out.println("The title is:" +title);
		 }
		 else
		 {
			 System.out.println("The title is:" +title);
		 }
		 
		 String title1=driver.getCurrentUrl();
		 System.out.println(title1);
		 
		 driver.quit();
		
		
		
		
		
		
		
		
		
		
		
	}

}
