package ActionsClass;

import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class WithoutUsingWebElement {
 public static void main(String[] args) throws InterruptedException {
	
	 WebDriver driver = new ChromeDriver();
	 driver.manage().window().maximize();
	 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	 driver.get("https://demowebshop.tricentis.com/");
	 Thread.sleep(1000);
	 Actions act  = new Actions(driver);;
	 for(int i = 1;i<=6;i++)
	 {
		 act.keyDown(Keys.TAB);
		 Thread.sleep(1000);
	 }
	 act.sendKeys("Hello i want to fuck you hard !!!").perform();
	 
	 	
}
}
