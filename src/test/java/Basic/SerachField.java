package Basic;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SerachField {

	public static void main(String[] args) throws Exception {
		 WebDriver driver = new ChromeDriver();
		 driver.manage().window().maximize();
		 
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		 driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		 Thread.sleep(1000);
		 driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin");
		 driver.findElement(By.xpath("//input[@name='password']")).sendKeys("admin123");
		 driver.findElement(By.xpath("//button[@type='submit']")).click();
		 driver.findElement(By.xpath("//input[@placeholder='Search']")).sendKeys("Admin");
		 WebElement webele = driver.findElement(By.xpath("//a[@class='oxd-main-menu-item']"));	 
		 if (webele.isDisplayed()) {
			throw new Exception("Its Displayed");
		}else {
			System.out.println("it was not displayed");	 
		}
		 		 
		 Thread.sleep(1000);
		 driver.findElement(By.xpath("//p[@class='oxd-userdropdown-name']")).click();
		 driver.findElement(By.xpath("//a[@class='oxd-userdropdown-link']")).click();
		 driver.close();

	}

}
