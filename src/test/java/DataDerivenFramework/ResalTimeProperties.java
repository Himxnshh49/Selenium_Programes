
package DataDerivenFramework;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class ResalTimeProperties {

	@Test
	public void login() throws IOException, InterruptedException {
		
		Properties prop = new Properties();
		FileInputStream fs = new FileInputStream("C:\\Users\\harsh\\eclipse-workspace\\com.crm.SeleniumE6\\src\\test\\resources\\confi.properties");
	    prop.load(fs);
		String browser  = prop.getProperty("browser");
		String url = prop.getProperty("url");
		String username  = prop.getProperty("username");
		String password = prop.getProperty("password");
		WebDriver driver = null;	
		if(browser.equalsIgnoreCase("chrome"))     
			  driver = new ChromeDriver();
			else if(browser.equalsIgnoreCase("edge"))
				driver= new EdgeDriver();
			else if(browser.equalsIgnoreCase("Firefox"))
				driver= new FirefoxDriver();
			else driver = new ChromeDriver();
			
			  driver.manage().window().maximize();
			  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
			  driver.get(url); 
				driver.findElement(By.xpath("//a[@class='ico-login']")).click();
				driver.findElement(By.xpath("//input[@class='email']")).sendKeys(username);
				driver.findElement(By.xpath("//input[@class='password']")).sendKeys(password);
				driver.findElement(By.xpath("//input[@class='button-1 login-button']")).click();
			
			  Thread.sleep(1900);
			  driver.quit();
				
	    
	    
	}
}
