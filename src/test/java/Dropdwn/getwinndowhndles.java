package Dropdwn;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class getwinndowhndles {
	public static void main(String[] args) {
		
		
		ChromeOptions co= new ChromeOptions();
		co.addArguments("--remote-allow-origins");
		WebDriver driver = new ChromeDriver(co);
		
		  
		              Set<String> string = driver.getWindowHandles();
		              Iterator<String> it = string.iterator();
		      
		              String parentwindowid = it.next();
		              
		              String childwindowid= it.next();
		              
		              driver.switchTo().window(childwindowid);
		              System.out.println(driver.getTitle());
		              driver.close();
		              driver.switchTo().window(parentwindowid);
		              
		
	}

}
