package dataProvider;

import org.testng.annotations.DataProvider;

import constants.DataProviderConstants;

public class CustomDataProvider {
	
	@DataProvider(name="ProductDetailsExcel")
	public static Object[][] getProductDetailsFromExcel() {
		
		return ExcelFileUtility.readDataFromExcelSheet(DataProviderConstants.ExcelConstants.SHEET_PRODUCT);
		
	}
	
	
	@DataProvider(name="ProductDetailsCSV")
	public static Object[][] getProductDetailsFromCSV() {
		
		return CSVFileUtility.readCSVData();
		
	}

}
