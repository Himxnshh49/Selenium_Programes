package DataDerivenFramework;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.testng.annotations.Test;

public class ReadProperties {

	@Test
	public void properties() throws IOException {
		//create object of perperties
		Properties prop =  new Properties();
		//create object of inputstream  to read the file
		FileInputStream st = new FileInputStream("C:\\Users\\harsh\\eclipse-workspace\\com.crm.SeleniumE6\\src\\test\\resources\\confi.properties");
		//load the file
		prop.load(st);
		
		//read the data 
		
		String chrome  = prop.getProperty("browser");
		String url = prop.getProperty("url");
		String username  = prop.getProperty("username");
		String password = prop.getProperty("password");
		System.out.println(chrome);
		System.out.println(url);
		System.out.println(username);
		System.out.println(password);
				
				
				
		
	}
}
