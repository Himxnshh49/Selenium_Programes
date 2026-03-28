/*
 * package ActionsClass; import org.openqa.selenium.manager.SeleniumManager;
 * import java.io.File; import java.io.IOException; import java.sql.Driver;
 * import java.time.Duration; import java.time.LocalDateTime;
 * 
 * import org.openqa.selenium.By; import org.openqa.selenium.OutputType; import
 * org.openqa.selenium.WebDriver; import
 * org.openqa.selenium.chrome.ChromeDriver; import
 * org.openqa.selenium.io.FileHandler;
 * 
 * 
 * public class TwitterPost { String local =
 * LocalDateTime.now().toString().replace(':', '-'); String logo =
 * "logo"+local+".png"; String profile = "profile"+local+".png";
 * 
 * WebDriver driver = new ChromeDriver(); dri
 * 
 * 
 * 
 * 
 * 
 * 
 * 
 * //WebDriver d = new ChromeDriver();
 * 
 * driver.get("https://x.com/TeamMessi"); File fromLogo=
 * driver.findElement(By.xpath(
 * "//div[@data-testid='UserAvatar-Container-TeamMessi']")).getScreenshotAs(
 * OutputType.FILE); File toLogo = new
 * File("C:\\Users\\Java_Selenium\\com.crm.SeleniumE5\\src\\ss\\"+logo);
 * FileHandler.copy(fromLogo, toLogo); File fromProfile =
 * driver.findElement(By.xpath("(//div[@class='css-175oi2r']/a)[3]")).
 * getScreenshotAs(OutputType.FILE); File toProfile = new
 * File("C:\\Users\\Java_Selenium\\com.crm.SeleniumE5\\src\\ss\\"+profile);
 * FileHandler.copy(fromProfile, toProfile); driver.close();
 * 
 * 
 * }
 */