package POM;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class POM_Admin_HRM {
	


	//
	@FindBy(xpath="//i[@class='oxd-icon bi-plus oxd-button-icon']")
	private WebElement addEmp;
	public WebElement getAddEmp() {
		return addEmp;
	}
	//addd emp
	
	  // User Role Dropdown
    @FindBy(xpath = "//label[text()='User Role']/following::div[contains(@class,'select-text')][1]")
    private WebElement adduserDropdown;

    // Status Dropdown
    @FindBy(xpath = "//label[text()='Status']/following::div[contains(@class,'select-text')][1]")
    private WebElement addstatusDropdown;

    // Employee Name Input
    @FindBy(xpath = "//input[@placeholder='Type for hints...']")
    private WebElement addemployeeNameInput;

    // Username Input
    @FindBy(xpath = "//label[text()='Username']/following::input[1]")
    private WebElement addusernameInput;

    // Password Input
    @FindBy(xpath = "//label[text()='Password']/following::input[1]")
    private WebElement passwordInput;

    // Confirm Password Input
    @FindBy(xpath = "//label[text()='Confirm Password']/following::input[1]")
    private WebElement confirmPasswordInput;

    // Save Button
    @FindBy(xpath = "//button[normalize-space()='Save']")
    private WebElement saveButton;

    // Cancel Button
    @FindBy(xpath = "//button[normalize-space()='Cancel']")
    private WebElement cancelButton;
    
   
////////////////////////////+++++++++++++


	// upgrade and profile incude opt
	@FindBy(xpath = "//p[contains(@class,'oxd-userdropdown-name')]")
	private WebElement userProfileName;

	@FindBy(xpath = "//ul[@role='menu']//a")
	private List<WebElement> userDropdownOptions;

	// profile icon list dropDown function
	@FindBy(xpath = "//a[text()='About']")
	private WebElement about;
	@FindBy(xpath = "//a[text()='Support']")
	private WebElement support;
	@FindBy(xpath = "//a[text()='Change Password']")
	private WebElement changePassword;
	@FindBy(xpath = "//a[text()='Logout']")
	private WebElement logout;

	@FindBy(xpath = "//button[normalize-space()='Upgrade']")
	private WebElement upgradeButton;

	@FindBy(xpath = "//span[normalize-space()='User Management']")
	private WebElement userManagement;
	@FindBy(xpath = "//span[text()='Job ']")
	private WebElement job;
	@FindBy(xpath = "//span[text()='Organization ']")
	private WebElement organization;
	@FindBy(xpath = "//span[text()='Qualifications ']")
	private WebElement qualifications;
	@FindBy(xpath = "//a[text()='Nationalities']")
	private WebElement nationalities;
	@FindBy(xpath = "//a[text()='Corporate Branding']")
	private WebElement corporateBranding;
	@FindBy(xpath = "//span[text()='Configuration ']")
	private WebElement Configuration;

	// comes opt userMnagement
	@FindBy(xpath = "//a[text()='Users']")
	private WebElement user;

	// opt comes under organization
	@FindBy(xpath = "//a[text()='General Information']")
	private WebElement generalInformation;
	@FindBy(xpath = "//a[text()='Locations']")
	private WebElement locations;
	@FindBy(xpath = "//a[text()='Structure']")
	private WebElement Structure;

	// opt comes under job section
	@FindBy(xpath = "//a[text()='Job Titles']")
	private WebElement jobTitles;
	@FindBy(xpath = "//a[text()='Pay Grades']")
	private WebElement payGrades;
	@FindBy(xpath = "//a[text()='Employment Status']")
	private WebElement employmentStatus;
	@FindBy(xpath = "//a[text()='Job Categories']")
	private WebElement jobCategories;
	@FindBy(xpath = "//a[text()='Work Shifts']")
	private WebElement workShift;

	@FindBy(xpath = "//a[text()='Skills']")
	private WebElement skills;
	@FindBy(xpath = "//a[text()='Education']")
	private WebElement education;
	@FindBy(xpath = "//a[text()='Licenses']")
	private WebElement licenses;
	@FindBy(xpath = "//a[text()='Languages']")
	private WebElement languages;
	@FindBy(xpath = "//a[text()='Memberships']")
	private WebElement memberships;

	// opt comes under Configuration
	@FindBy(xpath = "//a[text()='Email Configuration']")
	private WebElement emailConfiguration;
	@FindBy(xpath = "//a[text()='Email Subscriptions']")
	private WebElement emailSubscriptions;
	@FindBy(xpath = "//a[text()='Localization']")
	private WebElement localization;
	@FindBy(xpath = "//a[text()='Language Packages']")
	private WebElement languagePackages;
	@FindBy(xpath = "//a[text()='Modules']")
	private WebElement modules;
	@FindBy(xpath = "//a[text()='Social Media Authentication']")
	private WebElement socialMediaAuthentication;
	@FindBy(xpath = "//a[text()='Register OAuth Client']")
	private WebElement registerOAuthClient;
	@FindBy(xpath = "//a[text()='LDAP Configuration']")
	private WebElement lDAPConfiguration;

	// Username input
	@FindBy(xpath = "//label[text()='Username']/following::input[1]")
	private WebElement usernameInput;

	// User Role dropdown
	@FindBy(xpath = "//label[text()='User Role']/following::div[contains(@class,'oxd-select-text')][1]")
	private WebElement userRoleDropdown;

	// Employee Name input
	@FindBy(xpath = "//label[text()='Employee Name']/following::input[1]")
	private WebElement employeeNameInput;

	// Status dropdown
	@FindBy(xpath = "//label[text()='Status']/following::div[contains(@class,'oxd-select-text')][1]")
	private WebElement statusDropdown;

	// Reset button
	@FindBy(xpath = "//button[normalize-space()='Reset']")
	private WebElement resetButton;

	// Search button
	@FindBy(xpath = "//button[normalize-space()='Search']")
	private WebElement searchButton;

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

	public POM_Admin_HRM(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getUserProfileName() {
		return userProfileName;
	}

	public List<WebElement> getUserDropdownOptions() {
		return userDropdownOptions;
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

	public WebElement getUpgradeButton() {
		return upgradeButton;
	}

	public WebElement getUserManagement() {
		return userManagement;
	}

	public WebElement getJob() {
		return job;
	}

	public WebElement getOrganization() {
		return organization;
	}

	public WebElement getQualifications() {
		return qualifications;
	}

	public WebElement getNationalities() {
		return nationalities;
	}

	public WebElement getCorporateBranding() {
		return corporateBranding;
	}

	public WebElement getConfiguration() {
		return Configuration;
	}

	public WebElement getUser() {
		return user;
	}

	public WebElement getGeneralInformation() {
		return generalInformation;
	}

	public WebElement getLocations() {
		return locations;
	}

	public WebElement getStructure() {
		return Structure;
	}

	public WebElement getJobTitles() {
		return jobTitles;
	}

	public WebElement getPayGrades() {
		return payGrades;
	}

	public WebElement getEmploymentStatus() {
		return employmentStatus;
	}

	public WebElement getJobCategories() {
		return jobCategories;
	}

	public WebElement getWorkShift() {
		return workShift;
	}

	public WebElement getSkills() {
		return skills;
	}

	public WebElement getEducation() {
		return education;
	}

	public WebElement getLicenses() {
		return licenses;
	}

	public WebElement getLanguages() {
		return languages;
	}

	public WebElement getMemberships() {
		return memberships;
	}

	public WebElement getEmailConfiguration() {
		return emailConfiguration;
	}

	public WebElement getEmailSubscriptions() {
		return emailSubscriptions;
	}

	public WebElement getLocalization() {
		return localization;
	}

	public WebElement getLanguagePackages() {
		return languagePackages;
	}

	public WebElement getModules() {
		return modules;
	}

	public WebElement getSocialMediaAuthentication() {
		return socialMediaAuthentication;
	}

	public WebElement getRegisterOAuthClient() {
		return registerOAuthClient;
	}

	public WebElement getlDAPConfiguration() {
		return lDAPConfiguration;
	}

	public WebElement getUsernameInput() {
		return usernameInput;
	}

	public WebElement getUserRoleDropdown() {
		return userRoleDropdown;
	}

	public WebElement getEmployeeNameInput() {
		return employeeNameInput;
	}

	public WebElement getStatusDropdown() {
		return statusDropdown;
	}

	public WebElement getResetButton() {
		return resetButton;
	}

	public WebElement getSearchButton() {
		return searchButton;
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
	
	
	
	//////////////////////////////////////////////
	
	 
    public WebElement getAdduserDropdown() {
        return adduserDropdown;
    }

    public WebElement getAddstatusDropdown() {
        return addstatusDropdown;
    }

    public WebElement getAddemployeeNameInput() {
        return addemployeeNameInput;
    }

    public WebElement getAddusernameInput() {
        return addusernameInput;
    }

    public WebElement getPasswordInput() {
        return passwordInput;
    }

    public WebElement getConfirmPasswordInput() {
        return confirmPasswordInput;
    }

    public WebElement getSaveButton() {
        return saveButton;
    }

    public WebElement getCancelButton() {
        return cancelButton;
    }



	
	

}
