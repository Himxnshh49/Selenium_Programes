package PopUp;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JsAleart {
 public static void main(String[] args) {
	
	WebDriver driver = new ChromeDriver();
 	driver.manage().window().maximize();
 	driver.get("https://the-internet.herokuapp.com/javascript_alerts");
 	driver.findElement(By.xpath("//button[@onclick='jsAlert()']")).click();
 	Alert alt = driver.switchTo().alert();
 	System.out.println(alt.getText());
 	alt.accept();
 }
}
