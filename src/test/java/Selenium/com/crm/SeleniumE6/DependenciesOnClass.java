package Selenium.com.crm.SeleniumE6;

import org.testng.annotations.Test;

public class DependenciesOnClass {
 
	@Test(enabled =true,priority=1,timeOut = 1000,groups = "Hi")
	public void login() {
		System.out.println("Login Succesful");
	}
	@Test(enabled=true,priority =2,dependsOnMethods ="login",timeOut=5,groups = "Hello")
	public void dashbordPageShow() {
		System.out.println("DashbordPageEnable");
	}
	@Test(enabled=true,priority=3,dependsOnMethods="dashbordPageShow",groups = "Hi")
	public void editProfile()
	{
		System.out.println("Edit Profile");
	}
	@Test(enabled=true,priority=4,dependsOnMethods={"login","dashbordPageShow"},groups = "Hi")
	public void logOut() {
		System.out.println("LogOut");
	}
}
