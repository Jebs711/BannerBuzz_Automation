/*
 *  => if you MUST keep both, use this checklist : 
 *  
 *  1. Is it a pure Selenium/Java wrapper? (e.g., Thread.sleep or wait.until) → CommonUtility
 *  2. Does it involve a sequence of actions? (e.g., wait + click + wait for page load) → BasePage.
 *  3. Is it used by non-page classes? (e.g., a ScreenshotListener) → CommonUtility 
 *  
 *  
 *  - Wait Wrappers (isDisplayed, isClickable): Move to CommonUtility (Static)
 *  - Visuals (highlightElement): Move to CommonUtility (Static)
 *  - Complex Actions (clickElementAndWait): Move to BasePage (Inherited).
 *  - Assertions (textIsChanged): Move to BasePage (Inherited).
 * 
 */


package utility;

import java.io.File;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Set;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import factory.BrowserFactory;

public class CommonUtility {
	
	private static final Logger log = LoggerUtility.getLogger(CommonUtility.class);
	
	
	private static WebDriverWait getWait() {
		
		return new WebDriverWait(BrowserFactory.getDriver(), Duration.ofSeconds(Integer.parseInt(ResourceUtility.getConfigTimeoutValue())));
	}
	
	
	public static void navigateURL(String url) {
		
		log.info("Navigating to URL: " + url);
		BrowserFactory.getDriver().get(url);
	}
	
	
	public static WebElement findElement(By locator) {
		return BrowserFactory.getDriver().findElement(locator);
	}
	
	
	public static List<WebElement> findElements(By locator) {
		return BrowserFactory.getDriver().findElements(locator);
	}
	
	
	public static void clickElement(By locator) {
		
		waitForCompletePageLoad();
		waitUntilElementIsDisplayed(locator);
		waitUntilElementIsClickable(locator);
		
		try {
			findElement(locator).click();
		} catch (WebDriverException e) {
			throw new AutomationExceptions("\nERROR: Click failure for "+ locator.toString(), e);
		}
		
	}
	
	
	public static void clickElement(WebElement element) {

		waitUntilElementIsDisplayed(element);
		waitUntilElementIsClickable(element);

		try {
			element.click();
		} catch (WebDriverException e) {
			throw new AutomationExceptions("\nERROR: Click failure for " + element.toString(), e);
		}

	}	
	
	public static WebElement highlightElement(WebDriver driver, WebElement element)
	{
		JavascriptExecutor js = (JavascriptExecutor) driver;
		
		String originalStyle = element.getAttribute("style");
		
		js.executeScript("arguments[0].setAttribute('style',arguments[1])",element,"background : yellow; border : 2px solid red;");
		
		waitForSecond(1);

		js.executeScript("arguments[0].setAttribute('style',arguments[1])",element,originalStyle);
		
		return element;
	}
	
	
	public static void mouseHoverElement(By locator) {
		
		waitUntilElementIsDisplayed(locator);
		WebDriver driver = BrowserFactory.getDriver();
		Actions act = new Actions(driver);
		act.moveToElement(findElement(locator)).perform();
	}
	
	
	public static void mouseHoverElement(WebElement element) {
		
		WebDriver driver = BrowserFactory.getDriver();
		Actions act = new Actions(driver);
		act.moveToElement(element).perform();
	}
	
	
    public static void waitUntilElementIsInvisible(By locator) {
    	
		try {
			getWait().until(ExpectedConditions.invisibilityOfElementLocated(locator));			
		} catch (TimeoutException e) {
			throw new AutomationExceptions("\nERROR: Timeout after 30s for invisibility of "+ locator.toString(), e);
		}
    }
    
    
    public static void waitUntilElementIsInvisible(WebElement element) {
    	
		try {
			getWait().until(ExpectedConditions.invisibilityOf(element));			
		} catch (TimeoutException e) {
			throw new AutomationExceptions("\nERROR: Timeout after 30s for invisibility of "+ element.toString(), e);
		}
    }
	
	public static WebElement waitUntilElementIsDisplayed(By locator) {
		
		return getWait().until(ExpectedConditions.visibilityOfElementLocated(locator));
	}
	
	
	
