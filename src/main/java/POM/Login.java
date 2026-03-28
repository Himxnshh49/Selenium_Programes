package POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Login {
  
	@FindBy(name = "username")
	public WebElement username;
	@FindBy(css = "input[type='password']")
	public WebElement password;
	@FindBy(xpath = "//button[@type='submit']")
	public WebElement login;
	
	public Login(WebDriver driver)
	{
		PageFactory.initElements(driver,this);	
	}

	public WebElement getUsername() {
		return username;
	}

	public WebElement getPassword() {
		return password;
	}

	public WebElement getLogin() {
		return login;
	}


	
}
