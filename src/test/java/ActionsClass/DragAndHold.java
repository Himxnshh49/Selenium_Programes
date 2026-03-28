package ActionsClass;

import java.time.Duration;
import java.util.List;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndHold {
	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		//Thread.sleep(1000);
		driver.get("https://demo.automationtesting.in/Static.html");

		Actions act = new Actions(driver);

		WebElement trg = driver.findElement(By.xpath("//div[@class='dragged']"));
		
		List<WebElement> source = driver.findElements(By.xpath("//img[@draggable='true']"));
		
		Random rnd = new Random();
		
		
		int ang = 0;
		int mango = 0;
		int sel = 0;
		
		for (int i = 0; i< 12;i++ ) {
			int num = rnd.nextInt(3);
			if (num==1) {
				ang++;
			}else if (num==2)
			{
				mango++;
			}
			else  sel++;
			
			act.dragAndDrop(source.get(num), trg).perform();
	
		}
		System.out.println("Angular : "+ang+" Mango : "+mango+" selenium : "+sel);
		
		
	}
}