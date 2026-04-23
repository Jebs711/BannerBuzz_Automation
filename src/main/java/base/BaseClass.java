package base;

import java.net.MalformedURLException;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import dataProvider.ConfigReader;
import factory.BrowserFactory;
import utility.LoggerUtility;

public class BaseClass {
	
	public WebDriver driver;
	
	private static final Logger log = LoggerUtility.getLogger(BaseClass.class);
	
	
	@BeforeSuite(alwaysRun = true)
	public void beforeSuite()
	{
		log.info("Initializing suite level setup");
		// DB or external services setup if needed
	}
	
	
	@BeforeMethod(alwaysRun = true)
	public void init() throws MalformedURLException {
		
		String browser = ConfigReader.getPropertyValue("browser");
		driver = new BrowserFactory().setUp(browser);	
	}
	
	
	@AfterMethod(alwaysRun = true)
	public void closeBrowser() {
		
		new BrowserFactory().tearDown();
		log.info("Browser closed");
	}

}
