package factory;

import java.net.MalformedURLException;
import java.net.URL;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.ie.InternetExplorerOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

import constants.Browser;
import implCapabilities.BrowserStackCapabilities;
import implCapabilities.ChromeCapabilities;
import implCapabilities.FFCapabilities;
import implCapabilities.IECapabilities;
import utility.LoggerUtility;
import utility.ResourceUtility;

public class BrowserFactory {
	
	private static final Logger log = LoggerUtility.getLogger(BrowserFactory.class);
	
	private static ThreadLocal<WebDriver> driverThreadLocal = new ThreadLocal<WebDriver>();
	
	
	public static void setDriver(WebDriver driver) {
		driverThreadLocal.set(driver);
	}
	
	
	public static WebDriver getDriver() {
		return driverThreadLocal.get();
	}
	
	
	private void initiateWebDriver(URL nodeURL, String browserName) {
		
		if(browserName==null)
			throw new IllegalArgumentException("Browser name cannnot be null");
		
		if(Boolean.parseBoolean(ResourceUtility.getRemoteExecutionFlag())) {
			setDriver(new RemoteWebDriver(nodeURL, new BrowserStackCapabilities().getOptions(browserName)));
		}
		else {
			Browser browser = Browser.valueOf(browserName.toUpperCase());   //valueOf() method only works with the constant names (the uppercase identifiers) and not the title strings like "chrome" or "firefox"	

			switch (browser) {
			
			case HEADLESS:	
				
			case CHROME:
				
				ChromeOptions chromeOptions = (ChromeOptions)new ChromeCapabilities().getOptions(browserName);
				setDriver(new ChromeDriver(chromeOptions)); 
				break;	
				
			case FF:
				
				FirefoxOptions ffOptions = (FirefoxOptions)new FFCapabilities().getOptions(browserName);
				setDriver(new FirefoxDriver(ffOptions)); 
				break;	
				
			case IE:	
				
				InternetExplorerOptions ieOptions =(InternetExplorerOptions)new IECapabilities().getOptions(browserName);
				setDriver(new InternetExplorerDriver(ieOptions));
				break;

			default:
				
				throw new IllegalArgumentException("Please provide correct browser name");
			}
		}
	}
	
	
	
	public WebDriver setUp(String browser) throws MalformedURLException {
		
		URL nodeURL = new URL(ResourceUtility.getRemoteUrl());
		
		try {
			initiateWebDriver(nodeURL, browser);
		} catch (Throwable e) {
			log.info("Retrying establishing session on error "+e.getLocalizedMessage());
			
//			if(getDriver()!=null) {
//				getDriver().quit();
//			}
			
			try {
				Thread.sleep(15000);
			} catch (InterruptedException e1) {
				log.error(e.getMessage());
			}
			initiateWebDriver(nodeURL, browser);
		}
		
		getDriver().manage().window().maximize();
		
		return getDriver();
	}
	
	
	
	public void tearDown() {
		
		WebDriver driver = getDriver();
		
		try {
			if(driver!=null) {
				driver.quit();
			}
		} catch (Throwable e) {
			log.error(e.getMessage());
		}
		finally {
			driverThreadLocal.remove();
		}
	}

}
