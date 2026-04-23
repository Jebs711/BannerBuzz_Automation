/*
 *  Here, On line 170 => File upload element is generally <input type="file" >
 *  
 *  - It has height and width according to => Computed Section
 *  - But, it's opacity is 0 => styles > opacity: 0 
 *  
 *  - Therefore It is not visible Only present on the DOM
 *  
 *  => Therefore WaitUntilElementIsDisplayed and IsDisplayed won't work.
 *  => We need to use WaitUntilElementIsPresent
 */

package pageObjects;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.bidi.browsingcontext.Locator;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;

import utility.CommonUtility;
import utility.JavaUtility;
import utility.LocatorUtility;
import utility.LoggerUtility;
import base.BasePage;
import dataProvider.ConfigReader;

public class ProductDetailsPage extends BasePage {
	
	private static final Logger log = LoggerUtility.getLogger(ProductDetailsPage.class);
	
	WebDriver driver;
	
	public ProductDetailsPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
	}
	
	
	public int counter = 0;
	
	
	private static By img_InspirationalSignImage       = By.cssSelector("div[class='galleryLargeBox'] img[src*='inspirational-neon-signs']");
	private static By img_NothingIsImpossibleSignImage = By.cssSelector("div[class='galleryLargeBox'] img[alt='Nothing Is Impossible Neon Sign']");
	private static By lbl_StyleFirstOption             = By.cssSelector("div[class*='mediaDropBox'] label[class]:nth-child(1)");	
//	private static By lbl_NothingIsImpossible          = By.cssSelector("div[class*='mediaDropBox'] label[class]:nth-child(8)");
	private static By txt_NothingIsImpossibleSignText  = By.xpath("//span[text()='Nothing Is Impossible Neon Sign']");
	private static By ele_SelectSizeBox                = By.xpath("//div[contains(@class,'SizeTabbingBox')]");    
	private static By ele_LandscapeOrientation         = By.xpath("//span[text()='Landscape']/span");
	private static By ele_Largesize                    = By.xpath("//span[contains(text(),'Large (37 In x 17 In)')]");
	private static By txt_SelectBackboardText          = By.xpath("//span[text()='Backboard']");
	private static By txt_BackboardCutToLetters        = By.xpath("//span[text()='Cut to Letters']"); 
	private static By txt_SelectMountingText           = By.xpath("//span[text()='Mounting']");
	private static By txt_MountingHangingCable         = By.xpath("//span[text()='Hanging Cable']"); 
	private static By txt_SelectPowerAdapterText       = By.xpath("//span[text()='Power Adapter']");
	private static By txt_PowerAdapterUK               = By.xpath("//span[text()='UK 230V']");	
	private static By txt_SelectWaterproofText         = By.xpath("//span[text()='Waterproof']");
	private static By txt_WaterproofYes                = By.xpath("//span[text()='Yes']");
	private static By btn_AddToCart                    = By.xpath("//button[text()='Add to Cart']");
	private static By ele_SideMiniCartContainer        = By.xpath("//div[@class='MainpopupMinicart']");  
	private static By ele_CartItems                    = By.cssSelector("li.cartItems:nth-child(1)");
	private static By btn_ItemIncrementButton          = By.cssSelector("button[class='linkButton plusBtn']");
	private static By ele_Loader                       = By.cssSelector("div[class='loader'] img[src*='Loader-GIF-Animation.gif']");
	private static By btn_GoToCartButton               = By.xpath("//button[text()='Go To Cart']");
	
	private static By img_DieCutWindowDecalsImage      = By.cssSelector("div[class='galleryLargeBox'] img[alt='Die-Cut Opaque Window Decals']");
	private static By btn_CustomSizeButton             = By.xpath("//a[text()='Custom Size']");
	
	private static By txt_ProductWidthTextbox          = By.cssSelector("input[name='size_w']");	
	private static By txt_ProductHeightTextbox         = By.cssSelector("input[name='size_h']"); 
	private static By btn_SelectDesignMethodButton     = By.xpath("//button[text()='Select Design Method']");
	private static By ele_SelectMaterialBox            = By.cssSelector("div[class*='material'] div.slick-list");
	private static By txt_MaterialBubbleFreeVinyl      = By.xpath("//span[contains(text(),'Bubble Free Vinyl')]");
	private static By ele_SelectApplicationToolBox     = By.cssSelector("div[class*='application_tool'] div.slick-list");
	private static By txt_ApplicationToolSqueegee      = By.xpath("//span[text()='Squeegee']");
	private static By ele_InstructionBox               = By.xpath("//div[@class='formGroup'][.//label[@class='voicenotelable']]");
	private static By txt_CommentboxTextArea           = By.cssSelector("textarea[name='user_comment']");
	private static By txt_PantoneColorTextArea         = By.cssSelector("input[name='pms']");
	private static By txt_DiscountBox                  = By.cssSelector("div[class='discountSlabBox'] div.slick-list");
	private static By pop_SelectDesignMethodPopUpTitle = By.xpath("//p[text()='Select Design Method']");
	private static By ele_UploadArtwork                = By.xpath("//span[text()='Upload Artwork']");
	private static By ele_BrowseFilesSection           = By.cssSelector("div.fileUploadBox input[type='file']");
	private static By ele_UploadIcon                   = By.cssSelector("img[src*='newUAuploadIcon.png']");
