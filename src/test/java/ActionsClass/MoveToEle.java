package ActionsClass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MoveToEle {
public static void main(String[] args) throws InterruptedException {
	 ChromeDriver driver = new ChromeDriver();
	 
	 driver.manage().window().maximize();
	 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	 Thread.sleep(1000);
	 driver.get("https://www.myntra.com/");
	 Actions act = new Actions(driver);
	 
	 WebElement genz = driver.findElement(By.xpath("//a[@data-index='5']"));
		/* act.moveToElement(genz).perform(); */
	 
	 WebElement swtShirt = driver.findElement(By.xpath("//a[contains(text(),'Sweaters Under ₹899')]"));
		/* act.click(swtShirt).perform(); */
	 
	 
	 act.moveToElement(genz).click(swtShirt).perform();
}
}
