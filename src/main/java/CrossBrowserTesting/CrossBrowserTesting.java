package CrossBrowserTesting;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class CrossBrowserTesting {
 
	public static void main(String[] args) throws InterruptedException {
	
		WebDriver driver = null;
		String browser = "Chrome";
		
		if(browser.equalsIgnoreCase("chrome"))     
		  driver = new ChromeDriver();
		else if(browser.equalsIgnoreCase("edge"))
			driver= new EdgeDriver();
		else if(browser.equalsIgnoreCase("Firefox"))
			driver= new FirefoxDriver();
		
		  driver.manage().window().maximize();
		  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		  driver.get("https://demowebshop.tricentis.com/"); 
		
		  Thread.sleep(1900);
		  driver.quit();
	}

}
