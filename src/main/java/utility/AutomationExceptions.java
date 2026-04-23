package utility;

import org.openqa.selenium.WebDriverException;

public class AutomationExceptions extends WebDriverException {
	
	
	private static final long serialVersionUID = 1L;

	
	public AutomationExceptions () {}
	
	
	public AutomationExceptions (String message) {	
		super(message);
	}
	
	
	public AutomationExceptions (String message, Throwable t) {	
		super(message, t);
	}
	
	
	public String getMessage() {
		return super.getMessage() + "\n";
	}
		
}
