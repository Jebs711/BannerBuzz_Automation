package implCapabilities;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.MutableCapabilities;
import org.openqa.selenium.chrome.ChromeOptions;

import base.BaseCapabilities;

public class ChromeCapabilities implements BaseCapabilities {
	
	public MutableCapabilities getOptions(String browser) {
		
        ChromeOptions options = new ChromeOptions();
		
		options.addArguments("--start-maximized");
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-geolocation");
		
		if(browser.equalsIgnoreCase("headless")) {
			options.addArguments("--headless=new");
			options.addArguments("--window-size=1920,1080");
			options.addArguments("--no-sandbox");
			options.addArguments("--disable-dev-shm-usage");
			options.addArguments("--disable-gpu");   // ensures that Chrome uses software-based rendering instead of relying on your computer's graphics card. Also in Docker, where no physical GPU is present. 
		}
		
		Map<String, Object> prefs = new HashMap<String, Object>();
		
        // 1 = Allow, 2 = Block, 0 = Default/Ask

		//The browser will not show the "Know your location" prompt.
        prefs.put("profile.default_content_setting_values.geolocation", 2);
		
		//Sets browser notifications to Block (the value 2 represents "Block").
		//This prevents the "This site wants to show notifications" permission pop-up from appearing and blocking your automation script.
		prefs.put("profile.default_content_setting_values.notifications", 2);
		
		options.setExperimentalOption("prefs", prefs);
		
		return options;
	}

}
