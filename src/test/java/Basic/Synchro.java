package Basic;
import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Synchro {
  public static void main(String[] args) {
	
	  WebDriver driver = new ChromeDriver();
	  driver.manage().window().maximize();
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	  driver.get("https://demowebshop.tricentis.com/");
	  WebDriverWait wt = new WebDriverWait(driver, Duration.ofSeconds(10));                                                                                                                          			  
	  wt.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[text()='Simple Computer']")));
	  System.out.println("Done");
	  
}
}
