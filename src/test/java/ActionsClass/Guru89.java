package ActionsClass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Guru89 {
 public static void main(String[] args) throws InterruptedException {
 ChromeDriver driver = new ChromeDriver();
	 
	 driver.manage().window().maximize();
	 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	 Thread.sleep(1000);
	 driver.get("https://demo.guru99.com/test/simple_context_menu.html");
	 Actions act = new Actions(driver);
	 WebElement clickMe = driver.findElement(By.xpath("//span[text()='right click me']"));
	 WebElement copy = driver.findElement(By.xpath("//span[text()='Copy']"));
	 act.contextClick(clickMe).click(copy).perform();
	 
}
}
