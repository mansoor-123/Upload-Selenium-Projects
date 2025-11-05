
package base;

import java.io.IOException;

import org.apache.log4j.LogManager;
import org.apache.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import driver.DriverManager;
import driver.DriverFactory;
import utils.Constants;
import utils.ExcelLibraries;
import utils.Reporter;

public class TestBase {	
	protected final Logger logger = LogManager.getLogger(this.getClass());		
	public static DriverManager driverManager;

	@BeforeSuite
	public void extentFileCreation() throws InterruptedException, IOException  {
		if (Constants.getHTMLReportStatus().equalsIgnoreCase("TRUE")) {
			Reporter.createReportFile(Constants.getReportTitle());
			logger.info("********************** [ Test '"+ this.getClass().getSimpleName() +"' Run Start ] **********************");
		}
	}

	@BeforeMethod

	protected void setup() {
		try {
			if (Constants.getBrowserName().equals("CHROME") ||Constants.getBrowserName().equals("EDGE")|| Constants.getBrowserName().equals("FIREFOX")) {
				initializeDriverManager(Constants.getBrowserName());
			}	
			else {
				initializeDriverManager("CHROME");
			}
		} catch (Exception e) {

			initializeDriverManager("CHROME");
		}
		if (Constants.getHTMLReportStatus().equalsIgnoreCase("TRUE")) {
			Reporter.updateReportName(getClass().getSimpleName());
		}
		if (Constants.getExcelReportStatus().equalsIgnoreCase("TRUE")) {
			try {
				ExcelLibraries.createExcel(getClass().getSimpleName());
			} catch (Throwable e) {
				e.printStackTrace();
			}
		}
		driverManager.getDriver().navigate().to(Constants.getContextUrl());	
		driverManager.getDriver().manage().window().maximize();
	}

	private synchronized void initializeDriverManager(String driverName) {
		logger.info("Retreiving Driver");
		if (null == driverManager) {
			driverManager = DriverFactory.valueOf(driverName).getDriverManager();
		} else {
			driverManager.getDriver();
		}
	}

	@AfterMethod
	protected void cleanUp() throws Throwable {
		if (Constants.getExcelReportStatus().equalsIgnoreCase("TRUE")) {
			ExcelLibraries.setEndTime();
			ExcelLibraries.resetCount();
		}
		logger.info("Cleaning up the Driver");
		driverManager.quitDriver();
		logger.info("\"********************** [ Test '"+ this.getClass().getSimpleName() +"' Run End ] **********************\"");
		//getDriver().quit();
	}

	public  WebDriver getDriver() {
		return driverManager.getDriver();
	}
	
//	public void ExitTest() throws Throwable {
//		cleanUp();
//		System.exit(1);
//	}

}
