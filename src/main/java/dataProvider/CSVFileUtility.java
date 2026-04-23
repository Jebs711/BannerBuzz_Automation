/*
 *  - CSV files cannot be updated in-place like Excel (cannot update single cell)
 *  - You must read → modify in memory → rewrite entire file
 */

package dataProvider;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

import org.apache.logging.log4j.Logger;

import com.opencsv.CSVReader;
import com.opencsv.CSVWriter;
import com.opencsv.exceptions.CsvException;

import constants.DataProviderConstants;
import utility.LoggerUtility;

public class CSVFileUtility {
	
	private static final Logger log = LoggerUtility.getLogger(CSVFileUtility.class);
	
	
	public static Object[][] readCSVData() {
		
		Object[][] arr = new Object[0][0];
		
		String filePath = DataProviderConstants.CSVConstants.CSV_FILE_PATH;
		
		try (FileReader fileReader = new FileReader(new File(filePath));
			 CSVReader reader = new CSVReader(fileReader)) {
			
//			String[] arr = reader.readNext();
//			reader.skip(1);
			
			List<String[]> data = reader.readAll();
			
			
			int row = data.size();
			int column = data.get(0).length;
			
			arr = new Object[row-1][column];
			
			for(int i=0;i<row-1;i++) {
				
				arr[i][0] = i+1;
				
				for(int j=0;j<column-1;j++) {
					
					arr[i][j+1] = data.get(i+1)[j];	
				}	
			}
			
		} catch (FileNotFoundException e) {
			throw new RuntimeException("CSV file not found at path : " + filePath, e);
		} catch (IOException e) {
			throw new RuntimeException("I/O error while reading CSV file : " + filePath, e);
		} catch (CsvException e) {
			throw new RuntimeException("Error parsing CSV file : " + filePath, e);
		} 
		
	return arr;
	}
	
	
	
	public static void writeToCSV(int rowNum, String price) {
		
		try (FileReader fileReader = new FileReader(new File(DataProviderConstants.CSVConstants.CSV_FILE_PATH));
			 CSVReader reader = new CSVReader(fileReader)) {
			
			List<String[]> data = reader.readAll();
			
			int colNum = -1;
			
			String[] header = data.get(0);
			
			for(int i=0;i<header.length;i++) {
				
				log.info("Header : ["+header[i] +"]");
				
				if(header[i].trim().equals(DataProviderConstants.CSVConstants.CSV_COL_PRICE)) {
					colNum = i;
					break;					
				}	
			}
			
			if(colNum ==-1)
				throw new RuntimeException("Price column not found");
			
			data.get(rowNum)[colNum] = price;
			
			
			try(FileWriter writer = new FileWriter(new File(DataProviderConstants.CSVConstants.CSV_FILE_PATH));
				CSVWriter csvWriter = new CSVWriter(writer)) {

				csvWriter.writeAll(data);
			}
		} catch (IOException e) {
			log.error("I/O error while reading/writing CSV file at path: " + DataProviderConstants.CSVConstants.CSV_FILE_PATH, e);
			throw new RuntimeException("Failed to update CSV file at path: " + DataProviderConstants.CSVConstants.CSV_FILE_PATH, e);
		} catch (CsvException e) {
			log.error("CSV parsing error at path : " + DataProviderConstants.CSVConstants.CSV_FILE_PATH, e);
			throw new RuntimeException("Error parsing CSV file at path: " + DataProviderConstants.CSVConstants.CSV_FILE_PATH, e);
		}
	}
	
}
