package Assignment;


import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import BaseClass.BaseClass1;

public class Assig3 extends BaseClass1 {

	@Test
	public void testScript() throws InterruptedException {
		
		precondition();
		login();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[text()='$25 Virtual Gift Card']")).click();
		String str = "$25 Virtual Gift Card";
		driver.findElement(By.xpath("//input[@id='giftcard_2_RecipientName']")).sendKeys("Himanshu");
		driver.findElement(By.xpath("//input[@id='giftcard_2_RecipientEmail']")).sendKeys("harsh.ganorkar@gmail.com");
		driver.findElement(By.xpath("//input[@class='button-1 add-to-cart-button']")).click();
		driver.findElement(By.xpath("//span[text()='Shopping cart']")).click();
		
		List<WebElement> list = driver.findElements(By.xpath("td[class='product']"));
		for (WebElement webElement : list) {
			if (str.equals(webElement)) {
				driver.findElement(By.cssSelector("input[value='6446615']")).click();
				break;
				
				}
		}
		Thread.sleep(1000);
		
		driver.findElement(By.cssSelector("input[name='updatecart']")).click();	
		Thread.sleep(2000);
		LogOut();
		postCondition();
		
		
		
		
	}
	
}