//	private static By txt_UplodingProgressBar          = By.xpath("//span[contains(normalize-space(),'Uploading')]");
	
	private static By txt_NewPriceText                 = By.cssSelector("div[class='NewPriceBox'] span:nth-child(2)");
	

	
	
	public void navigateToProductDetailsPage(String url) {
		
		CommonUtility.navigateURL(url);
		CommonUtility.waitForCompletePageLoad();
	}
	
	
	public String getProductPrice() {
		
		CommonUtility.scrollToElementVertically(CommonUtility.findElement(txt_NewPriceText));
		CommonUtility.waitUntilElementIsDisplayed(txt_NewPriceText);
		String productPrice = CommonUtility.findElement(txt_NewPriceText).getText();
		log.info("Product price : " + productPrice);
		return productPrice;
	}
	
	
	public void configureInspirationalNeonSignProductOptions() {

		CommonUtility.waitUntilElementIsDisplayed(img_InspirationalSignImage);
		WebElement textElement = CommonUtility.waitUntilElementIsDisplayed(txt_NothingIsImpossibleSignText);

		CommonUtility.scrollToElementHorizontally(textElement);
		CommonUtility.waitUntilElementIsClickable(textElement);
		clickElementAndWait(textElement);

		CommonUtility.waitUntilElementContainsText(lbl_StyleFirstOption, "Nothing Is Impossible Neon Sign");
//	    CommonUtility.CommonUtility.waitUntilElementTextIsChanged(lbl_NothingIsImpossible, "Nothing Is Impossible Neon Sign");
		CommonUtility.waitUntilElementIsDisplayed(img_NothingIsImpossibleSignImage);
		log.info("Product selected from all Inspirational Neon Signs : "+ CommonUtility.findElement(lbl_StyleFirstOption).getText());

		CommonUtility.scrollToElementVertically(CommonUtility.findElement(ele_SelectSizeBox));
		clickElementAndWait(ele_LandscapeOrientation);
		CommonUtility.waitUntilElementIsClickable(ele_Largesize);
		clickElementAndWait(ele_Largesize);
		log.info("Size selected : " + CommonUtility.findElement(ele_Largesize).getText().split(" ")[0]);

		CommonUtility.scrollToElementVertically(CommonUtility.findElement(txt_SelectBackboardText));
		clickElementAndWait(txt_BackboardCutToLetters);
		log.info("Backboard selected : " + CommonUtility.findElement(txt_BackboardCutToLetters).getText());

		CommonUtility.scrollToElementVertically(CommonUtility.findElement(txt_SelectMountingText));
		clickElementAndWait(txt_MountingHangingCable);
		log.info("Mounting selected : " + CommonUtility.findElement(txt_MountingHangingCable).getText());

		CommonUtility.scrollToElementVertically(CommonUtility.findElement(txt_SelectPowerAdapterText));
		clickElementAndWait(txt_PowerAdapterUK);
		log.info("Power Adapter selected : " + CommonUtility.findElement(txt_PowerAdapterUK).getText());
		
		CommonUtility.scrollToElementVertically(CommonUtility.findElement(txt_SelectWaterproofText));
		clickElementAndWait(txt_WaterproofYes);
		log.info("Waterproof? : " + CommonUtility.findElement(txt_WaterproofYes).getText());
	}
		
	
	public void configureWindowSignProductOptions() {
		
		CommonUtility.waitUntilElementIsDisplayed(img_DieCutWindowDecalsImage);	
		CommonUtility.scrollToElementVertically(CommonUtility.findElement(ele_SelectSizeBox));
		CommonUtility.waitUntilElementIsClickable(btn_CustomSizeButton);
		clickElementAndWait(btn_CustomSizeButton);
		CommonUtility.waitForAttributeValueToBe(btn_CustomSizeButton, "class", "nav-link active");
		WebElement productWidthElement = CommonUtility.waitUntilElementIsClickable(txt_ProductWidthTextbox);
		productWidthElement.sendKeys(Keys.CONTROL,"a",Keys.BACK_SPACE);
//		productWidthElement.clear();
		productWidthElement.sendKeys(JavaUtility.getRandomNumber(2));
		CommonUtility.clickElementIfEnabled(txt_ProductHeightTextbox);
		
		WaitUntilElementIsEnabled(btn_SelectDesignMethodButton, counter, 300);
	
//		productHeightElement.clear();
		CommonUtility.findElement(txt_ProductHeightTextbox).sendKeys(Keys.CONTROL,"a",Keys.BACK_SPACE);
		CommonUtility.findElement(txt_ProductHeightTextbox).sendKeys(JavaUtility.getRandomNumber(2),Keys.TAB);
		CommonUtility.waitForCompletePageLoad();
		CommonUtility.scrollToElementVertically(CommonUtility.findElement(ele_SelectMaterialBox));
		clickElementAndWait(txt_MaterialBubbleFreeVinyl);
		
		WaitUntilElementIsEnabled(btn_SelectDesignMethodButton, counter, 300);
	
		CommonUtility.scrollToElementVertically(CommonUtility.findElement(ele_SelectApplicationToolBox));
		clickElementAndWait(txt_ApplicationToolSqueegee);
		
		WaitUntilElementIsEnabled(btn_SelectDesignMethodButton, counter, 300);
		
		CommonUtility.scrollToElementVertically(CommonUtility.findElement(ele_InstructionBox));
		WebElement pantoneColorTextAreaElement = CommonUtility.waitUntilElementIsClickable(txt_PantoneColorTextArea);
		pantoneColorTextAreaElement.click();
		pantoneColorTextAreaElement.sendKeys(JavaUtility.getRandomString(20),Keys.TAB);
		
		WaitUntilElementIsEnabled(btn_SelectDesignMethodButton, counter, 300);
		
		WebElement commentboxTextAreaElement = CommonUtility.waitUntilElementIsClickable(txt_CommentboxTextArea);
		commentboxTextAreaElement.click();
		commentboxTextAreaElement.sendKeys(JavaUtility.getRandomString(50));
		
		CommonUtility.scrollToElementVertically(CommonUtility.findElement(txt_DiscountBox));
		String index = JavaUtility.getRandomNumber(1,5);
		clickElementAndWait(LocatorUtility.getDiscountLocator(Integer.valueOf(index)));
		
		WaitUntilElementIsEnabled(btn_SelectDesignMethodButton, counter, 300);
		clickElementAndWaitForElement(btn_SelectDesignMethodButton, pop_SelectDesignMethodPopUpTitle);
		clickElementAndWait(ele_UploadArtwork);
//		WaitUntilElementIsEnabled(ele_BrowseFilesSection, counter, 300);
//		WebElement UploadFileElement =  CommonUtility.waitUntilElementIsDisplayed(ele_BrowseFilesSection);
		CommonUtility.waitUntilElementIsPresent(ele_BrowseFilesSection);
	    CommonUtility.findElement(ele_BrowseFilesSection).sendKeys(System.getProperty("user.dir")+"\\TestData\\FileUpload\\BannerBuzz_Test_UploadFile.pdf");
		CommonUtility.waitUntilElementIsDisplayed(ele_UploadIcon);
//		CommonUtility.waitUntilElementTextIsChanged(txt_UplodingProgressBar, CommonUtility.findElement(txt_UplodingProgressBar).getText().split("...")[0]);
		CommonUtility.waitUntilElementIsInvisible(ele_UploadIcon);
	}
	

	public CheckOutPage addItemsToCart(int quantity) {

		log.info("Product is ready to Add to cart");
		clickElementAndWaitForElement(btn_AddToCart, ele_SideMiniCartContainer);
		CommonUtility.waitUntilElementIsDisplayed(ele_CartItems);
		
		int index;
		
		for (index = 1; index < quantity; index++) {

			clickElementAndWaitForElement(btn_ItemIncrementButton, ele_Loader);
			CommonUtility.waitUntilElementIsInvisible(ele_Loader);
			CommonUtility.waitForCompletePageLoad();
			CommonUtility.waitUntilElementIsDisplayed(ele_CartItems);
			log.info("Quantity is increased to : "+ (index+1));
		}
		
		Assert.assertEquals(index, quantity, "Quantity Mismatch!");
		log.info("Clicked on "+ CommonUtility.findElement(btn_GoToCartButton).getText()+ " button");
		clickElementAndWait(btn_GoToCartButton);
	
		return new CheckOutPage(driver);
	}		

}
