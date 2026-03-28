package Selenium.com.crm.SeleniumE6;

import org.testng.annotations.Test;

public class EnableClass {
  
	@Test(enabled = true,priority=1,groups = "Hi")
	public void name() {
		System.out.println("Exeucute1 ");
	}
	@Test(enabled = true,priority=0,groups = "Hello")
	public void name1() {
		System.out.println("Execute2 ");
	}
}
