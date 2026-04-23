package base;


import java.time.Duration;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import utility.AutomationExceptions;
import utility.CommonUtility;
import utility.LoggerUtility;
import utility.ResourceUtility;

public class BasePage {
	
	private final static Logger log = LoggerUtility.getLogger(BasePage.class); 
	
	protected WebDriver driver;
	protected WebDriverWait wait;  // Shared across all child pages
	
	public BasePage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(Integer.parseInt(ResourceUtility.getConfigTimeoutValue())));
	}
	
	
	
	protected void clickElementAndWait(By locator) {

		CommonUtility.waitUntilElementIsDisplayed(locator);
		CommonUtility.waitUntilElementIsClickable(locator);

		try {
			CommonUtility.findElement(locator).click();
			CommonUtility.waitForCompletePageLoad();
		} catch (TimeoutException e) {
			throw new AutomationExceptions(
					"\nERROR: Page load failure after waiting for " + ResourceUtility.getConfigTimeoutValue() + "s", e);
		} catch (WebDriverException t) {
			log.error(t.getMessage());
		}
	}
	
	
	protected void clickElementAndWait(WebElement ele) {

		CommonUtility.waitUntilElementIsDisplayed(ele);
		CommonUtility.waitUntilElementIsClickable(ele);

		try {
			ele.click();
			CommonUtility.waitForCompletePageLoad();
		} catch (TimeoutException e) {
			throw new AutomationExceptions(
					"\nERROR: Page load failure after waiting for " + ResourceUtility.getConfigTimeoutValue() + "s", e);
		} catch (WebDriverException t) {
			log.error(t.getMessage());
		}
	}
	
	
    protected void clickElementAndWaitForElement(WebElement clickElement, WebElement waitElement) {
		
    	CommonUtility.waitUntilElementIsDisplayed(clickElement);
    	CommonUtility.waitUntilElementIsClickable(clickElement);
		clickElement.click();
		CommonUtility.waitUntilElementIsDisplayed(waitElement);
		CommonUtility.waitForCompletePageLoad();
	}
	
	
    protected void clickElementAndWaitForElement(By clickLocator, By waitLocator) {
		
    	CommonUtility.waitUntilElementIsClickable(clickLocator);
    	CommonUtility.waitUntilElementIsDisplayed(clickLocator).click();
    	CommonUtility.waitUntilElementIsDisplayed(waitLocator);
    	CommonUtility.waitForCompletePageLoad();
	}
    
    
    protected void WaitUntilElementIsEnabled(By locator, int counter, long milliSeconds) {
    	
    	int waitCounter = counter;
    	
    	while(!CommonUtility.isEnabled(locator)) {
			CommonUtility.waitForMillis(milliSeconds);
			waitCounter++;
			
			if(waitCounter>10) {				
				throw new TimeoutException("\nERROR: Element "+locator.toString()+ " was not enabled even after "+ (waitCounter * milliSeconds) + "ms");
			}
		}	
    }
    
    
    protected void WaitUntilElementIsEnabled(WebElement element, int counter, long milliSeconds) {
    	
    	int waitCounter=counter;
    	
    	while(!element.isEnabled()) {
			CommonUtility.waitForMillis(milliSeconds);
			waitCounter++;
			
			if(waitCounter>10) {				
				throw new TimeoutException("\nERROR: Element "+element.toString()+ " was not enabled even after "+ (waitCounter * milliSeconds) + "ms");
			}
		}	
    }
    
    
    
    
    
}
