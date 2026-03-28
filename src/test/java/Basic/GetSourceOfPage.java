package Basic;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetSourceOfPage {
	public static void main(String[] args)throws Exception {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

		driver.navigate().to("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		String dem = driver.getPageSource();
		//System.out.print(dem);
		String str = driver.getCurrentUrl();
		// System.out.print(str);
		
		String str3 = driver.getTitle();
		System.out.println(str3);
	
		
		driver.findElement(By.name("username")).sendKeys("Admin");
		driver.findElement(By.name("password")).sendKeys("admin123");
		Thread.sleep(100);
		driver.findElement(By.xpath("//button[(@type=\"submit\")]")).click();
		
	}
}
