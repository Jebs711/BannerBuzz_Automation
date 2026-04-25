package listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import utility.ResourceUtility;

public class ExtentManager {
	
	private static ExtentReports extent;
	
	public static ExtentReports getInstance() {
		
		if(extent==null)
			extent = createInstance();
		
		return extent;
	}
	
	
	public static ExtentReports createInstance() {
		
		ExtentSparkReporter sparkReporter = new ExtentSparkReporter(ResourceUtility.getExtentReportPath());
		
		sparkReporter.config().setTheme(Theme.DARK);
		sparkReporter.config().setDocumentTitle("Sprint 1 Report");
		sparkReporter.config().setReportName("Automation Report");
		sparkReporter.config().setEncoding("utf-8");
		sparkReporter.config().setTimeStampFormat("dd-MM-yy HH:mm:ss");
		sparkReporter.config().setTimelineEnabled(true);

		extent = new ExtentReports();
		extent.attachReporter(sparkReporter);
		
		return extent;
	}
	

	
	
	
	
	

}
