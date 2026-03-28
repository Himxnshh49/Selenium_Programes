package BaseClss;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import BaseClass.BaseClass1;

public class DwsLogin extends BaseClass1{

	@Test
	public void tc_001() {
		driver.findElement(By.xpath("//a[contains(text(),'Digital downloads')]")).click();
	}
}
