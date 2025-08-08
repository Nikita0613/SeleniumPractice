package Dropdwn;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class TakeScreenshot {
    public static void main(String[] args) {
        // Set path to ChromeDriver executable
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\hp\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");

        // Set Chrome binary if necessary
        ChromeOptions options = new ChromeOptions();
        options.setBinary("C:\\Program Files\\Google\\Chrome\\Application\\chrome.exe");

        // Initialize ChromeDriver with options
        WebDriver driver = new ChromeDriver(options);

        // Navigate to a website
        driver.get("https://www.google.co.in/");

        // Perform necessary actions

        // Close browser after test
        driver.quit();
    }
}
