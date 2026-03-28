package ActionsClass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ClickAndHold {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demo.automationtesting.in/Static.html");
		Thread.sleep(1000);
		Actions act  = new Actions(driver);
		 WebElement src = driver.findElement(By.xpath("//img[@id='angular']"));
	     WebElement targ = driver.findElement(By.xpath("//div[@class='dragged']"));
	     
	     act.clickAndHold(src).release(targ).perform();
	}

}
