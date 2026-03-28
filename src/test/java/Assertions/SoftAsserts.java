package Assertions;

import java.time.Duration;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAsserts {
	public static WebDriver driver = null;
	@Test
	public void main() {
		SoftAssert ass =new SoftAssert();
		ass.assertNull(driver);
		driver = new ChromeDriver();
		ass.assertNotNull(driver);
		String exp = "https://demowebshop.tricentis.com/";
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	    driver.get("https://demowebshop.tricentis.com/");
	    @Nullable
		String act = driver.getTitle();
		ass.assertEquals(exp, act,"its not equals");
		
		ass.assertNotEquals(exp, act,"its equals");
		
		ass.assertTrue(true);
		ass.assertFalse(false);
		
		
		ass.assertAll();
		
		
		
	}
}
