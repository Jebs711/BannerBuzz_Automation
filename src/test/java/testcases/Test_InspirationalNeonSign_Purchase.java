package testcases;

import org.testng.annotations.Test;

import base.BaseClass;
import pageObjects.CheckOutPage;
import pageObjects.HomePage;
import pageObjects.ProductDetailsPage;

public class Test_InspirationalNeonSign_Purchase extends BaseClass {
	
	@Test(groups= {"NeonSignPurchaseTest","ProductPurchaseTests"})
	public void verifyInspirationalNeonSignEndToEndPurchase() {
		
		HomePage homePage = new HomePage(driver);
		homePage.navigateToHomePage();
		ProductDetailsPage product= homePage.selectInspirationalNeonSignProduct();
		
		product.configureInspirationalNeonSignProductOptions();
		CheckOutPage checkout = product.addItemsToCart(5);
		
		checkout.placeOrder();
	}
	

}
