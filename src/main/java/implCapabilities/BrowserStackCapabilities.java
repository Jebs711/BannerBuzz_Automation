package implCapabilities;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.MutableCapabilities;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.ie.InternetExplorerOptions;
import org.openqa.selenium.remote.DesiredCapabilities;

import base.BaseCapabilities;
import dataProvider.ConfigReader;
import utility.ResourceUtility;

public class BrowserStackCapabilities implements BaseCapabilities{

	@Override
	public MutableCapabilities getOptions(String browser) {
		
		Map<String, Object> bstackOptions = new HashMap<String, Object>();
		
		String userName = ConfigReader.getPropertyValue("remote.test.username");
		String password = ConfigReader.getPropertyValue("remote.test.password");

        bstackOptions.put("os", "Windows");
        bstackOptions.put("osVersion", "11");
		bstackOptions.put("userName", userName);
        bstackOptions.put("accessKey", password);
        bstackOptions.put("buildName", "LatestBuild_220326"); 
        bstackOptions.put("sessionName", "Practical Assignment Practice");
        
        if(browser.equalsIgnoreCase("chrome")) {
        	
        	ChromeOptions chromeOptions = new ChromeOptions();
        	chromeOptions.setBrowserVersion("latest"); 
        	
        	Map<String, Object> prefs = new HashMap<String, Object>();
        	
            prefs.put("profile.default_content_setting_values.geolocation", 2);
            prefs.put("profile.default_content_setting_values.notifications", 2);
            
            chromeOptions.setExperimentalOption("prefs", prefs);
        	
        	chromeOptions.setCapability("bstack:options", bstackOptions);
        	
        	return chromeOptions;
        
        } else if(browser.equalsIgnoreCase("firefox")) {
        	
        	FirefoxOptions firefoxOptions = new FirefoxOptions();
        	
        	firefoxOptions.setBrowserVersion("latest");
        	
            // Disable pop-ups via preferences
        	firefoxOptions.addPreference("geo.enabled", false);
        	firefoxOptions.addPreference("dom.webnotifications.enabled", false);
        	
        	firefoxOptions.setCapability("bstack:options", bstackOptions);
        	
        	return firefoxOptions;
        	
        } else if(browser.equalsIgnoreCase("IE")) {
        	
        	InternetExplorerOptions ieOptions = new InternetExplorerOptions();
        	
        	//Add capabilities
        	
        	return ieOptions;
        }
        
		return null;
	}
}
