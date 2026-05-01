package testcases;


import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseClass;

import listeners.RetryAnalyzer;
import utility.LoggerUtility;

public class Test_RetryAnalyzerDemo extends BaseClass {
	
	private static final Logger log = LoggerUtility.getLogger(Test_RetryAnalyzerDemo.class);
	
	@Test(retryAnalyzer = RetryAnalyzer.class)
	public void retryTestDemo() {
		
		log.info("This is RetryAnalyzer Demo Test");
		Assert.assertTrue(false,"Condition Failed Intentionally");
	}

}
