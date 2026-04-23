package pageObjects;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import base.BasePage;
import factory.BrowserFactory;
import utility.CommonUtility;
import utility.LoggerUtility;

public class ProductListingPage extends BasePage {
	
	private static final Logger log = LoggerUtility.getLogger(HomePage.class);
	
	WebDriver driver;
	
	public ProductListingPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
	}
	
	
	private static By lnk_DieCutWindowDecals    = By.xpath("//a[@class='cProductName' and contains(@href,'die-cut-window-decals')]");
	private static By img_WindowSignsBanner     = By.xpath("//img[contains(@src,'Window-Signs')]");
	
	
	public ProductDetailsPage selectWindowSignProductOnListingPage() {
		
		CommonUtility.waitUntilElementIsDisplayed(img_WindowSignsBanner);
		CommonUtility.scrollToElementVertically(CommonUtility.findElement(lnk_DieCutWindowDecals));
		CommonUtility.waitUntilElementIsClickable(CommonUtility.findElement(lnk_DieCutWindowDecals));
		log.info("Product selected from all Window Signs : "+ CommonUtility.findElement(lnk_DieCutWindowDecals).getText());
		String parentWindowHandle = BrowserFactory.getDriver().getWindowHandle();
		log.info("Parent WindowHandle : "+parentWindowHandle);
		clickElementAndWait(lnk_DieCutWindowDecals);
		CommonUtility.waitForSwitchWindow(2);
		CommonUtility.switchToWindow();
		
		return new ProductDetailsPage(driver);
	}
	
	
	
	

}
