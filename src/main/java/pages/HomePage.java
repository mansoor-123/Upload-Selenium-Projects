package pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.PageBase;

public class HomePage extends PageBase{

	//Page elements	
	@FindBy(xpath="//div[@id='leftPanel']//li")
	public List<WebElement> lnkServices;

	@FindBy(xpath="//h1[@class='title']")
	public WebElement txtServiceTitle;

	@FindBy(xpath = "//input[@name='username']")
	public WebElement txtboxUsername;

	//Constructor
	public HomePage(WebDriver driver) {
		super(driver);
	}

	public void clickService(String serviceName) throws Throwable {
		switch (serviceName) {

		case "Open New Account":
			Click(lnkServices.get(0), 2);
			break;

		case "Accounts Overview":
			Click(lnkServices.get(1), 2);
			break;

		case "Transfer Funds":
			Click(lnkServices.get(2), 2);
			break;

		case "Bill Pay":
			Click(lnkServices.get(3), 2);
			break;

		case "Find Transactions":
			Click(lnkServices.get(4), 2);
			break;

		case "Update Contact Info":
			Click(lnkServices.get(5), 2);
			break;

		case "Request Loan":
			Click(lnkServices.get(6), 2);
			break;

		case "Log Out":
			Click(lnkServices.get(7), 2);
			break;

		default:
			break;
		}
	}

	public Object validateServicePage() {
		String SerName=txtServiceTitle.getText();

		if (SerName.equalsIgnoreCase("Open New Account")) {
			return new OpenAccountPage(pageDriver);	
		}else if(SerName.equalsIgnoreCase("Transfer Funds")){
			return new FundTransferPage(pageDriver);
		}else if(SerName.equalsIgnoreCase("Accounts Overview"))
			return new AccountOverviewPage(pageDriver);
		else{
			return null;
		}
	}
	public boolean validateLogout(){
		if (txtboxUsername.isDisplayed()) {
			return true;
		} else {
			return false;
		}

	}

}
