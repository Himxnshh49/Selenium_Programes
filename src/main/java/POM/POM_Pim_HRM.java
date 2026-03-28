package POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class POM_Pim_HRM {

	@FindBy(css = "i.oxd-userdropdown-icon")
	private WebElement profile;

	// profile icon list dropDown function
	@FindBy(xpath = "//a[text()='About']")
	private WebElement about;
	@FindBy(xpath = "//a[text()='Support']")
	private WebElement support;
	@FindBy(xpath = "//a[text()='Change Password']")
	private WebElement changePassword;
	@FindBy(xpath = "//a[text()='Logout']")
	private WebElement logout;
	// upgrade button
	@FindBy(xpath = "//button[contains(@class,'orangehrm-upgrade-button')]")
	private WebElement upgrade;

	// top-menu
	@FindBy(xpath = "//span[normalize-space()='Configuration']")
	private WebElement configuration;
	@FindBy(xpath = "//a[contains(text(),'Employee List')]")
	private WebElement employeeList;
	@FindBy(xpath = "//a[contains(text(),'Add Employee')]")
	private WebElement addEmployee;
	@FindBy(xpath = "//a[contains(text(),'Reports')]")
	private WebElement reports;

	// list inside Configuration
	@FindBy(xpath = "//a[contains(text(),'Optional Fields')]")
	private WebElement optionalFields;
	@FindBy(xpath = "//a[contains(text(),'Custom Fields')]")
	private WebElement customFields;
	@FindBy(xpath = "//a[contains(text(),'Data Import')]")
	private WebElement dataImport;
	@FindBy(xpath = "//a[contains(text(),'Reporting Methods')]")
	private WebElement reportingMethods;
	@FindBy(xpath = "//a[contains(text(),'Termination Reasons')]")
	private WebElement terminationReasons;

	// EmpyeeList content
	@FindBy(xpath = "//label[text()='Employee Name']/following-sibling::div//input")
	private WebElement empNameInput;
	@FindBy(xpath = "//label[text()='Employee Id']/following-sibling::div//input")
	private WebElement employeeId;
	@FindBy(xpath = "//label[text()='Supervisor Name']/following-sibling::div//input")
	private WebElement supervisorName;
	@FindBy(xpath = "//label[text()='Employment Status']/following-sibling::div//div[contains(@class,'oxd-select-text-input')]")
	private WebElement employmentStatus;
	@FindBy(xpath = "//label[text()='Include']/following-sibling::div//div[contains(@class,'oxd-select-text-input')]")
	private WebElement include;
	@FindBy(xpath = "//label[text()='Job Title']/following-sibling::div//div[contains(@class,'oxd-select-text-input')]")
	private WebElement jobTitle;
	@FindBy(xpath = "//label[text()='Sub Unit']/following-sibling::div//div[contains(@class,'oxd-select-text-input')]")
	private WebElement subUnit;

	@FindBy(xpath = "(//button[normalize-space()='Reset'])[1]")
	private WebElement resetEmpListBtn;
	@FindBy(xpath = "(//button[normalize-space()='Search'])[1]")
	private WebElement searchBtn;
	@FindBy(xpath = "(//button[normalize-space()='Add'])[1]")
	private WebElement add;

	// inside Add Employee List
	@FindBy(xpath = "//input[@name='firstName']")
	private WebElement empFirstName;
	@FindBy(xpath = "//input[@name='middleName']")
	private WebElement middleName;
	@FindBy(xpath = "//input[@name='lastName']")
	private WebElement lastName;
	@FindBy(xpath = "//label[text()='Employee Id']/following-sibling::div//input")
	private WebElement empNewIdGen;
	@FindBy(xpath = "//span[@class='oxd-switch-input oxd-switch-input--active --label-right']")
	private WebElement createLoginDetailRedioBtn;
	@FindBy(xpath = "//i[@class='oxd-icon bi-plus']")
	private WebElement addImg;
	@FindBy(xpath = "//button[normalize-space()='Save']")
	private WebElement saveBtn;
	@FindBy(xpath = "//button[normalize-space()='Cancel']")
	private WebElement cancelBtn;

	// inside Report Section
	@FindBy(xpath = "//label[text()='Report Name']/following-sibling::div//input")
	private WebElement reportName;
	@FindBy(xpath = "(//button[normalize-space()='Reset'])[2]")
	private WebElement reportResetBtn;
	@FindBy(xpath = "(//button[normalize-space()='Search'])[2]")
	private WebElement searchEmpReport;
	@FindBy(xpath = "(//button[normalize-space()='Add'])[2]")
	private WebElement addEmpReports;

	// left side list all content
	@FindBy(css = "div[class='oxd-main-menu-search']")
	private WebElement search;

	@FindBy(css = "a[href='/web/index.php/admin/viewAdminModule']")
	private WebElement admin;

	@FindBy(css = "a[href='/web/index.php/pim/viewPimModule']")
	private WebElement pim;

	@FindBy(css = "a[href='/web/index.php/leave/viewLeaveModule']")
	private WebElement leave;

	@FindBy(css = "a[href='/web/index.php/time/viewTimeModule']")
	private WebElement time;

	@FindBy(css = "a[href='/web/index.php/recruitment/viewRecruitmentModule']")
	private WebElement recruitment;

	@FindBy(css = "a[href='/web/index.php/pim/viewMyDetails']")
	private WebElement myInfo;

	@FindBy(css = "a[href='/web/index.php/performance/viewPerformanceModule']")
	private WebElement performance;

	@FindBy(css = "a[href='/web/index.php/dashboard/index']")
	private WebElement dashboard;

	@FindBy(css = "a[href='/web/index.php/directory/viewDirectory']")
	private WebElement directory;

	@FindBy(css = "a[href='/web/index.php/maintenance/viewMaintenanceModule']")
	private WebElement maintenance;

	@FindBy(css = "a[href='/web/index.php/claim/viewClaimModule']")
	private WebElement claim;

	@FindBy(css = "a[href='/web/index.php/buzz/viewBuzz']")
	private WebElement buzz;

	public POM_Pim_HRM(WebDriver driver) {

		PageFactory.initElements(driver, this);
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

	public WebElement getConfiguration() {
		return configuration;
	}

	public WebElement getEmployeeList() {
		return employeeList;
	}

	public WebElement getAddEmployee() {
		return addEmployee;
	}

	public WebElement getReports() {
		return reports;
	}

	public WebElement getOptionalFields() {
		return optionalFields;
	}

	public WebElement getCustomFields() {
		return customFields;
	}

	public WebElement getDataImport() {
		return dataImport;
	}

	public WebElement getReportingMethods() {
		return reportingMethods;
	}

	public WebElement getTerminationReasons() {
		return terminationReasons;
	}

	public WebElement getEmpNameInput() {
		return empNameInput;
	}

	public WebElement getEmployeeId() {
		return employeeId;
	}

	public WebElement getSupervisorName() {
		return supervisorName;
	}

	public WebElement getEmploymentStatus() {
		return employmentStatus;
	}

	public WebElement getInclude() {
		return include;
	}

	public WebElement getJobTitle() {
		return jobTitle;
	}

	public WebElement getSubUnit() {
		return subUnit;
	}

	public WebElement getResetEmpListBtn() {
		return resetEmpListBtn;
	}

	public WebElement getSearchBtn() {
		return searchBtn;
	}

	public WebElement getAdd() {
		return add;
	}

	public WebElement getEmpFirstName() {
		return empFirstName;
	}

	public WebElement getMiddleName() {
		return middleName;
	}

	public WebElement getLastName() {
		return lastName;
	}

	public WebElement getEmpNewIdGen() {
		return empNewIdGen;
	}

	public WebElement getCreateLoginDetailRedioBtn() {
		return createLoginDetailRedioBtn;
	}

	public WebElement getAddImg() {
		return addImg;
	}

	public WebElement getSaveBtn() {
		return saveBtn;
	}

	public WebElement getCancelBtn() {
		return cancelBtn;
	}

	public WebElement getReportName() {
		return reportName;
	}

	public WebElement getReportResetBtn() {
		return reportResetBtn;
	}

	public WebElement getSearchEmpReport() {
		return searchEmpReport;
	}

	public WebElement getAddEmpReports() {
		return addEmpReports;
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

	public WebElement getDashboard() {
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
