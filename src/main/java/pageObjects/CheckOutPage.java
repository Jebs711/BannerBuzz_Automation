package pageObjects;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import base.BasePage;
import utility.CommonUtility;
import utility.LoggerUtility;

public class CheckOutPage extends BasePage {
	
	private static final Logger log = LoggerUtility.getLogger(CheckOutPage.class);
	
	WebDriver driver;
	
	public CheckOutPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
	}

	
	private static By ele_CartListContainer            = By.cssSelector("div[class*='cartMainBox']"); 
	private static By btn_ProceedToCheckoutButton      = By.xpath("//button[text()='Proceed to Checkout']");
	private static By btn_PlaceYourOrderButton         = By.xpath("//button[text()='Place Your Order']");
	
	              
	public void placeOrder() {
		
		CommonUtility.waitUntilElementIsDisplayed(ele_CartListContainer);
		CommonUtility.waitUntilElementIsClickable(btn_ProceedToCheckoutButton);
		log.info("Clicked on "+ CommonUtility.findElement(btn_ProceedToCheckoutButton).getText()+ " button");
		CommonUtility.waitUntilElementIsDisplayed(btn_ProceedToCheckoutButton).click();
		CommonUtility.waitForCompletePageLoad();
		CommonUtility.waitUntilElementIsDisplayed(btn_PlaceYourOrderButton);
		clickElementAndWait(btn_PlaceYourOrderButton);
		log.info("Order is placed sucessfully");	
	}
	

}
