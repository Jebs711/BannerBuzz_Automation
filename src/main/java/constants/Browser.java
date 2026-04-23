package constants;

public enum Browser {
	
	CHROME("chrome"), FF("firefox"), IE("internet explorer"), HEADLESS("headless");
	
	private final String title;
	
	Browser(String title) {
		this.title=title;
	}
	
	public Browser getEnumFromString(String str) {
		
		for(Browser b : Browser.values()) {
			if(b.title.equals(str))
				return b;
		}
		return null;
	}
}
