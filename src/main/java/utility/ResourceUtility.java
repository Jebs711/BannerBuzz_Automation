package utility;

import dataProvider.ConfigReader;

public class ResourceUtility {
	
	public static String getApplicationUrl() {
		return ConfigReader.getPropertyValue("application.url");
	}
	
	
	public static String getRemoteExecutionFlag() {
		return ConfigReader.getPropertyValue("remote.test.flag");
	}
	

	public static String getRemoteUrl() {
		return ConfigReader.getPropertyValue("remote.execution.url");
	}
	
	
	public static String getConfigTimeoutValue() {
		return ConfigReader.getPropertyValue("wait.timeout");
	}
	
	
	public static String getExtentReportPath() {
		return ConfigReader.getPropertyValue("extent.reports.path") + "\\Automation_Report_" + CommonUtility.getCurrentDateAndTime() + ".html";
	}
	
	
	public static String getApplicationModule() {
		return ConfigReader.getPropertyValue("application.test.module");
	}
	
	
}
