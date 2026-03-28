package Basic;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class JsExecutor {
 public static void main(String[] args) {
	
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.get("https://demowebshop.tricentis.com/");
	//WebDriverWait wt  = new WebDriverWait(driver,Duration.ofSeconds(10));
	//wt.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[text()='Simple Computer']")));
	
	
	JavascriptExecutor js = (JavascriptExecutor)driver;
	String scp = "return document.title;";	
	String str =(String)js.executeScript(scp);
	System.out.println(str);
	
	// driver.get("https://demowebshop.tricentis.com/");
	
	
	
	
}
}
