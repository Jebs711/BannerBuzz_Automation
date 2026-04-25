package listeners;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;

import factory.BrowserFactory;
import utility.CommonUtility;
import utility.LoggerUtility;

public class ExtentITestListener implements ITestListener {
	
	private static final Logger log = LoggerUtility.getLogger(ExtentITestListener.class);
	
	private ExtentReports extent;
	
	private ThreadLocal<ExtentTest> parentTest = new ThreadLocal<ExtentTest>();
	
	private ThreadLocal<Integer> localRetryCount = ThreadLocal.withInitial(() -> 0);


	
	public void onStart(ITestContext context) {
		log.info("Test Suite Started : "+context.getName());
		extent = ExtentManager.getInstance();
	}
	
	
	public void onTestStart(ITestResult result) {
		
//		log.info("Test Started : "+result.getMethod().getMethodName());

		String testName = result.getMethod().getMethodName();
	    
	    // Keeps the Sidebar labels clean for DataProviders
	    Object[] params = result.getParameters();
	    if (params != null && params.length > 0) {
	        testName += " [" + params[0] + " - " + params[1] + "]";
	    }

	    // Appends [Retry 1], [Retry 2] etc. to force separate rows in the sidebar
	    int currentRetry = localRetryCount.get();
	    if (currentRetry > 0) {
	        testName += " [Retry " + currentRetry + "]";
	    }

	    ExtentTest extentTest = extent.createTest(testName);
	    parentTest.set(extentTest);
	}	
	
	public void onTestSuccess(ITestResult result) {
		log.info("Test Passed : " + result.getMethod().getMethodName());
		parentTest.get().pass("Test Passed");
		localRetryCount.set(0);
	}
	
	
	public void onTestSkipped(ITestResult result) {
		
//		log.warn("Test Skipped/Retrying : " + result.getMethod().getMethodName());
//		parentTest.get().skip("Test skipped or moving to retry. Reason: " + result.getThrowable().getMessage());

		log.warn("Test Failed -> Retrying: " + result.getMethod().getMethodName());
	    
	    int currentRetry = localRetryCount.get();

	    // 1. If currentRetry is 0, this is the very first failure (Original Run)
	    if (currentRetry == 0) {
	        parentTest.get().skip("--- Initial Attempt Failed ---");
	    } else {
	        // 2. If it's > 0, it's a retry attempt
	        parentTest.get().skip("--- Retry Attempt " + currentRetry + " Failed ---");
	    }

	    parentTest.get().skip("Error: " + result.getThrowable().getMessage());

	    // 3. NOW increment the counter for the NEXT attempt's label in onTestStart
	    localRetryCount.set(currentRetry + 1);

	}
	
	
	public void onTestFailure(ITestResult result) {
		log.error("Test failed : "+ result.getMethod().getMethodName());
		log.error("Failure Reason : "+ result.getThrowable());
		
		WebDriver driver = BrowserFactory.getDriver();
		
		log.info("Driver in listener : "+ driver);
		
		if(driver==null) {
			log.error("Driver is NULL. Screenshot Skipped", result.getThrowable());
			parentTest.get().fail("Test failed but driver was null. Hence, Screenshot is skipped.");
			parentTest.get().fail(result.getThrowable());
			return;
		}
		
		String base64 = CommonUtility.captureVisibleViewportScreenshotInBase64(driver);
		parentTest.get().fail("Test Failed : " + result.getMethod().getMethodName());
		log.info("Attaching screenshot to HTML file ");
		parentTest.get().fail("Error: " +result.getThrowable().getMessage(), MediaEntityBuilder.createScreenCaptureFromBase64String(base64, "My Screenshot").build());
		localRetryCount.set(0);	
	}
	
	
	public void onFinish(ITestContext context) {
		log.info("Test Suite Execution finished. Flushing Extent Report");
		extent.flush();
		parentTest.remove();
		localRetryCount.remove();
	}
	
}
