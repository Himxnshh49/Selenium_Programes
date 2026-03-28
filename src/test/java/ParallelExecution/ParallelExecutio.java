package ParallelExecution;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;


public class ParallelExecutio {
 public	static WebDriver driver = null;
	@Parameters({"browser","url","username","password"})
	@Test
	public void main1(String browser,String url, String username , String password) throws InterruptedException {
				
		if(browser.equalsIgnoreCase("chrome"))     
		  driver = new ChromeDriver();
		else if(browser.equalsIgnoreCase("edge"))
			driver= new EdgeDriver();
		else if(browser.equalsIgnoreCase("Firefox"))
			driver= new FirefoxDriver();
		
		  driver.manage().window().maximize();
		  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		  
		  
		  driver.get(url); 
			driver.findElement(By.xpath("//a[@class='ico-login']")).click();
			driver.findElement(By.xpath("//input[@class='email']")).sendKeys(username);
			driver.findElement(By.xpath("//input[@class='password']")).sendKeys(password);
			driver.findElement(By.xpath("//input[@class='button-1 login-button']")).click();
			Thread.sleep(3000);
			driver.close();
		
	}
	  
}

