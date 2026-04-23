package implCapabilities;

import org.openqa.selenium.MutableCapabilities;
import org.openqa.selenium.firefox.FirefoxOptions;

import base.BaseCapabilities;

public class FFCapabilities implements BaseCapabilities{
	
public MutableCapabilities getOptions(String browser) {
		
		FirefoxOptions options = new FirefoxOptions();
		
		return options;
	}

}
