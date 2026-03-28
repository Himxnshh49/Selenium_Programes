package Selenium.com.crm.SeleniumE6;

import org.testng.annotations.Test;

public class PriorityClass {

	
	 @Test(groups = "Hello")
	 public void M1()
	 {
		 System.out.println("M1");
	 }
	 
	 @Test(priority = 9,groups = "Hello")
	 public void l2() {
		System.out.println("l2");
		}
	 
	 @Test  (priority=-9,groups = "Hello")
	 public void m3() {
		System.out.println("M3");
	}
}
