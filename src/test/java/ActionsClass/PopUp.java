package ActionsClass;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class PopUp {
 public static void main(String[] args) throws InterruptedException {
  WebDriver driver = new ChromeDriver();
  driver.manage().window().maximize();
  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
  driver.get("https://demowebshop.tricentis.com/"); 
  String parent = driver.getWindowHandle();
  Actions act  = new Actions(driver);
  act.keyDown(Keys.PAGE_DOWN).perform();
  Thread.sleep(1000);
  driver.findElement(By.xpath("//a[text()='Facebook']")).click();
  Set<String> childs = driver.getWindowHandles();
  System.out.println(childs); 
  for (String string : childs) {
		  if (!(string.equals(parent))) {
			  driver.switchTo().window(string); 
		}
   }
  driver.findElement(By.xpath("//input[@name='email']")).sendKeys("harsh@gmail.com");		

}
}
