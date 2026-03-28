package Basic;
import java.awt.List;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locators {
 public static void main(String[] args) {
	
	 WebDriver driver = new ChromeDriver();
	 driver.manage().window().maximize();
	 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	 driver.get("https://www.myntra.com/");
	 WebElement list = driver.findElement(By.tagName("div"));
	 System.out.println("tagName : "+list.getText());
	 
	 WebElement ele= driver.findElement(By.id("mountRoot"));
	 System.out.println("Id locatorss "+ele.getText());
	 
	 WebElement ele2=driver.findElement(By.name("twitter:app:country"));
	 System.out.println("Name locatorss "+ele2);
	 
	 
	 WebElement eleee=  driver.findElement(By.className("product-product"));
	 System.out.println(eleee);
	 
	 driver.close();
}
} 
