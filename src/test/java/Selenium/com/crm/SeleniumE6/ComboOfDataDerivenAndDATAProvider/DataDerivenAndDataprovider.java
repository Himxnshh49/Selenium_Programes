package Selenium.com.crm.SeleniumE6.ComboOfDataDerivenAndDATAProvider;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataDerivenAndDataprovider {


	@DataProvider(name = "Sender")
	public  Object[][] Sender() throws EncryptedDocumentException, IOException {
       FileInputStream fis = new FileInputStream("C:\\Users\\harsh\\Desktop\\ExcelRead.xlsx");
	   Workbook wb = WorkbookFactory.create(fis);
	   Sheet sh =wb.getSheet("Sheet1");  
	   Object [][]obj = new Object[3][2];
		obj[0][0] = sh.getRow(0).getCell(0).toString();
		obj[0][1] = sh.getRow(0).getCell(1).toString();
		obj[1][0] = sh.getRow(1).getCell(0).toString();
		obj[1][1] = sh.getRow(1).getCell(1).toString();
		obj[2][0] = sh.getRow(2).getCell(0).toString();
		obj[2][1] = sh.getRow(2).getCell(1).toString();   
       return obj;     
	}
	@Test(dataProvider = "Sender")
	public void setter(String un,String pass) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.xpath("//a[@class='ico-login']")).click();
		driver.findElement(By.xpath("//input[@class='email']")).sendKeys(un);
		driver.findElement(By.xpath("//input[@class='password']")).sendKeys(pass);
		driver.findElement(By.xpath("//input[@class='button-1 login-button']")).click();
		Thread.sleep(3000);
		driver.close();
	}
}
