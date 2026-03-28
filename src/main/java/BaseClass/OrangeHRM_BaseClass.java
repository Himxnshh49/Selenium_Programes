package BaseClass;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import POM.POM_Login_HRM;
import POM.POM_Logout_HRM;

public class OrangeHRM_BaseClass {
	public static Properties pro = new Properties();
	public static WebDriver driver = null;

	
	@BeforeClass
	public void precondition() throws IOException {

		FileInputStream fis = new FileInputStream("C:\\Users\\harsh\\eclipse-workspace\\com.crm.SeleniumE6\\src\\test\\resources\\Credential.properties");
		pro.load(fis);
		String browser = pro.getProperty("browser");
		String url = pro.getProperty("url");

		if (browser.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		} else if (browser.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();
		} else if (browser.equalsIgnoreCase("safari")) {
			driver = new SafariDriver();
		} else if (browser.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
		} else
			driver = new ChromeDriver();

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(url);
	}

	
	@BeforeMethod 
	public void login() {

		String user = pro.getProperty("username");
		String pass = pro.getProperty("password");

		POM_Login_HRM obj = new POM_Login_HRM(driver);
		obj.getUsername().sendKeys(user);
		obj.getPassword().sendKeys(pass);
		obj.getLogin().click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	}

	
	@AfterMethod
	public void LogOut() {
		POM_Logout_HRM obj = new POM_Logout_HRM(driver);
		obj.getProfileicon().click();
		obj.getLogout().click();

	}


	@AfterClass
	public void postCondition() {
		driver.quit();
	}
}
