/*
 *  - If you are on the Home Page and click a product to go to the Product Page, the Home Page method should return the new page object.
 *  - It is called Method Chaining, which is a design pattern ->  where each method returns an object, allowing you to "chain" actions together like a sentence.
 *  - In the context of Page Objects, it means a method on one page returns the instance of the next page the user lands on.
 *  
 *    // You start at Home, and the code "flows" to the next page automatically
 *    
 *    new HomePage(driver)
 *    .searchAndSelectProduct("Neon Sign")  // Returns ProductDetailsPage
 *    .selectSize("Large")                  // Method inside ProductDetailsPage
 *    .addToCart();
 * 
 *  - If a method doesn't change the page (like typing text into a field), it should usually return this (the current page object), 
 *    so you can keep chaining actions on the same page.
 *    
 */


package pageObjects;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utility.CommonUtility;
import utility.LoggerUtility;
import utility.ResourceUtility;
import base.BasePage;

public class HomePage extends BasePage {
	
	private static final Logger log = LoggerUtility.getLogger(HomePage.class);
	
	//Home > LED Signs & Letters > LED Neon Signs > Decorative Neon Signs > Inspirational Neon Signs

	WebDriver driver;
	
	public HomePage(WebDriver driver) {
		super(driver);
		this.driver=driver;
	}
	
	private static By lnk_LEDSignLetterText            = By.xpath("//a[text()='LED Signs & Letters']");
	private static By lnk_InspirationalSignText        = By.xpath("//a[text()='Inspirational Neon Signs']");
//	private static By txt_ProductSearch                = By.cssSelector("input[aria-label='Search']");
//	private static By pop_subscribePopUp               = By.className("subscribePopup");
	private static By btn_closePopUpButton             = By.className("closebtn");
	private static By txt_WindowSignsText              = By.xpath("//span[text()='Window Signs']");
	
	
	public void navigateToHomePage() {
		
		String appUrl = ResourceUtility.getApplicationUrl();
		log.info("Application URL : "+ appUrl);
		CommonUtility.navigateURL(appUrl);
		
		if(!CommonUtility.findElements(btn_closePopUpButton).isEmpty()) {
			clickElementAndWait(btn_closePopUpButton);	
			log.info("Select country popup closed");
		}

	}
	
	//If you are on the Home Page and click a product to go to the Product Page, the Home Page method should return the new page object.
	public ProductDetailsPage selectInspirationalNeonSignProduct() {
		
		CommonUtility.mouseHoverElement(lnk_LEDSignLetterText);
		clickElementAndWait(lnk_InspirationalSignText);
		log.info("Product type selected : "+ CommonUtility.findElement(lnk_InspirationalSignText).getText());
		
		return new ProductDetailsPage(driver);
	}
	
	
	public ProductListingPage selectWindowSignProduct() {
		
		CommonUtility.scrollToElementVertically(CommonUtility.findElement(txt_WindowSignsText));
		clickElementAndWait(txt_WindowSignsText);
		log.info("Product type selected : "+ CommonUtility.findElement(txt_WindowSignsText).getText());
		
		return new ProductListingPage(driver);
	}
}
