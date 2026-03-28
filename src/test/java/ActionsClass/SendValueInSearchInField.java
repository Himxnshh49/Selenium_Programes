package ActionsClass;

import java.awt.RenderingHints.Key;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class SendValueInSearchInField {
 public static void main(String[] args) throws InterruptedException {
	 WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(1000);
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(1000);
		Actions act = new Actions(driver);
		WebElement serEle = driver.findElement(By.xpath("//input[@id='small-searchterms']"));
		System.out.println(serEle.getRect());
		String str = "Himanshu";
		//act.keyDown(Keys.F4).perform();
		act.sendKeys(serEle,str).perform();
		
}
}
