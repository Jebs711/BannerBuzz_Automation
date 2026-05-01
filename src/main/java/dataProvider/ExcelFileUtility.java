package dataProvider;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.logging.log4j.Logger;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import constants.DataProviderConstants;
import utility.LoggerUtility;

public class ExcelFileUtility {
	
	private static final Logger log = LoggerUtility.getLogger(ExcelFileUtility.class);
	
	
	public static Object[][] readDataFromExcelSheet(String sheetName) {
		
		Object [][] arr;
		
		XSSFWorkbook wb = null;
		
		File file = new File(DataProviderConstants.ExcelConstants.EXCEL_FILE_PATH);
		
		try(FileInputStream fis = new FileInputStream(file)) {
		
			if(wb == null) {
				wb = new XSSFWorkbook(fis);				
			}
			
			XSSFSheet sheet = wb.getSheet(sheetName);
			
			int row = sheet.getPhysicalNumberOfRows();
			int column = sheet.getRow(0).getPhysicalNumberOfCells();
			
			arr = new Object[row-1][column];  //For adding rowNum at the first column
			
			for (int i = 0; i < row-1; i++) {
				
				arr[i][0] = i+1;
				
				for (int j = 0; j < column-1; j++) {
					arr[i][j+1] = getCellData(sheet, i+1, j);
				}
			}
			wb.close();
		} catch (IOException e) {
			log.error("Error loading Excel file", e);
			throw new RuntimeException("Excel read failure", e);
		} 
		return arr;
	}
	
	
	public static String getCellData(XSSFSheet sheet, int row, int column) {
		
		XSSFCell cell = sheet.getRow(row).getCell(column);
		String data="";
		CellType cellType = cell.getCellType();
		
		switch (cellType) {
		
		case STRING:
			
			data = cell.getStringCellValue();
			break;
		
		case NUMERIC:
			
			Double doubleCell = cell.getNumericCellValue();
			data = String.valueOf(doubleCell);
			break;
			
		case BOOLEAN:
			
			Boolean booleanCell = cell.getBooleanCellValue();
			data = String.valueOf(booleanCell);
			break;
			
		default:
		
			log.warn("Unknown or Blank Cell");
		}
		return data;
	}
	
	
	public static int getColumnIndex(XSSFSheet sheet, String columnName) {
		
		XSSFRow header = sheet.getRow(0);
		
		for(int i=0;i<header.getLastCellNum();i++) {
			
			XSSFCell cell = header.getCell(i);
			if(cell.getStringCellValue().equals(columnName)) {
				return i;
			}
		}
		throw new RuntimeException("Column not found : "+ columnName);
	}

	
	
public static void writeProductPrice(String price, int rowNum) {
		
		try (FileInputStream fis = new FileInputStream(new File(DataProviderConstants.ExcelConstants.EXCEL_FILE_PATH));
			 XSSFWorkbook wb = new XSSFWorkbook(fis)) {
				
				XSSFSheet sheet = wb.getSheet(DataProviderConstants.ExcelConstants.SHEET_PRODUCT);
				
				int columnNum = getColumnIndex(sheet, DataProviderConstants.ExcelConstants.PRODUCT_SHEET_COL_PRICE);
				
				XSSFRow row = sheet.getRow(rowNum);
				if(row == null)
					row = sheet.createRow(rowNum);
				
				XSSFCell cell = row.getCell(columnNum);
				
				if(cell == null)
					cell = row.createCell(columnNum);
				
				setCellValue(cell, price);
				
				FileOutputStream fos = new FileOutputStream(new File(DataProviderConstants.ExcelConstants.EXCEL_FILE_PATH));
				
				wb.write(fos);
				
				fos.close();
				
			}
			catch(FileNotFoundException e) {
				throw new RuntimeException("File not available at given path", e);
			}
			catch (IOException e) {
				throw new RuntimeException("IO exception occured while reading excel file", e);
			}
	}	

	
	
	public static void writeToExcel(String sheetName, String value, int rowNum, int columnNum) {
		
		try (FileInputStream fis = new FileInputStream(new File(DataProviderConstants.ExcelConstants.EXCEL_FILE_PATH));
			 XSSFWorkbook wb = new XSSFWorkbook(fis)) {
			
			XSSFSheet sheet = wb.getSheet(sheetName);
			
			XSSFRow row = sheet.getRow(rowNum);
			if(row == null)
				row = sheet.createRow(rowNum);
			
			XSSFCell cell = row.getCell(columnNum);
			
			if(cell == null)
				cell = row.createCell(columnNum);
			
			setCellValue(cell, value);
			
			FileOutputStream fos = new FileOutputStream(new File(DataProviderConstants.ExcelConstants.EXCEL_FILE_PATH));
			
			wb.write(fos);
			
			fos.close();
			
		}
		catch(FileNotFoundException e) {
			throw new RuntimeException("File not available at given path", e);
		}
		catch (IOException e) {
			throw new RuntimeException("IO exception occured while reading excel file", e);
		}
	}
	
	
	
	public static void setCellValue(XSSFCell cell, Object value) {
		
		if(value instanceof String)
			cell.setCellValue((String) value);
		
		else if(value instanceof Boolean)
			cell.setCellValue((Boolean) value);
		
		else if ((value instanceof Integer)) 
			cell.setCellValue((Integer)value);
	}
	
}
