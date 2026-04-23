package implCapabilities;

import org.openqa.selenium.MutableCapabilities;
import org.openqa.selenium.ie.InternetExplorerOptions;

import base.BaseCapabilities;

public class IECapabilities implements BaseCapabilities {
	
	public MutableCapabilities getOptions(String browser) {
		
        InternetExplorerOptions options = new InternetExplorerOptions();
        
		return options;
	}
}
