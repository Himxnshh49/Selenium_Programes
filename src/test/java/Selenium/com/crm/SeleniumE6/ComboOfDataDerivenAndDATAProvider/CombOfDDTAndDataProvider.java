package Selenium.com.crm.SeleniumE6.ComboOfDataDerivenAndDATAProvider;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Iterator;

import org.apache.poi.sl.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class CombOfDDTAndDataProvider {
   
	
	 
	@DataProvider(name = "sender")
	public  Object[][] sender() throws Exception {
		FileInputStream fis = new FileInputStream("C:\\Users\\harsh\\Desktop\\ExcelRead.xlsx");
		 Workbook wb = WorkbookFactory.create(fis);
		org.apache.poi.ss.usermodel.Sheet sh =wb.getSheet("Sheet1");
		
		int row = sh.getPhysicalNumberOfRows();
		int col = sh.getRow(0).getPhysicalNumberOfCells();
		
		Object [][] obj = new Object[row][col];
		
          for (int i = 0; i < row; i++) {
			for (int j = 0; j < col; j++) {
				obj[i][j] = sh.getRow(i).getCell(j).toString();
			}
		}
		
		return obj;
	}
	
	@Test(dataProvider = "sender")
	public void RecciverMethod(Object username , Object pass) throws InterruptedException  {
		
		WebDriver driver = new  ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(14));
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.xpath("//a[@class='ico-login']")).click();
		//driver.findElement(By.xpath("//input[@class='email']")).sendKeys(username);
		//driver.findElement(By.xpath("//input[@class='password']")).sendKeys(pass);
		driver.findElement(By.xpath("//input[@class='button-1 login-button']")).click();
		Thread.sleep(3000);
		driver.close();
	}
}
