package DataProviderAnotation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderAno {

	@DataProvider(name = "dwsLogin")
	public Object[][] getter() {	
		Object [][]obj = {{"admin1@gmail.com","admin@1"},{"admin2@gmail.com","admin@2"},{"admin3@gmail.com","admin@3"}};
		return obj;
	}
	
	@Test(dataProvider = "dwsLogin")
	public void setter(String un,String pass) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.xpath("//a[@class='ico-login']")).click();
		driver.findElement(By.xpath("//input[@class='email']")).sendKeys(un);
		driver.findElement(By.xpath("//input[@class='password']")).sendKeys(pass);
		driver.findElement(By.xpath("//input[@class='button-1 login-button']")).click();
		Thread.sleep(3000);
		driver.close();
		
		
	}
}
