package POM;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class PomLogin {

	@Test
	public void main2() {
		
		WebDriver driver  = new ChromeDriver();
		driver.manage().window().maximize();
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		 driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		 Login log  = new Login(driver);
		 log.getUsername().sendKeys("Admin");
		 log.getPassword().sendKeys("admin123");
		 log.getLogin().click();	 
		 
	}
}
