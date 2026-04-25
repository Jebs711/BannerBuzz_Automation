/*
 *  - CSV files cannot be updated in-place like Excel (cannot update single cell)
 *  - You must read → modify in memory → rewrite entire file
 */

package testcases;

import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseClass;
import dataProvider.CSVFileUtility;
import dataProvider.CustomDataProvider;
import pageObjects.ProductDetailsPage;
import utility.LoggerUtility;

public class Test_CSV_ReadWrite extends BaseClass {
	
	private static final Logger log = LoggerUtility.getLogger(Test_CSV_ReadWrite.class);
	
	
	@Test(dataProvider = "ProductDetailsCSV",dataProviderClass = CustomDataProvider.class,groups = {"CSVReadWriteTest","ReadWriteTests"})
	public void readCSVAndWriteBackProductPrice(int rowNum, String product, String productURL) {
		
		log.info("Product : "+ product + ", Product URL : "+productURL);
		ProductDetailsPage productDetails = new ProductDetailsPage(driver);
		productDetails.navigateToProductDetailsPage(productURL);
		String price = productDetails.getProductPrice();
		CSVFileUtility.writeToCSV(rowNum, price);
	}
	
}
