package SelectClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectByVisibleTextM {
    public static void main(String[] args) {
		
    	WebDriver driver = new ChromeDriver();
    	driver.manage().window().maximize();
    	driver.get("https://practice.expandtesting.com/dropdown?utm_source=chatgpt.com");
    	WebElement drop =driver.findElement(By.id("country"));
	    Select sel = new Select(drop);
	    sel.selectByVisibleText("India");
	    
    }
}
