package Selenium.com.crm.SeleniumE6;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;


 class TestAnnotation {

	@BeforeSuite
	public void setupSuit()
	{
		System.out.println("for db connection and other configuration");
	}
	@BeforeClass
	public void beforeClss()
	{ 
		System.out.println("writing code for launching browser");		
	}
		
	@Test
	public void pakistan(int a) {
		System.out.println("pakistan");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://en.wikipedia.org/wiki/Pakistan");
		driver.quit();
	}	

    @Test
    @Parameters({"b","c"})
	public void pakistan(int b,int c) {
		System.out.println("india");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.india.gov.in/");
		driver.quit();
	}
	@Test
	public void newZealand() {
		System.out.println("newZealand");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.newzealand.com/");
		driver.quit();
	}
	
	@AfterClass
	public void closeing() {
		System.out.println("close browser");
	}
	@AfterSuite
	public void closeSuite()
	{
		System.out.println("close db connection and flush record");
	}
	
	
	
	 public static void main(String[] args) {
			
		 System.out.println("hello");
		 TestAnnotation obj = new TestAnnotation();
		 obj.pakistan(12);
		 obj.pakistan(11,12);
		 
	}

}
