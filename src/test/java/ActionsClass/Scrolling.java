package ActionsClass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Scrolling {
 public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demo.automationtesting.in/Static.html");
		Thread.sleep(1000);
		Actions act  = new Actions(driver);
		
		
		act.scrollByAmount(0, 500).perform();
		Thread.sleep(1000);
		act.scrollByAmount(0, -1000).perform();
		Thread.sleep(1000);
		act.scrollByAmount(0, 0).perform();
		
		
		WebElement ele = driver.findElement(By.xpath("//a[text()='Automation Testing']"));	
		WebElement nxtMove = driver.findElement(By.xpath("//a[text()='Home']"));
		
		
				
		act.scrollToElement(ele).perform();
		Thread.sleep(2000);
		act.scrollToElement(nxtMove).perform();
		
}
}
