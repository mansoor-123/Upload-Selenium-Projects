package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.PageBase;

public class FundTransferPage extends PageBase{
	
	@FindBy(xpath="//input[@id='amount']")
	public WebElement txtboxAmount;
	
	@FindBy(xpath="//select[@id='fromAccountId']")
	public WebElement selFromAccount;
	
	@FindBy(xpath="//select[@id='toAccountId']")
	public WebElement selToAccount;
	
	@FindBy(xpath="//input[@value='Transfer']")
	public WebElement btnTransfer;
	
	@FindBy(xpath="//h1[contains(text(),'Transfer Complete!')]")
	public WebElement txtTransferComplete;
	
	public FundTransferPage(WebDriver driver) {
		super(driver);
	}

	public void transferFund(String fromAccount, String toAccount, String Amount) throws Throwable {
		Thread.sleep(2000);
		TypeInto(txtboxAmount, Amount);
		SelectDropdownText(selFromAccount, fromAccount);
		SelectDropdownText(selToAccount, toAccount);
		Click(btnTransfer, 2);
	}
	
	public boolean validateFundTransfer() {
		if(txtTransferComplete.isDisplayed()) {
			return true;
		}
		else {
			return false;
		}
	}
}
