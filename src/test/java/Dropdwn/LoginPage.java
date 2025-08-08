package Dropdwn;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;


public class LoginPage {
	public static void main(String[] args) {
		
		//ChromeOptions co = new ChromeOptions();
		//co.setBinary("C:\\Users\\hp\\Downloads\\chromedriver-win64\\chromedriver-win64\\chrome.exe");
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\hp\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		ChromeOptions co = new ChromeOptions();
		co.setBinary("C:\\Users\\hp\\Downloads\\chrome-win64 (1)\\chrome-win64\\chrome.exe"); // Update this path


		
		
		WebDriver driver = new ChromeDriver(co);
		driver.get("https://www.google.co.in/");
		
		
		}

		

	
	}


