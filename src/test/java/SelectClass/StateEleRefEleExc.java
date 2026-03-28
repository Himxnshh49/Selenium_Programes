package SelectClass;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class StateEleRefEleExc {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//a[@href='/digital-downloads']")).click();
		Thread.sleep(1000);
		WebElement webele = driver.findElement(By.name("name=\"products-orderby\""));
		Select sel = new Select(webele);
		List<WebElement> opt = sel.getOptions();
		int i = 0;
		for (WebElement webElement : opt) {
			WebElement webele1 = driver.findElement(By.xpath("name=\"products-orderby\""));
			Select sel1 = new Select(webele1);
			sel1.selectByIndex(i++);
			Thread.sleep(1000);
		}

	}
}
