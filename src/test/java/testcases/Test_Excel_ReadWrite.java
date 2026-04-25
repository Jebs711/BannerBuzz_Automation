package testcases;


import org.apache.logging.log4j.Logger;
import org.testng.annotations.Test;

import base.BaseClass;
import dataProvider.CustomDataProvider;
import dataProvider.ExcelFileUtility;
import pageObjects.ProductDetailsPage;
import utility.LoggerUtility;

public class Test_Excel_ReadWrite extends BaseClass {
	
	private static final Logger log = LoggerUtility.getLogger(Test_Excel_ReadWrite.class);
	
	@Test(dataProvider = "ProductDetailsExcel",dataProviderClass = CustomDataProvider.class,groups = {"ExcelReadWriteTest","ReadWriteTests"})
	public void readExcelAndWriteBackProductPrice(int rowNum, String product, String productURL) {
		
		log.info("Product : "+ product + ", Product URL : "+productURL);
		ProductDetailsPage productDetails = new ProductDetailsPage(driver);
		productDetails.navigateToProductDetailsPage(productURL);
		String price = productDetails.getProductPrice();
		ExcelFileUtility.writeProductPrice(price, rowNum);  //Write back to the same row
	
	} 
}
