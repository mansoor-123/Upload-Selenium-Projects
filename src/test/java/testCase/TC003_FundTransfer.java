package testCase;

import org.testng.Assert;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import base.TestBase;
import pages.AccountOverviewPage;
import pages.FundTransferPage;
import pages.HomePage;
import pages.LoginPage;
import utils.Reporter;

public class TC003_FundTransfer extends TestBase{
	LoginPage ObjLoginPage;
	HomePage ObjHomePage;
	AccountOverviewPage ObjAccountOverviewPage;
	FundTransferPage ObjFundTransferPage;

	Boolean pageStatus;

	@Test
	@Parameters({"Username","Password"})
	public void FundTransferTest(@Optional("testuser") String Username, @Optional("testuser@123") String Password) throws Throwable {

		ObjLoginPage = new LoginPage(getDriver());
		//******************* Step_1: Launch application ***********************************

		pageStatus= ObjLoginPage.validateLaunch();
		try {
			Assert.assertTrue(pageStatus);
			Reporter.ReportEvent("Lauch application", "Application should launch", "Application launched successfully", "PASS");
		} catch (Throwable e) {
			Reporter.ReportEvent("Lauch application", "Application should launch", "Unable to launch application", "FAIL");
			throw new RuntimeException("Unable to launch application");
		}

		//******************* Step_2: User Login *************************************

		ObjLoginPage.login(Username, Password);
		ObjHomePage = (HomePage) ObjLoginPage.validateLogin();
		try {
			Assert.assertNotNull(ObjHomePage);
			Reporter.ReportEvent("User login", "User should be able to logged in the application", "User successfully logged in the application", "PASS");
		} catch (Throwable e) {
			Reporter.ReportEvent("User login", "User should be able to logged in the application", "User not able to logged in the application", "FAIL");
			throw new RuntimeException("Unable to login");
		}

		//******************* Step_3: Get Account's number *************************************

		ObjHomePage.clickService("Accounts Overview");
		ObjAccountOverviewPage = (AccountOverviewPage) ObjHomePage.validateServicePage();
		try {
			Assert.assertNotNull(ObjAccountOverviewPage);
			Reporter.ReportEvent("Get Account's number", "User should be able to navigate to account overview page", "User successfully navigate to account overview page", "PASS");
		} catch (Throwable e) {
			Reporter.ReportEvent("User login", "User should be able to navigate to account overview page", "Unable to see account overview page", "FAIL");
			throw new RuntimeException("Unable to navigate to account overview page");
		}

		//******************* Step_3a: Get first account number *************************************

		String FirstAccount = ObjAccountOverviewPage.GetFirstAccountNumber();
		try {
			Assert.assertNotNull(ObjAccountOverviewPage);
			Reporter.ReportEvent("Get Account's number", "User should be able to retrieve account number", "User successfully retrieved first account number:- "+FirstAccount, "PASS");
		} catch (Throwable e) {
			Reporter.ReportEvent("User login", "User should be able to retrieve account number", "Unable to retrieve account number", "FAIL");
			throw new RuntimeException("Unable to retrieve account number");
		}

		//******************* Step_3b: Get second account number *************************************

		String SecondAccount = ObjAccountOverviewPage.GetSecondAccountNumber();
		try {
			Assert.assertNotNull(ObjAccountOverviewPage);
			Reporter.ReportEvent("Get Account's number", "User should be able to retrieve account number", "User successfully retrieved second account number:- "+SecondAccount, "PASS");
		} catch (Throwable e) {
			Reporter.ReportEvent("User login", "User should be able to retrieve account number", "Unable to retrieve account number", "FAIL");
			throw new RuntimeException("Unable to retrieve account number");
		}

		//******************* Step_4: Transfer fund between accounts *************************************

		ObjHomePage.clickService("Transfer Funds");
		ObjFundTransferPage = (FundTransferPage) ObjHomePage.validateServicePage();
		ObjFundTransferPage.transferFund(FirstAccount, SecondAccount, "100");
		pageStatus = ObjFundTransferPage.validateFundTransfer();
		try {
			Assert.assertTrue(pageStatus);
			Reporter.ReportEvent("Transfer fund", "User should be able to transfer fund between accounts", "User successfully transfer fund between accounts", "PASS");
		} catch (Exception e) {
			Reporter.ReportEvent("Transfer fund", "User should be able to transfer fund between accounts", "User unable to transfer fund between accounts", "FAIL");
			throw new RuntimeException("Unable to transfer fund between accounts");
		}

		//****************** Step_5: Logout from application ***********************************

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

