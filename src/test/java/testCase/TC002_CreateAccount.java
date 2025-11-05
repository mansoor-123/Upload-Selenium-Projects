package testCase;

import org.testng.Assert;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import base.TestBase;
import pages.HomePage;
import pages.LoginPage;
import pages.OpenAccountPage;
import utils.Reporter;

public class TC002_CreateAccount extends TestBase
{
	LoginPage ObjLoginPage;
	HomePage ObjHomePage;
	OpenAccountPage ObjOpenAccountPage;

	@Test
	@Parameters({"Username","Password"})
	public void CreateAccountTest(@Optional("testuser") String Username, @Optional("testuser@123") String Password) throws Throwable
	{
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

		//******************* Step_2: User Login *************************************

		ObjLoginPage.login(Username, Password);
		ObjHomePage=(HomePage) ObjLoginPage.validateLogin();
		try {
			Assert.assertNotNull(ObjHomePage);
			Reporter.ReportEvent("User login", "User should be able to logged in the application", "User successfully logged in the application", "PASS");
		} catch (Throwable e) {
			Reporter.ReportEvent("User login", "User should be able to logged in the application", "User not able to logged in the application", "FAIL");
			throw new RuntimeException("Unable to login");
		}

		//****************** Step_3 Get current account number **************************
		ObjHomePage.clickService("Open New Account");
		ObjOpenAccountPage = (OpenAccountPage) ObjHomePage.validateServicePage();
		if (ObjOpenAccountPage != null) {
			String existAccount=ObjOpenAccountPage.getExistingAccount();
			if (existAccount != null & existAccount != "") {
				Reporter.ReportEvent("Get current account number", "User should be able to retrieve current account number", "Successfully retrieve current account number: "+ existAccount, "PASS");	
			} else {
				Reporter.ReportEvent("Get current account number", "User should be able to retrieve current account number", "Unable to retrieve current account number: ", "FAIL");
				throw new RuntimeException("Unable to get current account number");
			}
		} else {
			Reporter.ReportEvent("Get current account number", "User should be able to retrieve current account number", "Unable to retrieve current account number: ", "FAIL");
			throw new RuntimeException("Unable to get current account number");
		}

		//****************** Step_4 Create new account *********************************************

		ObjOpenAccountPage.createNewAccount("SAVINGS");
		pageStatus = ObjOpenAccountPage.validateAccountOpened();
		if (pageStatus == true) {
			String newAccount= ObjOpenAccountPage.getAccountNumber();
			try {
				Assert.assertNotNull(newAccount);
				Reporter.ReportEvent("Create new account", "User should be able to create new account", "Successfully create new account : "+newAccount, "PASS");
			} catch (Throwable e) {
				Reporter.ReportEvent("Create new account", "User should be able to create new account", "Unable to create new account", "FAIL");
				throw new RuntimeException("Unable to create new account");
			}
		} else {
			Reporter.ReportEvent("Create new account", "User should be able to create new account", "Unable to create new account", "FAIL");
			throw new RuntimeException("Unable to create new account");
		}

		//******************** Step_5 Logout from application *****************************************

		ObjHomePage.clickService("Log Out");
		pageStatus =ObjHomePage.validateLogout();
		try {
			Assert.assertTrue(pageStatus);
			Reporter.ReportEvent("Logout from application", "User should be able to logout from the application", "User successfully logged out from the application", "PASS");
		} catch (Throwable e) {
			Reporter.ReportEvent("Logout from application", "User should be able to logout from the application", "User not able to logged out from the application", "FAIL");
			throw new RuntimeException("User not able to logged out from the application");
		}
	}
}