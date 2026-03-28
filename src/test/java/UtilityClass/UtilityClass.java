 package UtilityClass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class UtilityClass {
	public static ChromeDriver driver = null;

	public static void preCondition() throws InterruptedException
	{
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com");
		Thread.sleep(1000);		
	}
	public static void login() throws InterruptedException
	{
		driver.findElement(By.xpath("//a[@class='ico-login']")).click();
		driver.findElement(By.xpath("//input[@id='Email']")).sendKeys("harshganorkar@gmail.com");
		driver.findElement(By.xpath("//input[@id='Password']")).sendKeys("himanshu");
		driver.findElement(By.xpath("//input[@value='Log in']")).click();
		Thread.sleep(1000);
		
	}
	public static void logout()
	{
		driver.findElement(By.xpath("//a[@class='ico-logout']")).click();
	}
	public static void postCondition() throws InterruptedException
	{
		Thread.sleep(1000);
		driver.quit();
	}
}
