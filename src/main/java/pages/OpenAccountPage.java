package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import base.PageBase;
import utils.TestUtil;

public class OpenAccountPage extends PageBase{

	//Page Elements
	@FindBy(xpath="//select[@id='type']")
	public WebElement selAccount;
	
	@FindBy(xpath="//input[@value='Open New Account']")
	public WebElement btnOpenAccount;
	
	@FindBy(xpath="//h1[contains(text(),'Account Opened!')]")
	public WebElement txtAccountOpened;
	
	@FindBy(xpath="//a[@id='newAccountId']")
	public WebElement txtAccountNumber;
	
	@FindBy(xpath="//select[@id='fromAccountId']")
	public WebElement selExisting;
	
	public String firstValue, secondValue;
	
	//Constructor
	public OpenAccountPage(WebDriver driver) {
		super(driver);
	}

	public void selectAccountType(String AccountType) {
		TestUtil.selectItemByVisibleText(selAccount, AccountType);
	}
	
	public void createNewAccount(String AccountType) throws Throwable {
		SelectDropdownText(selAccount, AccountType);
		Click(btnOpenAccount, 1);
	}
	
	public String getExistingAccount() throws Throwable {
		boolean status = true;
		int count = 2;
		Thread.sleep(2000);
		if (selExisting.isDisplayed()) {		
			do {
				Select select = new Select(selExisting);
				WebElement option = select.getFirstSelectedOption();
				firstValue = GetText(option);
				if (firstValue != null & firstValue != "") {
					status = false;
				}else if(count > 0){
					status = false;
				}else {
					count=count-1;
					pageDriver.navigate().refresh();
				}
			} while (status);
			logger.info("The current account number is: " + firstValue);
			return firstValue;
		} else {
			return null;
		}	
	}
	
	public Boolean validateAccountOpened() throws Throwable {
		if (txtAccountOpened.getText().equalsIgnoreCase("Account Opened!")) {
			return true;
		} else {
			return false;
		}		
	}
	public String getAccountNumber() {
		if (txtAccountNumber.getText().trim() == "") {
			firstValue = txtAccountNumber.getText();
			return null;
		}else {
			logger.info("The new account number is: " + txtAccountNumber.getText());
			return txtAccountNumber.getText();
		}
	}
}
