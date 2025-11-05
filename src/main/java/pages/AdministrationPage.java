package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.PageBase;

public class AdministrationPage extends PageBase{

	//Page elements
	@FindBy(xpath="//button[contains(text(),'Initialize')]")
	public WebElement btnInitialize;

	@FindBy(xpath="//button[contains(text(),'Clean')]")
	public WebElement  btnClean;

	@FindBy(xpath="//input[@value='Shutdown']")
	public WebElement btnShutdown;

	@FindBy(xpath="//b[contains(text(),'Database Cleaned')]")
	public WebElement txtDatabaseCleaned;

	//Constructor
	public AdministrationPage(WebDriver driver) {
		super(driver);
	}

	public void clickClean() throws Throwable {
		Click(btnClean,1);
	}

	public Boolean validateCleanDatabase() throws Throwable {
		if (txtDatabaseCleaned.isDisplayed()) {
			logger.info("Successfully cleaned database");
			return true;
		} else {
			logger.error("Unable to clean database");
			return false;
		}
	}
}
