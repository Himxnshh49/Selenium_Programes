package Assertions;

import static org.testng.Assert.assertEquals;

import org.testng.annotations.Test;

public class AssertionMethod {

	
	@Test
	public static void main(String[] args) {
		String exp_data = "Himan";
		String act_data = "Himan";
		
		assertEquals(exp_data, act_data,"TestCase Fail");
		System.out.println("TestCase pass");
		
		assertEquals(true, true);
	}
	
}
