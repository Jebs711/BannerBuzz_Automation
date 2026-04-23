package utility;

import org.openqa.selenium.By;

public class LocatorUtility {
	
	
	public static By getDiscountLocator(int index) {
		return By.cssSelector("div[class='discountSlabBox'] div.slick-list div[data-index]:nth-child("+index+")");
	}
	
	

}
