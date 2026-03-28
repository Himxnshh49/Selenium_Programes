package POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class POM_Logout_HRM {

	@FindBy(xpath = "//span[@class='oxd-userdropdown-tab']")
	private WebElement profileicon;

	@FindBy(xpath = "//a[@href=\"/web/index.php/auth/logout\"]")
	private WebElement logout;

	public POM_Logout_HRM(WebDriver driver) {
		PageFactory.initElements(driver, this);

	}

	public WebElement getProfileicon() {
		return profileicon;
	}

	public WebElement getLogout() {
		return logout;
	}

}
