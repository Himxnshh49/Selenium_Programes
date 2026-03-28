package Assignment;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class assg2 {

	public static void main(String[] args) throws InterruptedException {
		SoftAssert ass = new SoftAssert();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.navigate().to("https://demowebshop.tricentis.com/");
		driver.findElement(By.xpath("//a[@class='ico-login']")).click();
		driver.findElement(By.xpath("//input[@class='email']")).sendKeys("harshganorkar@gmail.com");
		driver.findElement(By.xpath("//input[@id='Password']")).sendKeys("himanshu");
		driver.findElement(By.xpath("//input[@class='button-1 login-button']")).click();

		WebDriverWait wt = new WebDriverWait(driver, Duration.ofSeconds(15));

		WebElement elel2 = wt.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("Digital downloads")));
		elel2.click();

		List<WebElement> ele = driver
				.findElements(By.xpath("//input[@class='button-2 product-box-add-to-cart-button']"));

		for (WebElement webElement : ele) {
			webElement.click();
		}
		
		Thread.sleep(1000);
		
	//	driver.findElement(By.xpath("//span[text()='Shopping cart']")).click();
		
		List<WebElement> web =driver.findElements(By.xpath("//span[@class='price actual-price']"));
		double maxPrice  = 0 ;
		String maxProductName = "";
		
		for (WebElement product : web) {
			String priceText = product.findElement(By.xpath(".//span[@class='price actual-price']"))
                    .getText().replace("$", "").trim();
			double price = Double.parseDouble(priceText);
			  if (price > maxPrice) {
			        maxPrice = price;
			        maxProductName = product.findElement(By.xpath(".//h2[@class='product-title']/a"))
			                                .getText();
			    }
			
		}
		driver.findElement(By.xpath("//span[text()='Shopping cart']")).click();
		List<WebElement> cartItems = driver.findElements(By.xpath("//tr[@class='cart-item-row']"));

		for (WebElement item : cartItems) {

		    String name = item.findElement(By.xpath(".//a[@class='product-name']")).getText();

		    if (name.equals(maxProductName)) {
		        item.findElement(By.name("removefromcart")).click();
		        break;
		    }
		}
		driver.findElement(By.name("updatecart")).click();
		boolean isPresent = driver.findElements(By.xpath("//a[text()='" + maxProductName + "']")).size() > 0;

		ass.assertFalse(isPresent, "Product still present in cart");
		
		ass.assertAll();
		driver.findElement(By.xpath("//a[@class='ico-logout']")).click();
		driver.close();

	}
}
