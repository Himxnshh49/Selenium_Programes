package Basic;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestCase3 {

	public static void main(String[] args) throws Exception {
		 WebDriver driver = new ChromeDriver();
		 driver.manage().window().maximize();
		 
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		 driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		 Thread.sleep(1000);
		 driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin");
		 driver.findElement(By.xpath("//input[@name='password']")).sendKeys("admin123");
		 driver.findElement(By.xpath("//button[@type='submit']")).click();
		 Thread.sleep(1000);
		 
		    Object str = driver.findElement(By.xpath("//span[text()='Leave']")).isDisplayed();
		// WebElement webele = driver.findElement(By.xpath("//a[text()='Apply']"));
		 
		 System.out.println(str);
		 
		/* if (webele.isDisplayed()) {
			System.out.println("Its Displayed");
			webele.click();
		}else {
			driver.close();
			System.out.println("it was not displayed");	 
		}
		 
		 Thread.sleep(1000);
		 driver.findElement(By.xpath("//p[@class='oxd-userdropdown-name']")).click();
		 driver.findElement(By.xpath("//a[@class='oxd-userdropdown-link']")).click();
		 driver.close();
		 */

	}

}