    public static WebElement waitUntilElementIsDisplayed(By locator, int timeOut) {
		
		return getWait().until(ExpectedConditions.visibilityOfElementLocated(locator));	
	}
    
    
   
	public static void waitUntilElementIsDisplayed(WebElement element) {

		getWait().until(ExpectedConditions.visibilityOf(element));
	}
	
	
	
	public static void waitUntilElementIsDisplayed(WebElement element, int timeOut) {

		getWait().until(ExpectedConditions.visibilityOf(element));
	}
	
	
	
	public static void waitUntilElementIsPresent(By locator) {

		getWait().until(ExpectedConditions.presenceOfElementLocated(locator));
	}
	
	
	
	public static void waitUntilElementIsPresent(By locator, int timeOut) {

		getWait().until(ExpectedConditions.presenceOfElementLocated(locator));
	}
	
	
	
	public static WebElement waitUntilElementIsClickable(By locator) {
		
		try {
			return getWait().until(ExpectedConditions.elementToBeClickable(locator));			
		} catch (TimeoutException e) {
			throw new AutomationExceptions("\nERROR: Element was not clickable after timeout of "+ ResourceUtility.getConfigTimeoutValue() +"s", e);
		} catch (WebDriverException w) {
			throw new AutomationExceptions("WebDriver error occurred while waiting for element to be clickable : " + locator.toString(), w);
		}
	}
	
	
	
