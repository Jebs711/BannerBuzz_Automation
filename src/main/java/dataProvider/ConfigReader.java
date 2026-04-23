package dataProvider;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import org.apache.logging.log4j.Logger;

import utility.LoggerUtility;

public class ConfigReader {
	
	private static final String DEFAULT_CONFIG = "Config\\config.properties";
	
	private static final Logger log = LoggerUtility.getLogger(ConfigReader.class);
	
	
	public static String getPropertyValue(String key) {
		
		File src = new File(DEFAULT_CONFIG);
		Properties pro = null;
		
		try {
			FileInputStream fis = new FileInputStream(src);
			pro = new Properties();
			pro.load(fis);
		} catch (FileNotFoundException e) {
			log.error("Could not found the file "+e.getMessage());
		} catch (IOException e) {
			log.error("Could not load the file or eror while reading the file "+e.getMessage());
		}
		
		return pro.getProperty(key);
	}  

}
