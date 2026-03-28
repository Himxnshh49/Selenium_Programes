package Basic;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Authentication {
 public static void main(String[] args) {
	
	 WebDriver driver = new ChromeDriver();
	 driver.manage().window().maximize();
	 driver.get("https://the-internet.herokuapp.com/basic_auth");
	/*   Set<String> set = driver.getWindowHandles();
	   
	  for (String string : set) {
		if () {
			
		}*/
	 driver.get("https://admin:admin@the-internet.herokuapp.com/basic_auth");
	 
	 
	 
	 
}
}
