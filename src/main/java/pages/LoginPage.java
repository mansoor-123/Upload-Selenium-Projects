package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.PageBase;

public class LoginPage extends PageBase{

	//Page elements
	@FindBy(xpath="//div[@id='headerPanel']")
	public WebElement headerPanel;

	@FindBy(xpath = "//input[@name='username']")
	public WebElement txtboxUsername;

	@FindBy(xpath="//input[@name='password']")
	public WebElement txtboxPassword;

	@FindBy(xpath="//input[@type='submit']")
	public WebElement btnLogin;

	@FindBy(xpath="//a[contains(text(),'Admin Page')]")
	public WebElement lnkAdmin;

	@FindBy(xpath="//*[@class='smallText']")
	public WebElement txtWelcome;

	@FindBy(xpath="//a[contains(text(),'Register')]")
	public WebElement lnkRegister;

	@FindBy(xpath="//h1[contains(text(),'Signing up is easy!')]")
	public WebElement txtSignup;

	@FindBy(xpath="//h1[contains(text(),'Administration')]")
	public WebElement txtAdministration;

	//Constructor
	public LoginPage(WebDriver driver) {
		super(driver);
	}

	//Methods

	public void clickRegister() throws Throwable {
		Click(lnkRegister,1);
	}

	public void clickAdmin() throws Throwable {
		Click(lnkAdmin,1);
	}

	public void login(String username, String password) throws Throwable {
		TypeInto(txtboxUsername, username);
		TypeInto(txtboxPassword, password);
		Click(btnLogin,1);
	}
	
	public Object validateRegister() {
		if (txtSignup.isDisplayed()) {
			logger.info("Successfully opened registration page");
			return new RegistrationPage(pageDriver);
		} else {
			logger.error("Unable to open registration page");
			return null;
		}
	}

	public Object validateLogin() {
		if (txtWelcome.getText().contains("Welcome")) {
			logger.info("Successfully logged in into the application");
			return new HomePage(pageDriver);
		} else {
			logger.error("Unable to logged in into the application");
			return null;
		}	
	}

	public Boolean validateLaunch(){
		if (headerPanel.isDisplayed()) {
			logger.info("Application launched successfully");
			return true;
		} else {
			logger.error("Unable to launch application");
			return false;
		}
	}

	public Object validateOpenAdministrationPage() {
		if (txtAdministration.isDisplayed()) {
			logger.info("Successfully opened administrator page");
			return new AdministrationPage(pageDriver);
		} else {
			logger.error("Unable to open administrator page");
			return null;
		}
	}
}
