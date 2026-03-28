package Assertions;

import static org.testng.Assert.assertNotEquals;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.slf4j.helpers.Reporter;

import BaseClass.BaseClass1;

public class ByUsingCondition {

	public static void main(String[] args) throws InterruptedException {
		BaseClass1 obj = new BaseClass1();
		
		String exp_LandingPage = "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		String act_landingPage = driver.getCurrentUrl();
		if (exp_LandingPage.equals(act_landingPage)) {
			System.out.println("I am login it");
			obj.login();

			
		}else {
			assertNotEquals(exp_LandingPage, act_landingPage,"Login Unseccsfull");
			//Reporter.Log("Login is Succesful",true);			
			System.out.println("I am not login succesfully");
			driver.close();
		}
	}

}
