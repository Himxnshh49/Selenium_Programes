package Assertions;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertNotEquals;
import static org.testng.Assert.assertNotNull;
import static org.testng.Assert.assertNull;
import static org.testng.Assert.assertTrue;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class HardAsserts {
	public static WebDriver driver = null;
  @Test
  public void main() {
	String exp = "https://demowebshop.tricentis.com/";
	
	assertNull(driver,"its dosent contain null");
	
    driver = new ChromeDriver();
    
    
    assertNotNull(driver,"it contain null");
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://demowebshop.tricentis.com/");
	String act = driver.getCurrentUrl();
	
	
	assertEquals(exp, act);
	System.out.println("yes done");
	
	
	//assertNotEquals(exp, act);
	//System.out.println("yes done dooo");
	
	 WebElement ele = driver.findElement(By.xpath("//input[@id='pollanswers-1']"));
	 ele.click();
	 
	 assertTrue(ele.isSelected(),"its button selected");
	 System.out.println("yoooooooooooooooooooo");
	 //assertFalse(ele.isSelected(),"its already seleccted");
     //	System.out.print("soryyyyyh");
	 
	 assertNotNull(driver.getTitle());
	 System.out.println("soooooooooooooooooooooooooooooooooooooo");
	 assertNull(driver.getTitle(),"evry page have url  so its not passs ");
	 
}
}
