package pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.PageBase;

public class AccountOverviewPage extends PageBase{
	
	@FindBy(xpath = "//a[@class='ng-binding']")
	public List<WebElement> strAccounts;

	public AccountOverviewPage(WebDriver driver) {
		super(driver);
	}
	
	public String GetFirstAccountNumber() throws Throwable {
		if(strAccounts.size()>0) {
			if(GetText(strAccounts.get(0)) != null) {
				return GetText(strAccounts.get(0));
			}else {
				return null;
			}
		}else {
		return null;
		}
	}
	
	public String GetSecondAccountNumber() throws Throwable {
		if(strAccounts.size()>0) {
			if(GetText(strAccounts.get(1)) != null) {
				return GetText(strAccounts.get(1));
			}else {
				return null;
			}
		}else {
		return null;
		}
	}

}
