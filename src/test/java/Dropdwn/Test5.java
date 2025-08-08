package Dropdwn;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Test5 {
	public static void main(String[] args) {
		
		ChromeOptions co = new ChromeOptions();
		co.addArguments("--remote-allow-origins");
		WebDriver driver = new ChromeDriver(co);
		
		driver.get("https://www.google.com/");
              String title = driver.getTitle();		
              if(title.equals("Google"))
              {
            	  System.out.println("The title is google");
              }
              else
              {
            	  System.out.println("The title is not google:actual title is:"+title);
              }
              
                    String url = driver.getCurrentUrl();
                    if(url.contains("https://www.google.com/"))
                    {
                    	System.out.println("url is valid");
                    }
                    else
                    {
                    	System.out.println("the url is not valid");
                    }
	}
	

}
