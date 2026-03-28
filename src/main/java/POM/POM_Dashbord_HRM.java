package POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class POM_Dashbord_HRM {
	//pageTitle
	@FindBy(xpath = "//h6[text()='Dashboard']")
	private WebElement dashboardTitle;
	
	
	//profile icon
	@FindBy(css="i.oxd-userdropdown-icon")
	private WebElement profile;
	
	//profile icon list dropDown function 
	@FindBy(xpath="//a[text()='About']")
	private WebElement about;
	@FindBy(xpath="//a[text()='Support']")
	private WebElement support;
	@FindBy(xpath="//a[text()='Change Password']")
	private WebElement changePassword ;
	@FindBy(xpath="//a[text()='Logout']")
	private WebElement logout;
	
	//upgrade button 
	@FindBy(xpath="//button[contains(@class,'orangehrm-upgrade-button')]")
	private WebElement upgrade;

	
	//left side list all content 
	@FindBy(css="div[class='oxd-main-menu-search']")
	private WebElement search;
	
	@FindBy(css="a[href='/web/index.php/admin/viewAdminModule']")
	private WebElement admin;
	
	@FindBy(css="a[href='/web/index.php/pim/viewPimModule']")
	private WebElement pim;
	
	@FindBy(css="a[href='/web/index.php/leave/viewLeaveModule']")
	private WebElement leave;
	
	@FindBy(css="a[href='/web/index.php/time/viewTimeModule']")
	private WebElement time;
	
	@FindBy(css="a[href='/web/index.php/recruitment/viewRecruitmentModule']")
	private WebElement recruitment ;
	
	@FindBy(css="a[href='/web/index.php/pim/viewMyDetails']")
	private WebElement myInfo;
	
	@FindBy(css="a[href='/web/index.php/performance/viewPerformanceModule']")
	private WebElement performance ;
	
	@FindBy(css="a[href='/web/index.php/dashboard/index']")
	private WebElement dashboard ;
	
	@FindBy(css="a[href='/web/index.php/directory/viewDirectory']")
	private WebElement directory ;
	
	@FindBy(css="a[href='/web/index.php/maintenance/viewMaintenanceModule']")
	private WebElement maintenance ;
	
	@FindBy(css="a[href='/web/index.php/claim/viewClaimModule']")
	private WebElement claim ;
	
	@FindBy(css="a[href='/web/index.php/buzz/viewBuzz']")
	private WebElement buzz ;
	
	
	public POM_Dashbord_HRM(WebDriver driver)
	{
		PageFactory.initElements(driver, this);		
	}


	
	public String getPageTitle(WebDriver driver) {
	    return driver.getTitle();
	}
	
	public WebElement getProfile() {
		return profile;
	}


	public WebElement getAbout() {
		return about;
	}


	public WebElement getSupport() {
		return support;
	}


	public WebElement getChangePassword() {
		return changePassword;
	}


	public WebElement getLogout() {
		return logout;
	}


	public WebElement getUpgrade() {
		return upgrade;
	}


	public WebElement getSearch() {
		return search;
	}


	public WebElement getAdmin() {
		return admin;
	}


	public WebElement getPim() {
		return pim;
	}


	public WebElement getLeave() {
		return leave;
	}


	public WebElement getTime() {
		return time;
	}


	public WebElement getRecruitment() {
		return recruitment;
	}


	public WebElement getMyInfo() {
		return myInfo;
	}


	public WebElement getPerformance() {
		return performance;
	}


	public WebElement getDashbord() {
		return dashboard;
	}


	public WebElement getDirectory() {
		return directory;
	}


	public WebElement getMaintenance() {
		return maintenance;
	}


	public WebElement getClaim() {
		return claim;
	}


	public WebElement getBuzz() {
		return buzz;
	}
	
	
	
	
	
}
