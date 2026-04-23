package constants;


public class DataProviderConstants {

	 public static class ExcelConstants {

		public static final String EXCEL_FILE_PATH           = System.getProperty("user.dir") + "\\TestData\\Bannerbuzz.xlsx";
		public static final String SHEET_PRODUCT             = "Product_Details";
		public static final String PRODUCT_SHEET_COL_PRICE   = "Product_Price (in $)";
		public static final String PRODUCT_SHEET_COL_PRODUCT = "Product";
		public static final String PRODUCT_SHEET_COL_URL     = "Product_URL";
	 } 
	 
	 
	 
	 public static class CSVConstants {
		 
	    public static final String CSV_FILE_PATH             = System.getProperty("user.dir")+"\\TestData\\Bannerbuzz.csv";
		public static final String CSV_COL_PRICE             = "Product_Price (in $)";
		public static final String CSV_COL_PRODUCT           = "Product";
		public static final String CSV_COL_URL               = "Product_URL";
			 
		 
	 }

}