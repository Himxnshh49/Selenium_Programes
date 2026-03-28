package ActionsClass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

//WAS FOR REGSTER MODULE 
/*OPEN THE BROWSER 
MAXIMIZE THE BROWSER
ENTER INTO  DWS PAGE
CLICK  THE REGISTER LINK
FILL ALL THE DETAIL REGISTER FROM
CLICK REGISTER BUTTON
CONDITON DONT  USED WEBELE AND WEBELE METHOD
2.
WASF login 
open the browser  and maximize 
Enter into DWS site click login link
fill all the detail after fill close browser 
 condition register data should be login
*/
public class Task1 {
	static int i = ((int) Math.random() * 9);
	static String email = "harsh.ganorkar" + i + "@gmail.com";

public static void main(String[] args) throws InterruptedException {
	 WebDriver driver = new ChromeDriver();
	 driver.manage().window().maximize();
	 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	 driver.get("https://demowebshop.tricentis.com/");
	 Thread.sleep(1000);
	 Actions act  = new Actions(driver);
	 
	for(int i = 1 ;i<=2;i++) {
		 act.keyDown(Keys.TAB).perform();
		 }
	act.keyDown(Keys.ENTER).perform();
	 
	for(int i =0;i<25 ;i++)
	{
		 act.keyDown(Keys.TAB).perform();
	}
	act.keyDown(Keys.ENTER).perform();
	 act.keyDown(Keys.TAB).perform();
	 act.sendKeys("Himanshu").perform();
	 Thread.sleep(1000);
	 act.keyDown(Keys.TAB).perform();
	 act.sendKeys("Ganorkar").perform();
	 Thread.sleep(1000);
	 act.keyDown(Keys.TAB).perform();
	 act.sendKeys(email).perform();
	 Thread.sleep(1000);
	 act.keyDown(Keys.TAB).perform();	 
	 int j = 123;
	 String pass = email+j++;
	 WebElement pa = driver.findElement(By.xpath("//input[@id='Password']")); 
	 act.moveToElement(pa).sendKeys(pass).perform();
	 Thread.sleep(1000); 
	 act.keyDown(Keys.TAB).perform();
	 act.sendKeys(pass).perform(); 
	 WebElement sub = driver.findElement(By.xpath("//input[@id='register-button']"));
	 act.moveToElement(sub).click().perform();
	 
	 
	 
	 
	
	 
	 
}
}