	public static void waitUntilElementIsClickable(WebElement element) {
		
		try {
			getWait().until(ExpectedConditions.elementToBeClickable(element));			
		} catch (TimeoutException e) {
			throw new AutomationExceptions("\nERROR: Element was not clickable after timeout of "+ ResourceUtility.getConfigTimeoutValue() +"s", e);
		} catch (WebDriverException w) {
			throw new AutomationExceptions("WebDriver error occurred while waiting for element to be clickable : " + element.toString(), w);
		}	
	}
	
	
	public static boolean isSelected(By locator) {
		
		try {
			return findElement(locator).isSelected();
		} catch (Throwable t) {
			return false;
		}
	}
	
	
    public static boolean isSelected(WebElement element) {
		
		try {
			return element.isSelected();
		} catch (Throwable t) {
			return false;
		}
	}
    
    
    public static boolean isDisplayed(By locator) {
    	
    	try {
			return findElement(locator).isDisplayed();
		} catch (Throwable t) {
			return false;
		}
    }
    
    
    public static boolean isDisplayed(WebElement element) {
    	
    	try {
			return element.isDisplayed();
		} catch (Throwable t) {
			return false;
		}
    }
    
    
    public static boolean isEnabled(By locator) {
    	
    	if(isDisplayed(locator))
    		return findElement(locator).isEnabled();
    	else
    		return false;
    }
	
	
	public static void clickElementIfEnabled(By locator) {
		
		if(isEnabled(locator)) {
			clickElement(locator);
		}
	}
	
	
	public static void waitUntilElementContainsText(WebElement element, String text) {
		
		try {
			getWait().until(ExpectedConditions.textToBePresentInElement(element, text));			
		} catch (TimeoutException e) {
			throw new AutomationExceptions("\nERROR: Timeout after 30s for text " + text + " to be available in "+element.toString(), e);
		}
	}
	
	
    public static void waitUntilElementContainsText(By locator, String text) {
		
		try {
			getWait().until(ExpectedConditions.textToBePresentInElementLocated(locator, text));			
		} catch (TimeoutException e) {
			throw new AutomationExceptions("\nERROR: Timeout after 30s for text " + text + " to be available in "+locator.toString(), e);
		}
	}
	
    
    public static void waitUntilElementTextIsChanged(WebElement element, String text) {
    	
		try {
			getWait().until(ExpectedConditions.not(ExpectedConditions.textToBePresentInElement(element, text)));
		} catch (TimeoutException e) {
			throw new AutomationExceptions("\nERROR: Timeout after 30s for text " + text + " to be changed in "+element.toString(), e);
		}	
    }
    
    
    public static void waitUntilElementTextIsChanged(By locator, String text) {
    	
		try {
			getWait().until(ExpectedConditions.not(ExpectedConditions.textToBePresentInElementLocated(locator, text)));
		} catch (TimeoutException e) {
			throw new AutomationExceptions("\nERROR: Timeout after 30s for text " + text + " to be changed in "+locator.toString(), e);
		}	
    }
    
    
    public static void waitForAttributeValueToBe(By locator, String attribute, String value) {
    	
    	try {
        	getWait().until(ExpectedConditions.attributeToBe(locator, attribute, value));
		} catch (TimeoutException e) {
			throw new AutomationExceptions("\nERROR: Timeout after 30s for attribute " + attribute + "value to be " + value + " in " +locator.toString(), e);
		}
    }
    
    
	public static void waitForAttributeValueToBe(WebElement element, String attribute, String value) {

		try {
			getWait().until(ExpectedConditions.attributeToBe(element, attribute, value));
		} catch (TimeoutException e) {
			throw new AutomationExceptions("\nERROR: Timeout after 30s for attribute " + attribute + "value to be " + value + " in " +element.toString(), e);
		}
	}
	
	
	public static void waitForSwitchWindow(int numberOfWindows) {
		
		try {
			getWait().until(ExpectedConditions.numberOfWindowsToBe(numberOfWindows));
			log.info("Number of windows after wait : " + BrowserFactory.getDriver().getWindowHandles().size());
		} catch (TimeoutException e) {
			throw new AutomationExceptions("\nERROR: Unable to open/close window(s) to be "+ numberOfWindows, e);
		}
	}
	
	
	public static void closeCurrentWindow() {
		
		BrowserFactory.getDriver().close();
	}
	
	
	public static String getCurrentWindow() {
		
		return BrowserFactory.getDriver().getWindowHandle();
	}
	
	
	public static Set<String> getWindowHandles() {
		
		return BrowserFactory.getDriver().getWindowHandles();
	}
	
	
	public static void switchToPreviousWindow(String parentHandle) {
		
		BrowserFactory.getDriver().switchTo().window(parentHandle);
	}
	
	
	public static void switchToWindow(String handle) {
		
		BrowserFactory.getDriver().switchTo().window(handle);
	}
	
	
	public static void switchToWindow() {
		
		ArrayList<String> listHandles = new ArrayList<String>(CommonUtility.getWindowHandles());
		log.info("Number of Windows found : " + listHandles.size());
		log.info("First window handle before switch window : "+listHandles.get(0));
		switchToWindow(listHandles.get(1));
		log.info("After switch active window handle : "+getCurrentWindow());
	}
	
	
	public static void switchToThirdWindow(String parentHandle1, String parentHandle2) {
		
		waitForSwitchWindow(3);
		Set<String> windowHandles = getWindowHandles();
		
		for(String windowHandle : windowHandles) {
			
			if(!windowHandle.equals(parentHandle1) && !windowHandle.equals(parentHandle2)) {
				switchToWindow(windowHandle);
				log.info("switchToThirdWindow() Title : "+ BrowserFactory.getDriver().getTitle());
				break;
			}
		}
	}
	
	
	public static void opneNewTab() {
		
		BrowserFactory.getDriver().switchTo().newWindow(WindowType.TAB);
		waitForCompletePageLoad();
	}
	
	
	public static void scrollToElementHorizontally(WebElement element) {
		
	    ((JavascriptExecutor) BrowserFactory.getDriver()).executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center', inline: 'center'});",element);
	    waitForSecond(1.5);
	}
	
	
	public static void scrollToElementVertically(WebElement element) {
		
	    ((JavascriptExecutor) BrowserFactory.getDriver()).executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center', inline: 'nearest'});",element);
	    waitForSecond(1);
	}
	
	
	public static void getCurrentDataAndTime() {
		
		
		
		
	}
	
		
	public static void waitForSecond(double seconds)
	{	
		if(!(seconds>0))
		{
			log.warn("waitForSecond method called on non-positive value: {}",seconds);
		}
		
		try
		{
			Thread.sleep((long) seconds*1000);
		} catch (InterruptedException e)
		{
			log.error("Thread interrupted while waiting for {} s", seconds, e);
		} 
	}
	
	
	public static void waitForMillis(long milliSeconds)
	{
		if(!(milliSeconds>0))
		{
			log.warn("waitForMillis method called on non-positive value: {}",milliSeconds);
		}
		
		try {
			Thread.sleep(milliSeconds);
		} catch (InterruptedException e) 
		{
			log.error("Thread interrupted while waiting for {} ms", milliSeconds, e);
		}
	}
	
	
	public static String getCurrentDateAndTime() {
		
		Date today = new Date();
		DateFormat df = new SimpleDateFormat("HH-mm-ss_dd_MM_yy");
		return df.format(today);
	}
	
	
	public static WebDriver waitForCompletePageLoad() {
		
		WebDriver driver = BrowserFactory.getDriver();
		
	    try {
	    	getWait().until(waitForReadyState());
	    } catch (TimeoutException e) {
	        throw new AutomationExceptions("\nERROR: Page load failure after waiting for "+ ResourceUtility.getConfigTimeoutValue() +"s", e);
	    	
	    }

	    try {
	    	getWait().until(waitForAjaxComplete());
	    } catch (TimeoutException e) {
	        throw new AutomationExceptions("\nERROR: Ajax Stuck failure after waiting for "+ ResourceUtility.getConfigTimeoutValue() +"s", e);
	    }	
	    return driver;
	}
	
	
    private static ExpectedCondition<Boolean> waitForReadyState() {
    	
    	
		/*
		 * return new ExpectedCondition<Boolean>() {
		 * 
		 * public Boolean apply(WebDriver driver) { 
		 * 
		 *   try { 
		 *       return (Boolean) ((JavascriptExecutor) driver).executeScript("return document.readyState == 'complete'");
		 *   } catch (Throwable t) { 
		 *       return true;
		 *   }
		 *   }
		 * };
		 * 
		 */
		
		return d -> {	
				
				try {
					return (Boolean) ((JavascriptExecutor) d).executeScript("return document.readyState == 'complete'");
				} catch (Throwable t) {
					return true;
				}
		};
		
	}
    
    
    
