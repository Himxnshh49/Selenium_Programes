package Listerners;

import static org.testng.Assert.fail;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import BaseClass.BaseClass1;

@Listeners(Listeneners.TakeScreenShortListners.class)
public class RealTimeGetScreenShot extends BaseClass1  {
	
	@Test(priority = 0)
	public void name() {
		System.out.println("uuuuuuuuuuuu");
		fail();
	}
	@Test(priority = 2)
	public void name2() {
		System.out.println("uuuuuuuuuuuuuuu");
	}
	@Test(priority = 3 , dependsOnMethods = "name")
	public void name3() {
		System.out.println("uuuuuuuuuuuuuuu");
	}

}
