package Basic;
import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;  

public class TakingScreenShots {

    public static void main(String[] args) throws Exception {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://demowebshop.tricentis.com/");
        
        
        WebElement ele =driver.findElement(By.xpath("//img[@alt='Tricentis Demo Web Shop']"));
        //TakesScreenshot ts = (TakesScreenshot) driver;
        File type = ele.getScreenshotAs(OutputType.FILE);
        File desti = new File("fileSS.png");

        FileHandler.copy(type, desti);
         System.out.println("Done");
        driver.quit();
    }
}