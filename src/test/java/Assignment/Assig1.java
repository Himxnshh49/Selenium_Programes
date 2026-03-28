package Assignment;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;import org.openqa.selenium.devtools.v140.audits.model.GenericIssueErrorType;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Assig1 {
	@Test
	public void main() {
		SoftAssert ass =new SoftAssert();
		WebDriver driver = new ChromeDriver();
		String exp = "https://demowebshop.tricentis.com/";
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	    driver.get("https://demowebshop.tricentis.com/");
	    driver.findElement(By.xpath("//a[@class='ico-login']")).click();
	    driver.findElement(By.xpath("//input[@class='email']")).sendKeys("harshganorkar@gmail.com");
	    driver.findElement(By.xpath("//input[@id='Password']")).sendKeys("himanshu");
	    driver.findElement(By.xpath("//input[@class='button-1 login-button']")).click();
	    WebElement ele = driver.findElement(By.xpath("//input[@id='pollanswers-1']"));
	    ele.click();
	    ass.assertTrue(ele.isSelected());
	   
	    WebElement ele2 = driver.findElement(By.xpath("//input[@id='pollanswers-2']"));
	    ele2.click();
	    ass.assertTrue(ele2.isSelected());
	    
	    WebElement ele3 = driver.findElement(By.xpath("//input[@id='pollanswers-3']"));
	    ele3.click();
	    ass.assertTrue(ele3.isSelected());
	    
	    WebElement ele4 = driver.findElement(By.xpath("//input[@id='pollanswers-4']"));
	    ele4.click();
	    ass.assertTrue(ele4.isSelected());
	    
	    ass.assertAll();
	    
	    driver.findElement(By.xpath("//a[@class='ico-logout']")).click();
	    driver.close();
	    
	    
	    
	    
	}
}
