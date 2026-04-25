package testcases;

import org.testng.annotations.Test;

import base.BaseClass;
import pageObjects.CheckOutPage;
import pageObjects.HomePage;
import pageObjects.ProductDetailsPage;
import pageObjects.ProductListingPage;

public class Test_WindowSign_Purchase extends BaseClass {
	
	@Test(groups= {"WindowSignPurchaseTest","ProductPurchaseTests"})
	public void verifyWindowSignEndToEndPurchase() {
		
		HomePage homePage = new HomePage(driver);
		homePage.navigateToHomePage();
		
		ProductListingPage productListing = homePage.selectWindowSignProduct();
		
		ProductDetailsPage productDetails = productListing.selectWindowSignProductOnListingPage();
		productDetails.configureWindowSignProductOptions();
		CheckOutPage checkout = productDetails.addItemsToCart(5);
		checkout.placeOrder();
	}
}
