package IFrame;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Iframe {
public static void main(String[] args) {
	
	WebDriver driver = new ChromeDriver();
	
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.get("https://demo.automationtesting.in/Frames.html");
	
	/*
	 * driver.switchTo().frame("singleframe");
	 * driver.findElement(By.xpath("//input[@type=\"text\"]")).sendKeys("Hi");
	 */
	driver.findElement(By.xpath("//a[@href=\"#Multiple\"]")).click();
	driver.switchTo().frame("SingleFrame");
	
	
	WebElement child = driver.findElement(By.xpath("\"//iframe[@src='MultipleFrames.html']\""));
	driver.switchTo().frame(child);
	
	
	driver.findElement(By.xpath("//input[@type='text']")).sendKeys("hii");
	//driver.switchTo().parentFrame();
	driver.switchTo().defaultContent();
}
}
