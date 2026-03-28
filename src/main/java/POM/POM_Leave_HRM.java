package POM;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class POM_Leave_HRM {

	
	// pageTitle
		@FindBy(xpath = "//h6[text()='Leave']")
		private WebElement dashboardTitle;

		// profile icon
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

		// top menu
		@FindBy(xpath = "//a[text()='Apply']")
		private WebElement apply;
		@FindBy(xpath = "//span[contains(text(),'Entitlements')]")
		private WebElement entitlements;
		@FindBy(xpath = "//span[contains(text(),'Reports ')]")
		private WebElement reports;
		@FindBy(xpath = "//span[contains(text(),'Configure ')]")
		private WebElement configure;
		@FindBy(xpath = "//a[text()='My Leave']")
		private WebElement myLeave;
		@FindBy(xpath = "//a[text()='Leave List']")
		private WebElement leaveList;
		@FindBy(xpath = "//a[text()='Assign Leave']")
		private WebElement assignLeave;
		@FindBy(xpath = "//button[@title='Help']")
		private WebElement help;

		// inside list of Entitl-ements
		@FindBy(xpath = "//a[contains(text(),'Add Entitlements')]")
		private WebElement addEntitlements;
		@FindBy(xpath = "//a[contains(text(),'Employee Entitlements')]")
		private WebElement employeeEntitlements;
		@FindBy(xpath = "//a[contains(text(),'My Entitlements')]")
		private WebElement myEntitlements;

		// inside list of report
		@FindBy(xpath = "//a[contains(text(),'Leave Entitlements and Usage Report')]")
		private WebElement leaveEntitlementsandUsageReport;
		@FindBy(xpath = "//a[contains(text(),'My Leave Entitlements and Usage Report')]")
		private WebElement myLeaveEntitlementsandUsageReport;

		// inside list of configure
		@FindBy(xpath = "//a[contains(text(),'Leave Period')]")
		private WebElement leavePeriod;
		@FindBy(xpath = "//a[contains(text(),'Leave Types')]")
		private WebElement leaveType;
		@FindBy(xpath = "//a[contains(text(),'Work Week')]")
		private WebElement workWeek;
		@FindBy(xpath = "//a[contains(text(),'Holidays')]")
		private WebElement holidays;

		// input[@fdprocessedid='blvb8j']
		@FindBy(xpath = "//label[text()='From Date']/following::input[1]")
		private WebElement fromDate;

		@FindBy(xpath = "//label[text()='To Date']/following::input[1]")
		private WebElement toDate;

		@FindBy(xpath = "//label[contains(text(),'Show Leave with Status')]/following::div[contains(@class,'oxd-select-text')]")
		private WebElement statusDropdown;

		@FindBy(xpath = "//label[text()='Leave Type']/following::div[contains(@class,'oxd-select-text')]")
		private WebElement leaveTypeDropdown;

		@FindBy(xpath = "//div[contains(@class,'oxd-chip')]")
		private List<WebElement> statusChips;
		
		// search and list
		@FindBy(xpath = "//button[@type='submit']")
		private WebElement searchBtn;
		@FindBy(xpath = "//button[@type='reset']")
		private WebElement reset;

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
		
		public POM_Leave_HRM(WebDriver driver) {
			
			
			PageFactory.initElements(driver, this);
		}

		public WebElement getDashboardTitle() {
			return dashboardTitle;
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

		public WebElement getApply() {
			return apply;
		}

		public WebElement getEntitlements() {
			return entitlements;
		}

		public WebElement getReports() {
			return reports;
		}

		public WebElement getConfigure() {
			return configure;
		}

		public WebElement getMyLeave() {
			return myLeave;
		}

		public WebElement getLeaveList() {
			return leaveList;
		}

		public WebElement getAssignLeave() {
			return assignLeave;
		}

		public WebElement getHelp() {
			return help;
		}

		public WebElement getAddEntitlements() {
			return addEntitlements;
		}

		public WebElement getEmployeeEntitlements() {
			return employeeEntitlements;
		}

		public WebElement getMyEntitlements() {
			return myEntitlements;
		}

		public WebElement getLeaveEntitlementsandUsageReport() {
			return leaveEntitlementsandUsageReport;
		}

		public WebElement getMyLeaveEntitlementsandUsageReport() {
			return myLeaveEntitlementsandUsageReport;
		}

		public WebElement getLeavePeriod() {
			return leavePeriod;
		}

		public WebElement getLeaveType() {
			return leaveType;
		}

		public WebElement getWorkWeek() {
			return workWeek;
		}

		public WebElement getHolidays() {
			return holidays;
		}

		public WebElement getFromDate() {
			return fromDate;
		}

		public WebElement getToDate() {
			return toDate;
		}

		public WebElement getStatusDropdown() {
			return statusDropdown;
		}

		public WebElement getLeaveTypeDropdown() {
			return leaveTypeDropdown;
		}

		public List<WebElement> getStatusChips() {
			return statusChips;
		}

		public WebElement getSearchbtn() {
			return searchBtn;
		}

		public WebElement getReset() {
			return reset;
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
