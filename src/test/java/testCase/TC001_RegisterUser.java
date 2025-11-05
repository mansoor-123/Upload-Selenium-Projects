package testCase;

import org.testng.Assert;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import base.TestBase;
import pages.AdministrationPage;
import pages.HomePage;
import pages.LoginPage;
import pages.RegistrationPage;
import utils.Reporter;

public class TC001_RegisterUser extends TestBase{
	LoginPage ObjLoginPage;
	AdministrationPage ObjAdminPage;
	RegistrationPage ObjRegisterPage;
	HomePage ObjHomePage;

	@Test
	@Parameters({"Username","Password"})
	public void RegisterUserTest(@Optional("testuser") String Username, @Optional("testuser@123") String Password) throws Throwable {

		ObjLoginPage = new LoginPage(getDriver());

		//******************* Step_1: Launch application ***********************************
		
		Boolean pageStatus = ObjLoginPage.validateLaunch();
		try {
			Assert.assertTrue(pageStatus);
			Reporter.ReportEvent("Lauch application", "Application should launch", "Application launched successfully", "PASS");
		} catch (Throwable e) {
			Reporter.ReportEvent("Lauch application", "Application should launch", "Unable to launch application", "FAIL");
			throw new RuntimeException("Unable to launch application");
		}

		//******************* Step_2: Clean database ****************************************
		
		ObjLoginPage.clickAdmin();
		ObjAdminPage = (AdministrationPage) ObjLoginPage.validateOpenAdministrationPage();
		if (ObjAdminPage != null) {
			ObjAdminPage.clickClean();
			pageStatus = ObjAdminPage.validateCleanDatabase();
			try {
				Assert.assertTrue(pageStatus);
				Reporter.ReportEvent("Clean Database", "User should be able to clean database", "Database cleaned successfully", "PASS");
			} catch (Throwable e) {
				Reporter.ReportEvent("Clean Database", "User should be able to clean database", "Unable to clean database", "FAIL");
				throw new RuntimeException("Unable to clean database");
			}			
		} else {
			Reporter.ReportEvent("Clean Database", "User should be able to clean database", "Unable to clean database", "FAIL");
			throw new RuntimeException("Unable to clean database");
		}	

		//****************** Step_3: Register new user ***************************************
		
		ObjLoginPage.clickRegister();
		ObjRegisterPage = (RegistrationPage) ObjLoginPage.validateRegister();
		if (ObjRegisterPage != null) {
			ObjRegisterPage.enterRegistrationDetail(Username, Password);
			ObjHomePage = (HomePage) ObjRegisterPage.validateRegistration("testuser");
			try {
				Assert.assertNotNull(ObjHomePage);
				Reporter.ReportEvent("Register new user", "User should be able to register new user", "New user registered successfully", "PASS");
			} catch (Throwable e) {
				Reporter.ReportEvent("Register new user", "User should be able to register new user", "Unable to register new user", "FAIL");
				throw new RuntimeException("Unable to register new user");
			}
		} else {
			Reporter.ReportEvent("Register new user", "User should be able to register new user", "Unable to register new user", "FAIL");
			throw new RuntimeException("Unable to register new user");
		}

		//****************** Step_4: Logout from application ***********************************
		
		ObjHomePage.clickService("Log Out");
		pageStatus = ObjHomePage.validateLogout();
		try {
			Assert.assertTrue(pageStatus);
			Reporter.ReportEvent("Logout from application", "User should be able to logout from the application", "User successfully logged out from the application", "PASS");
		} catch (Throwable e) {
			Reporter.ReportEvent("Logout from application", "User should be able to logout from the application", "User not able to logged out from the application", "FAIL");
			throw new RuntimeException("User not able to logged out from the application");
		}
	}
}
