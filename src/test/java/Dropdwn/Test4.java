package Dropdwn;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Test4 {
	public static void main(String[] args) {
		ChromeOptions co= new ChromeOptions();
		co.addArguments("--allow-remote-origins");
		WebDriver driver = new ChromeDriver(co);
		
		driver.get("https://www.facebook.com/");
		
		         WebElement tb = driver.findElement(By.id("email"));
		         //x and y attribute
		         Point lc = tb.getLocation();
		          System.out.println("The x attribute is"+lc.getX());
		          System.out.println("The y cordinate is"+lc.getY());
		          //height and width of box
		         Dimension size = tb.getSize();
		         System.out.println(size.getHeight());
		         System.out.println(size.getWidth());
		         //style property or font size
		            String fsize = tb.getCssValue("color");
		            System.out.println(fsize);
	}

}
