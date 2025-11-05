package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.PageBase;

public class RegistrationPage extends PageBase{

	//Page elements
	@FindBy(xpath="//input[@id='customer.firstName']")
	public WebElement txtboxFirstName;
	
	@FindBy(xpath="//input[@id='customer.lastName']")
	public WebElement txtboxLastName;
	
	@FindBy(xpath="//input[@id='customer.address.street']")
	public WebElement txtboxAddress;
	
	@FindBy(xpath="//input[@id='customer.address.city']")
	public WebElement txtboxCity;
	
	@FindBy(xpath="//input[@id='customer.address.state']")
	public WebElement txtboxState;
	
	@FindBy(xpath="//input[@id='customer.address.zipCode']")
	public WebElement txtboxZipcode;
	
	@FindBy(xpath="//input[@id='customer.phoneNumber']")
	public WebElement txtboxPhone;
	
	@FindBy(xpath="//input[@id='customer.ssn']")
	public WebElement txtboxSSN;
	
	@FindBy(xpath="//input[@id='customer.username']")
	public WebElement txtboxUsername;
	
	@FindBy(xpath="//input[@id='customer.password']")
	public WebElement txtboxPassword;
	
	@FindBy(xpath="//input[@id='repeatedPassword']")
	public WebElement txtboxConfirm;
	
	@FindBy(xpath="//input[@value='Register']")
	public WebElement btnRegister;
	
	@FindBy(xpath="//h1[@class='title']")
	public WebElement txtWelcomeUser;
	
	//constructor
	public RegistrationPage(WebDriver driver) {
		super(driver);
	}
	
	public void enterRegistrationDetail(String Username, String Password) throws Throwable {
		TypeInto(txtboxFirstName, "Test");
		TypeInto(txtboxLastName, "User");
		TypeInto(txtboxAddress, "testing");
		TypeInto(txtboxCity, "testing");
		TypeInto(txtboxState, "testing");
		TypeInto(txtboxZipcode, "789456");
		TypeInto(txtboxPhone, "7894561230");
		TypeInto(txtboxSSN, "7895");
		TypeInto(txtboxUsername, Username);
		TypeInto(txtboxPassword, Password);
		TypeInto(txtboxConfirm, Password);
		Click(btnRegister, 1);	
	}
	
	public Object validateRegistration(String Username) {
		if (txtWelcomeUser.getText().contains(Username.trim())) {
			logger.info("Successfully registered in the application");
			return new HomePage(pageDriver);
		} else {
			logger.error("Unable to register in the application");
			return null;
		}
	}
	
}