    private static ExpectedCondition<Boolean> waitForAjaxComplete() { 
    	
   /*
    	return new ExpectedCondition<Boolean>() {
    		
    		public Boolean apply(WebDriver driver) {
    			
    			try {
					return (Boolean) ((JavascriptExecutor) driver).executeScript("return (typeof jQuery == 'undefined') || (window.jQuery.active == 0)");
				} catch (Throwable t) {
					return true;
				}
    		}
    	};  
   */
    	
    	// typeof jQuery == 'undefined': This prevents your script from crashing on modern sites that don't use jQuery. It checks for the library's existence first.
    	// If jQuery is not used,  it returns true. This is correct because you shouldn't wait for a library that isn't there.
    	
    	//window.jQuery.active == 0  ->  all AJAX requests have finished, and no new ones have started yet
    	//window.jQuery.active > 0   ->  At least one AJAX request is currently in progress 
    	
    	
    	
	    return d -> {

		    try {
			    return (Boolean) ((JavascriptExecutor) d).executeScript("return (typeof jQuery == 'undefined') || (window.jQuery.active == 0)");
		    }
		    catch (Throwable t) {
			    return true;
		    }
	    };
    }
    
    
    public static void clickElementUsingJS(By locator) {
    	
    	WebElement element = findElement(locator);
    	JavascriptExecutor js = (JavascriptExecutor) BrowserFactory.getDriver();
    	js.executeScript("arguments[0].click();",element);
    }
    
    
    public static void clickElementUsingJS(WebElement element) {
    	
    	JavascriptExecutor js = (JavascriptExecutor) BrowserFactory.getDriver();
    	js.executeScript("arguments[0].click();",element);
    }
    
    
    public static String captureVisibleViewportScreenshotInBase64(WebDriver driver) {
    	
    	TakesScreenshot ts = (TakesScreenshot) driver;
    	String base64 = ts.getScreenshotAs(OutputType.BASE64);
    	return base64;	
    }
    
    
    public static void captureVisibleViewportScreenshot(WebDriver driver) {
    	
    	TakesScreenshot ts = (TakesScreenshot) driver;
    	File source = ts.getScreenshotAs(OutputType.FILE);
    	try {
			FileHandler.copy(source, new File(System.getProperty("user.dir")+"\\Screenshots"));
		} catch (IOException e) {
			throw new RuntimeException("IO Exception ocuured while copying file", e);
		}
    }
        
}
