package testcases;


import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseClass;
import jdk.internal.org.jline.utils.Log;
import listeners.RetryAnalyzer;

public class Test_RetryAnalyzerDemo extends BaseClass {
	
	@Test(retryAnalyzer = RetryAnalyzer.class)
	public void retryTestDemo() {
		
		Log.info("This is RetryAnalyzer Demo Test");
		Assert.assertTrue(false,"Condition Failed Intentionally");
	}

}
