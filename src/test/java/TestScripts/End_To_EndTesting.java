package TestScripts;

import java.awt.Desktop.Action;
import java.io.IOException;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTR;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import BaseClass.OrangeHRM_BaseClass;
import POM.POM_Admin_HRM;

public class End_To_EndTesting extends OrangeHRM_BaseClass {

	@SuppressWarnings("unused")
	@Test
	public void name() throws IOException, InterruptedException {
		precondition();
		login();
		POM_Admin_HRM obj = new POM_Admin_HRM(driver);
		obj.getAdmin().click();
		obj.getAdduserDropdown().click();	
		driver.findElement(By.xpath("//label[text()='User Role']/following::div[1]")).click();
		Actions act = new Actions(driver);
		Thread.sleep(2000);
				act.keyDown(Keys.ARROW_DOWN).perform();
				act.keyDown(Keys.ENTER).perform();
				String str = obj.getUserProfileName().getText();
				act.keyDown(Keys.TAB).sendKeys(str).perform();
				Thread.sleep(2000);
				act.keyDown(Keys.TAB).perform();
				act.keyDown(Keys.ARROW_DOWN).perform();
				act.keyDown(Keys.ENTER).perform();
				
				act.keyDown(Keys.TAB).sendKeys(str);
				act.keyDown(Keys.TAB).sendKeys("Himxnshh49").perform();
				act.keyDown(Keys.TAB).sendKeys("Himxnshh49").perform();
				Thread.sleep(2000);
				driver.findElement(By.xpath("//button[text()=' Save ']")).click();
				Thread.sleep(2000);
				
				SoftAssert asct = new SoftAssert();
				List<WebElement> list = driver.findElements(By.xpath("//div[@class='orangehrm-container']"));
				for (WebElement webElement : list) {
					asct.assertEquals(list, str,"it is not present username ... soo may be something went wrong ");
				}
				LogOut();
				postCondition();		
				
	}
		
		
		

		
		
		
		
		
	}

	
